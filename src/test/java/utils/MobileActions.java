package utils;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.JavascriptExecutor;
import java.util.Map;

public class MobileActions {

    public static void swipe(AppiumDriver driver, String direction) {
        ((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", Map.of(
                "direction", direction,
                "percent", 0.75
        ));
    }

    public static void scroll(AppiumDriver driver, String direction) {
        ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", Map.of(
                "direction", direction,
                "percent", 0.9
        ));
    }

    public static void tap(AppiumDriver driver, int x, int y) {
        ((JavascriptExecutor) driver).executeScript("mobile: clickGesture", Map.of(
                "x", x,
                "y", y
        ));
    }
}
