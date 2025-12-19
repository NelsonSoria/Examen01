package org.example.rest;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.inject.Named;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RestClient;
import org.example.client.PrestamoRestClient;
import org.example.db.Cliente;
import org.example.dto.ClientePrestamosDTO;
import org.example.repo.ClienteRepo;
import org.modelmapper.ModelMapper;

@Consumes(MediaType.APPLICATION_JSON)
@Produces(MediaType.APPLICATION_JSON)
@Transactional
@Path("/clientes")
@ApplicationScoped
public class ClienteRest {

    @Inject
    @RestClient
    PrestamoRestClient client;

    @Inject
    ClienteRepo clienteRepo;

    @Inject
    @Named("clienteMapper")
    ModelMapper mapper;

    @GET
    @Path("/{clienteId}/prestamos")
    public ClientePrestamosDTO getPrestamos(@PathParam("clienteId") Integer idcliente){
        Cliente cliente = clienteRepo.findById(idcliente);
        var clienteDto = new ClientePrestamosDTO();
        mapper.map(cliente, clienteDto);
        clienteDto.setPrestamos(client.obtenerPrestamos(idcliente));
        return clienteDto;
    }

}
