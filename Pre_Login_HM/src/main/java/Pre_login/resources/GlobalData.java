package Pre_login.resources;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class GlobalData {
    private Properties prop;

    public GlobalData() throws IOException {
        prop = new Properties();
        FileInputStream fis = new FileInputStream("src/main/resources/GlobalData.properties");
        prop.load(fis);
    }

    public String getPlatform() {
        return prop.getProperty("platform");
    }

    public String getBaseUrl() {
        return prop.getProperty("baseUrl");
    }

    public int getMobileWidth() {
        return Integer.parseInt(prop.getProperty("mobile.width"));
    }

	public int getMobileHeight() {
		return Integer.parseInt(prop.getProperty("mobile.height"));
	}

	public Object getMobilePixelRatio() {
		return Integer.parseInt(prop.getProperty("mobile.pixelRatio"));
	}

    // Add other getters as needed...
}
