package com.inventory.search.dto;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Min;
import lombok.Data;

import java.time.LocalDate;

@Data
public class InventorySearchRequest {

    private String name;
    private String category;
    private String subcategory;
    private String seller;
    private String location;
    private String model;

    @DecimalMin("0.0")
    private Double minPrice;

    @DecimalMin("0.0")
    private Double maxPrice;

    @Min(0)
    private Integer minStock;

    private LocalDate expiryBefore;
}