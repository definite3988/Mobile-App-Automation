package base;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.ios.options.XCUITestOptions;
import org.json.JSONObject;
import org.testng.annotations.*;

import java.io.File;
import java.nio.file.Files;
import java.net.URL;

public class BaseTest {

    public AppiumDriver driver;

    @Parameters({"platform"})
    @BeforeMethod
    public void setup(String platform) throws Exception {

        if (platform.equalsIgnoreCase("android")) {
            JSONObject caps = loadCapabilities("resources/androidCapabilities.json");

            UiAutomator2Options options = new UiAutomator2Options()
                    .setDeviceName(caps.getString("deviceName"))
                    .setApp(new File(caps.getString("app")).getAbsolutePath())
                    .setPlatformVersion(caps.getString("platformVersion"));

            driver = new AppiumDriver(new URL("http://localhost:4723/wd/hub"), options);

        } else if (platform.equalsIgnoreCase("ios")) {
            JSONObject caps = loadCapabilities("resources/iosCapabilities.json");

            XCUITestOptions options = new XCUITestOptions()
                    .setDeviceName(caps.getString("deviceName"))
                    .setPlatformVersion(caps.getString("platformVersion"))
                    .setApp(caps.getString("app"));

            driver = new AppiumDriver(new URL("http://localhost:4723/wd/hub"), options);
        }
    }

    @AfterMethod
    public void teardown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private JSONObject loadCapabilities(String filePath) throws Exception {
        String content = new String(Files.readAllBytes(new File(filePath).toPath()));
        return new JSONObject(content);
    }
}
