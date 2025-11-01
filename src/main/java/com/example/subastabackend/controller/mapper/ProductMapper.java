package com.example.subastabackend.controller.mapper;
import com.example.subastabackend.controller.dto.ProductDto;
import com.example.subastabackend.domain.Product;
import lombok.experimental.UtilityClass;

@UtilityClass
public class ProductMapper {

    public ProductDto map(Product product){
        return ProductDto
                .builder()
                .id(product.getId())
                .nameProduct(product.getNameProduct())
                .priceProduct(product.getPriceProduct())
                .brandProduct(product.getBrandProduct())
                .description(product.getDescription())
                .imageProduct(product.getImageProduct())
                .wasSellOff(product.isWasSellOff())
                .build();
    }

    public Product map(ProductDto productDto){
        return Product
                .builder()
                .id(productDto.getId())
                .nameProduct(productDto.getNameProduct())
                .priceProduct(productDto.getPriceProduct())
                .brandProduct(productDto.getBrandProduct())
                .description(productDto.getDescription())
                .imageProduct(productDto.getImageProduct())
                .wasSellOff(productDto.isWasSellOff())
                .build();
    }
}
