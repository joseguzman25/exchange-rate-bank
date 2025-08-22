package org.tc.resources;

import org.tc.dto.TcDto;
import org.tc.entities.PersonTcEntity;

import jakarta.validation.Valid;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;

@Path("/tc")
public interface PersonTcResource {

    @GET
    public TcDto findTcByDni(@Valid PersonTcEntity personTcEntity);
}
