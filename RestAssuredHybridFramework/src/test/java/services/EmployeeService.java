package services;

import com.fasterxml.jackson.databind.JsonNode;

import endpoints.Routes;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

import static io.restassured.RestAssured.given;

public class EmployeeService {

    // GET: Retrieve all employees
    public Response getAllEmployees(RequestSpecification requestSpec) {

        Response response = given()
                .spec(requestSpec)
                .when()
                .get(Routes.EMPLOYEES);

        return response;
    }

    // GET: Retrieve employee by ID
    public Response getEmployeeById(
            RequestSpecification requestSpec, int employeeId) {

        Response response = given()
                .spec(requestSpec)
                .pathParam("id", employeeId)
                .when()
                .get(Routes.EMPLOYEE_BY_ID);

        return response;
    }

    // POST: Create a new employee
    public Response createEmployee(
            RequestSpecification requestSpec, JsonNode requestBody) {

        Response response = given()
                .spec(requestSpec)
                .body(requestBody)
                .when()
                .post(Routes.EMPLOYEES);

        return response;
    }

    // PUT: Update an existing employee
    public Response updateEmployee(
            RequestSpecification requestSpec,
            int employeeId,
            JsonNode requestBody) {

        Response response = given()
                .spec(requestSpec)
                .pathParam("id", employeeId)
                .body(requestBody)
                .when()
                .put(Routes.EMPLOYEE_BY_ID);

        return response;
    }

    // DELETE: Delete an employee
    public Response deleteEmployee(
            RequestSpecification requestSpec, int employeeId) {

        Response response = given()
                .spec(requestSpec)
                .pathParam("id", employeeId)
                .when()
                .delete(Routes.EMPLOYEE_BY_ID);

        return response;
    }
}
