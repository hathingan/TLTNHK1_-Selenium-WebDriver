package tests;


import com.hathingan.base.BaseTest;
import com.hathingan.pages.HomePage;
import com.hathingan.pages.LoginPage;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {

    @Test
    public void testLoginSuccessfully(){
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver);

        homePage.clickIconUser();

        loginPage.enterUsername("abc");
        loginPage.enterPassword("123");

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(60)
        );
        wait.until(driver ->!driver.findElement(org.openqa.selenium.By.id("wpcaptcha_captcha")
        ).getAttribute("value").isEmpty());
        loginPage.clickLogin();

    }





}
