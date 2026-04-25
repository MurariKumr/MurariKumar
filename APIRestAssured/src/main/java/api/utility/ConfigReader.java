package api.utility;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ConfigReader {
	
	private static final Logger log = LogManager.getLogger(ConfigReader.class);
	
	public static String getProperty(String propertKey) {
		
		Properties property = new Properties();
		try {
			property.load(new FileInputStream(CommonVariables.PROPERTIES_FILE_LOC));
		} catch (Exception e) {
			log.error(e.getMessage());
		}
		
		return property.getProperty(propertKey);
		
		
		
		
	}

}
