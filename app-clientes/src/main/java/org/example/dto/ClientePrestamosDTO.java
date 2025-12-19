package org.example.dto;

import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.List;

@Getter
@Setter
@ToString
public class ClientePrestamosDTO {
    private Integer id;
    private String cedula;
    private String email;
    private List<PrestamoDTO> prestamos;
}
