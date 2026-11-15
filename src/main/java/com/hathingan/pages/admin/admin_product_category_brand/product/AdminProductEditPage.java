
package com.hathingan.pages.admin.admin_product_category_brand.product;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AdminProductEditPage {

    private WebDriver driver;
    private WebDriverWait wait;

    //form nhập dữ liệu
    private By productEditForm = By.id("productEditForm");

    private By productName = By.id("productName");

    private By productSlug = By.id("productSlug");

    private By categorySelect = By.id("categoryId");
    private By brandSelect = By.id("brandId");
    private By description = By.id("description");
    private By statusSelect = By.id("isActive");

    private By variantWeight = By.name("variants[0].weight");
    private By originalPrice = By.name("variants[0].original_price");
    private By variantPrice = By.name("variants[0].price");

    private By saveButton = By.cssSelector(
            "button[form='productEditForm']"
    );

    private By errorMessage = By.cssSelector(".alert.alert-error");

    public AdminProductEditPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // Kiểm tra form chỉnh sửa hiển thị
    public boolean isEditFormDisplayed() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(productEditForm)
        ).isDisplayed();
    }

    //nhập tên sản phẩm
    public void enterProductName(String name) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(productName));
        element.clear();
        element.sendKeys(name);
    }

    //nhập slug
    public void enterProductSlug(String slug) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(productSlug));
        element.clear();
        element.sendKeys(slug);
    }

    //nhập mô tả
    public void enterDescription(String value) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(description));
        element.clear();
        element.sendKeys(value);
    }

    // chọn danh mục
    public void selectCategory(String categoryId) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(categorySelect));
        new Select(element).selectByValue(categoryId);
    }

    // chọn thương hiệu
    public void selectBrand(String brandId) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(brandSelect));
        new Select(element).selectByValue(brandId);
    }

    //chọn trạng thái kinh doanh
    public void selectStatus(String status) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(statusSelect));
        new Select(element).selectByValue(status);
    }

    //nhập giá gốc của biến thể đầu tiên
    public void enterOriginalPrice(String price) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(originalPrice));
        element.clear();
        element.sendKeys(price);
    }

    // nhập giá bán của biến thể đầu tiên
    public void enterVariantPrice(String price) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(variantPrice));
        element.clear();
        element.sendKeys(price);
    }

    //lấy tên sản phẩm
    public String getProductName() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productName))
                .getAttribute("value");
    }

    //lấy slug
    public String getProductSlug() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productSlug))
                .getAttribute("value");
    }

    // lấy mô tả hiện tại
    public String getDescription() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(description))
                .getAttribute("value");
    }

    //lấy thông báo lỗi
    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText();
    }

    //nhấn nút Lưu thay đổi
    public void clickSaveChanges() {
        wait.until(ExpectedConditions.elementToBeClickable(saveButton)).click();
    }

    //kiểm tra chuyển về trang danh sách sản phẩm
    public boolean isRedirectedToProductList() {
        return wait.until(driver ->
                driver.getCurrentUrl().matches(
                        ".*/admin/products(?:\\?.*)?$"
                )
        );
    }
}
