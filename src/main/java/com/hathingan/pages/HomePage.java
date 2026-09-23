package com.hathingan.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private WebDriver driver ;
    By loginLink = By.cssSelector("a[href$='/JSP/auth/login.jsp']");

    public HomePage(WebDriver driver ){
        this.driver =  driver;

    }

    public void clickIconUser (){
        driver.findElement(loginLink).click();
    }
}
