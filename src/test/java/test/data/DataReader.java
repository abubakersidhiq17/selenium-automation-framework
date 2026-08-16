package test.data;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class DataReader {
	
	public List<HashMap<String, String>> getJsonDataToMap(String filePath) throws IOException
	{
		//reading json to string
		String JsonContent = FileUtils.readFileToString(new File(System.getProperty("user.dir") +"\\src\\test\\java\\test\\data\\purchase.json"));
		//new file and path we can place, or we can remove c until src and add user.dir with get property to dynamically search path
		
		//converting string to hashmap using jackson data bind
		
		ObjectMapper mapper = new ObjectMapper();
		List <HashMap<String,String>> data = mapper.readValue(JsonContent, new TypeReference<List<HashMap<String,String>>>(){
		});
		return data;
	}

}
