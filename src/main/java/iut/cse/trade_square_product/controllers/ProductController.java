package iut.cse.trade_square_product.controllers;

import iut.cse.trade_square_product.entities.models.Product;
import iut.cse.trade_square_product.services.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {
    final ProductService productService;
    @PostMapping("/new")
    public String newProduct(@RequestBody Product product) {
        System.out.println("got new prduct request");
        return productService.save(product);
    }
    public List<Product> getProducts(@RequestParam(required = false) int count) {

        return productService.getProducts(count);
    }
}
