package dog.api.tests;

import dog.api.base.BaseTest;
import io.qameta.allure.Description;
import io.qameta.allure.Severity;
import io.qameta.allure.SeverityLevel;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

public class ImagesTest extends BaseTest {

    @Test
    @DisplayName("Deve retornar imagens de uma raça válida")
    @Description("Valida que o endpoint /breed/labrador/images retorna lista de imagens")
    @Severity(SeverityLevel.CRITICAL)
    public void shouldReturnImagesByBreed() {
        given()
        .when()
            .get("/breed/labrador/images")
        .then()
            .statusCode(200)
            .body("status", equalTo("success"))
            .body("message", notNullValue())
            .body("message.size()", greaterThan(0));
    }

    @Test
    @DisplayName("Deve retornar 404 para raça inválida")
    @Description("Valida que uma raça inexistente retorna erro adequado")
    @Severity(SeverityLevel.NORMAL)
    public void shouldReturnErrorForInvalidBreed() {
        given()
        .when()
            .get("/breed/racainexistente/images")
        .then()
            .statusCode(404)
            .body("status", equalTo("error"))
            .body("message", notNullValue());
    }

    @Test
    @DisplayName("Deve retornar uma imagem aleatória")
    @Description("Valida que o endpoint /breeds/image/random retorna uma URL válida")
    @Severity(SeverityLevel.CRITICAL)
    public void shouldReturnRandomImage() {
        given()
        .when()
            .get("/breeds/image/random")
        .then()
            .statusCode(200)
            .body("status", equalTo("success"))
            .body("message", startsWith("https://"))
            .body("message", containsString("dog.ceo"));
    }

    @Test
    @DisplayName("Deve retornar imagens de sub-raça válida")
    @Description("Valida imagens de sub-raça como bulldog/english")
    @Severity(SeverityLevel.NORMAL)
    public void shouldReturnImagesBySubBreed() {
        given()
        .when()
            .get("/breed/bulldog/english/images")
        .then()
            .statusCode(200)
            .body("status", equalTo("success"))
            .body("message.size()", greaterThan(0));
    }
}