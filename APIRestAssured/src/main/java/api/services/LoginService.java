package api.services;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;
import api.utility.BaseService;
import io.restassured.response.Response;

public class LoginService extends BaseService{
	
	public Response loginServiceResp(Object reqPayload) {
		return given()
					.spec(BaseService.postLoginRequestSpecification(reqPayload))
			   .when()
					.post("api/users/login");
		
	}

}
