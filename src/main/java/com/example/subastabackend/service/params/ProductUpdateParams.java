package com.example.subastabackend.service.params;
import lombok.AllArgsConstructor;
import lombok.Getter;

@Getter
@AllArgsConstructor
public class ProductUpdateParams {

    private String nameProduct;
    private float priceProduct;
    private String brandProduct;
    private String description;
    private String imageProduct;
    private boolean wasSellOff;

}
