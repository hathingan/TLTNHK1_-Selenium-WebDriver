package com.hathingan.pages.admin.admin_user;

import com.hathingan.utils.ConfigReader;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class AdminCustomerPage {

    private WebDriver driver;
    private WebDriverWait wait;

    //tiêu đề trang
    private By titlePage = By.cssSelector(".customer-page .topbar-title h1");

    //bảng danh sách
    private By customerTable = By.cssSelector(".customer-page .panel .table-wrap table");

    //tiêu đề các cột
    private By tableHeaders = By.cssSelector(".customer-page .panel .table-wrap table thead th");

    //các dòng danh sách khách hàng
    private By customerRows = By.cssSelector(".customer-page .panel .table-wrap table tbody tr");

    //tên khách hàng
    private By customerName = By.cssSelector(".product-name");

    // Email khách hàng
    private By customerEmail = By.cssSelector(".product-sku");

    // trạng thái tài khoản
    private By accountStatusBadge = By.cssSelector(".badge-active, .badge-locked");

    //ô tìm kiếm
    private By searchInput = By.cssSelector("form.customer-filter-bar input[name='search']");

    //nút tìm kiếm
    private By searchButton = By.cssSelector("form.customer-filter-bar button.btn-search");

    // dropdown lọc trạng thái khách hàng
    private By statusFilter = By.cssSelector("form.customer-filter-bar select[name='status']");

    // nút tìm kiếm và lọc
    private By filterButton = By.cssSelector("form.customer-filter-bar button.btn-search");

    //nút thêm khách hàng
    private By addCustomerButton = By.cssSelector(".customer-page .actions button.btn-danger");

    //modal thêm khách hàng
    private By addCustomerModal = By.id("addCustomerModal");

    //các trường nhập thông tin
    private By customerNameInput = By.cssSelector("#addCustomerModal input[name='fullName']");
    private By customerEmailInput = By.cssSelector("#addCustomerModal input[name='email']");
    private By customerPhoneInput = By.cssSelector("#addCustomerModal input[name='phone']");
    private By customerAddressInput = By.cssSelector("#addCustomerModal input[name='address']");

    //nút khởi tạo tài khoản
    private By submitAddCustomerButton = By.cssSelector("#addCustomerModal button.btn-modal-submit");

    //thông báo thêm khách hàng thành công
    private By addCustomerSuccessMessage = By.cssSelector(".customer-page .alert.alert-success");

    //thông báo email đã tồn tại
    private By addCustomerErrorMessage = By.cssSelector(".customer-page .alert.alert-danger");



    public AdminCustomerPage(WebDriver driver){
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    //mỏ trang quản lý khách hàng
    public void openAdminCustomer(){
        String url = ConfigReader.getUrl("adminCustomerPath")
                + ConfigReader.get("adminCustomerQuery");

        driver.get(url);
    }

    //chờ trang khách hàng hiển thị
    public void waitForAdminCustomer(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(titlePage));
        wait.until(ExpectedConditions.visibilityOfElementLocated(customerTable));
    }

    //kiểm tra bảng danh sách được hiển thị
    public boolean isTableDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(customerTable)).isDisplayed();
    }

    //lấy tiêu đề trang
    public String getTitle(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(titlePage)).getText().trim();
    }

    //lấy tên các tiêu đề cột
    public List<String> getHeaders(){
        //chờ tiêu đề cột được hiển thị
        wait.until(ExpectedConditions.visibilityOfElementLocated(tableHeaders));

        //tìm các tiêu đề cột
        List<WebElement> elements = driver.findElements(tableHeaders);
        List<String>headers = new ArrayList<>();
        for(WebElement element : elements){
            headers.add(element.getText().replaceAll("\\s+"," "));
        }
        return headers;

    }

    //lấy thông báo lỗi
    public String getAddCustomerErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(addCustomerErrorMessage))
                .getText().trim();
    }

    //lấy các dòng dữ liệu khách hàng
    public List<WebElement>getCustomerRows(WebDriver driver){
        wait.until(ExpectedConditions.visibilityOfElementLocated(customerRows));
        List<WebElement> rows = driver.findElements(customerRows);

        List<WebElement>dataRows = new ArrayList<>();

        for(WebElement row : rows){
            List<WebElement> cells = row.findElements(By.cssSelector("td"));

            //
            if(cells.size()==6){
                dataRows.add(row);
            }
        }
        return dataRows;

    }

    //lấy số lượng khách hàng hiển thị
    public int getCustomerCount(){
        return wait.until(d -> {
            try {
                return getCustomerRows(d).size();
            } catch (StaleElementReferenceException e) {
                return null;
            }
        });
    }

    //lấy thông tin khách hàng theo vị trí dòng
    public List<String> getCustomerInfo(int rowIndex) {
        return wait.until(d -> {
            try {
                List<WebElement> rows =
                        getCustomerRows(d);

                if (rowIndex < 0 || rowIndex >= rows.size()) {
                    throw new IndexOutOfBoundsException(
                            "Dòng khách hàng không hợp lệ: " + rowIndex
                    );
                }

                WebElement row = rows.get(rowIndex);

                List<WebElement> cells =
                        row.findElements(By.cssSelector("td"));

                String name = row.findElement(customerName)
                        .getText().trim();

                String email = row.findElement(customerEmail)
                        .getText().trim();

                String registerDate = cells.get(1)
                        .getText().trim();

                String address = cells.get(2)
                        .getText().trim();

                String phone = cells.get(3)
                        .getText().trim();

                String status = cells.get(4)
                        .findElement(accountStatusBadge)
                        .getText().trim();

                return List.of(
                        name,
                        email,
                        registerDate,
                        address,
                        phone,
                        status
                );

            } catch (StaleElementReferenceException e) {
                return null;
            }
        });
    }

    //tìm kiếm khách hàng theo từ khóa
    public void searchCustomer(String keyword) {

        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(searchInput)
        );

        String previousUrl = driver.getCurrentUrl();

        input.clear();
        input.sendKeys(keyword);

        //nhấn nút tìm kiếm
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();

        //chờ tải lại trang
        wait.until(d -> !d.getCurrentUrl().equals(previousUrl));
        waitForAdminCustomer();
    }

    //kiểm tra có khách hàng chứa từ khóa
    public boolean hasCustomerMatching(String keyword, int fieldIndex) {
        int customerCount = getCustomerCount();
        for (int i = 0; i < customerCount; i++) {

            List<String> customerInfo = getCustomerInfo(i);

            String actualValue = customerInfo.get(fieldIndex);

            if (actualValue.toLowerCase()
                    .contains(keyword.trim().toLowerCase())) {
                return true;
            }
        }

        return false;
    }

    // lọc khách hàng theo trạng thái tài khoản
    public void filterCustomerByStatus(String status) {

        //lấy bảng hiện tại để theo dõi việc tải lại trang
        WebElement oldTable = wait.until(ExpectedConditions.visibilityOfElementLocated(customerTable));

        // chọn trạng thái cần lọc
        WebElement dropdown = wait.until(ExpectedConditions.elementToBeClickable(statusFilter));

        Select select = new Select(dropdown);
        select.selectByValue(status);

        // nhấn nút tìm kiếm
        wait.until(ExpectedConditions.elementToBeClickable(filterButton)).click();

        // chờ bảng cũ được thay thế sau khi gửi form GET
        wait.until(ExpectedConditions.stalenessOf(oldTable));

        // chờ trang khách hàng hiển thị lại
        waitForAdminCustomer();
    }

    //mở modal thêm khách hàng
    public void clickAddCustomerButton() {
        wait.until(ExpectedConditions.elementToBeClickable(addCustomerButton)).click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(addCustomerModal));
    }

    //nhập thông tin khách hàng
    public void enterNewCustomerInfo(String name, String email, String phone, String address) {

        driver.findElement(customerNameInput).clear();
        driver.findElement(customerNameInput).sendKeys(name);

        driver.findElement(customerEmailInput).clear();
        driver.findElement(customerEmailInput).sendKeys(email);

        driver.findElement(customerPhoneInput).clear();
        driver.findElement(customerPhoneInput).sendKeys(phone);

        driver.findElement(customerAddressInput).clear();
        driver.findElement(customerAddressInput).sendKeys(address);
    }

    //gửi form thêm khách hàng
    public void submitAddCustomerForm() {
        wait.until(ExpectedConditions.elementToBeClickable(submitAddCustomerButton)).click();

        // chờ thêm thành công hoặc email đã tồn tại
        wait.until(driver -> driver.getCurrentUrl().contains("success=added")
                        || driver.getCurrentUrl().contains("error=email_exists")
        );
    }

    //lấy thông báo thêm thành công
    public String getAddCustomerSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(
                addCustomerSuccessMessage)).getText().trim();
    }

    //nhấn gửi form nhưng không chờ chuyển hướng
    public void clickSubmitAddCustomerFormButton() {
        wait.until(ExpectedConditions.elementToBeClickable(
                submitAddCustomerButton
        )).click();
    }

    //kiểm tra email có sai định dạng hay không
    public boolean isCustomerEmailFormatInvalid() {
        WebElement emailInput = driver.findElement(customerEmailInput);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        return (Boolean) js.executeScript(
                "return arguments[0].validity.typeMismatch;",
                emailInput
        );
    }

    //kiểm tra modal vẫn hiển thị
    public boolean isAddCustomerModalDisplayed() {
        return driver.findElement(addCustomerModal).isDisplayed();
    }

    //kiểm tra trường nhập dữ liệu bắt buộc bị bỏ trống
    private boolean isRequiredFieldEmpty(By locator) {

        WebElement element = driver.findElement(locator);

        JavascriptExecutor js = (JavascriptExecutor) driver;

        return (Boolean) js.executeScript(
                "return arguments[0].validity.valueMissing;",
                element
        );
    }

    //kiểm tra họ tên bị bỏ trống
    public boolean isCustomerNameEmpty() {
        return isRequiredFieldEmpty(customerNameInput);
    }

    // kiểm tra email bị bỏ trống
    public boolean isCustomerEmailEmpty() {
        return isRequiredFieldEmpty(customerEmailInput);
    }

    //khóa hoặc mở khóa tài khoản khách hàng
    public void changeCustomerLockStatus(String email, String action) {
        By actionButton;
        if ("lock".equals(action)) {
            actionButton = By.cssSelector("button.btn-lock");
        } else if ("unlock".equals(action)) {
            actionButton = By.cssSelector("button.btn-unlock");
        } else {
            throw new IllegalArgumentException(
                    "Thao tác không hợp lệ: " + action
            );
        }

        // tìm dòng khách hàng theo email
        WebElement customerRow = wait.until(d -> {
            try {
                List<WebElement> rows = getCustomerRows(d);

                for (WebElement row : rows) {
                    String actualEmail = row.findElement(customerEmail)
                            .getText()
                            .trim();

                    if (actualEmail.equalsIgnoreCase(email)) {
                        return row;
                    }
                }

                return null;

            } catch (StaleElementReferenceException e) {
                return null;
            }
        });

        //nhấn nút
        WebElement button = customerRow.findElement(actionButton);

        wait.until(ExpectedConditions.elementToBeClickable(button)).click();

        // chờ hộp thoại xác nhận
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());

        //xác nhận
        alert.accept();
    }



}

