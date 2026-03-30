package Utility;

import java.io.*;
import java.util.Properties;

public class ConfigReader {
	private static Properties prop;

	private static void loadProperties() {
		if (prop == null) {
			try {
				prop = new Properties();
				try(InputStream input = ConfigReader.class.getClassLoader().getResourceAsStream("config.properties")) {
					if(input == null) {
						throw new RuntimeException("config.properties file not found in resources folder");
					}
					prop.load(input);
				}
			} catch (IOException e) {
				throw new RuntimeException(e);
			}
		}
	}

	public static String getValue(String key){
		loadProperties();
		return prop.getProperty(key);
	}
}