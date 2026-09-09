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

import io.github.ojoseguilherme.model.CarregadorBase;
import io.github.ojoseguilherme.model.CorpoMaquina;
import io.github.ojoseguilherme.model.Lamina;
import io.github.ojoseguilherme.model.Maquina;
import io.github.ojoseguilherme.model.Marca;
import io.github.ojoseguilherme.model.TipoMaquina;
import io.github.ojoseguilherme.service.MaquinaService;
import io.quarkus.test.InjectMock;
import io.quarkus.test.junit.QuarkusTest;
import io.quarkus.test.security.TestSecurity;
import io.restassured.http.ContentType;

@QuarkusTest
@TestSecurity(user = "admin", roles = { "ADMIN" })
class MaquinaResourceHttpContractTest {

    private static final String BASE_URL = "/maquinas";

    @InjectMock
    MaquinaService maquinaService;

    @BeforeEach
    void setUp() {
        reset(maquinaService);
    }

    @Test
    void deveListarMaquinasComStatus200() {
        when(maquinaService.findAll()).thenReturn(List.of(
                maquina(1L, "Clipper A", 1L, 1L, 1L, 1L),
                maquina(2L, "Clipper B", 2L, 2L, 2L, 2L)));

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL)
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()", equalTo(2))
                .body("[0].id", equalTo(1))
                .body("[0].nome", equalTo("Clipper A"));
    }

    @Test
    void deveBuscarMaquinaPorIdComStatus200() {
        when(maquinaService.findById(1L)).thenReturn(maquina(1L, "Clipper A", 1L, 1L, 1L, 1L));

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL + "/1")
                .then()
                .statusCode(200)
                .body("id", equalTo(1))
                .body("nome", equalTo("Clipper A"));
    }

    @Test
    void deveRetornar404QuandoMaquinaNaoExistir() {
        when(maquinaService.findById(999L)).thenReturn(null);

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL + "/999")
                .then()
                .statusCode(404);
    }

    @Test
    void deveCriarMaquinaComStatus201() {
        when(maquinaService.create(any(Maquina.class))).thenReturn(maquina(10L, "Clipper C", 1L, 1L, 1L, 1L));

        given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body("{\"nome\":\"Clipper C\",\"idMarca\":1,\"idCorpoMaquina\":1,\"idsLaminas\":[1],\"idCarregador\":1,\"idTipoMaquina\":1}")
                .when()
                .post(BASE_URL)
                .then()
                .statusCode(201)
                .body("id", equalTo(10));
    }

    @Test
    void deveAtualizarMaquinaComStatus204() {
        when(maquinaService.findById(1L)).thenReturn(maquina(1L, "Clipper A", 1L, 1L, 1L, 1L));
        doNothing().when(maquinaService).update(eq(1L), any(Maquina.class));

        given()
                .contentType(ContentType.JSON)
                .accept(ContentType.JSON)
                .body("{\"nome\":\"Clipper A2\",\"idMarca\":1,\"idCorpoMaquina\":1,\"idsLaminas\":[1],\"idCarregador\":1,\"idTipoMaquina\":1}")
                .when()
                .put(BASE_URL + "/1")
                .then()
                .statusCode(204);
    }

    @Test
    void deveRemoverMaquinaComStatus204() {
        when(maquinaService.findById(1L)).thenReturn(maquina(1L, "Clipper A", 1L, 1L, 1L, 1L));
        doNothing().when(maquinaService).delete(1L);

        given()
                .accept(ContentType.JSON)
                .when()
                .delete(BASE_URL + "/1")
                .then()
                .statusCode(204);
    }

    @Test
    void deveBuscarMaquinaPeloNomeComStatus200() {
        when(maquinaService.findByNome("Clipper A")).thenReturn(List.of(
                maquina(1L, "Clipper A", 1L, 1L, 1L, 1L)));

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL + "/find/Clipper A")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()", equalTo(1))
                .body("[0].nome", equalTo("Clipper A"));
    }

    @Test
    void deveBuscarMaquinaPorMarcaComStatus200() {
        when(maquinaService.findByMarca(1L)).thenReturn(List.of(
                maquina(1L, "Clipper A", 1L, 1L, 1L, 1L),
                maquina(3L, "Clipper C", 1L, 1L, 1L, 1L)));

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
    void deveBuscarMaquinaPorTipoMaquinaComStatus200() {
        when(maquinaService.findByTipoMaquina(1L)).thenReturn(List.of(
                maquina(1L, "Clipper A", 1L, 1L, 1L, 1L)));

        given()
                .accept(ContentType.JSON)
                .when()
                .get(BASE_URL + "/find/tipoMaquina/1")
                .then()
                .statusCode(200)
                .contentType(ContentType.JSON)
                .body("size()", equalTo(1));
    }

    private Maquina maquina(Long id, String nome, Long idMarca, Long idCorpo, Long idCarregador, Long idLamina) {
        Maquina maquina = new Maquina();
        Marca marca = new Marca();
        CorpoMaquina corpo = new CorpoMaquina();
        CarregadorBase carregador = new CarregadorBase();
        Lamina lamina = new Lamina();

        marca.setId(idMarca);
        corpo.setId(idCorpo);
        carregador.setId(idCarregador);
        lamina.setId(idLamina);

        maquina.setId(id);
        maquina.setNome(nome);
        maquina.setMarca(marca);
        maquina.setCorpoMaquina(corpo);
        maquina.setCarregador(carregador);
        maquina.setLaminas(List.of(lamina));
        maquina.setTipoMaquina(TipoMaquina.MAQUINA_CORTE);

        return maquina;
    }
}
