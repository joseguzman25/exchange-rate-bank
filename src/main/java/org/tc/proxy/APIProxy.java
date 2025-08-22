package org.tc.proxy;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@RegisterRestClient(configKey = "api-proxy")
@Produces(MediaType.APPLICATION_JSON)
@Path("/tipo-cambio/today.json")
public interface APIProxy {

    @GET
    TCProxy getTcOfDay();
}