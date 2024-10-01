package com.wearltnow.model;
import jakarta.persistence.*;
@Entity
@Table(name = "product_inventories")
public class ProductInventory extends AbstractModel{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long productInventoryId;

    private String color;
    private String size;
    private Integer quantity;

    @ManyToOne
    @JoinColumn(name = "product_id", nullable = false)
    private Product product;

    // Getters and setters
}
