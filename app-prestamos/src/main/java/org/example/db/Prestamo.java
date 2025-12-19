package org.example.db;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.math.BigDecimal;
import java.util.List;

@Getter
@Setter
@Entity
@ToString
@Table(name = "prestamos")
public class Prestamo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "monto_total")
    private BigDecimal montoTotal;

    @Column(name = "tasa_interes")
    private BigDecimal tasaInteres;

    @Column(name = "cliente_id")
    private Integer clienteid;

    @OneToMany(mappedBy = "prestamo", cascade = CascadeType.ALL)
    private List<Pago> pagos;

}
