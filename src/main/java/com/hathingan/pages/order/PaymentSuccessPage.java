package com.hathingan.pages.order;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaymentSuccessPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Tiêu đề trang
    private final By successTitle =
            By.xpath("//h1[normalize-space()='Thanh toán thành công']");

    // Nút "Xem chi tiết đơn"
    private final By viewOrderDetailButton =
            By.cssSelector("a.pay-btn.pay-btn--primary");

    public PaymentSuccessPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(20)
        );
    }

    public void waitForSuccessPage() {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(successTitle)
        );
    }

    public boolean isPaymentSuccessPage() {
        try {
            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(successTitle)
            );
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void clickViewOrderDetail() {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        viewOrderDetailButton
                )
        ).click();
    }
}