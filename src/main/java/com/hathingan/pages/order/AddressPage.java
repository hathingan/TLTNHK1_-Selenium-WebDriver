package com.hathingan.pages.order;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AddressPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By addressModal = By.id("addressModal");
    private By fullNameInput = By.id("fullNameInput");
    private By phoneInput = By.id("phoneInput");

    private By provinceSelect = By.id("provinceSelect");
    private By districtSelect = By.id("districtSelect");
    private By wardSelect = By.id("wardSelect");

    private By streetInput = By.id("streetInput");
    private By submitAddressButton =
            By.cssSelector(".submit-address");

    // thông báo lỗi kiểm tra ở phía trình duyệt
    private By phoneError = By.id("phoneError");

    public AddressPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // chờ modal tạo địa chỉ xuất hiện
    public void waitForAddressModal() {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(addressModal)
        );
    }

    // nhập tên
    public void enterName(String fullName) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(fullNameInput)
        );
        element.clear();
        element.sendKeys(fullName);
    }

    // nhập số điện thoại
    public void enterPhone(String phone) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(phoneInput)
        );
        element.clear();
        element.sendKeys(phone);
    }

    // chọn tỉnh/thành, quận/huyện và phường/xã
    public void selectFirstAvailableLocation() {

        // chờ dữ liệu tỉnh/thành được tải từ API
        wait.until(driver ->
                driver.findElements(
                        By.cssSelector("#provinceSelect option")
                ).size() > 1
        );

        new Select(driver.findElement(provinceSelect))
                .selectByIndex(1);

        // chờ danh sách quận/huyện được tải
        wait.until(driver -> {
            WebElement select = driver.findElement(districtSelect);

            return select.isEnabled()
                    && select.findElements(By.tagName("option")).size() > 1;
        });

        new Select(driver.findElement(districtSelect))
                .selectByIndex(1);

        // chờ danh sách phường/xã được tải
        wait.until(driver -> {
            WebElement select = driver.findElement(wardSelect);

            return select.isEnabled()
                    && select.findElements(By.tagName("option")).size() > 1;
        });

        new Select(driver.findElement(wardSelect))
                .selectByIndex(1);
    }

    // nhập số nhà, tên đường
    public void enterStreetAddress(String street) {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(streetInput)
        );
        element.clear();
        element.sendKeys(street);
    }

    // nhấn xác nhận địa chỉ
    public void submitAddress() {
        wait.until(
                ExpectedConditions.elementToBeClickable(submitAddressButton)
        ).click();
    }

    // chờ thông báo số điện thoại không hợp lệ
    public String waitForPhoneError() {
        WebElement element = wait.until(
                ExpectedConditions.visibilityOfElementLocated(phoneError)
        );

        wait.until(driver ->
                !element.getText().trim().isEmpty()
        );

        return element.getText().trim();
    }

    // kiểm tra modal vẫn đang hiển thị
    public boolean isAddressModalDisplayed() {
        return !driver.findElements(addressModal).isEmpty()
                && driver.findElement(addressModal).isDisplayed();
    }
}