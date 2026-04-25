package api.utility;

import static org.hamcrest.Matchers.lessThan;

import java.io.IOException;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.databind.JsonMappingException;

import api.payload.LoginRequest;
import api.services.LoginService;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import io.restassured.filter.log.RequestLoggingFilter;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.response.Response;

public class BaseService {
	
	//private static String token;
	

	public static RequestSpecBuilder baseSetup() {
		return new RequestSpecBuilder()
				.setBaseUri("https://conduit-api.bondaracademy.com")
				.setContentType("application/json")
				.addFilter(new RequestLoggingFilter())
				.addFilter(new ResponseLoggingFilter());
	}
	
	public static RequestSpecification getRequestSpecification() {
		return baseSetup().build();
	}
	
	public static RequestSpecification postPutRequestSpecification(Object body) {
		return baseSetup()
				.addHeader("authorization", "Token "+GenerateToken.getToken())
				.setBody(body)
				.build();
	}
	
	public static RequestSpecification postLoginRequestSpecification(Object body) {
		return baseSetup()
				.setBody(body)
				.build();
	}
	
	public static RequestSpecification deleteRequestSpecification() {
		return baseSetup()
				.addHeader("authorization", "Token "+GenerateToken.getToken())
				.build();
				
	}

	public static ResponseSpecification getResponseSpec(int statusCode, long respTime) {
		return new ResponseSpecBuilder()
				.expectContentType("application/json; charset=utf-8")
				.expectStatusCode(statusCode)
				.expectResponseTime(lessThan(respTime))
				.build();
	}

	public static ResponseSpecification deleteResponseSpec(int statusCode, long respTime) {
		return new ResponseSpecBuilder()
				.expectContentType("text/html")
				.expectStatusCode(statusCode)
				.expectResponseTime(lessThan(respTime))
				.build();
	}
	
}
