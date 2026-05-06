package ra34.projecte2.adoswa34.controller;

import ra34.projecte2.adoswa34.dto.ErrorDTO;
import ra34.projecte2.adoswa34.dto.ProductDTO;
import ra34.projecte2.adoswa34.exception.ProductNotFoundException;
import ra34.projecte2.adoswa34.model.Product;
import ra34.projecte2.adoswa34.model.ProductCondition;
import ra34.projecte2.adoswa34.repository.ProductRepository;
import ra34.projecte2.adoswa34.service.ProductService;
import org.springframework.data.domain.Page;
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
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable Long id) {
        return ResponseEntity.ok(productService.getProductById(id));
    }

    @PostMapping
    public ResponseEntity<ProductDTO> createProduct(@RequestBody Product product) {
        ProductDTO saved = productService.createProduct(product);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductDTO> updateProduct(@PathVariable Long id, @RequestBody Product product) {
        return ResponseEntity.ok(productService.updateProduct(id, product));
    }

    @PatchMapping("/{id}/stock")
    public ResponseEntity<ProductDTO> updateStock(@PathVariable Long id, @RequestParam Integer stock) {
        return ResponseEntity.ok(productService.updateStock(id, stock));
    }

    @PatchMapping("/{id}/price")
    public ResponseEntity<ProductDTO> updatePrice(@PathVariable Long id, @RequestParam BigDecimal price) {
        return ResponseEntity.ok(productService.updatePrice(id, price));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteProduct(@PathVariable Long id) {
        productService.deleteProduct(id);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}/logical")
    public ResponseEntity<Void> logicalDeleteProduct(@PathVariable Long id) {
        productService.logicalDeleteProduct(id);
        return ResponseEntity.noContent().build();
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

        Sort.Direction direction = getDirection(order);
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

        Sort.Direction direction = getDirection(order);
        PageRequest pageRequest = PageRequest.of(0, Math.max(limit, 1), Sort.by(direction, camp));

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

    // ==========================================
    // 4. QUERY METHODS (Integrante 2)
    // ==========================================

    // Filtrar per condicio del producte
    @GetMapping("/search/condition")
    public ResponseEntity<?> searchByCondition(@RequestParam String condition) {
        try {
            ProductCondition productCondition = parseCondition(condition);
            List<ProductDTO> result = productRepository.findByConditionAndStatusTrue(productCondition)
                    .stream().map(ProductDTO::new).collect(Collectors.toList());
            return ResponseEntity.ok(result);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ErrorDTO(HttpStatus.BAD_REQUEST.value(), "Condicio no valida: " + condition));
        }
    }

    // Ordenar per rating amb el mateix format de parametres de Wael
    @GetMapping("/search/order")
    public ResponseEntity<List<ProductDTO>> orderProducts(
            @RequestParam(defaultValue = "rating") String camp,
            @RequestParam(defaultValue = "asc") String order) {

        Sort.Direction direction = getDirection(order);
        List<ProductDTO> result = productRepository.findByStatusTrue(Sort.by(direction, camp))
                .stream().map(ProductDTO::new).collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }

    // ==========================================
    // 5. JPQL (Integrante 2)
    // ==========================================

    // Filtrar per rang de rating
    @GetMapping("/search/rating-range")
    public ResponseEntity<List<ProductDTO>> searchByRatingRange(
            @RequestParam BigDecimal ratingMin,
            @RequestParam BigDecimal ratingMax,
            @RequestParam String camp,
            @RequestParam String order,
            @RequestParam int limit) {

        Sort.Direction direction = getDirection(order);
        PageRequest pageRequest = PageRequest.of(0, Math.max(limit, 1), Sort.by(direction, camp));

        List<ProductDTO> result = productRepository.findByRatingRange(ratingMin, ratingMax, pageRequest)
                .stream().map(ProductDTO::new).collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }

    // Top 10 productes nous millor valorats
    @GetMapping("/search/top-new-rated")
    public ResponseEntity<List<ProductDTO>> getTopNewRatedProducts() {
        PageRequest pageRequest = PageRequest.of(0, 10);
        List<ProductDTO> result = productRepository.findTopNewRatedProducts(ProductCondition.NOU, pageRequest)
                .stream().map(ProductDTO::new).collect(Collectors.toList());

        return ResponseEntity.ok(result);
    }

    // ==========================================
    // 6. PAGINACIO (Integrante 2)
    // ==========================================

    @GetMapping("/paginated")
    public ResponseEntity<Page<ProductDTO>> getProductsPaginated(@RequestParam(defaultValue = "0") int page) {
        PageRequest pageRequest = PageRequest.of(Math.max(page, 0), 5, Sort.by(Sort.Direction.ASC, "id"));
        Page<ProductDTO> result = productRepository.findByStatusTrue(pageRequest).map(ProductDTO::new);

        return ResponseEntity.ok(result);
    }

    private Sort.Direction getDirection(String order) {
        return order.equalsIgnoreCase("desc") ? Sort.Direction.DESC : Sort.Direction.ASC;
    }

    private ProductCondition parseCondition(String condition) {
        String value = condition.trim().toUpperCase().replace("-", "_").replace(" ", "_");

        if ("NUEVO".equals(value)) {
            return ProductCondition.NOU;
        }

        return ProductCondition.valueOf(value);
    }

    @ExceptionHandler(ProductNotFoundException.class)
    public ResponseEntity<ErrorDTO> handleProductNotFound(ProductNotFoundException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body(new ErrorDTO(HttpStatus.NOT_FOUND.value(), e.getMessage()));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<ErrorDTO> handleBadRequest(IllegalArgumentException e) {
        return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                .body(new ErrorDTO(HttpStatus.BAD_REQUEST.value(), e.getMessage()));
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<ErrorDTO> handleGeneralError(Exception e) {
        return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ErrorDTO(HttpStatus.INTERNAL_SERVER_ERROR.value(), e.getMessage()));
    }
}
