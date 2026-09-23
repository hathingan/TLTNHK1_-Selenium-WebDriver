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
    private By inputEmail = By.id("email");
    private By inputPassword = By.id("password");
    private By buttonLogin = By.cssSelector("button.login-btn");
    private By loginMessage = By.id("alertBox");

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
                ExpectedConditions.elementToBeClickable(inputEmail)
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

    //nhấn đăng nhập
    public void clickLogin(){
        driver.findElement(buttonLogin).click();

    }

    //lấy thông tin thông báo
    public String  getLoginMessage(){
        return driver.findElement(loginMessage).getText().trim();

    }


}
