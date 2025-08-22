package pe.com.quarkus.proxy;

import java.util.List;

import org.eclipse.microprofile.rest.client.inject.RegisterRestClient;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.QueryParam;

@RegisterRestClient(configKey = "api-proxy")
@Path("/posts")
public interface APIProxy {

    @GET
    List<PostProxy> getPostsByUser(@QueryParam("userId") Integer userId);
}