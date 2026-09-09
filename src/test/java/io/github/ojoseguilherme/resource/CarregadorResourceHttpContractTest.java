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

import io.github.ojoseguilherme.model.Carregador;
import io.github.ojoseguilherme.model.CarregadorBase;
import io.github.ojoseguilherme.model.Marca;
import io.github.ojoseguilherme.service.CarregadorService;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.security.TestSecurity;
import io.restassured.http.ContentType;

@QuarkusTest
@TestSecurity(user = "admin", roles = { "ADMIN" })
class CarregadorResourceHttpContractTest {

    private static final String BASE_URL = "/carregadores";

    @InjectMock
    CarregadorService carregadorService;

    @BeforeEach
    void setUp() {
        reset(carregadorService);
    }

    @Test
    void deveListarCarregadoresComStatus200() {
        when(carregadorService.findAll()).thenReturn(List.of(
                carregador(1L, 1L, "Wahl", 65.0, 2.0),
                carregador(2L, 2L, "Andis", 45.0, 1.5)));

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
    void deveListarCarregadoresVaziosComStatus200() {
        when(carregadorService.findAll()).thenReturn(List.of());

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL)
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()", equalTo(0));
    }

    @Test
    void deveBuscarCarregadorPorIdComStatus200() {
        when(carregadorService.findById(1L)).thenReturn(carregador(1L, 1L, "Wahl", 65.0, 2.0));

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
    void deveBuscarCarregadorPorIdComRetorno404QuandoNaoExistir() {
        when(carregadorService.findById(1L)).thenReturn(null);

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL + "/1")
                .then()
                .statusCode(404);
    }

    @Test
    void deveRetornar404QuandoCarregadorNaoExistir() {
        when(carregadorService.findById(999L)).thenReturn(null);

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL + "/999")
                .then()
                .statusCode(404);
    }

    @Test
    void deveBuscarCarregadorPelaMarcaComStatus200() {
        when(carregadorService.findByMarca(1L)).thenReturn(List.of(
                carregador(1L, 1L, "Wahl", 65.0, 2.0),
                carregador(2L, 1L, "Wahl", 70.0, 2.5)));

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL + "/find/marca/1")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()", equalTo(2))
                .body("[0].idMarca", equalTo(1));
    }

    @Test
    void deveBuscarCarregadorPelaMarcaSemResultadosComStatus200() {
        when(carregadorService.findByMarca(2L)).thenReturn(List.of());

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL + "/find/marca/2")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()", equalTo(0));
    }

    @Test
    void deveCriarCarregadorComStatus201() {
        when(carregadorService.create(any(Carregador.class))).thenReturn(carregador(10L, 1L, "Wahl", 70.0, 2.2));

        given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body("{\"idMarca\":1,\"potenciaWatts\":70.0,\"comprimentoCabo\":2.2}")
                .when()
                .post(BASE_URL)
                .then()
                .statusCode(201)
                .body("id", equalTo(10));
    }

    @Test
    void deveRetornar422QuandoPayloadDeCarregadorForInvalido() {
        given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body("{" +
                        "\"idMarca\":1," +
                        "\"potenciaWatts\":0," +
                        "\"comprimentoCabo\":0" +
                        "}")
                .when()
                .post(BASE_URL)
                .then()
                .statusCode(422)
                .contentType("application/problem+json");
    }

    @Test
    void deveAtualizarCarregadorComStatus204() {
        when(carregadorService.findById(1L)).thenReturn(carregador(1L, 1L, "Wahl", 65.0, 2.0));
        doNothing().when(carregadorService).update(eq(1L), any(Carregador.class));

        given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body("{\"idMarca\":1,\"potenciaWatts\":90.0,\"comprimentoCabo\":2.5}")
                .when()
                .put(BASE_URL + "/1")
                .then()
                .statusCode(204);
    }

    @Test
    void deveRetornar404QuandoAtualizarCarregadorInexistente() {
        when(carregadorService.findById(1L)).thenReturn(null);

        given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body("{\"idMarca\":1,\"potenciaWatts\":90.0,\"comprimentoCabo\":2.5}")
                .when()
                .put(BASE_URL + "/1")
                .then()
                .statusCode(404);
    }

    @Test
    void deveRemoverCarregadorComStatus204() {
        when(carregadorService.findById(1L)).thenReturn(carregador(1L, 1L, "Wahl", 65.0, 2.0));
        doNothing().when(carregadorService).delete(1L);

        given()
                .accept(ContentType.JSON)
                .when()
                .delete(BASE_URL + "/1")
                .then()
                .statusCode(204);
    }

    @Test
    void deveRetornar404QuandoRemoverCarregadorInexistente() {
        when(carregadorService.findById(1L)).thenReturn(null);

        given()
                .accept(ContentType.JSON)
                .when()
                .delete(BASE_URL + "/1")
                .then()
                .statusCode(404);
    }

    private Carregador carregador(Long id, Long idMarca, String nomeMarca, Double potencia, Double comprimento) {
        CarregadorBase carregador = new CarregadorBase();
        Marca marca = new Marca();
        marca.setId(idMarca);
        marca.setNome(nomeMarca);
        carregador.setId(id);
        carregador.setMarca(marca);
        carregador.setPotenciaWatts(potencia);
        carregador.setComprimentoCabo(comprimento);
        return carregador;
    }
}
