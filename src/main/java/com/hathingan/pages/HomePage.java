package com.hathingan.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class HomePage {

    private WebDriver driver ;
    private By iconUser = By.cssSelector("a[aria-label='user button link']");

    public HomePage(WebDriver driver ){
        this.driver =  driver;

    }

    public void clickIconUser (){
        driver.findElement(iconUser).click();
    }
}
