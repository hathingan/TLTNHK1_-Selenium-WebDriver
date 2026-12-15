
package com.hathingan.pages.order;

import com.hathingan.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class OrderHistoryPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // tiêu đề trang lịch sử đơn hàng
    private By historyHeader = By.cssSelector("section.order-page .card-header");

    // bảng lịch sử đơn hàng
    private By orderTable = By.cssSelector("section.order-page table");

    // thông báo khi chưa có đơn hàng
    private By emptyMessage = By.cssSelector("section.order-page .empty-title");

    public OrderHistoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver, Duration.ofSeconds(15)
        );
    }

    // mở trang lịch sử
    public void open() {
        driver.get(ConfigReader.getUrl("orderHistoryPath"));
        waitForPage();
    }

    // chờ trang lịch sử hiển thị
    public void waitForPage() {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(historyHeader)
        );
    }

    // tìm mã đơn hàng
    private By rowByOrderCode(String orderCode) {
        return By.xpath(
                "//section[contains(@class,'order-page')]"
                        + "//table/tbody/tr"
                        + "[td[1][normalize-space()='" + orderCode + "']]"
        );
    }

    // chờ đơn hàng xuất hiện trong bảng
    public void waitForOrderCode(String orderCode) {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        rowByOrderCode(orderCode)
                )
        );
    }

    // kiểm tra đơn có trong lịch sử
    public boolean hasOrder(String orderCode) {
        for (WebElement row :
                driver.findElements(rowByOrderCode(orderCode))) {
            if (row.isDisplayed()) {
                return true;
            }
        }
        return false;
    }

    // lấy mã đơn trong cột thứ nhất
    public String getOrderCode(String orderCode) {
        WebElement row = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        rowByOrderCode(orderCode)
                )
        );

        return row.findElement(By.xpath("./td[1]"))
                .getText().trim();
    }

    // lấy trạng thái đơn trong cột thứ hai
    public String getOrderStatus(String orderCode) {
        WebElement row = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        rowByOrderCode(orderCode)
                )
        );

        return row.findElement(By.xpath("./td[2]"))
                .getText().trim();
    }

    // lấy tổng tiền trong cột thứ ba
    public String getOrderTotal(String orderCode) {
        WebElement row = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        rowByOrderCode(orderCode)
                )
        );

        return row.findElement(By.xpath("./td[3]"))
                .getText().trim();
    }

    // Lấy ngày tạo trong cột thứ tư
    public String getOrderDate(String orderCode) {
        WebElement row = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        rowByOrderCode(orderCode)
                )
        );

        return row.findElement(By.xpath("./td[4]"))
                .getText().trim();
    }

    // lấy đường dẫn Chi tiết của đúng đơn
    public String getDetailHref(String orderCode) {
        WebElement row = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        rowByOrderCode(orderCode)
                )
        );

        return row.findElement(By.cssSelector("a.btn"))
                .getAttribute("href");
    }

    // nhấn Chi tiết của đúng đơn
    public void clickOrderDetails(String orderCode) {
        WebElement row = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                        rowByOrderCode(orderCode)
                )
        );

        wait.until(d -> {
            WebElement link = row.findElement(By.cssSelector("a.btn"));
            return link.isDisplayed() && link.isEnabled();
        });

        row.findElement(By.cssSelector("a.btn")).click();
    }

    // kiểm tra thông báo lịch sử rỗng
    public boolean isEmptyMessageDisplayed() {
        for (WebElement element :
                driver.findElements(emptyMessage)) {
            if (element.isDisplayed()) {
                return true;
            }
        }
        return false;
    }

    // kiểm tra bảng lịch sử có hiển thị không
    public boolean isOrderTableDisplayed() {
        for (WebElement element : driver.findElements(orderTable)) {
            if (element.isDisplayed()) {
                return true;
            }
        }
        return false;
    }

    //chờ chuyển hướng đến trang chi tiết đơn
    public void waitForRedirectToOrderDetail(String orderId) {
        WebDriverWait wait = new WebDriverWait(driver, java.time.Duration.ofSeconds(10));
        wait.until(d -> d.getCurrentUrl().contains("/chi-tiet-don-hang")
                && d.getCurrentUrl().contains("orderId=" + orderId));
    }
}
