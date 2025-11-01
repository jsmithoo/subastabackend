package com.example.subastabackend.controller.mapper;

import com.example.subastabackend.controller.dto.PujaDto;
import com.example.subastabackend.domain.Puja;
import lombok.experimental.UtilityClass;

import java.util.List;
import java.util.stream.Collectors;

@UtilityClass
public class PujaMapper {

    public PujaDto map (Puja puja){
        return PujaDto
                .builder()
                .id(puja.getId())
                .montOffer(puja.getMontOffer())
                .offerDate(puja.getOfferDate())
                .product(puja.getSubasta().getProduct())
                .userDto(UserMapper.toDto(puja.getUser()))
                .build();
    }

    public List<PujaDto> map(List<Puja> pujas){
        return pujas.stream().map(PujaMapper::map).collect(Collectors.toList());
    }
}
