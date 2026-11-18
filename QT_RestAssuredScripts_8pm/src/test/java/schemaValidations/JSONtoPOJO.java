package schemaValidations;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class JSONtoPOJO 
{

	@Test
	public void JSONtoPOJOConversion() throws JsonMappingException, JsonProcessingException
	{
		//De-Serialization:JSON to POJO 
		
		String Jsondata=
				"{\r\n"
				+ "  \"name\" : \"Krishna\",\r\n"
				+ "  \"eamil\" : \"krishna.gmail.com\",\r\n"
				+ "  \"salary\" : 2000\r\n"
				+ "}";

		ObjectMapper objectmapper=new ObjectMapper();
		POJOData pojodata=objectmapper.readValue(Jsondata, POJOData.class);
		
		System.out.println("Name:"+pojodata.getName());
		System.out.println("Email:"+pojodata.getEamil());
		System.out.println("Salary:"+pojodata.getSalary());
	}
	
}
