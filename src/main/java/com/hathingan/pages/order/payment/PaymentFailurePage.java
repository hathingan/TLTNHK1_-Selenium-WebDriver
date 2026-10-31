
package com.hathingan.pages.order.payment;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class PaymentFailurePage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Tiêu đề trang thanh toán thất bại
    private By failureTitle =
            By.cssSelector(".pay-result--failed .pay-result__title");

    // Thông báo lý do thất bại hoặc hủy giao dịch
    private By failureMessage =
            By.cssSelector(".pay-result__sub");

    // Khối thông tin đơn hàng
    private By orderInfo =
            By.cssSelector(".pay-result__box");

    // Nút xem chi tiết đúng đơn hàng vừa tạo
    private By viewOrderDetailButton =
            By.cssSelector(
                    "a.pay-btn--ghost[href*='/chi-tiet-don-hang']"
            );

    public PaymentFailurePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(20)
        );
    }

    // Chờ trang thất bại hiển thị
    public void waitForPage() {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(failureTitle)
        );
    }

    // Lấy tiêu đề
    public String getFailureTitle() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(failureTitle)
        ).getText().trim();
    }

    // Lấy thông báo
    public String getFailureMessage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(failureMessage)
        ).getText().trim();
    }

    // Kiểm tra trang có thông tin đơn hàng
    public boolean isOrderInfoDisplayed() {
        for (WebElement element : driver.findElements(orderInfo)) {
            if (element.isDisplayed()) {
                return true;
            }
        }
        return false;
    }

    // Mở chi tiết đơn hàng vừa được thanh toán thất bại
    public void clickViewOrderDetail() {
        wait.until(
                ExpectedConditions.elementToBeClickable(
                        viewOrderDetailButton
                )
        ).click();
    }
}
