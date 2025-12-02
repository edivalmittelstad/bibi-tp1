package br.unitins.topicos1.brincos.resource;

import java.util.List;

import br.unitins.topicos1.brincos.dto.BrincoDTO;
import br.unitins.topicos1.brincos.dto.BrincoDTOResponse;
import br.unitins.topicos1.brincos.service.BrincoService;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.DELETE;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.PUT;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;

@Path("/brincos")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class BrincoResource {

    @Inject
    BrincoService service;

    @GET
    public List<BrincoDTOResponse> buscarTodos() {
        return service.findAll();
    }

    @GET
    @Path("/find/{cor}")
    public List<BrincoDTOResponse> buscarPorCor(String cor) {
        return service.findByCor(cor);
    }

    @POST
    @Transactional
    public BrincoDTOResponse incluir(BrincoDTO dto){
        return service.create(dto);
    }

    @PUT
    @Path("/{id}")
    @Transactional
    public void alterar(Long id, BrincoDTO dto){
        service.update(id, dto);
    }

    @DELETE
    @Path("/{id}")
    @Transactional
    public void apagar(Long id){
        service.delete(id);
    }

}

