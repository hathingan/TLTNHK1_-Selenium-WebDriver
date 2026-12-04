package com.hathingan.pages.product;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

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
    //thêm vào giỏ hàng
    private By buttonAddToCart = By.id("addToCartBtn");
    private By quantity = By.id("quantity");
    private By quantityBox = By.cssSelector(".qty-input-box");
    private By buttonDecrease = By.cssSelector(".qty-input-box button[onclick='decreaseQty()']");
    private By buttonincrease = By.cssSelector(".qty-input-box button[onclick='increaseQty()']");

    //thông báo giỏ hàng

    private By cartToast = By.cssSelector(".cart-toast");
    private By cartToastFooter = By.cssSelector(".cart-toast__footer");

    //thông báo đạt số lượng tối đa
    private By quantityLimitTitle = By.xpath("//*[normalize-space()='Đã đạt số lượng tối đa']");

    private By quantityLimitMessage = By.xpath("//*[normalize-space()='Không thể chọn thêm.']");
    private By stockNotEnoughWarning = By.xpath("//*[normalize-space()='Kho không đủ hàng']");

    private By outOfStockHint = By.cssSelector(".pd-stock-hint--out"); //thông báo tạm hết hàng
    private By headerCartCount = By.id("cart-count");
    private WebDriver driver;
    private WebDriverWait wait;

    public ProductDetailPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));

    }

    //chờ tên hiển thị
    public void waitForProductName(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(productName));

    }

    public String getProductName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productName)
        ).getText().trim();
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

   //lấy số lượng
    public int getQuantity(){
        return Integer.parseInt(driver.findElement(quantity).getAttribute("value"));
    }

    public void setQuantity(int value) {
        WebElement input = wait.until(
                ExpectedConditions.visibilityOfElementLocated(quantity)
        );

        input.clear();
        input.sendKeys(String.valueOf(value));
    }

    //tăng số lượng
    public void clickIncreaseQuantity(){
       wait.until(ExpectedConditions.elementToBeClickable(buttonincrease)).click();

    }

    public void increaseQuantityToStock() {
        int stock = getStock();
        int currentQuantity = getQuantity();

        for (int i = currentQuantity; i < stock; i++) {
            clickIncreaseQuantity();
        }
    }
    //giảm số lượng
    public void clickDecreaseQuantity(){
        wait.until(ExpectedConditions.elementToBeClickable(buttonDecrease)).click();

    }
    //thêm giảo hàng
    public void clickAddToCart() {
        //lấy số lượng giỏ hàng trên header trước khi bấm thêm
        int beforeCount = 0;
        List<WebElement> badges = driver.findElements(headerCartCount);
        if (!badges.isEmpty()) {
            String text = badges.get(0).getText().trim().replace("+", "");
            if (!text.isEmpty()) {
                beforeCount = Integer.parseInt(text);
            }
        }

        //nhấn nút Thêm vào giỏ hàng
        wait.until(ExpectedConditions.elementToBeClickable(buttonAddToCart)).click();

        // chờ số lượng trên #cart-count tăng lên (đảm bảo request AJAX đã lưu vào session xong)
        final int expectedMinCount = beforeCount;
        wait.until(d -> {
            List<WebElement> currentBadges = d.findElements(headerCartCount);
            if (currentBadges.isEmpty()) return false;
            String currentText = currentBadges.get(0).getText().trim().replace("+", "");
            if (currentText.isEmpty()) return false;
            return Integer.parseInt(currentText) > expectedMinCount;
        });
    }
    //lấy số lượng tồn kho
    public int getStock() {
        String stock = wait.until(
                ExpectedConditions.presenceOfElementLocated(quantityBox)
        ).getAttribute("data-stock");
        return Integer.parseInt(stock);
    }

    //lấy nội dung thông báo
    public String getQuantityLimitWarning() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(quantityLimitTitle)
        ).getText().trim();
    }
    public void waitForQuantityLimitWarning() {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(quantityLimitTitle)
        );
    }

    //khi cố tình thêm vượt tồn kho số lượng giỏ hàng sẽ không tăng mà hiện cảnh báo
    public void clickAddToCartWithoutWait() {
        wait.until(ExpectedConditions.elementToBeClickable(buttonAddToCart)).click();
    }
    public void waitForStockNotEnoughWarning() {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(stockNotEnoughWarning)
        );
    }

    public String getStockNotEnoughWarning() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(stockNotEnoughWarning)
        ).getText().trim();
    }

    //chờ thông báo tạm hết hàng hiển thị
    public void waitForOutOfStockHint() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(outOfStockHint));
    }

    // kiểm tra thông báo tạm hết hàng có hiển thị hay không
    public boolean isOutOfStockHintDisplayed() {
        try {
            return wait.until(ExpectedConditions.visibilityOfElementLocated(outOfStockHint)).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // lấy phần nội dung văn bản thông báo hết hàng
    public String getOutOfStockHintText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(outOfStockHint)).getText().trim();
    }
}
