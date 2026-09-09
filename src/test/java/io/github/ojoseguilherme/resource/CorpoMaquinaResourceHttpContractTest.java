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

import io.github.ojoseguilherme.model.Bateria;
import io.github.ojoseguilherme.model.CorpoMaquina;
import io.github.ojoseguilherme.service.CorpoMaquinaService;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.security.TestSecurity;
import io.restassured.http.ContentType;

@QuarkusTest
@TestSecurity(user = "admin", roles = { "ADMIN" })
class CorpoMaquinaResourceHttpContractTest {

    private static final String BASE_URL = "/corpos-maquina";

    @InjectMock
    CorpoMaquinaService corpoMaquinaService;

    @BeforeEach
    void setUp() {
        reset(corpoMaquinaService);
    }

    @Test
    void deveListarCorposComStatus200() {
        when(corpoMaquinaService.findAll()).thenReturn(List.of(
                corpo(1L, 1L, 250.0, 30.0),
                corpo(2L, 2L, 280.0, 40.0)));

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL)
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()", equalTo(2))
                .body("[0].id", equalTo(1));
    }

    @Test
    void deveBuscarCorpoPorIdComStatus200() {
        when(corpoMaquinaService.findById(1L)).thenReturn(corpo(1L, 1L, 250.0, 30.0));

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL + "/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("idBateria", equalTo(1));
    }

    @Test
    void deveRetornar404QuandoCorpoNaoExistir() {
        when(corpoMaquinaService.findById(999L)).thenReturn(null);

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL + "/999")
                .then()
                .statusCode(404);
    }

    @Test
    void deveBuscarCorpoPelaBateriaComStatus200() {
        when(corpoMaquinaService.findByBateria(1L)).thenReturn(List.of(
                corpo(1L, 1L, 250.0, 30.0),
                corpo(2L, 1L, 280.0, 35.0)));

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL + "/find/bateria/1")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()", equalTo(2))
                .body("[0].idBateria", equalTo(1));
    }

    @Test
    void deveCriarCorpoComStatus201() {
        when(corpoMaquinaService.create(any(CorpoMaquina.class))).thenReturn(corpo(10L, 1L, 260.0, 35.0));

        given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body("{\"idBateria\":1,\"peso\":260.0,\"potenciaMotor\":35.0}")
                .when()
                .post(BASE_URL)
                .then()
                .statusCode(201)
                .body("id", equalTo(10));
    }

    @Test
    void deveAtualizarCorpoComStatus204() {
        when(corpoMaquinaService.findById(1L)).thenReturn(corpo(1L, 1L, 250.0, 30.0));
        doNothing().when(corpoMaquinaService).update(eq(1L), any(CorpoMaquina.class));

        given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body("{\"idBateria\":1,\"peso\":270.0,\"potenciaMotor\":38.0}")
                .when()
                .put(BASE_URL + "/1")
                .then()
                .statusCode(204);
    }

    @Test
    void deveRemoverCorpoComStatus204() {
        when(corpoMaquinaService.findById(1L)).thenReturn(corpo(1L, 1L, 250.0, 30.0));
        doNothing().when(corpoMaquinaService).delete(1L);

        given()
                .accept(ContentType.JSON)
                .when()
                .delete(BASE_URL + "/1")
                .then()
                .statusCode(204);
    }

    private CorpoMaquina corpo(Long id, Long idBateria, Double peso, Double potencia) {
        CorpoMaquina corpo = new CorpoMaquina();
        Bateria bateria = new Bateria();
        bateria.setId(idBateria);
        corpo.setId(id);
        corpo.setBateria(bateria);
        corpo.setPeso(peso);
        corpo.setPotenciaMotor(potencia);
        return corpo;
    }
}
