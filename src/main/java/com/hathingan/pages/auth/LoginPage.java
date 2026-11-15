package com.hathingan.pages.auth;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    //các thành phần của trang đangư nhập
    private By inputEmail = By.id("email");
    private By inputPassword = By.id("password");
    private By buttonLogin = By.cssSelector("button.login-btn");
    private By loginMessage = By.id("alertBox");

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    //nhập username
    public void enterUsername(String username) {

        WebElement usernameElement = wait.until(
                ExpectedConditions.elementToBeClickable(inputEmail)
        );

        usernameElement.clear();
        usernameElement.sendKeys(username);
    }

    //nhập password
    public void enterPassword(String password) {

        WebElement passwordElement = wait.until(
                ExpectedConditions.elementToBeClickable(inputPassword)
        );

        passwordElement.clear();
        passwordElement.sendKeys(password);
    }

    //nhấn đăng nhập
    public void clickLogin() {
        driver.findElement(buttonLogin).click();

    }

    //chò thông báo xuất hiện
    public String waitForMessage() {
        return wait.until(driver -> {
            WebElement message = driver.findElement(loginMessage);
            if (!message.isDisplayed()) {
                return null;

            }

            String text = message.getText().trim();
            return text.isEmpty() ? null : text;
        });
    }

    //lấy thông tin thông báo
    public String  getLoginMessage(){
       return waitForMessage();

    }

    public void waitForLoginSuccess() {
        WebDriverWait loginWait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );

        //chờ thông báo đăng nhập thành công
        loginWait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        By.cssSelector("#alertBox.alert-success")
                )
        );

        //chờ rời khỏi giao diện đăng nhập
        loginWait.until(
                d -> !d.getCurrentUrl()
                        .contains("/JSP/auth/login.jsp")
        );
    }
    public boolean isLoginSuccess(){
        return !driver.findElements( By.cssSelector("#alertBox.alert-success")).isEmpty();

    }


}
