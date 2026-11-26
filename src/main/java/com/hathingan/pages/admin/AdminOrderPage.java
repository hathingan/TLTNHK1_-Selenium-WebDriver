package com.hathingan.pages.admin;

import com.hathingan.utils.ConfigReader;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import static org.openqa.selenium.support.ui.ExpectedConditions.*;

public class AdminOrderPage {

    private WebDriver driver;
    private WebDriverWait wait;
    //tiêu đề trang
    private By titleOrders = By.cssSelector(".orders-page__title");
    //bảng danh sách dữ liệu
    private By orderTable = By.cssSelector(".orders-table");

    //các tiêu đề cột
    private By tableHeaders = By.cssSelector(".orders-table thead th");

    //dữ liệu đơn hàng
    private By ordersTbody = By.id("ordersTbody");

    //các dòng trong bảng
    private By orderRows = By.cssSelector("#ordersTbody > tr");

    //dòng thông báo đang tải
    private By loadingMessageRow = By.cssSelector("#ordersTbody td.empty");

    //vùng thông báo lỗi khi tải danh sách
    private  By errorBox = By.id("errorBox");

    //ô lấy mã đơn
    private By orderCodeCell = By.cssSelector("td:nth-child(1)");

    //ô khách hàng
    private By customerCell = By.cssSelector("td:nth-child(2)");

    //ô ngày đặt
    private By orderDateCell = By.cssSelector("td:nth-child(3)");

    //ô tổng tiền
    private  By totalAmountCell = By.cssSelector("td:nth-child(4)");

    //ô phương thức thanh toán
    private  By paymentMethodCell = By.cssSelector("td:nth-child(5)");

    //ô trạng thái đơn
    private  By orderStatusCell = By.cssSelector("td:nth-child(6)");

    //ô trạng thái thanh toán
    private  By paymentStatusCell = By.cssSelector("td:nth-child(7)");

    //ô tìm kiếm
    private By keywordInput = By.id("keywordInput");

    //nút tìm kiếm
    private By searchButton = By.id("btnSearchOrders");

    //nút hủy đơn
    private By cancelOrderButton = By.cssSelector("button.btn-cancel-order[data-action='delete']");

    //thao tác xác nhận
    private By rowMenuButton = By.cssSelector("button.row-menu-button[data-action='toggle-row-menu']");

    //nút xác nhận
    private By confirmOrderButton = By.cssSelector(
            "button.row-action-menu__item"
                    + "[data-action='transition']"
                    + "[data-next-status='confirmed']");


    public AdminOrderPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    //mở trang danh sách
    public void openOrders(){
        driver.get(ConfigReader.getUrl("adminOrderPath"));
    }

    //lấy tiêu đề
    public String getTitle(){
        return wait.until(visibilityOfElementLocated(titleOrders)).getText().trim();
    }

    //kiểm tra bảng đơn hàng được hiển thị
    public boolean isOrdersTableDisplayed(){
        return wait.until(visibilityOfElementLocated(orderTable)).isDisplayed();
    }

    //chờ tải danh sach
    public void waitForOrdersLoaded() {
        wait.until(driver -> {
            WebElement tbody = driver.findElement(ordersTbody);
            String content = tbody.getText().trim();
            return !content.contains("Đang tải dữ liệu...");
        });

    }

    //lấy danh sách tiêu đề các cột
    public List<String> getHeaders(){
        wait.until(visibilityOfElementLocated(tableHeaders));

        List<WebElement> elements = driver.findElements(tableHeaders);

        List<String>headers = new ArrayList<>();
        for(WebElement element : elements){
            headers.add(element.getText().replaceAll("\\s+", " ")
                    .trim());
        }
        return headers;
    }

    //lấy các dòng đơn hàng theo thực tế
    private List<WebElement> getDataRows() {
        return wait.until(d -> {
            try {
                List<WebElement> rows = d.findElements(orderRows);
                List<WebElement> dataRows = new ArrayList<>();

                for (WebElement row : rows) {
                    List<WebElement> cells = row.findElements(
                            By.cssSelector("td")
                    );

                    boolean isEmptyRow = !row.findElements(
                            By.cssSelector("td.empty")
                    ).isEmpty();

                    if (!isEmptyRow && cells.size() == 8) {
                        dataRows.add(row);
                    }
                }

                return dataRows;

            } catch (StaleElementReferenceException e) {
                return null;
            }
        });

    }

    //lấy số đơn hàng
    public int getOrderRowCount() {
        return getDataRows().size();
    }

