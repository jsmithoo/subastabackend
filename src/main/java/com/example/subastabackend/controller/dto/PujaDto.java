package com.example.subastabackend.controller.dto;

import com.example.subastabackend.domain.Product;
import lombok.*;

import java.time.LocalDateTime;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PujaDto {
    private Long id;
    private float montOffer;
    private LocalDateTime offerDate;
    private Product product;
    private UserDto userDto;
}
