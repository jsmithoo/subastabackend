package com.example.subastabackend.controller.dto;

import com.example.subastabackend.domain.Product;
import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.*;

import java.util.Date;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class SubastaDto {
    private Long id;
    @JsonFormat(pattern = "dd/MM/YYYY HH:MM:SS")
    private Date startDate;
    @JsonFormat(pattern = "dd/MM/YYYY HH:MM:SS")
    private Date endDate;
    private Product product;

}
