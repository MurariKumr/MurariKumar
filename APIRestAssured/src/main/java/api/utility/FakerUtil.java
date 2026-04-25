package api.utility;

import org.testng.annotations.Test;
import com.github.javafaker.Faker;

public class FakerUtil {
	
	private static final Faker testdata = new Faker();
	
	@Test
	public static Faker testData() {
		
		return testdata;
		
	}
	
	
	
	

}
