import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.ios.options.XCUITestOptions;
import java.net.MalformedURLException;
import java.net.URL;

public class Start {
    public static IOSDriver driver; // Her yerden 'Start.driver' diyerek ulaşacağız

    public static void initializeDriver() throws MalformedURLException {
        XCUITestOptions options = new XCUITestOptions();
        options.setDeviceName("iPhone 17");
        options.setPlatformVersion("26.4");
        options.setAutomationName("XCUITest");
        options.setBundleId("com.apple.mobilesafari");
        options.setUdid("auto");

        driver = new IOSDriver(new URL("http://127.0.0.1:4723"), options);
    }
}