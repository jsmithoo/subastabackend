package com.example.subastabackend.domain;

import lombok.Data;

@Data
public class PujaCreationParams {

    private Long idSubasta;
    private Long idUser;
    private float price;

}
