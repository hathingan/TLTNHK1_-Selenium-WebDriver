package com.hathingan.pages.admin.admin_user;

import com.hathingan.utils.ConfigReader;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class AdminStaffPage {

    private WebDriver driver;
    private WebDriverWait wait;
    //tiêu đề trang
    private By titlePage = By.cssSelector(".staff-page .topbar-left h1");

    //phần thống kê
    private By statisticCards = By.cssSelector(".staff-page .stats-grid .stat-card");

    //khu vực danh sách nhân viên
    private By staffList = By.cssSelector(".staff-page .staff-list");

    //các  thẻ nhân viên
    private By staffCards = By.cssSelector(".staff-page .staff-list .staff-card");

    //thông tin nhân viên
    private By staffName = By.cssSelector(".staff-detail .staff-name");
    private By staffEmail = By.cssSelector(".staff-detail .staff-email");
    private By staffJoinDate = By.cssSelector(".staff-detail .staff-date");

    //dropdown vai trò
    private By staffRole = By.cssSelector(".staff-controls  select.role-select");

    //nút khóa/mở tài khoản
    private By lockButton = By.cssSelector(".action-button-group button.btn-control-icon");

    // trạng thái tài khoản bị khóa
    private By lockedBadge = By.cssSelector(".role-badge-text.locked-badge");

    //input tìm kiếm
    private By searchInput = By.id("searchStaffInput");

    //nút mở modal
    private By addStaffButton = By.cssSelector("button.btn-add-staff");

    //modal thêm nhân viên
    private By addStaffModal = By.id("addStaffModal");
    //nút submit thêm
    private By submitAddStaffButton = By.cssSelector("#addStaffModal button.btn-submit");

    // trường nhập họ tên
    private By newStaffNameInput = By.cssSelector("#addStaffModal input[name='fullName']:required");

    // trường nhập email
    private By newStaffEmailInput = By.cssSelector("#addStaffModal input[name='email']:required");

    // dropdown chọn vai trò
    private By newStaffRoleSelect = By.cssSelector("#addStaffModal select[name='role']");

    //thông báo thêm thành công
    private By addStaffSuccessMessage = By.cssSelector(".staff-page .alert.alert-success");

    //thông báo lỗi/thêm thất bại
    private By errorMessage = By.cssSelector(".staff-page .alert.alert-danger");

    private By adminLogoutButton = By.cssSelector("[data-admin-logout]");
    private By adminProfileButton = By.cssSelector("[data-admin-profile-toggle]");

    // nút xuất file Excel
    private By exportExcelButton = By.cssSelector("a.btn-export-excel");

    public AdminStaffPage(WebDriver driver){
        this.driver = driver;
        wait = new WebDriverWait(driver, Duration.ofSeconds(10));

    }

    //mở trang quản lý nhân viên
    public void openAdminStaff(){
        String url = ConfigReader.getUrl("adminStaffPath")
                + ConfigReader.get("adminStaffQuery");
        driver.get(url);
    }

    //chờ trang hiển thị
    public void waitForAdminStaffDisplay(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(titlePage));
        wait.until(ExpectedConditions.visibilityOfElementLocated(statisticCards));
        wait.until(ExpectedConditions.visibilityOfElementLocated(staffList));
    }

    //lấy tiêu đề trang
    public String getTitlePage(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(titlePage)).getText().trim();
    }

    //kiểm tra danh sách được hiển thị
    public boolean isStaffListDisplayed(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(staffList)).isDisplayed();
    }

    //lấy các thẻ nhân viên
    public List<WebElement> getStaffCards(){

        wait.until(ExpectedConditions.visibilityOfElementLocated(staffList));
        List<WebElement>elements = driver.findElements(staffCards);

        return elements;

    }

    //lấy số lượng nhân viên
    public int getStaffCount(){
        return getStaffCards().size();
    }

    //đếm thẻ thôngs kê
    public int getStatisticCardCount(){
        wait.until(ExpectedConditions.visibilityOfElementLocated(statisticCards));
        return driver.findElements(statisticCards).size();
    }
    //lấy thông tin từng nhân viên theo vị trí
    public List<String>getStaffInfo(int index){
        List<WebElement> cards = getStaffCards();

        //kiểm tra vị trí nhân viên
        if(index <0 || index>=cards.size()){
            throw new IndexOutOfBoundsException(
                    "Vị trí nhân viên không hợp lệ: " + index
            );
        }
        //lấy thẻ nhân viên theo vị trí
        WebElement card = cards.get(index);

        //lấy tên
        String name = card.findElement(staffName).getText().trim();

        // lấy email
        String email = card.findElement(staffEmail).getText().trim();

        // lấy ngày tham gia
        String date = card.findElement(staffJoinDate).getText().trim();

        Select select = new Select(card.findElement(staffRole));

        String role = select.getFirstSelectedOption()
                .getAttribute("value");

      //kiểm tra trạng thái tài khoản
        boolean isLocked = !card.findElements(lockedBadge).isEmpty();

        String status = isLocked ? "Bị khóa" : role;

        return List.of(name, email, date, role, status);
    }

    //tìm kiếm nhân viên theo tên, email
    public void searchStaff(String keyword){

      WebElement input=  wait.until(ExpectedConditions.elementToBeClickable(searchInput));

      //lấy danh sách cũ
        WebElement oldList = wait.until(ExpectedConditions.visibilityOfElementLocated(staffList));
        input.clear();

        input.sendKeys(keyword);
        input.sendKeys(Keys.ENTER);
        //chờ tải lại danh sách
        wait.until(ExpectedConditions.stalenessOf(oldList));
        waitForAdminStaffDisplay();

    }
    //kiểm tra khách hàng có chứa từ khóa tìm kiếm
     public boolean isMatchingKeyword(String keyword, int index){

        //lấy số lượng nhân viên
        int count = getStaffCount();

        //lặp qua từng nhân viên
        for(int i =0; i <count; i++){
            List<String>staffInfo = getStaffInfo(i);
            String actual = staffInfo.get(index);

            if(actual.toLowerCase().contains(keyword.trim().toLowerCase())){
                return true;
            }
        }
        return false;

     }

     //mở form thêm nhân viên
    public void openModalAddStaff(){
        wait.until(ExpectedConditions.elementToBeClickable(addStaffButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(addStaffModal));
    }

    //điền form thêm nhân viên
    public void enterNewStaffInfo(String newName, String newEmail, String role){
        WebElement nameInput = wait.until(ExpectedConditions.visibilityOfElementLocated(newStaffNameInput));
        nameInput.clear();
        nameInput.sendKeys(newName);

        WebElement emailInput = wait.until(ExpectedConditions.visibilityOfElementLocated(newStaffEmailInput));
        emailInput.clear();
        emailInput.sendKeys(newEmail);

        //chọn vai trò
        Select selectRole = new Select(driver.findElement(newStaffRoleSelect));
        selectRole.selectByValue(role);

    }

    //nhấn nút submit
    public void submitAddStaffForm(){
        wait.until(ExpectedConditions.elementToBeClickable(submitAddStaffButton)).click();
    }

    //lấy thông báo thành công
    public String getMessaageSuccess() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(addStaffSuccessMessage)).getText().trim();
    }

    //lấy thông báo lỗi
    public String getErorrMessage(){
        return wait.until(ExpectedConditions.visibilityOfElementLocated(errorMessage)).getText().trim();
    }


    // thay đổi vai trò nhân viên
    public void changeStaffRole(String newRole) {
        List<WebElement> cards = getStaffCards();

        if (cards.size() != 1) {
            throw new IllegalStateException(
                    "Cần tìm thấy đúng một nhân viên trước khi thay đổi role");
        }

        // lấy thẻ nhân viên
        WebElement card = cards.get(0);

        // lấy dropdown vai trò
        Select select = new Select(card.findElement(staffRole));

        // chọn vai trò mới
        select.selectByValue(newRole);

        // chờ hộp thoại xác nhận
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();

        // chờ controller xử lý và chuyển hướng
        wait.until(d -> d.getCurrentUrl().contains("success=role_updated")
                        || d.getCurrentUrl().contains("error=role_failed"));

        waitForAdminStaffDisplay();
    }

    //nhấn nút khóa/mở tài khoản
    public void clickLockButton(){
        wait.until(ExpectedConditions.elementToBeClickable(lockButton)).click();
    }

    //kiểm tra trạng thái tài khoản
    public boolean isLockedAccount(int index){

        List<String>staffInfo = getStaffInfo(index);
        String status = staffInfo.get(4);

        if(status.trim().equals("Bị khóa")){
            return true;
        }
        return false;
    }

    public void confirmLockOrUnLockAccount() {
        Alert alert = wait.until(ExpectedConditions.alertIsPresent());
        alert.accept();
    }

    //đăng xuất tài khoanr admin
    public void logoutAdmin() {
        wait.until(ExpectedConditions.elementToBeClickable(adminProfileButton)).click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(adminLogoutButton));
        wait.until(ExpectedConditions.elementToBeClickable(adminLogoutButton)).click();
        wait.until(ExpectedConditions.alertIsPresent());

        //xác nhận đăng xuất
        Alert alert = driver.switchTo().alert();
        System.out.println("Thông báo đăng xuất: " + alert.getText());
        alert.accept();
    }

    //kiểm tra modal thêm nhân viên hiển thị
    public boolean isAddStaffModalDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(addStaffModal)).isDisplayed();
    }
    //kiểm tra trường tên đang bị lỗi bắt buuoocj nhập
    public boolean isNameFieldInvalid() {
        WebElement nameInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(newStaffNameInput));
        return (Boolean) ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].validity.valueMissing;", nameInput
        );
    }

    //kiểm tra email đang bị lỗi bắt buộc nhập
    public boolean isEmailFieldInvalid() {
        WebElement emailInput = wait.until(
                ExpectedConditions.visibilityOfElementLocated(newStaffEmailInput));

        return (Boolean) ((JavascriptExecutor) driver).executeScript(
                "return arguments[0].validity.valueMissing;", emailInput);
    }
    // kiểm tra nút xuất Excel hiển thị
    public boolean isExportExcelButtonDisplayed() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(exportExcelButton)).isDisplayed();
    }

    // nhấn nút xuất Excel
    public void clickExportExcel() {
        wait.until(ExpectedConditions.elementToBeClickable(exportExcelButton)).click();
    }
}
