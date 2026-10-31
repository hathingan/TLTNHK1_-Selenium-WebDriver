package com.hathingan.pages.order;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderSuccessPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private final By successTitle = By.xpath("//h1[normalize-space()='Đặt hàng thành công!']");

    private By viewDetailButton = By.cssSelector("a.btn primary");


    public OrderSuccessPage(WebDriver driver){
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    //chờ trang đặt hàng thành công
    public void waitForOrderSuccessPage(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(successTitle));

    }

    public void clickOrderDetail(){
        wait.until(ExpectedConditions.elementToBeClickable(viewDetailButton)).click();
    }
}
