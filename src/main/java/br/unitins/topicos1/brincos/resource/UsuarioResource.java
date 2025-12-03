package br.unitins.topicos1.brincos.resource;

import java.util.List;

import br.unitins.topicos1.brincos.dto.MaterialDTOResponse;
import br.unitins.topicos1.brincos.dto.UsuarioDTO;
import br.unitins.topicos1.brincos.dto.UsuarioDTOResponse;
import br.unitins.topicos1.brincos.service.UsuarioService;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/usuario")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class UsuarioResource {

    @Inject
    UsuarioService service;

    @GET
    public List<UsuarioDTOResponse> buscarTodos() {
        return service.findAll();
    }

    @POST
    public UsuarioDTOResponse incluir(UsuarioDTO dto) {
        return service.create(dto);
    }
}