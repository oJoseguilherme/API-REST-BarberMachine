package io.github.ojoseguilherme.resource.handler;

import io.github.ojoseguilherme.model.Cliente;
import io.github.ojoseguilherme.repository.ClienteRepository;
import io.quarkus.security.identity.SecurityIdentity;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;
import jakarta.transaction.Transactional;
import jakarta.ws.rs.container.ContainerRequestContext;
import jakarta.ws.rs.container.ContainerRequestFilter;
import jakarta.ws.rs.ext.Provider;
import org.eclipse.microprofile.jwt.JsonWebToken;

import java.io.IOException;

@Provider
@ApplicationScoped
public class AuthSyncFilter implements ContainerRequestFilter {

    @Inject
    SecurityIdentity identity;

    @Inject
    ClienteRepository clienteRepository;

    @Inject
    JsonWebToken jwt;

    @Override
    @Transactional
    public void filter(ContainerRequestContext requestContext) throws IOException {
        // Se o usuário for anônimo, não faz nada
        if (identity.isAnonymous()) {
            return;
        }

        // Se o usuário tem a role CLIENTE, garantimos que ele existe no banco local
        if (identity.hasRole("CLIENTE") && jwt != null) {
            String email = jwt.getClaim("email");
            if (email != null && !email.isBlank()) {
                if (!clienteRepository.existsByEmail(email)) {
                    Cliente novoCliente = new Cliente();
                    novoCliente.setEmail(email);
                    
                    // Pega o nome do token, se não existir usa o email
                    String nome = jwt.getClaim("name");
                    if (nome == null || nome.isBlank()) {
                        nome = jwt.getClaim("preferred_username");
                        if (nome == null || nome.isBlank()) {
                            nome = email;
                        }
                    }
                    novoCliente.setNome(nome);

                    clienteRepository.persist(novoCliente);
                }
            }
        }
    }
}
