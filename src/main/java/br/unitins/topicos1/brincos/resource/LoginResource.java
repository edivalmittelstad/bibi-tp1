package br.unitins.topicos1.brincos.resource;

import br.unitins.topicos1.brincos.dto.LoginDTO;
import br.unitins.topicos1.brincos.dto.LoginDTOResponse;
import br.unitins.topicos1.brincos.service.LoginService;


import jakarta.annotation.security.PermitAll;
import jakarta.inject.Inject;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.Produces;
import jakarta.ws.rs.core.MediaType;


@Path("/login")
@Produces(MediaType.APPLICATION_JSON)
@Consumes(MediaType.APPLICATION_JSON)
public class LoginResource {

    @Inject
    LoginService loginService;

    @PermitAll
    @POST
    public LoginDTOResponse login(LoginDTO loginDTO) {
        return loginService.login(loginDTO);
    }
}