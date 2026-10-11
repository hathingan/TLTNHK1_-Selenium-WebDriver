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


    //TC_LOGIN_01(Email + password hợp lệ)
    @Test
    public void testLoginSuccessfully(){
        showLoginPage();
        loginPage.enterUsername("hathingan879@gmail.com");
        loginPage.enterPassword("Hathingan@13");
        loginPage.clickLogin();
        Assert.assertEquals(loginPage.getLoginMessage(),
                "Đăng nhập thành công");


    }

    //TC_LOGIN_02(Email sai + password đúng)
    @Test
    public void testEmailInvalid(){
        showLoginPage();
        loginPage.enterUsername("hathingan567@gmail.com");
        loginPage.enterPassword("Hathingan@13");
        loginPage.clickLogin();
        Assert.assertEquals(
                loginPage.getLoginMessage(),
                "Email hoặc mật khẩu không đúng!"
        );

    }
    //TC_LOGIN_03(Email đúng + password sai)
    @Test
    public void testPasswordInvalid(){
        showLoginPage();
        loginPage.enterUsername("hathingan879@gmail.com");
        loginPage.enterPassword("Matkhausai");
        loginPage.clickLogin();
        Assert.assertEquals(
                loginPage.getLoginMessage(),
                "Thông tin đăng nhập không đúng."
        );

    }

    //TC_LOGIN_04(Email rỗng)
    @Test
    public void UserEmpty(){
        showLoginPage();
        loginPage.enterUsername("");
        loginPage.enterPassword("Hathingan@13");
        loginPage.clickLogin();
        Assert.assertEquals(
                loginPage.getLoginMessage(),
                "Vui lòng nhập đầy đủ thông tin! "
        );
    }


    //TC_LOGIN_05(Password rỗng)
    @Test
    public void testPasswordEmty(){
        showLoginPage();
        loginPage.enterUsername("hathingan879@gmail.com");
        loginPage.enterPassword("");
        loginPage.clickLogin();
        Assert.assertEquals(
                loginPage.getLoginMessage(),
                "Thông tin đăng nhập không đúng."
        );
    }

    //TC_LOGIN_06
    @Test
    public void testUsernameAndPasswordEmpty(){
        showLoginPage();
        loginPage.enterUsername("");
        loginPage.enterPassword("");
        loginPage.clickLogin();
        Assert.assertEquals(
                loginPage.getLoginMessage(),
                "Thông tin đăng nhập không đúng."
        );
    }



}
