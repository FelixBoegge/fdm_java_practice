package jsonDemo;

import java.io.File;
import java.io.IOException;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;



public class Runner {

	public static void main(String[] args) {
		Academy academy = new Academy("London", "Cottens Centre", false);
		academy.setLocation("London");
		academy.setAddress("Cottons Centre");
		academy.setPopup(false);
		
		Trainee trainee = new Trainee("John Smith", "Java", academy, true);
		trainee.setName("John Smith");
		trainee.setAcademy(academy);
		trainee.setStream("Java");
		trainee.setStream(null);
		trainee.setSignedOff(true);
		
		ObjectMapper objectMapper = new ObjectMapper();

		File file = new File("C:\\temp\\trainee.json");
		
		try {
			objectMapper.writeValue(file, trainee);
			Trainee traineeFromFile = objectMapper.readValue(file, Trainee.class);
			System.out.println(traineeFromFile.getName());
			System.out.println(traineeFromFile.getAcademy().getLocation());
			
		} catch (JsonGenerationException e) {
			e.printStackTrace();
		} catch (JsonMappingException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		}

	}

}
