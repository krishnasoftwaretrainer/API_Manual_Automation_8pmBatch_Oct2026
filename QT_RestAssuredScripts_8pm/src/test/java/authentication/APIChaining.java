package authentication;
import org.testng.annotations.Test;
import io.restassured.RestAssured;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

public class APIChaining {

	@Test
    public void employeeChaining() {

        // Base URL
        RestAssured.baseURI =
            "https://qualitythoughtnew-employee-api.onrender.com";

        // 1. POST - Create Employee

        System.out.println("========== POST - CREATE EMPLOYEE ==========");

        Response postResponse =
            given()
                .header("Content-Type", "application/json")
                .body("{\"name\":\"Sema\",\"email\":\"sema@gmail.com\",\"salary\":60000}")
            .when()
                .post("/employees");
        
        postResponse.then().log().all();

        // Validate POST response
        postResponse.then().statusCode(201);

        // 2. Extract Dynamic Employee ID

        int empID = postResponse.jsonPath().getInt("employee.id");

        System.out.println("Generated Employee ID: " + empID);


        // 3. GET - Retrieve Employee

        System.out.println("========== GET - RETRIEVE EMPLOYEE ==========");

        given()
            .pathParam("id", empID)
        .when()
            .get("/employees/{id}")
        .then()
            .statusCode(200)
            .log().all();


        // 4. PUT - Update Employee

        System.out.println("========== PUT - UPDATE EMPLOYEE ==========");

        given()
            .header("Content-Type", "application/json")
            .pathParam("id", empID)
            .body("{\"name\":\"Sema API\",\"email\":\"sema@gmail.com\",\"salary\":60000}")
        .when()
            .put("/employees/{id}")
        .then()
            .log().all();


        // 5. GET - Verify Updated Employee

        System.out.println("========== GET - VERIFY UPDATED EMPLOYEE ==========");

        given()
            .pathParam("id", empID)
        .when()
            .get("/employees/{id}")
        .then()
            .statusCode(200)
            //.body("name", org.hamcrest.Matchers.equalTo("Krishna N"))
            .log().all();


        // 6. DELETE - Delete Employee

        System.out.println("========== DELETE - DELETE EMPLOYEE ==========");

        given()
            .pathParam("id", empID)
        .when()
            .delete("/employees/{id}")
        .then()
            .log().all();


        // 7. GET - Verify Employee Deleted

        System.out.println("========== GET - VERIFY DELETION ==========");

        given()
            .pathParam("id", empID)
        .when()
            .get("/employees/{id}")
        .then()
            .statusCode(404)
            .log().all();

        System.out.println("========== API CHAINING COMPLETED ==========");
    }

}
