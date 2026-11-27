
package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseClass;
import config.ConfigReader;
import io.restassured.response.Response;
import services.EmployeeService;

public class DeleteEmployeeTest extends BaseClass {

    EmployeeService employeeService = new EmployeeService();

    @Test
    public void deleteEmployeeTest() {

        // Read employee ID from config.properties
        int employeeId = Integer.parseInt(
                ConfigReader.getProperty("employeeID"));

        // Call DELETE API
        Response response =
                employeeService.deleteEmployee(
                        requestSpec, employeeId);

        // Print employee ID
        System.out.println("Employee ID: " + employeeId);

        // Print status code
        int statusCode = response.getStatusCode();

        System.out.println("Status Code: " + statusCode);

        // Print response body
        System.out.println("DELETE Response:");

        response.prettyPrint();

        // Validate successful deletion
        Assert.assertTrue(
                statusCode == 200
                        || statusCode == 202
                        || statusCode == 204,
                "Employee deletion failed. Actual status code: "
                        + statusCode);
    }
}
