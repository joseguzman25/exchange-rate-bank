package org.tc.demo;

import jakarta.inject.Inject;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import org.eclipse.microprofile.rest.client.inject.RestClient;

@Path("/cambio")
public class CambioResource {

    @Inject
    @RestClient
    TipoCambioClient tipoCambioClient;

    @GET
    public TipoCambioResponse getCambioHoy() {
        return tipoCambioClient.getTipoCambioHoy();
    }
}