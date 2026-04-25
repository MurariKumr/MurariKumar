package api.utility;

import java.io.IOException;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.Test;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;
import api.payload.LoginRequest;
import api.services.LoginService;
import io.restassured.response.Response;

public class GenerateToken {

	public static final Logger logger = LogManager.getLogger(GenerateToken.class);
	//private static String token;
	
	public static String getToken() {
		try {
			LoginService loginservice = new LoginService();
			ObjMapper mapper = new ObjMapper();
			LoginRequest reqPayload = mapper.getObjMapper(CommonVariables.LOGINCREDS_JSON_RESOURCE_MAPPER_PATH, LoginRequest.class);
			Response response = loginservice.loginServiceResp(reqPayload);
			logger.info("token response: \n"+response.asPrettyString());
			return response.jsonPath().get("user.token");
		}catch(Exception e) {
			logger.error(e.getMessage());
			return null;
		}
		
	}
}
