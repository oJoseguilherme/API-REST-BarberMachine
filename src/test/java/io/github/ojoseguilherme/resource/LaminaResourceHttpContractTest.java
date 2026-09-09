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

import io.github.ojoseguilherme.model.Lamina;
import io.github.ojoseguilherme.model.Marca;
import io.github.ojoseguilherme.model.TipoLamina;
import io.github.ojoseguilherme.model.TipoMaquina;
import io.github.ojoseguilherme.service.LaminaService;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.security.TestSecurity;
import io.restassured.http.ContentType;

@QuarkusTest
@TestSecurity(user = "admin", roles = { "ADMIN" })
class LaminaResourceHttpContractTest {

    private static final String BASE_URL = "/laminas";

    @InjectMock
    LaminaService laminaService;

    @BeforeEach
    void setUp() {
        reset(laminaService);
    }

    @Test
    void deveListarLaminasComStatus200() {
        when(laminaService.findAll()).thenReturn(List.of(
                lamina(1L, 1L, "Wahl", TipoLamina.FADE, TipoMaquina.MAQUINA_CORTE),
                lamina(2L, 2L, "Andis", TipoLamina.ACABAMENTO, TipoMaquina.MAQUINA_ACABAMENTO)));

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
    void deveBuscarLaminaPorIdComStatus200() {
        when(laminaService.findById(1L)).thenReturn(lamina(1L, 1L, "Wahl", TipoLamina.FADE, TipoMaquina.MAQUINA_CORTE));

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL + "/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("idMarca", equalTo(1));
    }

    @Test
    void deveRetornar404QuandoLaminaNaoExistir() {
        when(laminaService.findById(999L)).thenReturn(null);

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL + "/999")
                .then()
                .statusCode(404);
    }

    @Test
    void deveCriarLaminaComStatus201() {
        when(laminaService.create(any(Lamina.class)))
                .thenReturn(lamina(10L, 1L, "Wahl", TipoLamina.FADE, TipoMaquina.MAQUINA_CORTE));

        given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body("{\"idMarca\":1,\"idTipoLamina\":1,\"idTipoMaquina\":1}")
                .when()
                .post(BASE_URL)
                .then()
                .statusCode(201)
                .body("id", equalTo(10));
    }

    @Test
    void deveAtualizarLaminaComStatus204() {
        when(laminaService.findById(1L)).thenReturn(lamina(1L, 1L, "Wahl", TipoLamina.FADE, TipoMaquina.MAQUINA_CORTE));
        doNothing().when(laminaService).update(eq(1L), any(Lamina.class));

        given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body("{\"idMarca\":1,\"idTipoLamina\":2,\"idTipoMaquina\":2}")
                .when()
                .put(BASE_URL + "/1")
                .then()
                .statusCode(204);
    }

    @Test
    void deveRemoverLaminaComStatus204() {
        when(laminaService.findById(1L)).thenReturn(lamina(1L, 1L, "Wahl", TipoLamina.FADE, TipoMaquina.MAQUINA_CORTE));
        doNothing().when(laminaService).delete(1L);

        given()
                .accept(ContentType.JSON)
                .when()
                .delete(BASE_URL + "/1")
                .then()
                .statusCode(204);
    }

    @Test
    void deveBuscarLaminaPeloNomeComStatus200() {
        when(laminaService.findByNome("Fade Pro")).thenReturn(List.of(
                lamina(1L, 1L, "Wahl", TipoLamina.FADE, TipoMaquina.MAQUINA_CORTE)));

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL + "/find/Fade Pro")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()", equalTo(1));
    }

    @Test
    void deveBuscarLaminaPorMarcaComStatus200() {
        when(laminaService.findByMarca(1L)).thenReturn(List.of(
                lamina(1L, 1L, "Wahl", TipoLamina.FADE, TipoMaquina.MAQUINA_CORTE),
                lamina(3L, 1L, "Wahl", TipoLamina.ACABAMENTO, TipoMaquina.MAQUINA_ACABAMENTO)));

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL + "/find/marca/1")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()", equalTo(2));
    }

    @Test
    void deveBuscarLaminaPorTipoLaminaComStatus200() {
        when(laminaService.findByTipoLamina(1L)).thenReturn(List.of(
                lamina(1L, 1L, "Wahl", TipoLamina.FADE, TipoMaquina.MAQUINA_CORTE)));

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL + "/find/tipoLamina/1")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()", equalTo(1));
    }

    @Test
    void deveBuscarLaminaPorTipoMaquinaComStatus200() {
        when(laminaService.findByTipoMaquina(1L)).thenReturn(List.of(
                lamina(1L, 1L, "Wahl", TipoLamina.FADE, TipoMaquina.MAQUINA_CORTE),
                lamina(2L, 2L, "Andis", TipoLamina.ACABAMENTO, TipoMaquina.MAQUINA_CORTE)));

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL + "/find/tipoMaquina/1")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()", equalTo(2));
    }

    private Lamina lamina(Long id, Long idMarca, String nomeMarca, TipoLamina tipoLamina, TipoMaquina tipoMaquina) {
        Lamina lamina = new Lamina();
        Marca marca = new Marca();
        marca.setId(idMarca);
        marca.setNome(nomeMarca);
        lamina.setId(id);
        lamina.setMarca(marca);
        lamina.setTipoLamina(tipoLamina);
        lamina.setTipoMaquina(tipoMaquina);
        return lamina;
    }
}
