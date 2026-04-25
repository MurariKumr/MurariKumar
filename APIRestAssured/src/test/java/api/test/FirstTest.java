package api.test;

import org.testng.annotations.Test;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.github.javafaker.Faker;

import api.payload.CreateArticle;
import api.payload.LoginRequest;
import api.payload.User;
import api.services.ArticleService;
import api.utility.BaseService;
import api.utility.CommonVariables;
import api.utility.FakerUtil;
import api.utility.GenerateToken;
import api.utility.ObjMapper;
import io.restassured.RestAssured;
import io.restassured.response.Response;
import jdk.internal.org.jline.utils.Log;
import junit.framework.Assert;

import static io.restassured.RestAssured.*;
import static io.restassured.matcher.RestAssuredMatchers.*;
import static org.hamcrest.Matchers.*;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import static io.restassured.module.jsv.JsonSchemaValidator.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
public class FirstTest extends BaseService {
	
	public static final Logger logger = LogManager.getLogger(FirstTest.class);
	String slug;
	
	@Test(priority = 1)
	public void fetchArticlesTagListInHomePage() throws FileNotFoundException, IOException {

		
//		Properties property = new Properties();
//		property.load(new FileInputStream("poperty file location"));
//		property.getProperty("");
		
		
		ArticleService articleService = new ArticleService();
		Response response = articleService.fetchTagListInHomePage();
		response.then()
					.body(matchesJsonSchemaInClasspath("schema/tags-schema.json"));
		
	}
	
	@Test(priority = 2)
	public void FetchArticlesInHomePage() throws IOException {

		ArticleService articleService = new ArticleService();
		
		Response response = articleService.fetchArticle();
		
		response.then()
					.body("articles", notNullValue())
					.body("articles.size()", equalTo(10))
					.time(lessThan(3000L))
					.statusCode(200)
					.body(matchesJsonSchemaInClasspath("schema/article-schema.json"));
			logger.info("partial value"+response.jsonPath().get("articles[0]"));
	}
	
	
	@Test(priority = 3)
	public void verifyCreateArticle() throws IOException {
		ArticleService articleService = new ArticleService();
		ObjectMapper mapper = new ObjectMapper();
		Faker testData = FakerUtil.testData();
		
		InputStream is = getClass().getClassLoader().getResourceAsStream(CommonVariables.CREATEARTICLE_JSON_RESOURCE_MAPPER_PATH);
		CreateArticle reqPayload = mapper.readValue(is, CreateArticle.class);
		
//		reqPayload.getArticle().setBody(testData.lorem().paragraph());
//		reqPayload.getArticle().setDescription(testData.lorem().paragraph());
//		reqPayload.getArticle().setTitle(testData.book().title());
//		reqPayload.getArticle().setTagList(testData.lorem().words(2));

		Response response = articleService.createArticle(reqPayload);
		slug = response.jsonPath().getString("article.slug");
		logger.info("slug exctracted to do api chaining- "+slug);
		logger.info("response body -"+response.prettyPrint());
		Assert.assertEquals(response.getStatusCode(), 201);
		Assert.assertTrue(response.getTime() < 3000);
	}
	
	@Test(priority = 4, dependsOnMethods="verifyCreateArticle")
	public void verifyFetchCreatedArticle() throws IOException {
		ArticleService articleService = new ArticleService();
		
		Response response = articleService.fetchCreatedArticle(slug);
		
		response.then().spec(getResponseSpec(200, 3000));
		response.prettyPrint();
		
		
	}
	
	@Test(priority = 5, dependsOnMethods="verifyCreateArticle")
	public void verifyDeleteCreatedArticle() throws IOException {
		
		ArticleService articleService = new ArticleService();
		Response response = articleService.deleteCreatedArticle(slug);
		response.then().spec(deleteResponseSpec(204, 6000));
		Assert.assertTrue(response.prettyPrint().isEmpty());
		logger.info("delete request verified successfully");
		response.then()
			.statusCode(DEFAULT_PORT)
			.time(lessThan(3000l))
			.body(matchesJsonSchemaInClasspath(""))
			.body("title", equalTo(""))
			.body("title", notNullValue())
			.body("title", containsString(""));
			
			
	}
	

}
