package DataHelpers;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.List;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataGetter {
	
	public static List<HashMap<String, String>> dataGetter() throws IOException
	{
	  String jsonData	= Files.readString(Paths.get(System.getProperty("user.dir")+"/src/main/java/ResourceUtilities/dataDriven.json"));
	  ObjectMapper objectMapper = new ObjectMapper();
	  
	  List<HashMap<String, String>> dataHashMaps = objectMapper.readValue(jsonData, new TypeReference<List<HashMap<String, String>>>() {
	});
	  
	  return dataHashMaps;
	}

}
