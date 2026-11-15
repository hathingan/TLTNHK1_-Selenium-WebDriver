
package com.hathingan.tests.auth_test;

import com.hathingan.base.BaseTest;
import com.hathingan.pages.auth.SignUpPage;
import com.hathingan.utils.ConfigReader;

import com.hathingan.utils.TestDataCleaner;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import java.text.Normalizer;

public class SignUpTest extends BaseTest {

    private SignUpPage signUpPage;
    private final String validUsername = "test_user";
    private final String validPassword = "Test@1234";

    private boolean signUpSuccess = false;
    private TestDataCleaner testDataCleaner;

    @BeforeMethod
    public void setUpSignUpPage() {
        signUpPage = new SignUpPage(driver);
        String signUpUrl = ConfigReader.get("baseUrl")
                + ConfigReader.get("signUpPath");

        signUpPage.openSignUpPage(signUpUrl);
        testDataCleaner = new TestDataCleaner();
        signUpSuccess =  false;
    }


    // TC_SIGNUP_01(Đăng ký với thông tin hợp lệ)
    @Test
    public void testSignUpWithValidInformation() {

        String uniqueEmail = ConfigReader.get("signup.email");

        signUpPage.enterSignUpInformation(
                validUsername, uniqueEmail, validPassword
        );

        Assert.assertTrue(signUpPage.isUsernameValid(),
                "Tên đăng nhập chưa hợp lệ");

        Assert.assertTrue(signUpPage.isPasswordValid(),
                "Mật khẩu chưa hợp lệ");

        signUpPage.clickSignUp();

        Assert.assertTrue(signUpPage.isAlertDisplayed(),
                "Không hiển thị thông báo đăng ký");

        String message = signUpPage.getAlertMessage();

        message = java.text.Normalizer.normalize(
                message, java.text.Normalizer.Form.NFC
        ).toLowerCase();

        Assert.assertTrue(message.contains("thành công"),
                "Đăng ký không thành công");

        signUpSuccess = true;
    }
    @AfterMethod
    public void cleanUpSignUpTest() {
        if (signUpSuccess) {
            testDataCleaner.deleteCustomerByEmail(
                    ConfigReader.get("signup.email")
            );
        }
    }
    // TC_SIGNUP_02 (Đăng ký khi bỏ trống tên đăng nhập)
    @Test
    public void testSignUpWithEmptyUsername() {

        signUpPage.enterSignUpInformation(
                "",
                "empty_username@example.com",
                validPassword);

        Assert.assertFalse(
                signUpPage.isFormValid(),
                "Form vẫn hợp lệ khi bỏ trống tên đăng nhập!");
    }

    // TC_SIGNUP_03(Đăng ký khi bỏ trống email)
    @Test
    public void testSignUpWithEmptyEmail() {

        signUpPage.enterSignUpInformation(validUsername,
                "",
                validPassword);

        Assert.assertFalse(
                signUpPage.isFormValid(),
                "Form vẫn hợp lệ khi bỏ trống email!");
    }

    // TC_SIGNUP_04 (Đăng ký khi bỏ trống mật khẩu)
    @Test
    public void testSignUpWithEmptyPassword() {

        signUpPage.enterSignUpInformation(validUsername,
                "empty_password@gmail.com",
                "");

        Assert.assertFalse(signUpPage.isFormValid(),
                "Form vẫn hợp lệ khi bỏ trống mật khẩu");
    }

    // TC_SIGNUP_05 (Kiểm tra tên đăng nhập không hợp lệ)
    @Test
    public void testInvalidUsername() {

        signUpPage.enterUsername("test user@123");
        Assert.assertEquals(signUpPage.getUsernameMessage(),
                "Tên đăng nhập không hợp lệ",
                "Không hiển thị thông báo tên đăng nhập không hợp lệ!");

        Assert.assertFalse(signUpPage.isUsernameValid(),
                "Tên đăng nhập không hợp lệ nhưng lại được đánh dấu hợp lệ!");
    }

    // TC_SIGNUP_06 (Kiểm tra mật khẩu không đáp ứng yêu cầu)
    @Test
    public void testInvalidPassword() {

        signUpPage.enterPassword("test123");
        Assert.assertEquals(
                signUpPage.getPasswordMessage(),
                "Mật khẩu chưa đúng yêu cầu",
                "Không hiển thị thông báo mật khẩu chưa đúng yêu cầu!");

        Assert.assertFalse(
                signUpPage.isPasswordValid(),
                "Mật khẩu không hợp lệ nhưng lại được đánh dấu hợp lệ!");
    }

    // TC_SIGNUP_07 (Đăng ký với email đã tồn tại trong hệ thống)
    @Test
    public void testSignUpWithExistingEmail() {

        String existingEmail = ConfigReader.get("signup.existingEmail");

        signUpPage.enterSignUpInformation(validUsername, existingEmail, validPassword);

        signUpPage.clickSignUp();
        Assert.assertTrue(signUpPage.isAlertDisplayed(),
                "Không hiển thị thông báo khi đăng ký bằng email đã tồn tại");

        String message = signUpPage.getAlertMessage();
        message = Normalizer.normalize(
                message, Normalizer.Form.NFC).trim();

        Assert.assertEquals(
                message,
                "Email đã tồn tại. Vui lòng nhập email khác",
                "Thông báo lỗi khi đăng ký bằng email đã tồn tại không chính xác");
    }
}
