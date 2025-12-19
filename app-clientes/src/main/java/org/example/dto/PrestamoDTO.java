package org.example.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@ToString
public class PrestamoDTO {
    private Long prestamoId;
    private BigDecimal montoTotal;
    private BigDecimal tasaInteres;
    private List<PagoDto> pagos;
}
