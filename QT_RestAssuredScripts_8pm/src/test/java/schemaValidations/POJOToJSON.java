package schemaValidations;

import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

public class POJOToJSON 
{
	@Test
	public void POJOToJSONConversion() throws JsonProcessingException
	{
		//Serialization:POJO[Plain Old Java Object] to JSON
		POJOData pojo=new POJOData();
		pojo.setName("Krishna");
		pojo.setEamil("krishna.gmail.com");
		pojo.setSalary(2000);
		
		ObjectMapper objectmapper=new ObjectMapper();
		String jsondata=objectmapper.writerWithDefaultPrettyPrinter().writeValueAsString(pojo);
	System.out.println(jsondata);
	
	}

}
