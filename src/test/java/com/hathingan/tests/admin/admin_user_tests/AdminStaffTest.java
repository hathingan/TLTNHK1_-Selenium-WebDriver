package com.hathingan.tests.admin.admin_user_tests;

import com.hathingan.base.BaseTest;
import com.hathingan.pages.auth.LoginPage;
import com.hathingan.pages.admin.admin_user.AdminStaffPage;
import com.hathingan.utils.ConfigReader;
import com.hathingan.utils.TestDataCleaner;
import org.apache.poi.ss.usermodel.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import javax.swing.*;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.Duration;
import java.util.List;
import java.util.stream.Stream;

public class AdminStaffTest extends BaseTest {

    private AdminStaffPage adminStaffPage;
    private LoginPage loginPage;

    private TestDataCleaner testDataCleaner;

    private boolean created = false;
    @BeforeMethod
    public void init() {
        adminStaffPage = new AdminStaffPage(driver);
        loginPage = new LoginPage(driver);
        testDataCleaner = new TestDataCleaner();
        created = false;

    }

    public void openAdminStaffPage() {
        adminStaffPage.openAdminStaff();
        adminStaffPage.waitForAdminStaffDisplay();
    }

    public void login() {
        driver.get(ConfigReader.getUrl("loginPath"));
        loginPage.enterUsername(ConfigReader.get("admin.email"));
        loginPage.enterPassword(ConfigReader.get("admin.password"));
        loginPage.clickLogin();
        loginPage.waitForLoginSuccess();
    }

    //TC_ADMIN_STAFF_01(Mở trang quản lý nhân viên để xem thông tin)
    @Test(priority = 1)
    public void testOpenAdminStaffView() {
        login();
        openAdminStaffPage();

        //kiểm tra tiêu đề trang
        Assert.assertEquals(adminStaffPage.getTitlePage(), "Nhân viên",
                "Tiêu đề được hiển thị chưa chính xác");

        //kiểm tra danh sách nhân viên hiển thị
        Assert.assertTrue(adminStaffPage.isStaffListDisplayed(),
                "Danh sách nhân viên không được hiển thị");

        //kiểm tra phần thống kê
        Assert.assertEquals(adminStaffPage.getStatisticCardCount(),
                4,
                "Không hiển thị đúng số phần thống kê");

        //lấy số lượng nhân vien
        int staffCount = adminStaffPage.getStaffCount();
        Assert.assertTrue(staffCount > 0,
                "Không có nhân viên nào được hiển thị");


        //kiểm tra thông tin của từng nhân viên
        for (int i = 0; i < staffCount; i++) {

            List<String> staffInfo = adminStaffPage.getStaffInfo(i);

            String name = staffInfo.get(0);
            String email = staffInfo.get(1);
            String date = staffInfo.get(2);
            String role = staffInfo.get(3);
            String status = staffInfo.get(4);

            //kiểm tra họ tên
            Assert.assertFalse(name.isBlank(),
                    "Họ tên nhân viên tại vị trí " + i + " bị trống");

            //kiểm tra email
            Assert.assertFalse(email.isBlank(),
                    "Email nhân viên tại vị trí " + i + " bị trống");

            //kiểm tra ngày tham gia
            Assert.assertFalse(date.isBlank(),
                    "Ngày tham gia nhân viên tại vị trí " + i + " bị trống");

            //kiểm tra vai trò
            Assert.assertTrue(
                    role.equals("admin") || role.equals("staff"),
                    "Vai trò nhân viên không hợp lệ: " + role);

            // Kiểm tra trạng thái tài khoản
            Assert.assertTrue(
                    status.equals(role) || status.equals("Bị khóa"),
                    "Trạng thái tài khoản không hợp lệ: " + status);
        }
    }

