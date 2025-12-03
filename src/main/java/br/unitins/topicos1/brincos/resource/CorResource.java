package br.unitins.topicos1.brincos.resource;

import java.util.List;

import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement;

import br.unitins.topicos1.brincos.dto.CorDTO;
import br.unitins.topicos1.brincos.dto.CorDTOResponse;
import br.unitins.topicos1.brincos.service.CorService;
import jakarta.annotation.security.RolesAllowed;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/cor")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class CorResource {

    @Inject
    CorService service;

    @GET
    public List<CorDTOResponse> buscarTodos() {
        return service.findAll();
    }

    @GET
    @Path("/find/{nome}")
    public List<CorDTOResponse> buscarPorNome(String nome) {
        return service.findByNome(nome);
    }

    @SecurityRequirement(name = "unitins-jwt")
    @RolesAllowed("User")
    @POST
    public CorDTOResponse incluir(CorDTO dto) {
        return service.create(dto);
    }

    @SecurityRequirement(name = "unitins-jwt")
    @RolesAllowed("User")
    @PUT
    @Path("/{id}")
    public void alterar(Long id, CorDTO dto) {
        service.update(id, dto);
    }

    @SecurityRequirement(name = "unitins-jwt")
    @RolesAllowed("User")
    @DELETE
    @Path("/{id}")
    public void apagar(Long id) {
        service.delete(id);
    }
}