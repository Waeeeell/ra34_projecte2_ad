package ra34.projecte2.adoswa34.service;

import ra34.projecte2.adoswa34.model.Product;
import ra34.projecte2.adoswa34.model.ProductCondition;
import ra34.projecte2.adoswa34.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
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

                products.add(p);
                lineNumber++;
            }
            productRepository.saveAll(products);
            return products.size();

        } catch (Exception e) {
            throw new Exception("Error en la línea " + lineNumber + ": " + e.getMessage());
        }
    }
}