    //TC_ADMIN_STAFF_02(Tìm nhân viên theo tên, email)
    @Test(priority = 2)
    public void testSearchStaffByNameOrEmail() {
        login();
        openAdminStaffPage();

        //kiểm tra danh sách nhân viên hiển thị
        Assert.assertTrue(adminStaffPage.isStaffListDisplayed(),
                "Danh sách nhân viên không được hiển thị");

        String searchName = "Lan";
        String searchEmail = "nguyenthilan@gmail.com";

        //tìm  kiếm theo tên
        adminStaffPage.searchStaff(searchName);

        Assert.assertTrue(adminStaffPage.getStaffCount() > 0,
                "Không có nhân viên nào được hiển thị khi tìm theo tên " + searchName);

        Assert.assertTrue(adminStaffPage.isMatchingKeyword(searchName, 0),
                "Kết quả hiển thị không chứa từ khóa tìm kiếm" + searchName);

        //tìm kiếm nhân viên theo email
        adminStaffPage.searchStaff(searchEmail);

        Assert.assertTrue(adminStaffPage.getStaffCount() > 0,
                "Không có nhân viên nào được hiển thị khi tìm theo email " + searchEmail);

        Assert.assertTrue(adminStaffPage.isMatchingKeyword(searchEmail, 1),
                "Kết quả hiển thị không chứa từ kháo tìm kiếm " + searchEmail);

    }

    //TC_ADMIN_STAFF_03(Thêm nhân viên thanh công)
    @Test(priority = 3)
    public void testAddStaffSuccess() {

        login();
        openAdminStaffPage();
        //kiểm tra danh sách nhân viên hiển thị
        Assert.assertTrue(adminStaffPage.isStaffListDisplayed(),
                "Danh sách nhân viên không được hiển thị");

        //dữ liệu thêm nhân viên
        String newName = ConfigReader.get("staff.new.name");
        String newEmail = ConfigReader.get("staff.new.email");
        String role = ConfigReader.get("staff.new.role");

        //mở form, điền thông tin và nhấn nút submit
        adminStaffPage.openModalAddStaff();
        adminStaffPage.enterNewStaffInfo(newName, newEmail, role);
        adminStaffPage.submitAddStaffForm();

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(15));
        boolean redirected = wait.until(d -> {
            String url = d.getCurrentUrl();
            if (url.contains("error=")) {
                throw new AssertionError("Thêm nhân viên thất bại - URL trả về lỗi: " + url);
            }
            return url.contains("success=added");
        });

        //kiểm tra chuyển hướng khi thêm thành công
        Assert.assertTrue(redirected,
                "Không chuyển hướng về trang quản lý nhân viên với tham số success=added. URL hiện tại: "
                        + driver.getCurrentUrl());

        //kiểm tra thông báo thêm thành công
        Assert.assertEquals(adminStaffPage.getMessaageSuccess(),
                "Khởi tạo tài khoản nhân viên thành công! Hệ thống đang gửi mail mật khẩu kích hoạt cho người dùng.");

        created = true;

        //tìm nhân viên vừa thêm theo email
        adminStaffPage.searchStaff(newEmail);
        Assert.assertEquals(adminStaffPage.getStaffCount(), 1,
                "Không tìm thấy nhân viên vừa thêm");

        //kiểm tra thông tin nhân viên vừa thêm
        List<String> newStaffInfo = adminStaffPage.getStaffInfo(0);

        Assert.assertEquals(
                newStaffInfo.get(0), newName,
                "Họ tên nhân viên sau khi thêm không chính xác");

        // kiểm tra email
        Assert.assertEquals(newStaffInfo.get(1), newEmail,
                "Email nhân viên sau khi thêm không chính xác");

