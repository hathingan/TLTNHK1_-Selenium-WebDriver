package com.hathingan.pages.product;

import com.hathingan.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage {

    private By productGrid = By.cssSelector(".pl-grid");

    private By productCards = By.cssSelector(".pl-grid .pl-card");

    private By productDetailLinks = By.cssSelector(".pl-grid .pl-card-name");

    private By productImages = By.cssSelector(".pl-grid .pl-card-img img");
    private By productNames = By.cssSelector(".pl-grid .pl-card-name");
    private By productPrices = By.cssSelector(".pl-grid .pl-new-price");

    private WebDriver driver ;
    
    private WebDriverWait wait;

    public ProductPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    //chờ tải danh sách sản phẩm
    public void waitForProducts(){
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(productGrid));
            wait.until(ExpectedConditions.visibilityOfElementLocated(productCards));
        } catch (org.openqa.selenium.TimeoutException e) {
            throw new org.openqa.selenium.TimeoutException(
                    "Không tìm thấy .pl-grid. URL hiện tại: " + driver.getCurrentUrl(), e);
        }
    }
    //kiểm tra có sản phẩm không
    public boolean isHasProduct(){
        return !driver.findElements(productCards).isEmpty();
    }
    //lấy tên sản phẩm đầu
    public String getFirstProductName(){
        return driver.findElements(productNames).get(0).getText();
    }

    //chịn sản phẩm đầu tiên
    public void clickFirstProduct(){
       wait.until(ExpectedConditions.elementToBeClickable(productDetailLinks));
       driver.findElements(productDetailLinks).get(0).click();
    }

    public void clickProduct(int index) {
        wait.until(ExpectedConditions.elementToBeClickable(productDetailLinks));
        driver.findElements(productDetailLinks).get(index).click();
    }

    // lấy giá sản phẩm đầu
    public String getPriceOfFirstProduct(){
        return driver.findElements(productPrices).get(0).getText();
    }
    public String getMainImageOfFirstProduct(){
        return driver.findElements(productImages).get(0).getAttribute("src");
    }
    public void openProductList() {
        driver.get(ConfigReader.getUrl("productListPath")
        );
    }


}
