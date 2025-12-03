package br.unitins.topicos1.brincos.service;

import br.unitins.topicos1.brincos.dto.LoginDTO;
import br.unitins.topicos1.brincos.model.Usuario;
import br.unitins.topicos1.brincos.repository.UsuarioRepository;
import br.unitins.topicos1.brincos.dto.LoginDTOResponse;
import br.unitins.topicos1.brincos.util.AuthTokenService;
import org.springframework.security.crypto.bcrypt.BCrypt;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.ws.rs.NotAuthorizedException;
import java.util.Optional;

@ApplicationScoped
public class LoginService {

    @Inject
    UsuarioRepository usuarioRepository;

    @Inject
    AuthTokenService authTokenService;

    public LoginDTOResponse login(LoginDTO loginDTO) {

        LoginDTOResponse loginDTOResponse = new LoginDTOResponse();
        
        Optional<Usuario> usuario = usuarioRepository.findByLogin(loginDTO.getLogin());

        if (usuario.isEmpty()) {
            throw new NotAuthorizedException("Erro ao efetuar a autenticação");
        }

        if (!BCrypt.checkpw(loginDTO.getSenha(), usuario.get().getSenha())) {
            throw new NotAuthorizedException("E-mail ou senha inválido.");
        }

        String token = authTokenService.generateTokenJWT(usuario.get());

        loginDTOResponse.setLogin(usuario.get().getLogin());
        loginDTOResponse.setToken(token);

        return loginDTOResponse;
    }
}