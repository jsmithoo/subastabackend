package com.example.subastabackend.service.params;
import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Date;

@Getter
@AllArgsConstructor
public class SubastaUpdateParams {
    private Date startDate;
    private Date endDate;
}
