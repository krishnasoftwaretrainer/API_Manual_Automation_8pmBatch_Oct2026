
package tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import base.BaseClass;
import io.restassured.response.Response;
import services.EmployeeService;
import utils.JsonDataReader;

public class DataDrivenEmployeeTest extends BaseClass {

    EmployeeService employeeService = new EmployeeService();

    // DataProvider reads employee IDs from testdata.json
    @DataProvider(name = "employeeData")
    public Object[][] employeeData() {

        List<Integer> employeeIds =
                JsonDataReader.getEmployeeIds();

        Object[][] data = new Object[employeeIds.size()][1];

        for (int i = 0; i < employeeIds.size(); i++) {

            data[i][0] = employeeIds.get(i);
        }

        return data;
    }

    // Execute GET API for every employee ID
    @Test(dataProvider = "employeeData")
    public void getEmployeeByIdTest(int employeeId) {

        System.out.println(
                "Testing Employee ID: " + employeeId);

        // Call GET employee by ID API
        Response response =
                employeeService.getEmployeeById(
                        requestSpec, employeeId);

        // Print status code
        System.out.println(
                "Status Code: " + response.getStatusCode());

        // Print response body
        response.prettyPrint();

        // Validate status code
        Assert.assertEquals(
                response.getStatusCode(),
                200,
                "GET failed for Employee ID: " + employeeId);
    }
}