    //lấy nội dung một cột theo dòng
    public String getOrderCellText(int rowIndex, int columnIndex) {
        return wait.until(d -> {
            try {
                List<WebElement> rows = getDataRows();

                if (rowIndex < 0 || rowIndex >= rows.size()) {
                    throw new IndexOutOfBoundsException(
                            "Dòng đơn hàng không hợp lệ: " + rowIndex
                    );
                }

                if (columnIndex < 0 || columnIndex >= 7) {
                    throw new IndexOutOfBoundsException(
                            "Cột thông tin không hợp lệ: " + columnIndex
                    );
                }

                List<WebElement> cells = rows.get(rowIndex)
                        .findElements(By.cssSelector("td"));

                return cells.get(columnIndex)
                        .getText()
                        .replaceAll("\\s+", " ")
                        .trim();

            } catch (StaleElementReferenceException e) {

                return null;
            }
        });
    }
    //kiểm tra thông báo lỗi hiển thị
    public boolean isErrorBoxDisplayed(){
        List<WebElement> elements = driver.findElements(errorBox);

        return !elements.isEmpty() && elements.get(0).isDisplayed();
    }


    //lấy nội dung thông báo lỗi
    public String getErrorMessage() {
        if (!isErrorBoxDisplayed()) {
            return "";
        }

        return driver.findElement(errorBox)
                .getText()
                .trim();
    }

    //nhập từ khóa tìm kiếm
    public void enterKeyword(String keyword){
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(keywordInput));
        input.clear();

