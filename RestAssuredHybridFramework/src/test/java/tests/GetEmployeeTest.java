package tests;

import org.testng.annotations.Test;

import base.BaseClass;
import io.restassured.response.Response;
import services.EmployeeService;
public class GetEmployeeTest extends BaseClass {

	EmployeeService employeeService = new EmployeeService();

    @Test
    public void getAllEmployeesTest() {

        // Call GET API
        Response response =
                employeeService.getAllEmployees(requestSpec);

        // Print response status code
        System.out.println("Status Code: "
                + response.getStatusCode());

        // Print response body
        System.out.println("Employee Details:");

        response.prettyPrint();

        // Validate status code
        response.then().statusCode(200);
    }
}
