//Happy Path Scenario (Automated)

//Scenario: Successful BMTC Pass Booking

// BaseTest.java
public class BaseTest {
    protected AndroidDriver driver;

    @BeforeMethod
    public void setup() {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("deviceName", "Android Emulator");
        caps.setCapability("appPackage", "com.tummoc.app");
        caps.setCapability("appActivity", "com.tummoc.MainActivity");

        driver = new AndroidDriver(new URL("http://localhost:4723/wd/hub"), caps);
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}
