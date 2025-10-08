package iut.cse.trade_square_product.services;

import iut.cse.trade_square_product.entities.models.Product;
import iut.cse.trade_square_product.repositories.ProductRepository;
import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {
    final ProductRepository productRepository;
    public String save(Product product) {
        productRepository.save(product);
        return "Product added successfully";
    }
    public List<Product> getProducts(int count) {
        return productRepository.findProducts(PageRequest.of(0, count));
    }
}
