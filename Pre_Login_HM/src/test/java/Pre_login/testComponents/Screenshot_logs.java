package Pre_login.testComponents;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.logging.LogType;
import java.io.File;
import java.io.IOException;
import java.util.List;

public class Screenshot_logs extends baseTest {

    public String captureScreenshot(String methodName, WebDriver driver) throws IOException {
        // Prepare unique file name
    	TakesScreenshot ts = (TakesScreenshot)driver;
		File source = ts.getScreenshotAs(OutputType.FILE);
		File file = new File(System.getProperty("user.dir") + "\\reports" + methodName + ".png");
		FileUtils.copyFile(source, file);
		return System.getProperty("user.dir") + "\\reports" + methodName + ".png";
    }

    public String captureScreenshotBase64(WebDriver driver) {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
    }

    public String getBrowserConsoleLogs(WebDriver driver) {
        StringBuilder logBuilder = new StringBuilder();
        try {
            List<LogEntry> logEntries = driver.manage().logs().get(LogType.BROWSER).getAll();
            for (LogEntry entry : logEntries) {
                logBuilder.append(entry.getMessage()).append(System.lineSeparator());
            }
        } catch (Exception e) {
            logBuilder.append("Console log capture failed: ").append(e.getMessage());
        }
        return logBuilder.toString();
    }
}
