package br.unitins.topicos1.brincos.resource;

import java.util.List;

import org.eclipse.microprofile.openapi.annotations.security.SecurityRequirement;

import br.unitins.topicos1.brincos.dto.FormatoDTO;
import br.unitins.topicos1.brincos.dto.FormatoDTOResponse;
import br.unitins.topicos1.brincos.service.FormatoService;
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

@Path("/formato")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class FormatoResource {

    @Inject
    FormatoService service;

    @GET
    public List<FormatoDTOResponse> buscarTodos() {
        return service.findAll();
    }

    @GET
    @Path("/find/{nome}")
    public List<FormatoDTOResponse> buscarPorNome(String nome) {
        return service.findByNome(nome);
    }

    @SecurityRequirement(name = "unitins-jwt")
    @RolesAllowed("User")
    @POST
    public FormatoDTOResponse incluir(FormatoDTO dto) {
        return service.create(dto);
    }

    @SecurityRequirement(name = "unitins-jwt")
    @RolesAllowed("User")
    @PUT
    @Path("/{id}")
    public void alterar(Long id, FormatoDTO dto) {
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