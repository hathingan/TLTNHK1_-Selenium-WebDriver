
package com.hathingan.pages.admin.admin_product_category_brand.category;

import com.hathingan.utils.ConfigReader;

import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AdminCategoryPage {

    private WebDriver driver;
    private WebDriverWait wait;

    public AdminCategoryPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // locators danh mục
    private By categoryRows = By.cssSelector("#categoryRows tr");
    private By categoryTable = By.id("categoryRows");

    private By categoryNewButton = By.cssSelector(
            "section[data-module='category'] button[data-action='category-new']");

    private By categoryEditor = By.id("categoryEditor");
    private By categoryName = By.id("categoryName");
    private By categorySlug = By.id("categorySlug");
    private By categoryParent = By.id("categoryParent");
    private By categoryIcon = By.id("categoryIcon");

    private By categoryForm = By.id("categoryForm");

    private By categorySaveButton = By.cssSelector("button[form='categoryForm'][type='submit']");

    private By categoryCancelButton = By.cssSelector("button[data-action='category-cancel']");

    private By editButton = By.cssSelector(".row-btn-edit");
    private By deleteButton = By.cssSelector(".row-btn-delete");

    // locators tìm kiếm
    private By categorySearch = By.id("categorySearch");
    private By categorySearchEmpty = By.id("categorySearchEmpty");


    public void openCategoryList() {

        driver.get(ConfigReader.get("baseUrl")
                        + ConfigReader.get("adminCategoriesPath"));

        wait.until(ExpectedConditions.visibilityOfElementLocated(categoryTable));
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

    public boolean isCategoryListDisplayed() {

        return wait.until(
                ExpectedConditions.visibilityOfElementLocated(categoryTable)).isDisplayed();
    }

    // lấy tổng số dòng trong bảng đang hiẻn thị
    public int getCategoryCount() {

        return driver.findElements(categoryRows).size();
    }

    // đếm số dòng đang hiển thị sau khi tìm kiếm
    public int getVisibleCategoryCount() {

        return wait.until(d -> {

            try {

                int count = 0;

                for (WebElement row : d.findElements(categoryRows)) {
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

    // kiểm tra danh mục có đang hiển thị hay không
    public boolean isCategoryDisplayed(String name) {

        for (int attempt = 1; attempt <= 3; attempt++) {

            try {

                List<WebElement> rows = driver.findElements(categoryRows);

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

    // chờ danh mục xuất hiện sau khi thêm hoặc cập nhật lại
    public boolean waitForCategoryDisplayed(String name) {
        return wait.withMessage("Không tìm thấy danh mục: " + name)
                .until(d -> {

            try {

                List<WebElement> rows = d.findElements(categoryRows);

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

    // chờ danh mục không hiển thị
    public boolean waitForCategoryNotDisplayed(String name) {

        return wait.until(d -> {

            try {

                List<WebElement> rows = d.findElements(categoryRows);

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

    // lấy nội dung dòng chứa danh mục
    public String getCategoryRowText(String name) {

        return wait.until(d -> {

            try {

                List<WebElement> rows = d.findElements(categoryRows);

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

    // lấy tên danh mục đầu tiên đang hiển thị
    public String getFirstCategoryName() {

        return wait.until(d -> {

            try {

                for (WebElement row : d.findElements(categoryRows)) {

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

    // lấy nội dung dòng đầu tiên đang hiển thị trong bảng
    public String getFirstVisibleCategoryRowText() {

        return wait.until(d -> {

            try {

                for (WebElement row : d.findElements(categoryRows)) {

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

    public void clickAddCategory() {

        click(categoryNewButton);
        wait.until(ExpectedConditions.visibilityOfElementLocated(categoryEditor));
    }

    public void enterCategoryInformation(String name, String slug, String parent, String icon) {

        enterText(categoryName, name);
        enterText(categorySlug, slug);
        enterText(categoryParent, parent);
        enterText(categoryIcon, icon);
    }

    public void enterCategoryName(String name) {

        enterText(categoryName, name);
    }

    public String getCategorySlug() {

        return wait.until(ExpectedConditions.visibilityOfElementLocated(categorySlug)).getAttribute("value");
    }

    public void clickSaveCategory() {
        click(categorySaveButton);
    }

    public void clickCancelCategory() {

        click(categoryCancelButton);
    }

    // kiểm tra dữ liệu trong form có hợp lệ theo thuộc tính HTML required hay không
    public boolean isCategoryFormValid() {

        wait.until(ExpectedConditions.presenceOfElementLocated(categoryForm));

        return (Boolean) ((JavascriptExecutor) driver).executeScript(
                "return document.getElementById('categoryForm').checkValidity();");
    }

    // kiểm tra form thêm hoặc sửa đang bị ẩn
    private boolean isEditorHidden() {

        for (int attempt = 1; attempt <= 3; attempt++) {

            try {

                List<WebElement> editors = driver.findElements(categoryEditor);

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

    public boolean isCategoryEditorHidden() {
        return isEditorHidden();
    }

    // tìm đúng dòng danh mục rồi thực hiện thao tác
    private void clickCategoryAction(String name, By actionLocator) {

        wait.until(d -> {

            try {

                List<WebElement> rows = d.findElements(categoryRows);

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

    public void editCategory(String oldName, String newName, String slug, String parent, String icon) {

        clickCategoryAction(oldName, editButton);
        wait.until(ExpectedConditions.visibilityOfElementLocated(categoryEditor));

        enterCategoryInformation(newName, slug, parent, icon);

        clickSaveCategory();
    }

    public void editCategoryWithoutSaving(String oldName, String newName, String slug, String parent, String icon) {

        clickCategoryAction(oldName, editButton);

        wait.until(ExpectedConditions.visibilityOfElementLocated(categoryEditor));

        enterCategoryInformation(newName, slug, parent, icon);
    }

    public void deleteCategory(String name, boolean accept) {

        clickCategoryAction(name, deleteButton);

        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        if (accept) {

            alert.accept();

            waitForCategoryNotDisplayed(name);

        } else {

            alert.dismiss();
        }
    }

    public void searchCategory(String keyword) {

        enterText(categorySearch, keyword);
    }

    public void clearCategorySearch() {

        enterText(categorySearch, "");
    }

    public boolean isCategorySearchEmptyDisplayed() {

        return driver.findElement(categorySearchEmpty).isDisplayed();
    }
}
