package com.hathingan.pages.admin.admin_product_category_brand.product;

import com.hathingan.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class AdminProductCreatePage {

    private WebDriver driver;
    private WebDriverWait wait;

    //ô nhập tên sản phẩm
    private By productNameInput = By.id("productName");

    //ô nhập slug
    private By productSlugInput = By.id("productSlug");

    // Dropdown danh mục
    private By categorySelect = By.id("categoryId");

    // Dropdown thương hiệu
    private By brandSelect = By.id("brandId");

    //ô  nhập mô tả
    private By descriptionInput = By.id("description");

    // Dropdown trạng thái kinh doanh
    private By statusSelect = By.id("isActive");

    // nút thêm biến thể
    private By addVariantButton = By.cssSelector(".btn-add-variant");

    //các trường dữ liệu của biến thể
    private By variantWeight = By.name("variants[0].weight");
    private By variantPrice = By.name("variants[0].price");
    private By variantOriginalPrice = By.name("variants[0].original_price");
    private By variantUnitCost = By.name("variants[0].unit_cost");
    private By variantStockQuantity = By.name("variants[0].stock_quantity");
    private By variantMinStock = By.name("variants[0].min_stock");

    //nút lưu sản phẩm
    private By saveButton = By.cssSelector("button[form='productCreateForm']");

    //thông báo lỗi
    private By errorMessage = By.cssSelector(".alert.alert-error");

    public AdminProductCreatePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    //mở trang thêm sản phẩm
    public void openCreateProductPage() {
        driver.get(ConfigReader.getUrl("adminProductCreatePath"));

        wait.until(ExpectedConditions.visibilityOfElementLocated(productNameInput));
    }

    //nhập thông tin cơ bản
    public void enterBasicInformation(String name, String description) {
        WebElement nameElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(productNameInput));

        nameElement.clear();
        nameElement.sendKeys(name);

        WebElement descriptionElement = driver.findElement(descriptionInput);
        descriptionElement.clear();
        descriptionElement.sendKeys(description);
    }

    //chọn danh mục đầu tiên có dữ liệu
    public void selectFirstCategory() {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(categorySelect));

        Select select = new Select(element);

        if (select.getOptions().size() <= 1) {
            throw new IllegalStateException("Không có danh mục để lựa chọn");
        }

        select.selectByIndex(1);
    }

    //chọn thương hiệu đầu tiên có dữ liệu
    public void selectFirstBrand() {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(brandSelect));

        Select select = new Select(element);

        if (select.getOptions().size() <= 1) {
            throw new IllegalStateException("Không có thương hiệu để lựa chọn");
        }

        select.selectByIndex(1);
    }

    //lấy ID danh mục được chọn
    public String getSelectedCategoryId() {
        return new Select(driver.findElement(categorySelect))
                .getFirstSelectedOption()
                .getAttribute("value");
    }

    //lấy ID thương hiệu được chọn
    public String getSelectedBrandId() {
        return new Select(driver.findElement(brandSelect))
                .getFirstSelectedOption()
                .getAttribute("value");
    }

    //nhập thông tin biến thể đầu tiên
    public void enterFirstVariant(String weight, String price, String originalPrice, String unitCost,
            String stockQuantity, String minStock) {
        enterText(variantWeight, weight);
        enterText(variantPrice, price);
        enterText(variantOriginalPrice, originalPrice);
        enterText(variantUnitCost, unitCost);
        enterText(variantStockQuantity, stockQuantity);
        enterText(variantMinStock, minStock);
    }

    private void enterText(By locator, String value) {
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();
        element.sendKeys(value);
    }

    //lưu sản phẩm
    public void clickSaveProduct() {
        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(saveButton));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollTo(0, 0);");
        wait.until(ExpectedConditions.elementToBeClickable(btn)).click();
    }

    //lấy thông báo lỗi
    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText().trim();
    }

    // kiểm tra đã chuyển về trang quản lý sản phẩm
    public boolean isRedirectedToProductList() {
        return wait.until(d -> {
            if (!d.findElements(errorMessage).isEmpty() && d.findElement(errorMessage).isDisplayed()) {
                throw new AssertionError("Tạo sản phẩm thất bại: "
                        + d.findElement(errorMessage).getText().trim());
            }
            String url = d.getCurrentUrl();
            return url.contains("/admin/products") && !url.contains("/create");
        });
    }
    //kiểm tra vẫn ở trang thêm sản phẩm
    public boolean isCreateProductPageDisplayed() {
        return driver.getCurrentUrl().contains("/admin/products/create");
    }

    //kiểm tra biểu mẫu có hợp lệ hay không
    public boolean isFormValid() {
        return (Boolean) ((org.openqa.selenium.JavascriptExecutor) driver)
                .executeScript("return document.getElementById('productCreateForm').checkValidity();");
    }
}
