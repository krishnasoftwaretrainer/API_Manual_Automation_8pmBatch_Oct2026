
package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import config.ConfigReader;
import io.restassured.response.Response;
import services.EmployeeService;

public class GetEmployeeByIdTest extends BaseClass {

    EmployeeService employeeService = new EmployeeService();

    @Test
    public void getEmployeeByIdTest() {

        // Read employee ID from config.properties
        int employeeId = Integer.parseInt(
                ConfigReader.getProperty("employeeID"));

        // Call GET employee by ID API
        Response response =
                employeeService.getEmployeeById(
                        requestSpec, employeeId);

        // Print employee ID
        System.out.println("Employee ID: " + employeeId);

        // Print status code
        System.out.println("Status Code: "
                + response.getStatusCode());

        // Print response body
        System.out.println("Employee Details:");

        response.prettyPrint();

        // Validate status code
        response.then().statusCode(200);
    }
}
