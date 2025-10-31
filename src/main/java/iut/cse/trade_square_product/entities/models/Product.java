package iut.cse.trade_square_product.entities.models;

import iut.cse.trade_square_product.entities.enums.Category;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String name;
    private String description;
    private Double price;
    private String sellerId;
    private String sellerName;
    @Lob
    private String image;
    @Enumerated(EnumType.STRING)
    private Category category;
}
