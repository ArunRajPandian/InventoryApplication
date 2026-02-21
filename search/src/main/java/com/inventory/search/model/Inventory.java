package com.inventory.search.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "INVENTORY")
public class Inventory {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String category;
    private String subcategory;

    private LocalDate manufacturingDate;
    private LocalDate expiryDate;

    private String specification;

    private Double price;
    private Integer stock;

    private String model;
    private String seller;
    private String location;

    private String brand;
    private Boolean active;
}
