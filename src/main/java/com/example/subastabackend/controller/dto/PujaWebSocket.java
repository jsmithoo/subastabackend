package com.example.subastabackend.controller.dto;
import lombok.AllArgsConstructor;
import lombok.Getter;
import java.time.LocalDateTime;
@AllArgsConstructor
@Getter
public class PujaWebSocket {
    private UserDto userDto;
    private float montOffer;
    private LocalDateTime offerDate;
}
