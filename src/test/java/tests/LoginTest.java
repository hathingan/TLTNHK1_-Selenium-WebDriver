package tests;


import com.hathingan.base.BaseTest;
import com.hathingan.pages.HomePage;
import com.hathingan.pages.LoginPage;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends BaseTest {
    LoginPage loginPage;

    @BeforeMethod
    public void initPage (){
        loginPage = new LoginPage(driver);

    }

    @Test
    //Mơ trang đăng nhâp
    public void showLoginPage(){
        HomePage homePage = new HomePage(driver);
        homePage.clickIconUser();
    }

    //nhao captcha và nhấn login
    public void enterCaptcha(){
        WebDriverWait wait = new WebDriverWait(driver,
                Duration.ofSeconds(60));
        wait.until(driver->!driver.findElement(org.openqa.selenium.By.id("wpcaptcha_captcha")
        ).getAttribute("value").isEmpty());
        loginPage.clickLogin();
    }
    @Test
    public void testLoginSuccessfully(){
        showLoginPage();

        loginPage.enterUsername("abc");
        loginPage.enterPassword("123");

        enterCaptcha();

    }

    // bỏ trống dữ liệu
    @Test
    public void testUsernameEmpty(){
        showLoginPage();
        loginPage.enterUsername("");
        loginPage.enterPassword("hathingan@123");
        enterCaptcha();
        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Thông tin đăng nhập không đúng."
        );

    }
    @Test
    public void testPasswordEmpty(){
        showLoginPage();
        loginPage.enterUsername("abc");
        loginPage.enterPassword("");
        enterCaptcha();
        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Thông tin đăng nhập không đúng."
        );

    }
    @Test
    public void UsernameAndPasswordEmpty(){
        showLoginPage();
        loginPage.enterUsername("");
        loginPage.enterPassword("");
        enterCaptcha();
        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Thông tin đăng nhập không đúng."
        );
    }


    //nhập sai tên đăng nhập
    @Test
    public void testUsernameInvalid(){
        showLoginPage();
        loginPage.enterUsername("sai");
        loginPage.enterPassword("matkhaudung");
        enterCaptcha();
        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Thông tin đăng nhập không đúng."
        );
    }
    //nhập sai mật khẩu
    @Test
    public void testPasswordInvalid(){
        showLoginPage();
        loginPage.enterUsername("tendangnhapdung");
        loginPage.enterPassword("sai");
        enterCaptcha();
        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Thông tin đăng nhập không đúng."
        );
    }
    //nhập sai tên và mật khẩu
    @Test
    public void testUsernameAndPasswordInvalid(){
        showLoginPage();
        loginPage.enterUsername("sai");
        loginPage.enterPassword("Matkhausai");
        enterCaptcha();
        Assert.assertEquals(
                loginPage.getErrorMessage(),
                "Thông tin đăng nhập không đúng."
        );
    }






}
