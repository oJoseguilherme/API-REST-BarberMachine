package io.github.ojoseguilherme.resource;

import static io.restassured.RestAssured.given;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.Test;

import io.github.ojoseguilherme.model.Marca;
import io.github.ojoseguilherme.service.MarcaService;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.security.TestSecurity;
import io.restassured.http.ContentType;

@QuarkusTest
@TestSecurity(user = "cliente", roles = { "CLIENTE" })
class MarcaResourceClienteSecurityTest {

    private static final String BASE_URL = "/marcas";

    @InjectMock
    MarcaService marcaService;

    @Test
    void deveBloquearCriacaoParaClienteComStatus403() {
        when(marcaService.create(any(Marca.class))).thenReturn(new Marca());

        given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body("{\"nome\":\"Gamma\",\"paisOrigem\":\"Italia\"}")
                .when()
                .post(BASE_URL)
                .then()
                .statusCode(403);
    }
}