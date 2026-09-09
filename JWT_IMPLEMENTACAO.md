# Autenticação com Keycloak no BarberMachine

## Resumo

O projeto agora usa **Keycloak + OIDC** como fonte de autenticação e autorização. A API não gera mais token próprio; ela apenas valida o access token emitido pelo Keycloak e aplica `@RolesAllowed` nos recursos protegidos.

## Fluxo atual

1. O usuário faz login no Keycloak.
2. O Keycloak emite o access token.
3. O Swagger ou o cliente envia o token no header `Authorization: Bearer <token>`.
4. O Quarkus valida o token com `quarkus.oidc`.
5. `@RolesAllowed("MASTER")`, `@RolesAllowed("ADMIN")` e `@RolesAllowed("CLIENTE")` controlam o acesso.

## Configuração principal

O arquivo [application.properties](src/main/resources/application.properties) mantém apenas a configuração do OIDC:

```properties
quarkus.oidc.auth-server-url=http://localhost:8080/realms/barbermachine
quarkus.oidc.client-id=barbermachine-api
quarkus.oidc.credentials.secret=SEU_SECRET
quarkus.oidc.application-type=service
```

## Roles no Keycloak

As roles `MASTER`, `ADMIN` e `CLIENTE` precisam estar:

1. Criadas no realm `barbermachine`.
2. Atribuídas ao usuário que fará login.
3. Presentes no token para o Quarkus conseguir ler.

Se necessário, ajuste o mapeamento de roles no Keycloak para que elas cheguem como `realm_access.roles`.

## Endpoints protegidos

Os endpoints com `@RolesAllowed` continuam funcionando normalmente. Exemplo:

```java
@RolesAllowed("ADMIN")
public Response deletar(@PathParam("id") Long id) {
    ...
}
```

## O que foi removido

- Geração local de JWT na API.
- Chaves `publicKey.pem` e `privateKey.pem` usadas só para JWT próprio.
- Endpoint de login local que emitia token da aplicação.
- Dependências `quarkus-smallrye-jwt` e `quarkus-smallrye-jwt-build`.

## Como testar

1. Usando o Swagger UI (recomendado - Authorization Code):

   - Configure o client `barbermachine-api` no Keycloak como "Confidential" e em **Valid Redirect URIs** adicione:
     - `http://localhost:8081/q/swagger-ui/oauth2-redirect.html`
   - Abra o Swagger UI em `http://localhost:8081/q/swagger-ui`.
   - Clique em "Authorize" e selecione o fluxo OAuth2 (Keycloak). Faça login no Keycloak.
   - O Swagger receberá o token automaticamente e você poderá chamar endpoints protegidos.

2. Usando linha de comando (Resource Owner Password Credentials - Direct Access Grants):

   - No Keycloak, em Clients → `barbermachine-api`, habilite **Direct Access Grants**.
   - Exemplo (PowerShell):

```powershell
curl.exe -X POST "http://localhost:8080/realms/barbermachine/protocol/openid-connect/token" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "grant_type=password&client_id=barbermachine-api&username=SEU_USUARIO&password=SUASENHA&client_secret=SEU_SECRET"
```

   - Exemplo (curl):

```bash
curl -X POST "http://localhost:8080/realms/barbermachine/protocol/openid-connect/token" \
  -H "Content-Type: application/x-www-form-urlencoded" \
  -d "grant_type=password&client_id=barbermachine-api&username=SEU_USUARIO&password=SUASENHA&client_secret=SEU_SECRET"
```

   - A resposta conterá o `access_token`. Use-o assim:

```bash
curl -X GET http://localhost:8081/maquinas \
  -H "Authorization: Bearer <access_token>"
```

## Observação

Este documento substitui a antiga implementação de JWT local. O fluxo válido agora é Keycloak + OIDC.

---

## 🔍 Diferenças em Relação ao Projeto do Professor

| Aspecto | Professor (SGA) | BarberMachine |
|---------|-----------------|----------------|
| **Issuer** | sga-api | barbermachine-api |
| **Perfis** | ADMIN, ALUNO, PROFESSOR | MASTER, ADMIN, CLIENTE |
| **Contexto** | Sistema de Gestão Acadêmica | Gerenciamento de Máquinas de Barbear |
| **Estrutura de Dados** | Usuários com disciplinas/turmas | Usuários com acesso a inventário de máquinas |

---

## 💡 Boas Práticas Implementadas

✅ BCrypt para hashing de senhas (não SHA-256 puro)  
✅ Salt aleatório para cada senha  
✅ Tokens com expiração (1 hora)  
✅ Validação com Bean Validation  
✅ Separação de responsabilidades (Service, DTO, Resource)  
✅ DTOs com registros (Records) do Java 14+  
✅ Injeção de dependências com CDI (@Inject)  
✅ Repositório com Panache simplificado  
✅ Mensagens de erro genéricas em autenticação (não revela se login existe)  

---

## 🚀 Próximos Passos

Se desejar expandir:

1. **Refresh Tokens**: Implementar token de refresh com expiração mais longa
2. **Rate Limiting**: Limitar tentativas de login
3. **Auditoria**: Registrar tentativas de login (sucesso/falha)
4. **2FA**: Autenticação de dois fatores
5. **OAuth2**: Integração com provedores externos
6. **CORS**: Configurar Cross-Origin Resource Sharing para SPA frontend

---

## 📚 Referências

- [SmallRye JWT - Quarkus](https://quarkus.io/guides/security-jwt)
- [JWT.io](https://jwt.io/)
- [BCrypt Info](https://en.wikipedia.org/wiki/Bcrypt)
- [OWASP - Password Storage](https://cheatsheetseries.owasp.org/cheatsheets/Password_Storage_Cheat_Sheet.html)