        if(keyword!=null && !keyword.isEmpty()){
            input.sendKeys(keyword);

        }
    }

    //nhấn nút tìm kiếm và chờ tải
    public void clickSearchButton() {
        List<WebElement> oldRows = driver.findElements(orderRows);
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
        if (!oldRows.isEmpty()) {
            try {
                wait.until(ExpectedConditions.stalenessOf(oldRows.get(0)));
            } catch (TimeoutException ignored) {
            }
        }
        waitForOrdersLoaded();
    }
    //tìm kiếm theo từ khóa
    public void searchOrders(String keyword){
        enterKeyword(keyword);
        clickSearchButton();

    }
    //lấy danh sách mã đơn
    public List<String> getOrderCodes() {
        return getColumnValues(orderCodeCell);
    }

    //lấy danh sách tên khách hàng
    public List<String> getCustomerNames() {
        return getColumnValues(customerCell);
    }

    //lấy danh sách giá trị của một cột trong bảng
    private List<String> getColumnValues(By columnLocator) {
        return wait.until(d -> {
            try {
                List<WebElement> rows = getDataRows();
                List<String> values = new ArrayList<>();

                for (WebElement row : rows) {
                    String value = row.findElement(columnLocator)
                            .getText()
                            .replaceAll("\\s+", " ")
                            .trim();

                    values.add(value);
                }

                return values;

            } catch (StaleElementReferenceException e) {
                return null;
            }
        });
    }

    //lọc đơn hàng theo trạng thái
    public void filterOrderByStatus(String status) {
        List<WebElement> oldRows = driver.findElements(orderRows);
        By statusTab = By.cssSelector(".order-tab[data-status='" + status + "']");
        wait.until(ExpectedConditions.elementToBeClickable(statusTab)).click();
        if (!oldRows.isEmpty()) {
            try {
                wait.until(ExpectedConditions.stalenessOf(oldRows.get(0)));
            } catch (TimeoutException ignored) {
            }
        }
        waitForOrdersLoaded();
    }

    //nhấn nút hủy đơn hàng có mã tương ứng
    public void clickCancelOrder(String orderCode) {
        By cancelButtonLocator = By.xpath(
                "//tbody[@id='ordersTbody']/tr[" +
                        "td[1][normalize-space(.)='" + orderCode.trim() + "']" +
                        "]//button[contains(@class,'btn-cancel-order') and @data-action='delete']");

        wait.until(d -> {
            try {
                List<WebElement> buttons = d.findElements(cancelButtonLocator);
                if (!buttons.isEmpty()) {
                    WebElement button = buttons.get(0);
                    if (button.isDisplayed() && button.isEnabled()) {
                        button.click();
                        return true;
                    }
                }
                return false;
            } catch (StaleElementReferenceException | NoSuchElementException e) {
                //trong truowngf hop AJAX vừa vẽ lại bảng đúng khoảnh khắc click, vòng polling tiếp theo sẽ tìm và click lại
                return false;
            }
        });
    }

    //xác nhận hủy
    public void confirmCancelOrder() {
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }

    //lấy trạng thái đơn theo mã đơn
    public String getOrderStatusByCode(String orderCode) {
        return wait.until(
                d -> readOrderStatus(d, orderCode));
    }

    //lấy thông báo khi danh sách không có dữ liệu trả về
    public String getMessegeEmpty() {
         return wait.until(d -> {
            List<WebElement> elements = d.findElements(loadingMessageRow);

            if (elements.isEmpty()) {
                return null;
            }

            String content = elements.get(0).getText().trim();
            if (content.isEmpty() || content.equals("Đang tải dữ liệu...")) {
                return null;
            }

            return content;
        });
    }

    //chờ trạng thái đơn được cập nhật
    public String waitForOrderStatus(String orderCode, String expectedStatus) {
            return wait.until(d -> {
                String actualStatus = readOrderStatus(d, orderCode);

                if (expectedStatus.equals(actualStatus)) {
                    return actualStatus;
                }

                return null;
            });
    }

    //nhấn xác nhận đơn hàng
    public void clickConfirmOrder(String orderCode) {

        //xác định nút mở menu của đúng đơn hàng
        By menuButtonLocator = By.xpath(
                "//tbody[@id='ordersTbody']/tr[" +
                        "td[1][normalize-space(.)='" + orderCode + "']" +
                        "]//button[@data-action='toggle-row-menu']");

        //xác định menu thao tác của đúng đơn hàng
        By menuLocator = By.xpath(
                "//tbody[@id='ordersTbody']/tr[" +
                        "td[1][normalize-space(.)='" + orderCode + "']" +
                        "]//div[contains(concat(' ', normalize-space(@class), ' '), ' row-action-menu ')]");

        // Xác định nút xác nhận
        By confirmButtonLocator = By.xpath(
                "//tbody[@id='ordersTbody']/tr[" +
                        "td[1][normalize-space(.)='" + orderCode + "']" +
                        "]//div[contains(concat(' ', normalize-space(@class), ' '), ' row-action-menu ')]" +
                        "//button[@data-action='transition' and @data-next-status='confirmed']");


        wait.until(d -> {
            try {
                //kiểm tra nút xác nhận đã hiển thị chưa
                List<WebElement> confirmButtons = d.findElements(confirmButtonLocator);

                if (!confirmButtons.isEmpty()) {
                    WebElement confirmButton = confirmButtons.get(0);

                    if (confirmButton.isDisplayed()
                            && confirmButton.isEnabled()) {
                        confirmButton.click();
                        return true;
                    }
                }

                //nếu menu chưa hiển thị thì mở menu
                List<WebElement> menus = d.findElements(menuLocator);

                boolean menuDisplayed = !menus.isEmpty()
                        && menus.get(0).isDisplayed();

                if (!menuDisplayed) {
                    WebElement menuButton =
                            d.findElement(menuButtonLocator);

                    if (menuButton.isDisplayed()
                            && menuButton.isEnabled()) {
                        menuButton.click();
                    }
                }

                return false;

            } catch (StaleElementReferenceException |
                     NoSuchElementException e) {
                // DOM vừa thay đổi, tìm lại phần tử ở lần polling tiếp theo
                return false;
            }
        });

        System.out.println("Đã nhấn xác nhận đơn hàng: " + orderCode);

        //chờ trạng thái đơn hàng được cập nhật
        waitForOrderStatus(orderCode, "Đã xác nhận");

        System.out.println("Đơn hàng đã chuyển sang trạng thái Đã xác nhận: " + orderCode);
    }


    // tìm dòng dữ liệu theo mã đơn hàng
    private WebElement findOrderRowByCode(WebDriver d, String orderCode) {

        try {
            List<WebElement> rows = d.findElements(orderRows);

            for (WebElement row : rows) {
                List<WebElement> cells =
                        row.findElements(By.cssSelector("td"));

                if (cells.size() != 8) {
                    continue;
                }

                List<WebElement> codeCells =
                        row.findElements(orderCodeCell);

                if (!codeCells.isEmpty()
                        && codeCells.get(0).getText().trim()
                        .equals(orderCode.trim())) {
                    return row;
                }
            }
        } catch (StaleElementReferenceException e) {

        }

        return null;
    }

    // đọc trạng thái của đơn hàng theo mã
    private String readOrderStatus(WebDriver d, String orderCode) {
        try {
            WebElement row = findOrderRowByCode(d, orderCode);

            if (row == null) {
                return null;
            }

            List<WebElement> statusCells =
                    row.findElements(orderStatusCell);

            if (statusCells.isEmpty()) {
                return null;
            }

            return statusCells.get(0).getText()
                    .replaceAll("\\s+", " ")
                    .trim();

        } catch (StaleElementReferenceException e) {
            return null;
        }
    }

}
