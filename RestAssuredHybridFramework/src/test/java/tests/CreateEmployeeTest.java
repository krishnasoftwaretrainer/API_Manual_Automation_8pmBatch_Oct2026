
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.node.ObjectNode;

import base.BaseClass;
import services.EmployeeService;
import utils.JsonDataReader;
import io.restassured.response.Response;

public class CreateEmployeeTest extends BaseClass {

    EmployeeService employeeService = new EmployeeService();

    @Test
    public void createEmployeeTest() {

        // Read POST request body from testdata.json
        ObjectNode requestBody =
                ((ObjectNode) JsonDataReader
                        .getRequestBody("createEmployee"))
                        .deepCopy();

        // Generate unique email for every execution
        String uniqueEmail = "krishna"
                + System.currentTimeMillis()
                + "@gmail.com";

        requestBody.put("email", uniqueEmail);

        // Print request body
        System.out.println("POST Request Body:");
        System.out.println(requestBody.toPrettyString());

        // Call POST API
        Response response =
                employeeService.createEmployee(
                        requestSpec, requestBody);

        // Print status code
        int statusCode = response.getStatusCode();

        System.out.println("Status Code: " + statusCode);

        // Print response body
        System.out.println("POST Response:");
        response.prettyPrint();

        // Validate successful creation
        Assert.assertTrue(
                statusCode == 200 || statusCode == 201,
                "Employee creation failed. Actual status code: "
                        + statusCode);
    }
}
