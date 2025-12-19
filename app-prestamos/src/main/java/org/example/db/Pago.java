package org.example.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.time.LocalDate;

@Entity
@Getter
@Setter
@ToString
@Table(name = "pagos")
public class Pago {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "monto_pago")
    private BigDecimal monto;

    private LocalDate fecha;

    @JoinColumn(name = "prestamo_id")
    @ManyToOne
    private Prestamo prestamo;

}
