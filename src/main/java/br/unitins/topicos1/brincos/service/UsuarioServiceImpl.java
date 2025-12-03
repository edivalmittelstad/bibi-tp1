package br.unitins.topicos1.brincos.service;

import java.util.List;
import java.util.Optional;

import br.unitins.topicos1.brincos.model.Perfil;
import br.unitins.topicos1.brincos.model.Usuario;
import br.unitins.topicos1.brincos.repository.UsuarioRepository;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;

import org.springframework.security.crypto.bcrypt.BCrypt;

import br.unitins.topicos1.brincos.dto.UsuarioDTO;
import br.unitins.topicos1.brincos.dto.UsuarioDTOResponse;


@ApplicationScoped
public class UsuarioServiceImpl implements UsuarioService {

    @Inject
    UsuarioRepository repository;


    @Override
    public List<UsuarioDTOResponse> findAll(){
        return repository
                    .listAll()
                    .stream()
                    .map(C -> UsuarioDTOResponse.valueOf(C))
                    .toList();
    }

    @Override
    public Optional<Usuario> findByLogin(String login) {
        return repository.findByLogin(login);
    }

    @Override
    public Usuario findByLoginAndSenha(String login, String senha) {
        return repository.findByLoginSenha(login, senha);
    }

    @Override
    public Usuario findById(Long id) {
        return repository.findById(id);
    }

    @Override
    @Transactional
    public UsuarioDTOResponse create(UsuarioDTO dto) {
        Usuario usuario = new Usuario();
        usuario.setLogin(dto.login());
        // hash senha
        usuario.setSenha(BCrypt.hashpw(dto.senha(), BCrypt.gensalt()));
        // map perfil id (int -> Long)
        usuario.setPerfil(Perfil.valueOf(Long.valueOf(dto.idPerfil())));
        repository.persist(usuario);
        return UsuarioDTOResponse.valueOf(usuario);
    }

}
