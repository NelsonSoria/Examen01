package org.example.rest;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.example.db.Prestamo;
import org.example.dto.PagoDto;
import org.example.dto.PrestamoDTO;
import org.example.repo.PrestamosRepo;
import org.modelmapper.ModelMapper;

import java.util.ArrayList;
import java.util.List;

@Path("/prestamos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Transactional
@ApplicationScoped
public class PrestamosRest {

    @Inject
    private PrestamosRepo prestamosRepo;

    @Inject
    ModelMapper mapper;

    @GET
    @Path("/{clienteId}/prestamos")
    public List<PrestamoDTO> obtenerPrestamos(@PathParam("clienteId") Integer clienteId) {
        return prestamosRepo.find("cliente.id", clienteId)
                .stream()
                .map(prestamo -> {
                    var dto = new PrestamoDTO();
                    mapper.map(prestamo,dto);
                    if (prestamo.getPagos()!=null){
                        List<PagoDto> pagos = prestamo.getPagos().stream()
                                .map(pago -> {
                                    var pagoDto = new PagoDto();
                                    mapper.map(pago,pagoDto);
                                    return pagoDto;
                                }).toList();
                        dto.setPagos(pagos);
                    }
                    return dto;
                })
                .toList();
    }


}
