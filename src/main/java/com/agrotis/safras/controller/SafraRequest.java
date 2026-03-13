package com.agrotis.safras.controller;

import com.agrotis.safras.domain.Safra;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@NoArgsConstructor
public class SafraRequest {

    private String name;
    private String cropType;
    private Double area;
    private Double expectedYield;
    private LocalDate startDate;
    private LocalDate endDate;

    public Safra toEntity() {
        Safra safra = new Safra();
        safra.setName(this.name);
        safra.setCropType(this.cropType);
        safra.setArea(this.area);
        safra.setExpectedYield(this.expectedYield);
        safra.setStartDate(this.startDate);
        safra.setEndDate(this.endDate);
        return safra;
    }
}
