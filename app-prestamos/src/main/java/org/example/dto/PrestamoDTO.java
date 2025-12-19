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
    public Long prestamoId;
    public BigDecimal montoTotal;
    public BigDecimal tasaInteres;
    public List<PagoDto> pagos;
}
