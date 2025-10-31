package iut.cse.trade_square_product.services;

import iut.cse.trade_square_product.entities.enums.Category;
import iut.cse.trade_square_product.entities.models.Product;
import iut.cse.trade_square_product.repositories.ProductRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    final ProductRepository productRepository;
    public String save(Product product) {
        productRepository.save(product);
        return "Product added successfully";
    }


    @Transactional(readOnly = true)
    public List<Product> getProducts(String query, String categoryStr, String sort) {
        if(query != null && !query.isEmpty()){
            return productRepository.findByName(query);
        }
        if (categoryStr == null || categoryStr.isEmpty()) {
            return productRepository.findAll();
        } else {
            Category category = Category.valueOf(categoryStr.toUpperCase());
            return productRepository.findByCategory(category);
        }
    }
}