        // kiểm tra vai trò
        Assert.assertEquals(newStaffInfo.get(3), role,
                "Vai trò nhân viên sau khi thêm không chính xác");

    }

    //TC_ADMIN_STAFF_04(Thay đổi role của nhân viên từ staff -> admin)
    @Test(priority = 4)
    public void testChangeStaffRole() {
        login();
        adminStaffPage.openAdminStaff();

        //kiểm tra danh sách nhân viên hiển thị
        Assert.assertTrue(adminStaffPage.isStaffListDisplayed(),
                "Danh sách nhân viên không được hiển thị");

        //tìm nhân viên theo email có role là staff
        String email = ConfigReader.get("staff.email");
        adminStaffPage.searchStaff(email);

        Assert.assertEquals(adminStaffPage.getStaffCount(), 1,
                "Không tìm thấy duy nhất nhân viên cần thay đổi role");

        //kiểm tra vai trò ban đầu
        List<String> staffInfo = adminStaffPage.getStaffInfo(0);

        Assert.assertEquals(staffInfo.get(3),
                "staff",
                "Vai trò ban đầu không chính xác");

        //thay đổi vai trò từ staff->admin
        adminStaffPage.changeStaffRole("admin");
        Assert.assertTrue(
                driver.getCurrentUrl().contains("success=role_updated"),
                "Hệ thống không cập nhật vai trò thành công");

        //tìm lại nhân viên vừa đổi vai trò
        adminStaffPage.searchStaff(email);

        staffInfo = adminStaffPage.getStaffInfo(0);

        //Kiểm tra lại vai trò mới
        Assert.assertEquals(staffInfo.get(3),
                "admin",
                "Vai trò chưa được cập nhật thành admin");

        //đổi lại vai trò thành staff
        adminStaffPage.changeStaffRole("staff");
    }

    //TC_ADMIN_STAFF_05(khoá tài khoản nhân viên)
    @Test(priority = 5)
    public void testLockStaffAccount() {
        login();
        openAdminStaffPage();
        //kiểm tra danh sách nhân viên hiển thị
        Assert.assertTrue(adminStaffPage.isStaffListDisplayed(),
                "Danh sách nhân viên không được hiển thị");

        //dữ liệu nhân viên test
        String email = ConfigReader.get("staff.email");
        String password = ConfigReader.get("staff.password");
        adminStaffPage.searchStaff(email);

        Assert.assertEquals(adminStaffPage.getStaffCount(), 1,
                "Không tìm thấy nhân viên");
        //kiểm tra trạng thái tài khoản
        Assert.assertFalse(adminStaffPage.isLockedAccount(0),
                "Tài khoản đã bị khóa");
        adminStaffPage.clickLockButton();
        adminStaffPage.confirmLockOrUnLockAccount();

        //kiểm tra trạng thái sau khi khóa
        adminStaffPage.searchStaff(email);
        Assert.assertTrue(adminStaffPage.isLockedAccount(0),
                "Tài khoản chưa bị khóa");


        //thử đăng nhập bằng tài khoản bị khóa
        driver.get(ConfigReader.get("baseUrl") + ConfigReader.get("loginPath"));
        loginPage.enterUsername(email);
        loginPage.enterPassword(password);
        loginPage.clickLogin();

        // Kiểm tra tài khoản không thể đăng nhập
        Assert.assertFalse(loginPage.isLoginSuccess(),
                "Tài khoản đã bị khóa nhưng vẫn đăng nhập thành công");

    }

    //TC_ADMIN_STAFF_06(Mở tài khoản bị khóa)
    @Test(priority = 6)
    public void testUnLockStaffAccount() {
        login();
        openAdminStaffPage();
        //kiểm tra danh sách nhân viên hiển thị
        Assert.assertTrue(adminStaffPage.isStaffListDisplayed(),
                "Danh sách nhân viên không được hiển thị");

        //dữ liệu nhân viên test
        String email = ConfigReader.get("staff.email");
        String password = ConfigReader.get("staff.password");
        adminStaffPage.searchStaff(email);

        Assert.assertEquals(adminStaffPage.getStaffCount(), 1,
                "Không tìm thấy nhân viên");
        //kiểm tra trạng thái tài khoản
        Assert.assertTrue(adminStaffPage.isLockedAccount(0),
                "Tài khoản không bị khóa");
        adminStaffPage.clickLockButton();
        adminStaffPage.confirmLockOrUnLockAccount();

        //kiểm tra trạng thái sau khi mở khóa
        adminStaffPage.searchStaff(email);
        Assert.assertFalse(adminStaffPage.isLockedAccount(0),
                "Tài khoản chưa được mở khóa ");

        adminStaffPage.logoutAdmin();
        // chờ trang đăng xuất chuyển hướng hoàn tất trước khi đăng nhập lại
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        wait.until(ExpectedConditions.or(ExpectedConditions.urlContains("/login"),
                ExpectedConditions.urlContains("/trang-chu"))
        );
        //thử đăng nhập bằng tài khoản đã mở khóa
        driver.get(ConfigReader.get("baseUrl") + ConfigReader.get("loginPath"));
        loginPage.enterUsername(email);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
        loginPage.waitForLoginSuccess();

        //kiểm tra chuyển hướng đến trang quản lý khách hàng
        boolean redirectedToCustomerManagement = wait.until(
                ExpectedConditions.urlContains("/admin/customer"));
        Assert.assertTrue(redirectedToCustomerManagement,
                "Tài khoản nhân viên sau khi mở khóa phải truy cập được trang quản lý khách hàng");


    }

    //TC_ADMIN_STAFF_07(Thêm nhân viên với email đã tồn tại trong hệ thống)
    @Test(priority = 7)
    public void testAddStaffWithEmailExist() {
        login();
        adminStaffPage.openAdminStaff();
        //kiểm tra danh sách nhân viên hiển thị
        Assert.assertTrue(adminStaffPage.isStaffListDisplayed(),
                "Danh sách nhân viên không được hiển thị");

        //thêm nhân viên
        String email = ConfigReader.get("staff.email");
        String name = "Test";
        String role = "staff";

        adminStaffPage.searchStaff(email);
        List<String> originalStaffInfo = adminStaffPage.getStaffInfo(0);

        //mở form, điền thông tin và nhấn nút submit
        adminStaffPage.openModalAddStaff();
        adminStaffPage.enterNewStaffInfo(name, email, role);
        adminStaffPage.submitAddStaffForm();

        //kiểm tra thông báo lỗi
        String errorMess = adminStaffPage.getErorrMessage();
        Assert.assertTrue(errorMess.contains("Lỗi: Địa chỉ Email này đã tồn tại trên hệ thống."));

        adminStaffPage.searchStaff(email);
        int countStaff = adminStaffPage.getStaffCount();

        Assert.assertEquals(countStaff, 1,
                "Hệ thống đã tạo thêm bản ghi nhân viên trùng email");

        //kiểm tra lại thông tin nhân viên
        List<String> currentStaffInfo = adminStaffPage.getStaffInfo(0);

        Assert.assertEquals(currentStaffInfo, originalStaffInfo,
                "Thông tin nhân viên cũ đã bị thay đổi sau khi thêm thất bại");

    }

    //TC_ADMIN_STAFF_08(Bỏ trống email khi thêm nhân viên)
    @Test(priority = 8)
    public void testAddStaffWithEmptyEmail() {
        login();
        openAdminStaffPage();

        // kiểm tra danh sách nhân viên hiển thị
        Assert.assertTrue(adminStaffPage.isStaffListDisplayed(),
                "Danh sách nhân viên không được hiển thị");

        String role = "staff";
        String name = "Test1";
        adminStaffPage.openModalAddStaff();
        //để trống tên
        adminStaffPage.enterNewStaffInfo(name, "", role);
        adminStaffPage.submitAddStaffForm();

        // kiểm tra hệ thống không cho phép thêm nhân viên
        Assert.assertTrue(adminStaffPage.isAddStaffModalDisplayed(),
                "Biểu mẫu thêm nhân viên đã bị đóng");

        //kiểm tra thông báo lỗi bắt buộc nhập email
        Assert.assertTrue(adminStaffPage.isEmailFieldInvalid(),
                "Hệ thống không thông báo khi bỏ trống email");
    }

    //TC_ADMIN_STAFF_09(Bỏ trống  tên khi thêm)

    @Test(priority = 9)
    public void testAddStaffWithEmptyName() {
        login();
        openAdminStaffPage();

        // kiểm tra danh sách nhân viên hiển thị
        Assert.assertTrue(adminStaffPage.isStaffListDisplayed(),
                "Danh sách nhân viên không được hiển thị");
        int staffCountBefore = adminStaffPage.getStaffCount();

        String role = "staff";
        String email = "test123@gmail.com";
        adminStaffPage.openModalAddStaff();
        //để trống tên
        adminStaffPage.enterNewStaffInfo("", email, role);
        adminStaffPage.submitAddStaffForm();

        // kiểm tra hệ thống không cho phép thêm nhân viên
        Assert.assertTrue(adminStaffPage.isAddStaffModalDisplayed(),
                "Biểu mẫu thêm nhân viên đã bị đóng");

        //kiểm tra thông báo lỗi bắt buộc nhập email
        Assert.assertTrue(adminStaffPage.isNameFieldInvalid(),
                "Hệ thống không thông báo khi bỏ trống email");

        //kiểm tra số lượng nhân viên không thay đổi
        Assert.assertEquals(adminStaffPage.getStaffCount(), staffCountBefore,
                "Hệ thống vẫn thêm nhân viên khi bỏ trống họ tên và email");

    }

    //TC_ADMIN_SRAFF_10(Tìm nhân viên với email không tồn tại trong danh sách)
    @Test(priority = 10)
    public void testSearchStaffWithEmailNotExist(){

        login();
        adminStaffPage.openAdminStaff();
        // kiểm tra danh sách nhân viên hiển thị
        Assert.assertTrue(adminStaffPage.isStaffListDisplayed(),
                "Danh sách nhân viên không được hiển thị");
        String emailNotExist = "abc@gmail.com";
        adminStaffPage.searchStaff(emailNotExist);

        int countStaff = adminStaffPage.getStaffCount();

        Assert.assertEquals(countStaff, 0,
                "Hệ thống vẫn tìm thấy nhân viên với email không tồn tại");
    }

    // TC_ADMIN_STAFF_11(Xuất file Excel danh sách nhân viên)
    @Test(priority = 11)
    public void testExportStaffListToExcel() throws IOException {

        login();
        adminStaffPage.openAdminStaff();

        //kiểm tra danh sách nhân viên hiển thị
        Assert.assertTrue(adminStaffPage.isStaffListDisplayed(),
                "Danh sách nhân viên không được hiển thị");

        int staffCount = adminStaffPage.getStaffCount();

        // kiểm tra nút xuất Excel hiển thị
        Assert.assertTrue(adminStaffPage.isExportExcelButtonDisplayed(),
                "Nút xuất file Excel không được hiển thị");

        //xác định thư mục tải file
        Path downloadPath = Paths.get("target", "downloads")
                .toAbsolutePath();

        Files.createDirectories(downloadPath);

        //xóa file Excel cũ trước khi kiểm thử
        try (Stream<Path> files = Files.list(downloadPath)) {
            files.filter(path ->
                            path.getFileName().toString()
                                    .equals("danh_sach_nhan_vien.xlsx"))
                    .forEach(path -> {
                        try {
                            Files.deleteIfExists(path);
                        } catch (IOException e) {
                            throw new RuntimeException(e);
                        }
                    });
        }
        adminStaffPage.clickExportExcel();

        //chờ file tải xuống hoàn tất
        WebDriverWait downloadWait = new WebDriverWait(driver, Duration.ofSeconds(30));

        Path excelPath = downloadPath.resolve(
                "danh_sach_nhan_vien.xlsx");

        downloadWait.until(d -> {
            boolean fileExists = Files.exists(excelPath);

            File[] temporaryFiles = downloadPath.toFile()
                    .listFiles((dir, name) ->
                            name.endsWith(".crdownload"));

            return fileExists
                    && Files.isRegularFile(excelPath)
                    && temporaryFiles != null
                    && temporaryFiles.length == 0
                    && excelPath.toFile().length() > 0;
        });

        //kiểm tra file Excel tồn tại
        Assert.assertTrue(Files.exists(excelPath),
                "Không tìm thấy file Excel được tải xuống");

        Assert.assertTrue(Files.size(excelPath) > 0,
                "File Excel được tải xuống nhưng không có dữ liệu");

        //dọc và kiểm tra nội dung file Excel
        try (Workbook workbook = WorkbookFactory.create(excelPath.toFile())) {

            //kiểm tra tên Sheet
            Assert.assertEquals(workbook.getSheetName(0), "Nhan Vien",
                    "Tên Sheet không chính xác");

            Sheet sheet = workbook.getSheetAt(0);

            //kiểm tra tiêu đề các cột
            Row headerRow = sheet.getRow(0);

            Assert.assertNotNull(headerRow,
                    "File Excel không có dòng tiêu đề");

            String[] expectedHeaders = {
                    "ID",
                    "Họ tên",
                    "Email",
                    "Số điện thoại",
                    "Chức vụ",
                    "Ngày tham gia",
                    "Trạng thái"
            };

            DataFormatter formatter = new DataFormatter();

            for (int i = 0; i < expectedHeaders.length; i++) {

                String actualHeader = formatter.formatCellValue(headerRow.getCell(i));

                Assert.assertEquals(actualHeader, expectedHeaders[i],
                        "Tiêu đề cột thứ " + (i + 1) + " không chính xác");
            }

            //kiểm tra số lượng nhân viên trong Excel
            int excelStaffCount = sheet.getPhysicalNumberOfRows() - 1;

            Assert.assertEquals(excelStaffCount, staffCount,
                    "Số lượng nhân viên trong Excel không khớp với giao diện");
        }
    }

    @AfterMethod
    public void cleanUpStaffTest() {
        if (created) {
            testDataCleaner.deleteStaffByEmail(
                    ConfigReader.get("staff.new.email"));
        }
    }
    }



