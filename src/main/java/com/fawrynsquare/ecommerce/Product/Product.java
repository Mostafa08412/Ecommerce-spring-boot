package com.fawrynsquare.ecommerce.Product;


import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;


import java.math.BigDecimal;
import java.util.Date;
import java.util.UUID;

@Entity
@Builder
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Products")

public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    @Column(updatable = false , nullable = false)
    private UUID id;

    @Column(length = 50 , nullable = false)
    private String name;

    @Column(unique = true , nullable = false)
    private  String sku;

    @Column(length = 200  , nullable = false)
    private String description;

    @Column(precision = 10 , scale = 2 , nullable = false) // 8 digits . 2 digits
    private BigDecimal originalPrice;

    @CreationTimestamp
    private Date createdAt;

    @Column(nullable = true)
    private String imageURL;

    @Column(nullable = false)
    private int availableStock;


}
