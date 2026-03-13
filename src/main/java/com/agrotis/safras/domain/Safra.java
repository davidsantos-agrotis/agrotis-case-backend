package com.agrotis.safras.domain;

import javax.persistence.*;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Safra {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String cropType;

    private Double area;

    private Double expectedYield;

    private LocalDate startDate;

    private LocalDate endDate;

    @OneToMany(mappedBy = "safra", fetch = FetchType.LAZY)
    private List<Insumo> insumos;
}
