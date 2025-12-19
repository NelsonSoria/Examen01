package org.example.client;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;
import org.example.dto.PrestamoDTO;


import java.util.List;

@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
@Path("/prestamos")
@RegisterRestClient(baseUri = "stork://prestamos-api")
public interface PrestamoRestClient {

    @GET
    @Path("/{clienteId}/prestamos")
    List<PrestamoDTO> obtenerPrestamos(@PathParam("clienteId") Integer clienteId);

}
