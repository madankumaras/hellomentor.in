package Pre_login.resources;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class GlobalData {
	private Properties prop;

	public GlobalData() throws IOException {
		prop = new Properties();
		FileInputStream fis = new FileInputStream(
				System.getProperty("user.dir") + "/src/main/java/Pre_login/resources/GlobalData.properties");
		prop.load(fis);
	}

	// Common getter with system property override
	private String getProperty(String key) {
		return System.getProperty(key, prop.getProperty(key));
	}

	public String getPlatform() {
		return getProperty("platform");
	}

	public String getBaseUrl() {
		return getProperty("baseUrl");
	}

	public int getMobileWidth() {
		return Integer.parseInt(getProperty("mobile.width"));
	}

	public int getMobileHeight() {
		return Integer.parseInt(getProperty("mobile.height"));
	}

	public double getMobilePixelRatio() {
		return Double.parseDouble(getProperty("mobile.pixelRatio"));
	}

	public String getBrowser() {
		return getProperty("browser");
	}

	public boolean isHeadless() {
		return Boolean.parseBoolean(getProperty("headless"));
	}

	public String getUGFreePrice() {
		return getProperty("ug.free.price");
	}

	public String getUGExplorePrice() {
		return getProperty("ug.explore.price");
	}

	public String getUGAchievePrice() {
		return getProperty("ug.achieve.price");
	}

	public String getPGFreePrice() {
		return getProperty("pg.free.price");
	}

	public String getPGExplorePrice() {
		return getProperty("pg.explore.price");
	}

	public String getPGAchievePrice() {
		return getProperty("pg.achieve.price");
	}
}
