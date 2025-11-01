package com.example.subastabackend.controller.dto;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ProductDto {
    private Long id;
    private String nameProduct;
    private float priceProduct;
    private String brandProduct;
    private String description;
    private String imageProduct;
    private boolean wasSellOff;
}
