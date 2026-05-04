package dog.api.tests;

import dog.api.base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class BreedsTest extends BaseTest {

    @Test
    @DisplayName("Deve retornar todas as raças com sucesso")
    @Description("Valida que o endpoint /breeds/list/all retorna status 200 e lista de raças")
    @Severity(SeverityLevel.CRITICAL)
    public void shouldReturnAllBreeds() {
        given()
        .when()
            .get("/breeds/list/all")
        .then()
            .statusCode(200)
            .body("status", equalTo("success"))
            .body("message", notNullValue());
    }

    @Test
    @DisplayName("Deve conter raças conhecidas na lista")
    @Description("Valida que raças como labrador e poodle estão presentes na resposta")
    @Severity(SeverityLevel.NORMAL)
    public void shouldContainKnownBreeds() {
        given()
        .when()
            .get("/breeds/list/all")
        .then()
            .statusCode(200)
            .body("message.labrador", notNullValue())
            .body("message.poodle", notNullValue());
    }
}