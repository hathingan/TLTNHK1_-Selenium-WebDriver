package com.hathingan.pages.order;

import com.hathingan.utils.ConfigReader;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.net.URI;
import java.time.Duration;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class OrderDetailPage {

    private final WebDriver driver;
    private final WebDriverWait wait;

    // trạng thái thanh toán trên trang chi tiết đơn
    private final By paymentCompleted = By.xpath("//*[normalize-space()='Đã thanh toán']");
    private By pageTitle = By.xpath("//div[contains(@class,'card-header')]"
                    + "//span[normalize-space()='Chi tiết đơn hàng']");

    // trạng thái đơn hàng
    private By orderStatus = By.xpath(
            "//div[contains(@class,'summary-item')]"
                    + "[.//div[contains(@class,'label') "
                    + "and normalize-space()='Trạng thái']]"
                    + "//div[contains(@class,'value')]");

    // phương thức thanh toán
    private By paymentMethod = By.xpath(
            "//div[contains(@class,'summary-item')]"
                    + "[.//div[contains(@class,'label') "
                    + "and normalize-space()='Phương thức thanh toán']]"
                    + "//div[contains(@class,'value')]");

    // mục trạng thái thanh toán
    private By paymentStatusItem = By.xpath(
            "//div[contains(@class,'summary-item')]"
                    + "[.//div[contains(@class,'label') "
                    + "and normalize-space()='Trạng thái thanh toán']]");

    private By paymentStatusValue = By.xpath(
            "//div[contains(@class,'summary-item')]"
                    + "[.//div[contains(@class,'label') "
                    + "and normalize-space()='Trạng thái thanh toán']]"
                    + "//div[contains(@class,'value')]");
    // địa chỉ nhận hàng
    private By shippingAddress = By.xpath(
            "//section[contains(@class,'customer-box')]"
                    + "//div[strong[normalize-space()='Địa chỉ:']]");

    private By orderCodeValue = By.xpath(
            "//div[contains(@class,'summary-item')]"
                    + "[.//div[contains(@class,'label') "
                    + "and normalize-space()='Mã đơn']]"
                    + "//div[contains(@class,'value')]");

    private By cancelOrderButton = By.id("cancelOrderBtn");

    // tên sản phẩm trong bảng chi tiết
    private By productNames = By.cssSelector(".items-box .product-name");

    // số lượng: cột thứ 3 trong bảng sản phẩm
    private By productQuantities = By.cssSelector(".items-box tbody tr td:nth-child(3)");

    // thành tiền từng sản phẩm: cột thứ 4
    private By productSubtotals = By.cssSelector(".items-box tbody tr td:nth-child(4)");

    // thành tiền cuối cùng của đơn hàng
    private By finalAmount = By.cssSelector(".total-box .final strong");


    public OrderDetailPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(
                driver,
                Duration.ofSeconds(20)
        );
    }

    // chờ trang chi tiết đơn hàng hiển thị
    public void waitForPage() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(pageTitle));

        wait.until(ExpectedConditions.visibilityOfElementLocated(finalAmount));
    }

    public boolean isPaymentCompleted() {

        try {

            wait.until(ExpectedConditions.visibilityOfElementLocated(paymentCompleted));

            return true;

        } catch (Exception e) {
            return false;
        }
    }

    public String getPaymentStatus() {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(paymentStatusValue))
                .getText();
    }

    // lấy trạng thái đơn hàng
    public String getOrderStatus() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(orderStatus)).getText().trim();
    }

    // lấy phương thức thanh toán
    public String getPaymentMethod() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(paymentMethod)).getText().trim();
    }

    // kiểm tra mục trạng thái thanh toán có hiển thị không
    public boolean isPaymentStatusDisplayed() {
        for (WebElement element : driver.findElements(paymentStatusItem)) {
            if (element.isDisplayed()) {
                return true;
            }
        }
        return false;
    }

    // lấy địa chỉ nhận hàng, loại bỏ chữ địa chỉ
    public String getShippingAddress() {
        String text = wait.until(ExpectedConditions.visibilityOfElementLocated(shippingAddress))
                .getText().trim();

        return text.replaceFirst(
                "^Địa chỉ:\\s*", "").trim();
    }

    // lấy danh sách tên sản phẩm
    public List<String> getProductNames() {
        return getTexts(productNames);
    }

    // lấy danh sách số lượng sản phẩm
    public List<String> getProductQuantities() {
        return getTexts(productQuantities);
    }

    // lấy thành tiền từng sản phẩm
    public List<String> getProductSubtotals() {
        return getTexts(productSubtotals);
    }

    // lấy tổng tiền cuối cùng
    public String getFinalAmount() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(finalAmount))
                .getText().trim();
    }

    // phương thức dùng chung để lấy danh sách text
    private List<String> getTexts(By locator) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(locator));

        List<String> texts = new ArrayList<>();

        for (WebElement element : driver.findElements(locator)) {
            texts.add(element.getText().trim());
        }

        return texts;
    }

    public String getOrderCode() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(orderCodeValue))
                .getText().trim();

    }

    //kiểm tra nút hủy đơn có tồn tại hay không
    public boolean isCancelButtonDisplayed() {
        return !driver.findElements(cancelOrderButton).isEmpty();
    }

    //nhấn nút huỷ đơn
    public void clickCancelOrderButton() {
        wait.until(ExpectedConditions.elementToBeClickable(cancelOrderButton)).click();
    }

    //chờ hợp thoại xác nhân
    public void acceptCancelOrderAlert() {
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }

    //chờ trạng thái hủy đơn
    public void waitForOrderStatus(String expectedStatus) {
        String xpath =
                "//div[contains(@class,'summary-item')]"
                        + "[.//div[contains(@class,'label') and normalize-space()='Trạng thái']]"
                        + "//div[contains(@class,'value')]";

        wait.until(driver -> {
            try {
                Object result = ((JavascriptExecutor) driver).executeScript(
                        "var element = document.evaluate("
                                + "arguments[0], document, null, "
                                + "XPathResult.FIRST_ORDERED_NODE_TYPE, null"
                                + ").singleNodeValue;"
                                + "return element ? element.textContent.trim() : null;",
                        xpath);

                return result != null
                        && expectedStatus.equals(result.toString().trim());

            } catch (WebDriverException e) {
                // Chỉ thử lại với lỗi node DOM đã bị thay thế
                if (e.getMessage() != null
                        && e.getMessage().contains(
                        "Node with given id does not belong to the document")) {
                    return false;
                }

                throw e;
            }
        });
    }

    //mở trang chi tiết ứng với id đơn hàng
    public void openById(String orderId) {
        driver.get(ConfigReader.getUrl("orderDetailPath") + "?orderId=" + orderId);
        waitForPage();
    }

    //lấy id đơn hàng từ trang hiện tại
    public String getOrderIdFromCurrentUrl() {
        String currentUrl = driver.getCurrentUrl();
        if (currentUrl == null || currentUrl.isBlank()) {
            return null;
        }
        try {
            URI uri = URI.create(currentUrl);
            String query = uri.getRawQuery();
            if (query == null || query.isBlank()) {
                return null;
            }
            for (String param : query.split("&")) {
                String[] parts = param.split("=", 2);
                if (parts.length == 2 && "orderId".equals(parts[0])) {
                    return java.net.URLDecoder.decode(parts[1], java.nio.charset.StandardCharsets.UTF_8);
                }
            }
        } catch (IllegalArgumentException e) {
            System.out.println("Không thể đọc orderId từ URL hiện tại: " + currentUrl);
        }
        return null;
    }


}