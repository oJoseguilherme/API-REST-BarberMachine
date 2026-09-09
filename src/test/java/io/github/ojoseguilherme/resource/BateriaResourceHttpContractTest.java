package io.github.ojoseguilherme.resource;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;
import static org.hamcrest.Matchers.hasSize;
import static org.hamcrest.Matchers.notNullValue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.reset;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import io.github.ojoseguilherme.model.Bateria;
import io.github.ojoseguilherme.service.BateriaService;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.security.TestSecurity;
import io.restassured.http.ContentType;

@QuarkusTest
@TestSecurity(user = "admin", roles = { "ADMIN" })
class BateriaResourceHttpContractTest {

    private static final String BASE_URL = "/baterias";

    @InjectMock
    BateriaService bateriaService;

    @BeforeEach
    void setUp() {
        reset(bateriaService);
    }

    @Test
    void deveListarBateriasComStatus200() {
        when(bateriaService.findAll()).thenReturn(List.of(
                bateria(1L, "Bateria A", 5000.0, 3.7),
                bateria(2L, "Bateria B", 6000.0, 5.0)));

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL)
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()", equalTo(2))
                .body("[0].id", equalTo(1))
                .body("[0].nome", equalTo("Bateria A"));
    }

    @Test
    void deveBuscarBateriaPorIdComStatus200() {
        when(bateriaService.findById(1L)).thenReturn(bateria(1L, "Bateria X", 4500.0, 3.7));

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL + "/1")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("id", equalTo(1))
                .body("nome", equalTo("Bateria X"));
    }

    @Test
    void deveRetornar404QuandoBuscarBateriaInexistente() {
        when(bateriaService.findById(999L)).thenReturn(null);

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL + "/999")
                .then()
                .statusCode(404);
    }

    @Test
    void deveBuscarBateriaPeloNomeComStatus200() {
        when(bateriaService.findByNome("Bateria X")).thenReturn(List.of(
                bateria(1L, "Bateria X", 4500.0, 3.7)));

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL + "/find/Bateria X")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()", equalTo(1))
                .body("[0].nome", equalTo("Bateria X"));
    }

    @Test
    void deveCriarBateriaComStatus201() {
        when(bateriaService.create(any(Bateria.class))).thenReturn(bateria(10L, "Nova Bateria", 7000.0, 5.0));

        given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body("{\"nome\":\"Nova Bateria\",\"capacidadeMAh\":7000.0,\"voltagem\":5.0}")
                .when()
                .post(BASE_URL)
                .then()
                .statusCode(201)
                .contentType(ContentType.JSON)
                .body("id", equalTo(10))
                .body("nome", equalTo("Nova Bateria"));
    }

    @Test
    void deveAtualizarBateriaComStatus204() {
        when(bateriaService.findById(1L)).thenReturn(bateria(1L, "Atual", 5000.0, 3.7));
        doNothing().when(bateriaService).update(eq(1L), any(Bateria.class));

        given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body("{\"nome\":\"Atualizada\",\"capacidadeMAh\":5200.0,\"voltagem\":3.7}")
                .when()
                .put(BASE_URL + "/1")
                .then()
                .statusCode(204);
    }

    @Test
    void deveRemoverBateriaComStatus204() {
        when(bateriaService.findById(1L)).thenReturn(bateria(1L, "Removivel", 4000.0, 3.7));
        doNothing().when(bateriaService).delete(1L);

        given()
                .accept(ContentType.JSON)
                .when()
                .delete(BASE_URL + "/1")
                .then()
                .statusCode(204);
    }

    @Test
    void deveRetornar422QuandoPayloadInvalido() {
        given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body("{\"nome\":\"\",\"capacidadeMAh\":0,\"voltagem\":0}")
                .when()
                .post(BASE_URL)
                .then()
                .statusCode(422)
                .contentType("application/problem+json")
                .body("errors", hasSize(3))
                .body("title", notNullValue());
    }

    private Bateria bateria(Long id, String nome, Double capacidadeMah, Double voltagem) {
        Bateria bateria = new Bateria();
        bateria.setId(id);
        bateria.setNome(nome);
        bateria.setCapacidadeMAh(capacidadeMah);
        bateria.setVoltagem(voltagem);
        return bateria;
    }
}
