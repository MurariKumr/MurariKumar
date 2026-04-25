package api.utility;

import java.io.IOException;
import java.io.InputStream;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JavaType;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import api.payload.LoginRequest;

public class ObjMapper {
	
	public <T> T getObjMapper(String jsonFilePath, Class<T> className ) throws JsonParseException, JsonMappingException, IOException {
		ObjectMapper mapper = new ObjectMapper();
		InputStream is = getClass().getClassLoader().getResourceAsStream(jsonFilePath);
		return mapper.readValue(is, className);
	}

}
