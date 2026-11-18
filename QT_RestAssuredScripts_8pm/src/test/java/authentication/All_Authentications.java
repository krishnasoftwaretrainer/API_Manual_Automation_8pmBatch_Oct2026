package authentication;
import static io.restassured.RestAssured.*;
import org.testng.annotations.Test;

public class All_Authentications 
{

	//@Test
	public void basicAuth()
	{
		given()
		.auth()
		.basic("emp", "emp123")
		.when()
		.get("http://localhost:3000/employees")
		
		.then()
		.statusCode(200)
		.log().all();
		
	}
	
	//@Test
	public void digestAuth()
	{
		given()
		.auth()
		.digest("postman", "password")
		.when()
		.get("https://postman-echo.com/digest-auth")
		
		.then()
		.statusCode(200)
		.log().all();
		
	}
	
	//@Test
	public void preemptiveAuth()
	{
		given()
		.auth()
		.preemptive()
		.basic("postman", "password")
		.when()
		.get("https://postman-echo.com/basic-auth")
		
		.then()
		.statusCode(200)
		.log().all();
		
	}
	
	//@Test
	public void bearerTokenAuth()
	{
		String BerearToken1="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";
		
		given()
		.header("Authorization", "Bearer "+ BerearToken1)
		.when()
		.get("https://api.github.com/user")
		.then()
		.statusCode(200)
		.log().all();
		
	}
	
	//@Test
	public void OAuth2()
	{
		String Token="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";
		
		given()
		.auth()
		.oauth2(Token)
		.when()
		.get("https://api.github.com/user")
		.then()
		.statusCode(200)
		.log().all();
		
	}
	
	@Test
	public void APIKey()
	{
		
		
		given()
		.header("x-api-key", "12345ABC")
		.when()
		.get("https://postman-echo.com/get")
		.then()
		.statusCode(200)
		.log().all();
		
	}
}
