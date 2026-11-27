package base;

import org.testng.annotations.BeforeClass;

import config.ConfigReader;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.specification.RequestSpecification;

public class BaseClass {

	protected RequestSpecification requestSpec;

	@BeforeClass
	public void setupRequestSpecification() {

		requestSpec = new RequestSpecBuilder()

				.setBaseUri(ConfigReader.getProperty("baseURI"))

				.setContentType(ConfigReader.getProperty("contentType"))

				.setAccept(ConfigReader.getProperty("acceptType"))

				.build();

		System.out.println("Base URI: " + ConfigReader.getProperty("baseURI"));

		System.out.println("Request Specification initialized successfully");
	}
}
