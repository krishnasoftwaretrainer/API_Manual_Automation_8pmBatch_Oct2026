
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.node.ObjectNode;

import base.BaseClass;
import config.ConfigReader;
import io.restassured.response.Response;
import services.EmployeeService;
import utils.JsonDataReader;

public class UpdateEmployeeTest extends BaseClass {

    EmployeeService employeeService = new EmployeeService();

    @Test
    public void updateEmployeeTest() {

        // Read employee ID from config.properties
        int employeeId = Integer.parseInt(
                ConfigReader.getProperty("employeeID"));

        // Read PUT request body from testdata.json
        ObjectNode requestBody =
                ((ObjectNode) JsonDataReader
                        .getRequestBody("updateEmployee"))
                        .deepCopy();

        // Generate unique email address
        String uniqueEmail = "Ramesh"
                + System.currentTimeMillis()
                + "@gmail.com";

        requestBody.put("email", uniqueEmail);

        // Print request body
        System.out.println("PUT Request Body:");
        System.out.println(requestBody.toPrettyString());

        // Call PUT API
        Response response =
                employeeService.updateEmployee(
                        requestSpec, employeeId, requestBody);

        // Print employee ID and status code
        System.out.println("Employee ID: " + employeeId);

        int statusCode = response.getStatusCode();

        System.out.println("Status Code: " + statusCode);

        // Print response body
        System.out.println("PUT Response:");
        response.prettyPrint();

        // Validate successful update
        Assert.assertTrue(
                statusCode == 200 || statusCode == 204,
                "Employee update failed. Actual status code: "
                        + statusCode);
    }
}
