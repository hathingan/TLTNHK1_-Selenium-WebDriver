package com.hathingan.pages.admin.admin_product_category_brand.product;

import com.hathingan.utils.ConfigReader;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class AdminProductPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // tiêu đề trang
    private By titlePage = By.cssSelector(".products-page .topbar-title h1");

    // bảng danh sách sản phẩm
    private By productTable = By.cssSelector(".table-wrap table");

    // danh sách các dòng sản phẩm
    private By productRows = By.cssSelector(".table-wrap tbody tr");

    // tên sản phẩm
    private By productName = By.cssSelector(".product-name");

    // mã sản phẩm
    private By productSKU = By.cssSelector(".product-sku");

    // giá sản phẩm
    private By productPrice = By.cssSelector(".price-text");

    // thương hiệu
    private By productBrand = By.cssSelector(".brand-text");

    // số lượng tồn kho
    private By productStock = By.cssSelector(".stock-text");

    // trạng thái sản phẩm
    private By productStatus = By.cssSelector(".table-wrap tbody .badge");

    // ô nhập từ khóa tìm kiếm sản phẩm
    private By searchInput = By.name("q");

    // danh sách chọn danh mục
    private By categorySelect = By.cssSelector(".products-filter-bar select[name='categoryId']");

    // nút tìm kiếm
    private By searchButton = By.cssSelector(".products-filter-bar button.btn-search");

    // danh sách chọn trạng thái sản phẩm
    private By statusSelect = By.cssSelector(".products-filter-bar select[name='status']");

    // thông báo khi không có sản phẩm
    private By emptyProductMessage = By.cssSelector(".table-wrap tbody td[colspan='6']");

    // nút thêm sản phẩm
    private By addProductButton = By.cssSelector(".products-page a.btn-danger[href*='/admin/products/create']");

    // các loại badge trạng thái
    private By inStockBadge = By.cssSelector(".badge-in-stock");
    private By lowStockBadge = By.cssSelector(".badge-low-stock");
    private By outStockBadge = By.cssSelector(".badge-out-stock");

    private By deleteForm = By.cssSelector("form[action*='/admin/products/delete']");

    // nút xóa sản phẩm
    private By deleteButton = By.cssSelector("button.btn-delete");

    public AdminProductPage(WebDriver driver) {
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    public void openAdminProductsPage() {
        String url = ConfigReader.getUrl("adminProductsPath");
        driver.get(url);
        wait.until(ExpectedConditions.visibilityOfElementLocated(productTable));
    }

    // Hàm hỗ trợ chờ trang / bảng tải lại hoàn tất sau khi submit tìm kiếm hoặc lọc
    private void waitForTableReload(WebElement oldTable) {
        try {
            wait.until(ExpectedConditions.stalenessOf(oldTable));
        } catch (TimeoutException ignored) {
            // Phòng trường hợp trang cập nhật nhanh hoặc không reload toàn bộ bảng
        }
        wait.until(ExpectedConditions.visibilityOfElementLocated(productTable));
        wait.until(webDriver -> ((JavascriptExecutor) webDriver)
                .executeScript("return document.readyState").equals("complete"));
    }

    // lấy tiêu đề trang
    public String getTitlePage() {
        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(titlePage)).getText();
    }

    // kiểm tra bảng sản phẩm có hiển thị
    public boolean isProductTableDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(productTable)).isDisplayed();
    }

    // lấy danh sách sản phẩm (có xử lý chống StaleElementReferenceException khi DOM đang cập nhật)
    public List<WebElement> getProductRows() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(productTable));
        for (int attempt = 0; attempt < 2; attempt++) {
            try {
                List<WebElement> rows = driver.findElements(productRows);
                List<WebElement> result = new ArrayList<>();

                for (WebElement row : rows) {
                    if (!row.findElements(productName).isEmpty()) {
                        result.add(row);
                    }
                }
                return result;
            } catch (StaleElementReferenceException e) {
                if (attempt == 1) {
                    throw e;
                }
            }
        }
        return new ArrayList<>();
    }

    // lấy số lượng sản phẩm đang hiển thị
    public int getProductCount() {
        return getProductRows().size();
    }

    // kiểm tra thông tin của từng sản phẩm
    public boolean isProductInfoDisplayed() {
        int count = getProductCount();

        if (count == 0) {
            return false;
        }

        for (int i = 0; i < count; i++) {
            WebElement name = driver.findElements(productName).get(i);
            WebElement sku = driver.findElements(productSKU).get(i);
            WebElement price = driver.findElements(productPrice).get(i);
            WebElement brand = driver.findElements(productBrand).get(i);
            WebElement stock = driver.findElements(productStock).get(i);

            if (name.getText().trim().isEmpty()
                    || sku.getText().trim().isEmpty()
                    || price.getText().trim().isEmpty()
                    || brand.getText().trim().isEmpty()
                    || stock.getText().trim().isEmpty()) {
                return false;
            }
        }

        return true;
    }

    // kiểm tra trạng thái sản phẩm được hiển thị
    public boolean isProductStatusDisplayed() {
        int count = getProductCount();

        if (count == 0) {
            return false;
        }
        return driver.findElements(productStatus).size() == count;
    }

    // nhập tên sản phẩm cần tìm
    public void searchProduct(String keyword) {
        WebElement oldTable = wait.until(ExpectedConditions.visibilityOfElementLocated(productTable));
        WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));

        search.clear();
        search.sendKeys(keyword);
        search.sendKeys(Keys.ENTER);

        waitForTableReload(oldTable);
    }

    // kiểm tra tên các sản phẩm có chứa từ khóa tìm kiếm
    public boolean isProductNameContainsKeyword(String keyword) {
        List<WebElement> rows = getProductRows();
        if (rows.isEmpty()) {
            return false;
        }

        for (WebElement row : rows) {
            String productNameText = row.findElement(
                    By.cssSelector(".product-name")).getText().trim();

            if (!productNameText.toLowerCase().contains(keyword.toLowerCase())) {
                return false;
            }
        }

        return true;
    }

    // chọn danh mục và nhấn nút tìm kiếm
    public void filterProductByCategory(String categoryId) {
        WebElement oldTable = wait.until(ExpectedConditions.visibilityOfElementLocated(productTable));
        WebElement category = wait.until(ExpectedConditions.visibilityOfElementLocated(categorySelect));

        Select select = new Select(category);
        select.selectByValue(categoryId);

        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
        waitForTableReload(oldTable);
    }

    // lấy id danh mục được chọn
    public String getSelectedCategoryId() {
        for (int attempt = 0; attempt < 2; attempt++) {
            try {
                WebElement category = wait.until(ExpectedConditions.visibilityOfElementLocated(categorySelect));
                return new Select(category)
                        .getFirstSelectedOption()
                        .getAttribute("value");
            } catch (StaleElementReferenceException e) {
                if (attempt == 1) {
                    throw e;
                }
            }
        }
        return "";
    }

    // chọn trạng thái sản phẩm
    public void filterProductByStatus(String status) {
        WebElement oldTable = wait.until(ExpectedConditions.visibilityOfElementLocated(productTable));
        WebElement statusElement = wait.until(ExpectedConditions.visibilityOfElementLocated(statusSelect));

        Select select = new Select(statusElement);
        select.selectByValue(status);

        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
        waitForTableReload(oldTable);
    }

    // lấy trạng thái sản phẩm được chọn
    public String getSelectedStatus() {
        for (int attempt = 0; attempt < 2; attempt++) {
            try {
                WebElement statusElement = wait.until(ExpectedConditions.visibilityOfElementLocated(statusSelect));
                return new Select(statusElement)
                        .getFirstSelectedOption()
                        .getAttribute("value");
            } catch (StaleElementReferenceException e) {
                if (attempt == 1) {
                    throw e;
                }
            }
        }
        return "";
    }

    // kiểm tra thông báo không có sản phẩm
    public boolean isEmptyProductMessageDisplayed() {
        List<WebElement> elements = driver.findElements(emptyProductMessage);

        for (WebElement element : elements) {
            if (element.isDisplayed()
                    && element.getText().trim().equals("Chưa có sản phẩm nào.")) {
                return true;
            }
        }

        return false;
    }

    // kiểm tra tất cả sản phẩm có đúng trạng thái được lọc
    public boolean isAllProductsHaveStatus(String status) {
        String expectedClass;
        switch (status) {
            case "in_stock":
                expectedClass = "badge-in-stock";
                break;
            case "low_stock":
                expectedClass = "badge-low-stock";
                break;
            case "out_stock":
                expectedClass = "badge-out-stock";
                break;
            default:
                return false;
        }

        List<WebElement> rows = getProductRows();

        if (rows.isEmpty()) {
            return false;
        }

        for (WebElement row : rows) {
            WebElement badge = row.findElement(By.cssSelector(".badge"));
            String actualClass = badge.getAttribute("class");

            if (!actualClass.contains(expectedClass)) {
                return false;
            }
        }

        return true;
    }

    // nhấn nút thêm sản phẩm
    public void clickAddProductButton() {
        wait.until(ExpectedConditions.elementToBeClickable(addProductButton)).click();
    }

    // xác định dòng cần xóa theo tên sản phẩm
    private By getDeleteButtonByProductName(String name) {
        return By.xpath(
                "//tr[.//*[contains(@class,'product-name') and normalize-space()='"
                        + name + "']]//button[contains(@class,'btn-delete')]");
    }

    // kiểm tra sản phẩm có tồn tại trong danh sách hay không
    public boolean isProductDisplayed(String name) {
        return !driver.findElements(getProductRowByName(name)).isEmpty();
    }

    // nhấn nút xóa sản phẩm
    public void clickDeleteProduct(String name) {
        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(
                        getDeleteButtonByProductName(name)
                )
        );
        button.click();
    }

    // xác nhận xóa sản phẩm
    public void confirmDeleteProduct() {
        wait.until(ExpectedConditions.alertIsPresent());

        Alert alert = driver.switchTo().alert();
        alert.accept();
    }

    private By getProductRowByName(String name) {
        return By.xpath(
                "//tr[.//*[contains(@class,'product-name') and normalize-space()='"
                        + name + "']]");
    }

    // Lấy locator nút sửa theo tên sản phẩm
    private By getEditButtonByProductName(String name) {
        return By.xpath(
                "//tr[.//*[contains(@class,'product-name') and normalize-space()='"
                        + name
                        + "']]//a[contains(@class,'btn-edit')]"
        );
    }

    // Nhấn nút sửa sản phẩm
    public void clickEditProduct(String name) {
        WebElement button = wait.until(
                ExpectedConditions.elementToBeClickable(
                        getEditButtonByProductName(name)
                )
        );
        button.click();
    }
}