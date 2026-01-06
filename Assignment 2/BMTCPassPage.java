
public class BMTCPassPage {
    AndroidDriver driver;

    By bmtcPass = By.id("bmtc_pass");
    By monthlyPass = By.id("monthly_pass");
    By proceedButton = By.id("proceed");

    public BMTCPassPage(AndroidDriver driver) {
        this.driver = driver;
    }

    public void bookBMTCPass() {
        driver.findElement(bmtcPass).click();
        driver.findElement(monthlyPass).click();
        driver.findElement(proceedButton).click();
    }
}
