package com.example.subastabackend.controller.mapper;

import com.example.subastabackend.controller.dto.SubastaDto;
import com.example.subastabackend.domain.Subasta;
import lombok.experimental.UtilityClass;

import java.util.List;
import java.util.stream.Collectors;


@UtilityClass
public class SubastaMapper {

    public Subasta map(SubastaDto subastaDto){
        return Subasta
                .builder()
                .id(subastaDto.getId())
                .startDate(subastaDto.getStartDate())
                .product(subastaDto.getProduct())
                .build();
    }

    public SubastaDto map(Subasta subasta){
        return SubastaDto
                .builder()
                .id(subasta.getId())
                .startDate(subasta.getStartDate())
                .endDate(subasta.getEndDate())
                .product(subasta.getProduct())
                .build();
    }

    public List<SubastaDto> map (List<Subasta> subastas){
        return subastas.stream().map(SubastaMapper::map).collect(Collectors.toList());
    }
}
