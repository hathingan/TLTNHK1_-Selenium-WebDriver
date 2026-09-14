package com.hathingan.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver ;

    //các thành phần của trang đangư nhập
    private By inputUsername = By.id("username");
    private By inputPassword = By.id("password");
    private By buttonLogin = By.name("login");
    private  By inputCaptcha  =By.id("wpcaptcha_captcha");
    private By checkBoxRemember = By.id("rememberme");
    private By loginError = By.cssSelector("div.message-container.alert-color");

    public LoginPage(WebDriver driver){
        this.driver = driver;

    }

    //nhập username
    public void enterUsername(String username) {

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );

        WebElement usernameElement = wait.until(
                ExpectedConditions.elementToBeClickable(inputUsername)
        );

        usernameElement.clear();
        usernameElement.sendKeys(username);
    }
    //nhập password
    public void enterPassword(String password) {

        WebDriverWait wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(10)
        );

        WebElement passwordElement = wait.until(
                ExpectedConditions.elementToBeClickable(inputPassword)
        );

        passwordElement.clear();
        passwordElement.sendKeys(password);
    }


    //nhập captcha
    public void enterCaptcha(String captcha){
        driver.findElement(inputCaptcha).sendKeys(captcha);
    }
    //nhấn đăng nhập
    public void clickLogin(){
        driver.findElement(buttonLogin).click();

    }
    //ghi nhớ mật khẩu
    public void checkRemember(){
        driver.findElement(checkBoxRemember).click();
    }

    //lấy thông tin thông báo
    public String  getErrorMessage(){
        return driver.findElement(loginError).getText().trim();

    }


}
