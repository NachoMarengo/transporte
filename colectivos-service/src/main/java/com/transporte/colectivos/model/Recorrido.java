package com.transporte.colectivos.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Recorrido {
    private Long id;
    private Long lineaId;
    private List<Long> paradaIds;
}
