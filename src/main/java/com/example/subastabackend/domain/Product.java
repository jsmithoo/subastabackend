package com.example.subastabackend.domain;

import com.example.subastabackend.exception.MandatoryParameterException;
import com.fasterxml.jackson.annotation.JsonIdentityInfo;
import com.fasterxml.jackson.annotation.ObjectIdGenerators;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import javax.persistence.*;

@Entity(name = "product")
@Getter
@Setter
@Builder
@NoArgsConstructor
@JsonIdentityInfo(generator = ObjectIdGenerators.PropertyGenerator.class, property = "id")

public class Product {
    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String nameProduct;
    private float priceProduct;
    private String brandProduct;
    private String description;
    private String imageProduct;
    private boolean wasSellOff;



    //TODO crear las validaciones de cada atributo en el constructor

    public Product(Long id, String nameProduct, float priceProduct, String brandProduct, String description, String imageProduct, boolean wasSellOff){
        if(nameProduct == null){
            throw new MandatoryParameterException("nameProduct");
        }
        if (brandProduct == null){
            throw new MandatoryParameterException("brandProduct");
        }
        if (description == null){
            throw new MandatoryParameterException("description");
        }
        if (imageProduct == null){
            throw new MandatoryParameterException("imageProduct");
        }

        this.id = id;
        this.nameProduct = nameProduct;
        this.priceProduct = priceProduct;
        this.brandProduct = brandProduct;
        this.description = description;
        this.imageProduct = imageProduct;
        this.wasSellOff = wasSellOff;
    }
}
