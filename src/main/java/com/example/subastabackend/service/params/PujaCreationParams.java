package com.example.subastabackend.service.params;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class PujaCreationParams {
    private float montOffer;
    private LocalDateTime offerDate;
    private String username;

}
