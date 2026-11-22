package com.hathingan.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SearchPage {

    private By searchInput = By.id("headerSearchInput");
    private By searchButton = By.cssSelector("button.search-btn");
    private By searchSuggestBox = By.id("headerSearchSuggest");
    private By searchSuggestionItems = By.cssSelector("#headerSearchSuggest a.header-search-item");
    private By noSearchResult = By.cssSelector("#headerSearchSuggest li.header-search-empty");
    private By viewAllResults = By.cssSelector("#headerSearchSuggest a.header-search-view-all");
    //danh mục
    private By categoryLinks = By.cssSelector(".category-menu a.cat-item");

    //thông báo không tìm thấy sản phẩm
    private By noProductsMessage = By.cssSelector(".pl-empty p");

    //thương hiệu
    private By brandLinks = By.cssSelector(".top-brands a.brand-item-link");

    //breadcrumb ở trang sản phẩm
    private By breadcrumb = By.cssSelector(".breadcrumb");

    private WebDriver driver ;

    private WebDriverWait wait;

    public SearchPage(WebDriver driver){
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }
    // nhập từ khóa
    public void enterSearchKey(String keyword){
        driver.findElement(searchInput).clear();
        driver.findElement(searchInput).sendKeys(keyword);
    }

    //nhấn nút tìm kiếm
    public void clickSearch(){
        driver.findElement(searchButton).click();
    }

    //lấy danh sách gợi ý
    public List<WebElement> getSearchSuggestions() {
        return driver.findElements(searchSuggestionItems);
    }
    // Kiểm tra có sản phẩm gợi ý hay không
    public boolean hasSearchSuggestions() {
        return !getSearchSuggestions().isEmpty();
    }

    // Chờ sản phẩm gợi ý xuất hiện
    public void waitForSearchSuggestions() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        searchSuggestionItems));
    }
    // chờ thông báo không có sản phẩm
    public void waitForNoSearchResult() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(
                        noSearchResult));
    }

    // kiểm tra thông báo không có kết quả
    public boolean isNoSearchResult() {
        return !driver.findElements(noSearchResult).isEmpty();
    }

    // lấy nội dung thông báo không có kết quả
    public String getNoSearchResultMessage() {
        return driver.findElement(noSearchResult).getText();
    }

    // chờ danh sách gợi ý
    public void waitForSuggestionsHidden() {
        wait.until(ExpectedConditions.invisibilityOfElementLocated(
                        searchSuggestBox));
    }

    // kiểm tra vùng gợi ý có đang hiển thị hay không
    public boolean isSuggestionBoxDisplayed() {
        return driver.findElement(searchSuggestBox).isDisplayed();
    }

    // nhấn "Xem tất car sản phẩm"
    public void clickViewAllResults() {
        wait.until(ExpectedConditions.elementToBeClickable(viewAllResults)).click();
    }

    // chờ chuyển sang trang kết quả tìm kiếm
    public void waitForSearchResultPage() {
        wait.until(
                ExpectedConditions.urlContains("/san-pham?q=")
        );
    }

    // kiểm tra đã chuyển sang trang kết quả tìm kiếm hay chưa
    public boolean isSearchResultPageDisplayed() {
        return driver.getCurrentUrl().contains("/san-pham?q=");
    }

    //chọn danh mục theo tên
    public void clickCategory(String categoryName) {
        By category = By.xpath(
                "//div[contains(@class,'category-menu')]//a[contains(@class,'cat-item')]" +
                        "[normalize-space(.)='" + categoryName + "']");

        wait.until(ExpectedConditions.elementToBeClickable(category)).click();
    }

    //chờ chuyển đến trang danh mục
    public void waitForCategoryPage() {
        wait.until(ExpectedConditions.urlContains("category?slug="));
    }

    //lấy tên breadcrumb
    public String getBreadcrumbText() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(breadcrumb)).getText();
    }

    //lấy tên thương hiệu đầu tiên từ thuộc tính title
    public String getFirstBrandName() {
        WebElement brand = wait.until(ExpectedConditions.visibilityOfElementLocated(
                        brandLinks));
        return brand.getAttribute("title");
    }

    // chọn thương hiệu theo tên
    public void clickBrand(String brandName) {
        By brand = By.xpath(
                "//div[contains(@class,'top-brands')]//a[@title='" + brandName + "']");

        wait.until(ExpectedConditions.elementToBeClickable(brand)).click();
    }
    //chờ chuyển đến trang thương hiệu
    public void waitForBrandPage() {
        wait.until(ExpectedConditions.urlContains("brand?slug="));
    }

    public void waitForNoProducts() {
        wait.until(ExpectedConditions.visibilityOfElementLocated(noProductsMessage));
    }

    //lấy nội dung thông báo không tìm thấy sản phẩm
    public String getNoProductsMessage() {
        return driver.findElement(noProductsMessage).getText();
    }

    //kiểm tra thông báo không tìm thấy sản phẩm
    public boolean isNoProductsDisplayed() {
        return !driver.findElements(noProductsMessage).isEmpty()
                && driver.findElement(noProductsMessage).isDisplayed();
    }
    //lấy URL hiện tại
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}
