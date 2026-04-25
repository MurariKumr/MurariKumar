package api.services;

import api.utility.BaseService;
import io.restassured.filter.log.ResponseLoggingFilter;
import io.restassured.response.Response;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

public class ArticleService extends BaseService{
	
	public Response fetchArticle() {
		return given()
					.spec(getRequestSpecification())
					.queryParam("limit", 10)
					.queryParam("offset", 0)
				.when()
					.get("api/articles");
	}
	
	public Response createArticle(Object reqPayload) {
		return given()
					.spec(postPutRequestSpecification(reqPayload))
					.pathParam("article", "articles")
				.when()
					.post("api/{article}");
		
		
	}
	
	public Response fetchTagListInHomePage() {
		return given()
					.spec(getRequestSpecification())
					.pathParam("tags", "tags")
				.when()
					.get("api/{tags}");
	}
	
	public Response fetchCreatedArticle(String slug) {
		return given()
					.spec(getRequestSpecification())
					.pathParam("id", slug)
				.when()
					.get("api/articles/{id}");
	}
	
	public Response deleteCreatedArticle(String slug) {
		return given()
			.spec(deleteRequestSpecification())
			.pathParam("id", slug)
		.when()
			.delete("api/articles/{id}");
		
	}

}
