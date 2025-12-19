package org.example.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;


@Getter
@Setter
@ToString
public class PagoDto {
    private LocalDate fecha;
    private BigDecimal monto;
}
