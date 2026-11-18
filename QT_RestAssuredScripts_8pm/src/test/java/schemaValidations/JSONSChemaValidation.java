package schemaValidations;
import static io.restassured.RestAssured.given;

import org.testng.annotations.Test;

import io.restassured.module.jsv.JsonSchemaValidator;
public class JSONSChemaValidation {

	@Test
    public void employeeJsonSchemaValidation() {

        given()

        .when()
            .get("https://qualitythoughtnew-employee-api.onrender.com/employees/24")

        .then()
            .statusCode(200)
            .assertThat()
            .body(JsonSchemaValidator.matchesJsonSchemaInClasspath("Schemadata.json"));
    }

}
