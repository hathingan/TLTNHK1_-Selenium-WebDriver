
package com.hathingan.pages.auth;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class SignUpPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Locator các trường nhập liệu
    private By usernameInput = By.id("username");
    private By emailInput = By.id("email");
    private By passwordInput = By.id("password");

    // Locator nút đăng ký
    private By signUpButton = By.cssSelector("button.sign_up-btn");

    // Locator thông báo kiểm tra dữ liệu
    private By usernameMessage = By.id("userNameMessage");
    private By emailMessage = By.id("emailMessage");
    private By passwordMessage = By.id("passwordMessage");

    // Locator thông báo kết quả
    private By alertMessage = By.id("alertBox");

    // Locator liên kết đăng nhập
    private By loginLink = By.cssSelector(".link-dangnhap a");

    // Constructor
    public SignUpPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Mở trang đăng ký
    public void openSignUpPage(String url) {
        driver.get(url);
        wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput));
    }

    // Kiểm tra các thành phần chính của trang
    public boolean isSignUpPageDisplayed() {
        return driver.findElement(usernameInput).isDisplayed()
                && driver.findElement(emailInput).isDisplayed()
                && driver.findElement(passwordInput).isDisplayed()
                && driver.findElement(signUpButton).isDisplayed();
    }

    // Nhập tên đăng nhập
    public void enterUsername(String username) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(usernameInput));

        element.clear();
        element.sendKeys(username);
    }

    // Nhập email
    public void enterEmail(String email) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(emailInput));

        element.clear();
        element.sendKeys(email);
    }

    // Nhập mật khẩu
    public void enterPassword(String password) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(passwordInput));
        element.clear();
        element.sendKeys(password);
    }

    // Nhập toàn bộ thông tin đăng ký
    public void enterSignUpInformation(
            String username,
            String email,
            String password
    ) {
        enterUsername(username);
        enterEmail(email);
        enterPassword(password);
    }

    // Nhấn nút đăng ký
    public void clickSignUp() {
        wait.until(ExpectedConditions.elementToBeClickable(signUpButton)).click();
    }

    // Lấy thông báo tên đăng nhập
    public String getUsernameMessage() {
        return driver.findElement(usernameMessage).getText();
    }

    // Lấy thông báo email
    public String getEmailMessage() {
        return driver.findElement(emailMessage).getText();
    }

    // Lấy thông báo mật khẩu
    public String getPasswordMessage() {
        return driver.findElement(passwordMessage).getText();
    }

    // Lấy thông báo kết quả
    public String getAlertMessage() {
        WebElement alert = wait.until(ExpectedConditions.visibilityOfElementLocated(alertMessage));
        return alert.getText().trim();
    }

    //kiểm tra thông báo kết quả có hiển thị không
    public boolean isAlertDisplayed() {
        try {
            WebDriverWait alertWait = new WebDriverWait(
                    driver, Duration.ofSeconds(10));
            alertWait.until(ExpectedConditions.visibilityOfElementLocated(alertMessage));

            return true;

        } catch (TimeoutException e) {
            return false;
        }
    }
    // kiểm tra tên đăng nhập hợp lệ
    public boolean isUsernameValid() {
        String className = driver.findElement(usernameMessage)
                .getAttribute("class");

        return className != null
                && java.util.Arrays.asList(className.split("\\s+"))
                .contains("valid");
    }


    //kiểm tra mật khẩu hợp lệ
    public boolean isPasswordValid() {
        String className = driver.findElement(passwordMessage)
                .getAttribute("class");

        return className != null
                && java.util.Arrays.asList(className.split("\\s+"))
                .contains("valid");
    }

    //kiểm tra form có hợp lệ theo HTML5 không
    public boolean isFormValid() {
        return (Boolean) ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript(
                        "return arguments[0].form.checkValidity();",
                        driver.findElement(usernameInput));
    }

    // Kiểm tra trường có được đánh dấu required không
    public boolean isFieldRequired(By locator) {
        return driver.findElement(locator).getAttribute("required") != null;
    }

    // Lấy giá trị thuộc tính validationMessage của trình duyệt
    public String getValidationMessage(By locator) {
        return (String) ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript(
                        "return arguments[0].validationMessage;",
                        driver.findElement(locator)
                );
    }

    // Chuyển đến trang đăng nhập
    public void clickLoginLink() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
    }
}
