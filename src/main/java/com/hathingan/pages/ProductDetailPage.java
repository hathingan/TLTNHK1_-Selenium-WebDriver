package com.hathingan.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductDetailPage {

    private By productName = By.cssSelector("h1.pd-title");
    private By productImage = By.id("mainImg");
    private By productPrice = By.cssSelector(".pd-price");
    private By productSKU = By.cssSelector(".pd-sku");
    private By productStock = By.cssSelector(".pd-stock");
    private By  productSoldCount = By.cssSelector(".sold-count");

    private By descriptionTab = By.cssSelector("label[for='pd-tab-desc']");

    private By descriptionPanel = By.cssSelector(".pd-desc-panel");

    private By nutritionTab = By.cssSelector("label[for='pd-tab-nutri']");

    private By nutritionTable = By.cssSelector(".pd-nutri-table");

    private By nutritionRows = By.cssSelector(".pd-nutri-table .pd-nutri-row");
    private WebDriver driver;
    private WebDriverWait wait;

    public ProductDetailPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    //chờ tên hiển thị
    public void waitForProductName(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(productName));

    }

    public String getProductName (){
     return  driver.findElement(productName).getText();
    }
    public String getProductPrice(){
        return driver.findElement(productPrice).getText();
    }

    public String getProductSKU (){
        return driver.findElement(productSKU).getText();
    }
    public String getProductStock(){
        return driver.findElement(productStock).getText();
    }
    public String getProductSoldCount(){
        return driver.findElement(productSoldCount).getText();
    }
    public boolean isMainImageDisplayed() {
        return driver.findElement(productImage)
                .isDisplayed();
    }

    public String getMainImageSrc() {
        return driver.findElement(productImage)
                .getAttribute("src");
    }

    public void clickDescriptionTab() {
        wait.until(
                ExpectedConditions.elementToBeClickable(descriptionTab)
        ).click();
    }

    public boolean isDescriptionDisplayed() {
        return driver.findElement(descriptionPanel)
                .isDisplayed();
    }

    public String getDescriptionText() {
        return driver.findElement(descriptionPanel)
                .getText();
    }

    public void clickNutritionTab() {
        wait.until(
                ExpectedConditions.elementToBeClickable(nutritionTab)
        ).click();
    }

    //kiểm tra bảng dinh dưỡng có hiển thị không
    public boolean isNutritionTableDisplayed() {
        return driver.findElement(nutritionTable)
                .isDisplayed();
    }

    // Kiểm tra có các dòng thông tin không
    public boolean hasNutritionRows() {
        return driver.findElements(nutritionRows)
                .stream()
                .anyMatch(WebElement::isDisplayed);
    }

}
