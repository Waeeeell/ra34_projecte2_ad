package ra34.projecte2.adoswa34.controller;

import ra34.projecte2.adoswa34.dto.ErrorDTO;
import ra34.projecte2.adoswa34.dto.ProductDTO;
import ra34.projecte2.adoswa34.model.Product;
import ra34.projecte2.adoswa34.repository.ProductRepository;
import ra34.projecte2.adoswa34.service.ProductService;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/products")
public class ProductController {

    private final ProductService productService;
    private final ProductRepository productRepository;

    public ProductController(ProductService productService, ProductRepository productRepository) {
        this.productService = productService;
        this.productRepository = productRepository;
    }

    @PostMapping("/upload")
    public ResponseEntity<?> uploadCsv(@RequestParam("file") MultipartFile file) {
        try {
            int recordsSaved = productService.uploadCsv(file);
            return ResponseEntity.ok("S'han afegit " + recordsSaved + " registres correctament.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorDTO(HttpStatus.BAD_REQUEST.value(), e.getMessage()));
        }
    }

    @GetMapping
    public ResponseEntity<List<ProductDTO>> getAllProducts() {
        List<ProductDTO> products = productRepository.findAll()
                .stream().map(ProductDTO::new).collect(Collectors.toList());
        return ResponseEntity.ok(products);
    }

    @PostMapping
    public ResponseEntity<ProductDTO> createProduct(@RequestBody Product product) {
        product.setStatus(true);
        Product saved = productRepository.save(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(new ProductDTO(saved));
    }

    // ==========================================
    // 3. QUERY METHODS (Integrante 1)
    // ==========================================

    // Buscar por prefijo
    @GetMapping("/search/nom")
    public ResponseEntity<List<ProductDTO>> searchByName(@RequestParam String prefix) {
        List<ProductDTO> result = productRepository.findByNameContainingAndStatusTrue(prefix)
                .stream().map(ProductDTO::new).collect(Collectors.toList());
        return ResponseEntity.ok(result);
    }

    @GetMapping("/search/order-price")
    public ResponseEntity<List<ProductDTO>> orderByPrice(
            @RequestParam String camp,
            @RequestParam String order) {

        Sort.Direction direction = order.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        List<ProductDTO> result = productRepository.findByStatusTrue(Sort.by(direction, camp))
                .stream().map(ProductDTO::new).collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }

    @GetMapping("/search/price-range")
    public ResponseEntity<List<ProductDTO>> searchByPriceRange(
            @RequestParam BigDecimal priceMin,
            @RequestParam BigDecimal priceMax,
            @RequestParam String camp,
            @RequestParam String order,
            @RequestParam int limit) {

        Sort.Direction direction = order.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
        PageRequest pageRequest = PageRequest.of(0, limit, Sort.by(direction, camp));

        List<ProductDTO> result = productRepository.findByPriceRange(priceMin, priceMax, pageRequest)
                .stream().map(ProductDTO::new).collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }

    @GetMapping("/search/top-value")
    public ResponseEntity<List<ProductDTO>> getTopValueProducts() {
        PageRequest pageRequest = PageRequest.of(0, 5);
        List<ProductDTO> result = productRepository.findTopValueProducts(pageRequest)
                .stream().map(ProductDTO::new).collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }
}
