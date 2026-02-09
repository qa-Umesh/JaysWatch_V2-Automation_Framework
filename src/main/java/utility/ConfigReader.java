package utility;

import java.io.File;
import java.io.FileInputStream;
import java.util.Properties;

public class ConfigReader {

	private static Properties property;

	private static final String CONFIG_PATH;

	static {
		CONFIG_PATH = System.getProperty("user.dir") + File.separator + "src" + File.separator + "main" + File.separator
				+ "resources" + File.separator + "config.properties";

		try {
			FileInputStream file = new FileInputStream(CONFIG_PATH);
			property = new Properties();
			property.load(file);
		} catch (Exception e) {

			throw new RuntimeException("Filed to Read Config.properties File", e);
		}

	}

	private ConfigReader() {

	}

	public static String getProperty(String key) {
		String value = property.getProperty(key);
		if (value != null) {
			return value;
		} else {
			throw new RuntimeException(key + " value is not defined in config.property");
		}

	}

	public static String getURL() {
		return getProperty("url");
	}

	public static String getUsername() {
		return getProperty("username");
	}

	public static String getPassword() {
		return getProperty("password");
	}

	public static String getBrowserName() {
		return getProperty("browser");

	}

}
