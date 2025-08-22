package pe.com.quarkus.resources;

import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import pe.com.quarkus.dtos.PostDto;
import jakarta.ws.rs.QueryParam;

import java.util.List;

@Path("/demoposts")
public interface PostResource {

    @GET
    List<PostDto> getPostsByUser(@QueryParam("userId") Integer userId);
}