package ra34.projecte2.adoswa34.service;

import ra34.projecte2.adoswa34.dto.ProductDTO;
import ra34.projecte2.adoswa34.exception.ProductNotFoundException;
import ra34.projecte2.adoswa34.model.Product;
import ra34.projecte2.adoswa34.model.ProductCondition;
import ra34.projecte2.adoswa34.repository.ProductRepository;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    // Consulta tots els productes actius ordenats per id.
    public List<ProductDTO> getAllProducts() {
        return productRepository.findByStatusTrue(Sort.by(Sort.Direction.ASC, "id"))
                .stream().map(ProductDTO::new).collect(Collectors.toList());
    }

    public ProductDTO getProductById(Long id) {
        return new ProductDTO(getActiveProduct(id));
    }

    @Transactional
    public ProductDTO createProduct(Product product) {
        validateProduct(product);
        product.setId(null);
        product.setStatus(true);
        Product saved = productRepository.save(product);
        return new ProductDTO(saved);
    }

    @Transactional
    public ProductDTO updateProduct(Long id, Product productData) {
        Product product = getActiveProduct(id);

        product.setName(productData.getName());
        product.setDescription(productData.getDescription());
        product.setStock(productData.getStock());
        product.setPrice(productData.getPrice());
        product.setRating(productData.getRating());
        product.setCondition(productData.getCondition());

        validateProduct(product);
        Product updated = productRepository.save(product);
        return new ProductDTO(updated);
    }

    @Transactional
    public ProductDTO updateStock(Long id, Integer stock) {
        if (stock == null || stock < 0) {
            throw new IllegalArgumentException("El stock ha de ser 0 o superior");
        }

        Product product = getActiveProduct(id);
        product.setStock(stock);
        Product updated = productRepository.save(product);
        return new ProductDTO(updated);
    }

    @Transactional
    public ProductDTO updatePrice(Long id, BigDecimal price) {
        if (price == null || price.compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El preu ha de ser 0 o superior");
        }

        Product product = getActiveProduct(id);
        product.setPrice(price);
        Product updated = productRepository.save(product);
        return new ProductDTO(updated);
    }

    @Transactional
    public void deleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("No existeix cap producte amb id " + id));
        productRepository.delete(product);
    }

    @Transactional
    public void logicalDeleteProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("No existeix cap producte amb id " + id));
        product.setStatus(false);
        productRepository.save(product);
    }

    @Transactional(rollbackFor = Exception.class)
    public int uploadCsv(MultipartFile file) throws Exception {
        List<Product> products = new ArrayList<>();
        int lineNumber = 1;

        try (BufferedReader br = new BufferedReader(new InputStreamReader(file.getInputStream()))) {
            String line;
            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                if (data.length < 6) {
                    throw new RuntimeException("Faltan columnas");
                }

                Product p = new Product();
                p.setName(data[0].trim());
                p.setDescription(data[1].trim());
                p.setStock(Integer.parseInt(data[2].trim()));
                p.setPrice(new BigDecimal(data[3].trim()));
                p.setRating(new BigDecimal(data[4].trim()));
                p.setCondition(ProductCondition.valueOf(data[5].trim().toUpperCase()));
                p.setStatus(true);
                validateProduct(p);

                products.add(p);
                lineNumber++;
            }
            productRepository.saveAll(products);
            return products.size();

        } catch (Exception e) {
            throw new Exception("Error en la linea " + lineNumber + ": " + e.getMessage());
        }
    }

    private Product getActiveProduct(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException("No existeix cap producte amb id " + id));

        if (!Boolean.TRUE.equals(product.getStatus())) {
            throw new ProductNotFoundException("El producte amb id " + id + " esta eliminat logicament");
        }

        return product;
    }

    private void validateProduct(Product product) {
        if (product.getName() == null || product.getName().trim().isEmpty()) {
            throw new IllegalArgumentException("El nom es obligatori");
        }
        if (product.getName().length() > 20) {
            throw new IllegalArgumentException("El nom no pot superar 20 caracters");
        }
        if (product.getDescription() != null && product.getDescription().length() > 100) {
            throw new IllegalArgumentException("La descripcio no pot superar 100 caracters");
        }
        if (product.getStock() == null || product.getStock() < 0) {
            throw new IllegalArgumentException("El stock ha de ser 0 o superior");
        }
        if (product.getPrice() == null || product.getPrice().compareTo(BigDecimal.ZERO) < 0) {
            throw new IllegalArgumentException("El preu ha de ser 0 o superior");
        }
        if (product.getCondition() == null) {
            throw new IllegalArgumentException("La condicio es obligatoria");
        }
    }
}
