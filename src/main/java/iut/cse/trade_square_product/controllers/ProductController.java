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
        System.out.println("got new prduct request from" + product.getSellerName());
        String res = productService.save(product);
        System.out.println("Returning " + res);
        return res;
    }

    @GetMapping("/")
    public List<Product> getProducts(@RequestParam(required = false) String query, @RequestParam(required = false) String category, @RequestParam(required = false) String sort) {
        System.out.println("got getProducts request with params:" + query + " " + category + " " + sort);
        return productService.getProducts(query ,category, sort);
    }
}
