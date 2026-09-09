package io.github.ojoseguilherme.resource;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.reset;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import io.github.ojoseguilherme.model.Marca;
import io.github.ojoseguilherme.service.MarcaService;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.security.TestSecurity;
import io.restassured.http.ContentType;

@QuarkusTest
@TestSecurity(user = "admin", roles = { "ADMIN" })
class MarcaResourceHttpContractTest {

    private static final String BASE_URL = "/marcas";

    @InjectMock
    MarcaService marcaService;

    @BeforeEach
    void setUp() {
        reset(marcaService);
    }

    @Test
    void deveListarMarcasComStatus200() {
        when(marcaService.findAll()).thenReturn(List.of(
                marca(1L, "Wahl", "EUA"),
                marca(2L, "Andis", "EUA")));

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL)
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()", equalTo(2))
                .body("[0].id", equalTo(1))
                .body("[0].nome", equalTo("Wahl"));
    }

    @Test
    void deveBuscarMarcaPorIdComStatus200() {
        when(marcaService.findById(1L)).thenReturn(marca(1L, "Wahl", "EUA"));

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL + "/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("nome", equalTo("Wahl"));
    }

    @Test
    void deveRetornar404QuandoMarcaNaoExistir() {
        when(marcaService.findById(999L)).thenReturn(null);

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL + "/999")
                .then()
                .statusCode(404);
    }

    @Test
    void deveBuscarMarcaPeloNomeComStatus200() {
        when(marcaService.findByNome("Wahl")).thenReturn(List.of(
                marca(1L, "Wahl", "EUA")));

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL + "/find/Wahl")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()", equalTo(1))
                .body("[0].nome", equalTo("Wahl"));
    }

    @Test
    void deveCriarMarcaComStatus201() {
        when(marcaService.create(any(Marca.class))).thenReturn(marca(10L, "Gamma", "Italia"));

        given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body("{\"nome\":\"Gamma\",\"paisOrigem\":\"Italia\"}")
                .when()
                .post(BASE_URL)
                .then()
                .statusCode(201)
                .body("id", equalTo(10))
                .body("nome", equalTo("Gamma"));
    }

    @Test
    void deveAtualizarMarcaComStatus204() {
        when(marcaService.findById(1L)).thenReturn(marca(1L, "Wahl", "EUA"));
        doNothing().when(marcaService).update(eq(1L), any(Marca.class));

        given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body("{\"nome\":\"Wahl Pro\",\"paisOrigem\":\"EUA\"}")
                .when()
                .put(BASE_URL + "/1")
                .then()
                .statusCode(204);
    }

    @Test
    void deveRemoverMarcaComStatus204() {
        when(marcaService.findById(1L)).thenReturn(marca(1L, "Wahl", "EUA"));
        doNothing().when(marcaService).delete(1L);

        given()
                .accept(ContentType.JSON)
                .when()
                .delete(BASE_URL + "/1")
                .then()
                .statusCode(204);
    }

    private Marca marca(Long id, String nome, String paisOrigem) {
        Marca marca = new Marca();
        marca.setId(id);
        marca.setNome(nome);
        marca.setPaisOrigem(paisOrigem);
        return marca;
    }
}
