package br.unitins.topicos1.brincos.util;

import br.unitins.topicos1.brincos.model.Usuario;
import io.smallrye.jwt.build.Jwt;
import org.eclipse.microprofile.config.inject.ConfigProperty;
import org.eclipse.microprofile.jwt.Claims;

import jakarta.enterprise.context.ApplicationScoped;
import java.time.Duration;
import java.time.Instant;
import java.util.Arrays;
import java.util.HashSet;

@ApplicationScoped
public class AuthTokenService {

    @ConfigProperty(name = "mp.jwt.verify.issuer")
    String issuer;

    public String generateTokenJWT(Usuario usuario) {

        String token =
                Jwt.issuer(issuer)
                        .expiresAt(Instant.now().plus(Duration.ofHours(1)))
                        .upn("gabriellamitt")
                        .groups(new HashSet<>(Arrays.asList("User")))
                        .claim(Claims.email, usuario.getLogin())
                        .sign();
        System.out.println(token);

        return token;
    }
}