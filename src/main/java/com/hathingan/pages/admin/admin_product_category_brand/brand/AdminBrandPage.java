
package com.hathingan.pages.admin.admin_product_category_brand.brand;

import com.hathingan.utils.ConfigReader;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AdminBrandPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public AdminBrandPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // locators thương hiệu
    private By brandRows = By.cssSelector("#brandRows tr");
    private By brandTable = By.id("brandRows");
    private By brandNewButton = By.cssSelector("section[data-module='brand'] button[data-action='brand-new']");

    private By brandEditor = By.id("brandEditor");
    private By brandName = By.id("brandName");
    private By brandSlug = By.id("brandSlug");
    private By brandLogo = By.id("brandLogo");
    private By brandOrigin = By.id("brandOrigin");

    private By brandForm = By.id("brandForm");

    private By brandSaveButton = By.cssSelector("button[form='brandForm'][type='submit']");

    private By brandCancelButton = By.cssSelector("button[data-action='brand-cancel']");

    private By editButton = By.cssSelector(".row-btn-edit");
    private By deleteButton = By.cssSelector(".row-btn-delete");

    // locators tìm kiếm
    private By brandSearch = By.id("brandSearch");
    private By brandSearchEmpty = By.id("brandSearchEmpty");


    public void openBrandList() {

        driver.get(ConfigReader.get("baseUrl")
                        + ConfigReader.get("adminCategoriesPath"));

        wait.until(ExpectedConditions.visibilityOfElementLocated(brandTable));
    }

    private void click(By locator) {

        wait.until(ExpectedConditions.elementToBeClickable(locator)).click();
    }

    private void enterText(By locator, String value) {

        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(locator));
        element.clear();

        if (value != null) {
            element.sendKeys(value);
        }
    }


    // brand list

    public boolean isBrandListDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(brandTable)
        ).isDisplayed();
    }

    // lấy tổng số thương hiệu trong bảng
    public int getBrandCount() {
        return driver.findElements(brandRows).size();
    }

    // lấy số thương hiệu đang hiển thị sau khi tìm kiếm
    public int getVisibleBrandCount() {
        return wait.until(d -> {

            try {

                int count = 0;

                for (WebElement row : d.findElements(brandRows)) {
                    if (row.isDisplayed()) {
                        count++;
                    }
                }

                return count;

            } catch (StaleElementReferenceException e) {
                return null;
            }
        });
    }

    // kiểm tra thương hiệu có đang hiển thị hay không
    public boolean isBrandDisplayed(String name) {

        for (int attempt = 1; attempt <= 3; attempt++) {

            try {

                List<WebElement> rows = driver.findElements(brandRows);

                for (WebElement row : rows) {

                    if (row.isDisplayed()
                            && row.getText().contains(name)) {

                        return true;
                    }
                }

                return false;

            } catch (StaleElementReferenceException e) {

                if (attempt == 3) {
                    throw e;
                }
            }
        }

        return false;
    }

    // chờ thương hiệu xuất hiện sau khi thêm hoặc cập nhật
    public boolean waitForBrandDisplayed(String name) {

        return wait.until(d -> {

            try {

                List<WebElement> rows = d.findElements(brandRows);

                for (WebElement row : rows) {

                    if (row.isDisplayed()
                            && row.getText().contains(name)) {

                        return true;
                    }
                }

                return false;

            } catch (StaleElementReferenceException e) {
                return false;
            }
        });
    }

    // chờ thương hiệu biến mất khỏi danh sách
    public boolean waitForBrandNotDisplayed(String name) {

        return wait.until(d -> {

            try {

                List<WebElement> rows = d.findElements(brandRows);

                for (WebElement row : rows) {

                    if (row.isDisplayed()
                            && row.getText().contains(name)) {

                        return false;
                    }
                }

                return true;

            } catch (StaleElementReferenceException e) {
                return false;
            }
        });
    }

    // lấy nội dung dòng chứa thương hiệu
    public String getBrandRowText(String name) {

        return wait.until(d -> {

            try {

                List<WebElement> rows = d.findElements(brandRows);

                for (WebElement row : rows) {

                    if (row.isDisplayed()
                            && row.getText().contains(name)) {

                        return row.getText();
                    }
                }

                return null;

            } catch (StaleElementReferenceException e) {
                return null;
            }
        });
    }

    // lấy tên thương hiệu đầu tiên đang hiển thị
    public String getFirstBrandName() {

        return wait.until(d -> {

            try {

                for (WebElement row : d.findElements(brandRows)) {

                    if (row.isDisplayed()) {

                        List<WebElement> cells =
                                row.findElements(By.tagName("td"));

                        if (cells.size() > 1) {
                            return cells.get(1).getText().trim();
                        }
                    }
                }

                return null;

            } catch (StaleElementReferenceException e) {
                return null;
            }
        });
    }

    // lấy nội dung dòng đầu tiên đang hiển thị
    public String getFirstVisibleBrandRowText() {

        return wait.until(d -> {

            try {

                for (WebElement row : d.findElements(brandRows)) {

                    if (row.isDisplayed()) {
                        return row.getText();
                    }
                }

                return null;

            } catch (StaleElementReferenceException e) {
                return null;
            }
        });
    }


    //form thêm thương hiệu

    public void clickAddBrand() {

        click(brandNewButton);
        wait.until(ExpectedConditions.visibilityOfElementLocated(brandEditor));
    }

    public void enterBrandInformation(String name, String slug, String logo, String origin) {

        enterText(brandName, name);
        enterText(brandSlug, slug);
        enterText(brandLogo, logo);
        enterText(brandOrigin, origin);
    }

    public void enterBrandName(String name) {

        enterText(brandName, name);
    }

    public String getBrandSlug() {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(brandSlug)).getAttribute("value");
    }

    public void clickSaveBrand() {

        click(brandSaveButton);
    }

    public void clickCancelBrand() {

        click(brandCancelButton);
    }

    // kiểm tra dữ liệu form có hợp lệ theo thuộc tính HTML required
    public boolean isBrandFormValid() {

        wait.until(ExpectedConditions.presenceOfElementLocated(brandForm));

        return (Boolean) ((JavascriptExecutor) driver).executeScript(
                "return document.getElementById('brandForm').checkValidity();");
    }

    // kiểm tra form thêm/sửa đang bị ẩn
    private boolean isEditorHidden() {

        for (int attempt = 1; attempt <= 3; attempt++) {

            try {

                List<WebElement> editors = driver.findElements(brandEditor);

                if (editors.isEmpty()) {
                    return true;
                }

                WebElement editor = editors.get(0);

                String className = editor.getAttribute("class");

                return !editor.isDisplayed()
                        || (className != null
                        && className.contains("is-hidden"));

            } catch (StaleElementReferenceException e) {

                if (attempt == 3) {
                    throw e;
                }
            }
        }

        return false;
    }

    public boolean isBrandEditorHidden() {
        return isEditorHidden();
    }


    // tìm đúng dòng thương hiệu rồi thực hiện thao tác
    private void clickBrandAction(String name, By actionLocator) {

        wait.until(d -> {

            try {

                List<WebElement> rows = d.findElements(brandRows);

                for (WebElement row : rows) {

                    if (row.isDisplayed()
                            && row.getText().contains(name)) {

                        WebElement actionButton =
                                row.findElement(actionLocator);

                        if (actionButton.isDisplayed()
                                && actionButton.isEnabled()) {

                            actionButton.click();

                            return true;
                        }
                    }
                }

                return false;

            } catch (StaleElementReferenceException e) {
                return false;
            }
        });
    }

    public void editBrand(String oldName, String newName, String slug, String logo, String origin) {

        clickBrandAction(oldName, editButton);

        wait.until(ExpectedConditions.visibilityOfElementLocated(brandEditor));

        enterBrandInformation(newName, slug, logo, origin);
        clickSaveBrand();
    }

    public void editBrandWithoutSaving(String oldName, String newName, String slug, String logo, String origin) {

        clickBrandAction(oldName, editButton);

        wait.until(ExpectedConditions.visibilityOfElementLocated(brandEditor));

        enterBrandInformation(newName, slug, logo, origin);
    }

    public void deleteBrand(String name, boolean accept) {

        clickBrandAction(name, deleteButton);

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        if (accept) {
            alert.accept();
            waitForBrandNotDisplayed(name);

        } else {

            alert.dismiss();
        }
    }

    public void searchBrand(String keyword) {

        enterText(brandSearch, keyword);
    }

    public void clearBrandSearch() {

        enterText(brandSearch, "");
    }

    public boolean isBrandSearchEmptyDisplayed() {

        return driver.findElement(brandSearchEmpty).isDisplayed();
    }
}
