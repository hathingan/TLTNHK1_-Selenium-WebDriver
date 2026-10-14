package com.hathingan.pages.order;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderDetailPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // Trạng thái thanh toán trên trang chi tiết đơn
    private final By paymentCompleted = By.xpath(
            "//*[normalize-space()='Đã thanh toán']"
    );

    public OrderDetailPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(20)
        );
    }

    public boolean isPaymentCompleted() {

        try {

            wait.until(
                    ExpectedConditions.visibilityOfElementLocated(
                            paymentCompleted
                    )
            );

            return true;

        } catch (Exception e) {
            return false;
        }
    }

    public String getPaymentStatus() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        paymentCompleted
                )
        ).getText();
    }
}