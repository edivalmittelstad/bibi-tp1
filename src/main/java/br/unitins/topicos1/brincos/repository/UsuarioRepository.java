package br.unitins.topicos1.brincos.repository;

import java.util.Optional;

import br.unitins.topicos1.brincos.model.Usuario;
import io.quarkus.hibernate.orm.panache.PanacheRepository;
import io.quarkus.panache.common.Parameters;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class UsuarioRepository implements PanacheRepository<Usuario> {

    public Usuario findByLoginSenha(String login, String senha) {
        return find("SELECT u FROM Usuario u WHERE u.login = ?1 AND u.senha = ?2 ", login, senha).firstResult();
    }

    public Optional<Usuario> findByLogin(String login) {
        return find("login = :login", Parameters.with("login", login)).firstResultOptional();
    }

}