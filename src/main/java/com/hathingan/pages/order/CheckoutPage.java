package com.hathingan.pages.order;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CheckoutPage {
    private WebDriver driver;
    private WebDriverWait wait;

    //form checkout
    private By checkoutForm = By.cssSelector("form.checkout-form");
    //phương thức giao hàng
    private By standardDelivery = By.cssSelector("label.ck-ship-option:has(input[value='standard'])");
    //phương thức thanh toán
    private By codPayment = By.xpath(
            "//label[contains(@class,'ck-pay-tab')][.//input[@name='paymentMethod' and @value='cod']]"
    );
    private By vnpayPayment = By.xpath(
            "//label[contains(@class,'ck-pay-tab')][.//input[@name='paymentMethod' and @value='vnpay']]"
    );
    //điều kiện mua hàng
    private By acceptTerms = By.cssSelector("input[name='acceptTerms']");
    //nút đặt hàng
    private By buttonOrder = By.cssSelector("button.ck-order-btn");

    //thông báo yêu cầu nhập địa chỉ
    private By addressMess = By.cssSelector(".ck-alert[role='alert']");
    //gợi ý khi người dùng chưa có địa chỉ
    private By noAddressHint = By.cssSelector(".ck-hint-box");

    //link thêm địa chỉ
    private By addressLink = By.cssSelector(".ck-hint-box a");

    //phần thông tin sản phẩm
    private By sumProductNames = By.cssSelector(".ck-sum-item__name");

    private By sumQuantities = By.cssSelector(".ck-sum-item__qty");

    private By sumSubtotals = By.cssSelector(".ck-sum-item__price");

    private By sumAddress = By.cssSelector(".ck-addr-display__addr");

    private By sumTotal = By.id("ckTotalDisplay");
    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    // chờ trang thanh toán xuất hiện
    public void waitForCheckoutPage() {
        wait.until(ExpectedConditions.urlContains("/thanh-toan"));
        wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutForm));
    }

    public void selectedStandardDelivery() {
        WebElement radio = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[name='deliveryMethod'][value='standard']")));
        if (!radio.isSelected()) {
            wait.until(ExpectedConditions.elementToBeClickable(standardDelivery)).click();
        }
    }

    public void selectedCOD() {
        WebElement radio = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[name='paymentMethod'][value='cod']")));
        if (!radio.isSelected()) {
            WebElement label = driver.findElement(codPayment);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", label);
            wait.until(ExpectedConditions.elementToBeClickable(label)).click();
        }
    }

    public void selectedVNPAY() {
        WebElement radio = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.cssSelector("input[name='paymentMethod'][value='vnpay']")));
        if (!radio.isSelected()) {
            WebElement label = driver.findElement(vnpayPayment);
            ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block: 'center'});", label);
            wait.until(ExpectedConditions.elementToBeClickable(label)).click();
        }
    }

    public void acceptTerms() {
        if (!driver.findElement(acceptTerms).isSelected()) {
            wait.until(ExpectedConditions.elementToBeClickable(acceptTerms)).click();
        }
    }

    public void clickOrder() {
        wait.until(ExpectedConditions.elementToBeClickable(buttonOrder)).click();
    }

    //đặt hàng với phương thức thanh toán COD
    public void orderWithCOD() {
        selectedStandardDelivery();
        selectedCOD();
        acceptTerms();
        clickOrder();
    }

    //đặt hàng với phương thức thanh toán VNPAY
    public void orderWithVNPAY() {
        selectedStandardDelivery();
        selectedVNPAY();
        acceptTerms();
        clickOrder();

    }

    public String getUrl() {
        return driver.getCurrentUrl();
    }

    public boolean isOrderSuccessPage() {
        return driver.getCurrentUrl().contains("/dat-hang-thanh-cong");
    }

    public boolean isVNPAYPage() {
        try {
            wait.until(ExpectedConditions.urlContains("sandbox.vnpayment.vn"));
            return driver.getCurrentUrl().contains("sandbox.vnpayment.vn");
        } catch (TimeoutException e) {
            return false;
        }
    }

    public boolean isVNPAYRedirect() {
        try {
            wait.until(ExpectedConditions.urlContains("thanh-toan/vnpay"));
            return driver.getCurrentUrl().contains("thanh-toan/vnpay");
        } catch (TimeoutException e) {
            return false;
        }

    }
    //chờ thông báo nhập địa chỉ
    public String waitForMessageEnterAddress(){
        WebElement mess =  wait.until(ExpectedConditions.visibilityOfElementLocated(addressMess));
         return mess.getText().trim();

    }

    //kiểm tra giao diện hiênr thị thông báo nhập địa chỉ
    public boolean isNoAddressHintDisplayed(){
        return !driver.findElements(noAddressHint).isEmpty() && driver.findElement(noAddressHint).isDisplayed();
    }

    //nhấn thêm địa chỉ mới
    public void clickAddressLink(){
        wait.until(ExpectedConditions.elementToBeClickable(addressLink)).click();
    }

    //lấy tên danh sách sản phẩm
    public List<String> getSumProductNames(){

        return getTexts(sumProductNames);
    }

    public List<String> getSummaryQuantities() {
        return getTexts(sumQuantities);
    }

    // lấy thành tiền của từng sản phẩm
    public List<String> getSummarySubtotals() {
        return getTexts(sumSubtotals);
    }

    // lấy địa chỉ giao hàng đang hiển thị
    public String getSummaryAddress() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(sumAddress)
        ).getText().trim();
    }

    // lấy tổng tiền đơn hàng
    public String getSummaryTotal() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(sumTotal)
        ).getText().trim();
    }


    private List<String> getTexts(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        List<String> texts = new ArrayList<>();
        for (WebElement element : driver.findElements(locator)) {
            texts.add(element.getText().trim());
        }

        return texts;
    }


    // chuẩn hóa tiền để bỏ dấu chấm, dấu phẩy, ký hiệu ₫
    public String normalizeMoney(String value) {
        return value == null
                ? ""
                : value.replaceAll("\\D", "");
    }

    public List<String> normalizeMoneyList(List<String> values) {
        List<String> normalized = new ArrayList<>();

        for (String value : values) {
            normalized.add(normalizeMoney(value));
        }

        return normalized;
    }

    // Chuẩn hóa khoảng trắng để so sánh địa chỉ
    public String normalizeText(String value) {
        return value == null
                ? ""
                : value.trim().replaceAll("\\s+", " ");
    }

    public String submitCodOrderAndGetId(CheckoutPage checkoutPage) {
        orderWithCOD();
        wait.until(
                ExpectedConditions.urlContains("/dat-hang-thanh-cong"));

        java.util.regex.Matcher matcher = java.util.regex.Pattern
                        .compile("[?&]orderId=(\\d+)")
                        .matcher(driver.getCurrentUrl());

        Assert.assertTrue(
                matcher.find(),
                "Không tìm thấy orderId trên URL đặt hàng thành công");
        return matcher.group(1);
    }
    // lấy ID đơn hàng từ URL sau khi đặt hàng
    public String getOrderIdFromCurrentUrl() {
        String targetUrl = driver.getCurrentUrl();

        //nếu sau khi đặt hàng COD chuyển về trang lịch sử đơn hàng thì lấy href từ nút chi tiết đầu tiên
        if (targetUrl.contains("/ca-nhan/lich-su-don-hang")) {
            targetUrl = wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            By.cssSelector("section.order-page table tbody tr a.btn")
                    )).getAttribute("href");
        }

        if (targetUrl != null) {
            Matcher matcher = Pattern.compile("[?&]orderId=(\\d+)")
                    .matcher(targetUrl);

            if (matcher.find()) {
                return matcher.group(1);
            }
        }

        throw new IllegalStateException(
                "Không tìm thấy orderId trong URL: " + targetUrl);
    }
}
