package ajlmaster.qa.utils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ConfigReader {

	// Create object of Properties class (built-in Java helper for key-value files)
	static Properties prop = new Properties();

	// Constructor runs once when we create object of this class
	public ConfigReader() {
		try {
			// Point to our config.properties file
			FileInputStream fis = new FileInputStream("src/main/resources/config.properties");

			// Load file data into Properties object
			prop.load(fis);

			// Close file
			fis.close();
		} catch (IOException e) {
			System.out.println("❌ Error while loading config.properties: " + e.getMessage());
		}
	}

	// Method to get any value by key name
	public String getValue(String key) {
		return prop.getProperty(key);
	}

}
