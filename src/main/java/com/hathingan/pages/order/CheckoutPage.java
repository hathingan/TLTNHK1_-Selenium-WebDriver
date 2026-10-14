package com.hathingan.pages.order;

import org.openqa.selenium.By;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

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


    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    //chờ trang thanh toán xuấ hiện
    public void waitForCheckoutPage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(checkoutForm));

    }

    //kiểm tra trangg thanh toán có hiển thị
    public boolean isCheckoutPageDisplayed() {
        return !driver.findElements(checkoutForm).isEmpty();
    }

    public void selectedStandardDelivery() {
        wait.until(ExpectedConditions.elementToBeClickable(standardDelivery)).click();

    }

    public void selectedCOD() {
        wait.until(ExpectedConditions.elementToBeClickable(codPayment)).click();

    }

    public void selectedVNPAY() {
        wait.until(ExpectedConditions.elementToBeClickable(vnpayPayment)).click();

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
}
