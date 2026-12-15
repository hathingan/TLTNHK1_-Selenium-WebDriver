package com.hathingan.tests.auth_test;
import com.hathingan.base.BaseTest;
import com.hathingan.pages.HomePage;
import com.hathingan.pages.auth.LoginPage;
import com.hathingan.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginTest extends BaseTest {
    LoginPage loginPage;

    @BeforeMethod
    public void initPage (){
        loginPage = new LoginPage(driver);
    }
    //TC_LOGIN_01 (hiển thị trang login)
    @Test
    private void showLoginPage() {
        HomePage homePage = new HomePage(driver);
        homePage.clickIconUser();
        loginPage = new LoginPage(driver);
    }


    //TC_LOGIN_02
    //(Email + password hợp lệ)
    @Test
    public void testLoginSuccessfully(){
        showLoginPage();
        loginPage.enterUsername(ConfigReader.get("customer.email"));
        loginPage.enterPassword(ConfigReader.get("customer.password"));
        loginPage.clickLogin();
        Assert.assertEquals(loginPage.getLoginMessage(),
                "Đăng nhập thành công!");


    }

    //TC_LOGIN_03(Email sai + password đúng)
    @Test
    public void testEmailInvalid(){
        showLoginPage();
        loginPage.enterUsername("hathingan567@gmail.com");
        loginPage.enterPassword(ConfigReader.get("customer.password"));
        loginPage.clickLogin();
        Assert.assertEquals(
                loginPage.getLoginMessage(),
                "Email hoặc mật khẩu không đúng!"
        );

    }
    //TC_LOGIN_04(Email đúng + password sai)
    @Test
    public void testPasswordInvalid(){
        showLoginPage();
        loginPage.enterUsername(ConfigReader.get("customer.email"));
        loginPage.enterPassword("Matkhausai");
        loginPage.clickLogin();
        Assert.assertEquals(
                loginPage.getLoginMessage(),
                "Sai thông tin đăng nhâp! Còn 2 lần thử."
        );

    }

    //TC_LOGIN_05(Email rỗng)
    @Test
    public void UserEmpty(){
        showLoginPage();
        loginPage.enterUsername("");
        loginPage.enterPassword(ConfigReader.get("customer.password"));
        loginPage.clickLogin();
        Assert.assertEquals(
                loginPage.getLoginMessage(),
                "Vui lòng nhập đầy đủ thông tin!"
        );
    }


    //TC_LOGIN_06(Password rỗng)
    @Test
    public void testPasswordEmty(){
        showLoginPage();
        loginPage.enterUsername(ConfigReader.get("customer.email"));
        loginPage.enterPassword("");
        loginPage.clickLogin();
        Assert.assertEquals(
                loginPage.getLoginMessage(),
                "Vui lòng nhập đầy đủ thông tin!"
        );
    }

    //TC_LOGIN_07(user name và password đều trống)
    @Test
    public void testUsernameAndPasswordEmpty(){
        showLoginPage();
        loginPage.enterUsername("");
        loginPage.enterPassword("");
        loginPage.clickLogin();
        Assert.assertEquals(
                loginPage.getLoginMessage(),
                "Vui lòng nhập đầy đủ thông tin!");
    }

}
