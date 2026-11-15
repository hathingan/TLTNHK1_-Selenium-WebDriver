package com.hathingan.tests.admin.admin_user_tests;

import com.hathingan.base.BaseTest;
import com.hathingan.pages.auth.LoginPage;
import com.hathingan.pages.admin.admin_user.AdminCustomerPage;
import com.hathingan.utils.ConfigReader;
import com.hathingan.utils.TestDataCleaner;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.io.ObjectInputFilter;
import java.time.Duration;
import java.util.Arrays;
import java.util.List;

public class AdminCustomerTest extends BaseTest {

    private AdminCustomerPage adminCustomerPage;
    private LoginPage loginPage;
    private TestDataCleaner testDataCleaner;

    private boolean customerCreated = false;

    @BeforeMethod
    public void init() {
        adminCustomerPage = new AdminCustomerPage(driver);
        loginPage = new LoginPage(driver);
        customerCreated = false;
        testDataCleaner = new TestDataCleaner();
    }

    // đăng nhập tài khoản quản trị
    public void login() {
        driver.get(ConfigReader.getUrl("loginPath"));
        loginPage.enterUsername(ConfigReader.get("admin.email"));
        loginPage.enterPassword(ConfigReader.get("admin.password"));
        loginPage.clickLogin();
        loginPage.waitForLoginSuccess();
        System.out.println(
                "URL sau khi đăng nhập hoàn tất: "
                        + driver.getCurrentUrl()
        );
    }

    //mở trang quản lý
    public void openAdMinCustomerPage(){
        adminCustomerPage.openAdminCustomer();
        adminCustomerPage.waitForAdminCustomer();
    }


    // TC_ADMIN_CUSTOMER_01(Admin mở danh sách và kiểm tra thông tin khách hàng)
    @Test(priority = 1)
    public void testAdminViewCustomerList() {
        login();
        // mở trang quản lý khách hàng
        openAdMinCustomerPage();

        //kiểm tra tiêu đề trang
        Assert.assertEquals(
                adminCustomerPage.getTitle(),
                "Quản lý danh sách khách hàng",
                "Tiêu đề trang quản lý khách hàng không đúng."
        );

        //kiểm tra bảng khách hàng được hiển thị
        Assert.assertTrue(
                adminCustomerPage.isTableDisplayed(),
                "Bảng danh sách khách hàng không hiển thị."
        );

        //kiểm tra tiêu đề các cột
        List<String> expectedHeaders = Arrays.asList(
                "NGƯỜI DÙNG",
                "NGÀY ĐĂNG KÝ",
                "ĐỊA CHỈ",
                "SỐ ĐIỆN THOẠI",
                "TRẠNG THÁI",
                "THAO TÁC"
        );

        Assert.assertEquals(
                adminCustomerPage.getHeaders(),
                expectedHeaders,
                "Danh sách các cột thông tin khách hàng không đúng.");

        //kiểm tra danh sách có dữ liệu không
        int customerCount = adminCustomerPage.getCustomerCount();

        Assert.assertTrue(
                customerCount > 0,
                "Danh sách khách hàng không có dữ liệu.");

        // kiểm tra thông tin khách hàng
        for (int i = 0; i < customerCount; i++) {
            List<String> customerInfo = adminCustomerPage.getCustomerInfo(i);

            String name = customerInfo.get(0);
            String email = customerInfo.get(1);
            String registerDate = customerInfo.get(2);
            String address = customerInfo.get(3);
            String phone = customerInfo.get(4);
            String status = customerInfo.get(5);

            Assert.assertFalse(name.isBlank(),
                    "Khách hàng tại dòng " + (i + 1)
                            + " chưa hiển thị họ tên.");

            Assert.assertFalse(email.isBlank(),
                    "Khách hàng tại dòng " + (i + 1)
                            + " chưa hiển thị email.");

            Assert.assertFalse(registerDate.isBlank(),
                    "Khách hàng tại dòng " + (i + 1)
                            + " chưa hiển thị ngày đăng ký.");

            Assert.assertFalse(address.isBlank(),
                    "Khách hàng tại dòng " + (i + 1)
                            + " chưa hiển thị địa chỉ.");

            Assert.assertFalse(phone.isBlank(),
                    "Khách hàng tại dòng " + (i + 1)
                            + " chưa hiển thị số điện thoại.");

            Assert.assertTrue(
                    status.equals("Hoạt động")
                            || status.equals("Bị khóa"),
                    "Trạng thái tài khoản không hợp lệ tại dòng "
                            + (i + 1) + ": " + status);
        }
    }

    //TC_ADMIN_CUSTOMER_02(Tìm tiếm khách hàng bằng tên, email, sdt)
    @Test(priority = 2)
    public void testSearchCustomerByNameEmailAndPhone() {
        login();

        //mở trang quản lý khách hàng
        openAdMinCustomerPage();

        //lấy dữ liệu kiểm thử
        String name = ConfigReader.get("customer.search.name");
        String email = ConfigReader.get("customer.search.email");
        String phone = ConfigReader.get("customer.search.phone");

        //kiểm tra dữ liệu đầu vào
        Assert.assertNotNull(name, "Chưa cấu hình tên khách hàng.");
        Assert.assertNotNull(email, "Chưa cấu hình email khách hàng.");
        Assert.assertNotNull(phone, "Chưa cấu hình số điện thoại.");

        //tìm kiếm theo tên
        adminCustomerPage.searchCustomer(name);

        Assert.assertTrue(adminCustomerPage.hasCustomerMatching(name, 0),
                "Không tìm thấy khách hàng theo tên: " + name);

        //tìm kiếm theo email
        adminCustomerPage.searchCustomer(email);

        Assert.assertTrue(adminCustomerPage.hasCustomerMatching(email, 1),
                "Không tìm thấy khách hàng theo email: " + email);

        //tìm kiếm theo số điện thoại
        adminCustomerPage.searchCustomer(phone);

        Assert.assertTrue(
                adminCustomerPage.hasCustomerMatching(phone, 4),
                "Không tìm thấy khách hàng theo số điện thoại: " + phone);
    }

    //TC_ADMIN_CUSTOMER_03(Lọc khách hàng theo trang trạng thái tài khoản)
    @Test(priority = 3)
    public void testFilterCustomerByStatus() {
        login();
        //ở trang quản lý khách hàng
        openAdMinCustomerPage();

        //lọc khách hàng ở trạng thái hoạt động
        adminCustomerPage.filterCustomerByStatus("active");

        int activeCount = adminCustomerPage.getCustomerCount();

        Assert.assertTrue(activeCount > 0,
                "Không tìm thấy khách hàng đang hoạt động.");

        //kiểm tra trạng thái của từng khách hàng
        for (int i = 0; i < activeCount; i++) {

            List<String> customerInfo = adminCustomerPage.getCustomerInfo(i);
            String status = customerInfo.get(5);

            Assert.assertEquals(
                    status, "Hoạt động",
                    "Tìm thấy khách hàng không ở trạng thái Hoạt động."
            );
        }
        //lọc khách hàng bị khóa
        adminCustomerPage.filterCustomerByStatus("locked");

        int lockedCount = adminCustomerPage.getCustomerCount();

        Assert.assertTrue(lockedCount > 0,
                "Không tìm thấy khách hàng bị khóa.");

        // kiểm tra trạng thái của từng khách hàng
        for (int i = 0; i < lockedCount; i++) {

            List<String> customerInfo =
                    adminCustomerPage.getCustomerInfo(i);

            String status = customerInfo.get(5);

            Assert.assertEquals(status,
                    "Bị khóa",
                    "Tìm thấy khách hàng không ở trạng thái Bị khóa.");
        }
    }

    //TC_ADMIN_CUSTOMER_04(Thêm khách hàng mới thành công)
    @Test(priority = 4)
    public void testAdminAddNewCustomer() {
        login();
        //mở trang quản lý khách hàng
        openAdMinCustomerPage();

        //tạo dữ liệu kiểm thử duy nhất

        String name = ConfigReader.get("customer.new.name");
        String email = ConfigReader.get("customer.new.email");
        String phone = ConfigReader.get("customer.new.phone");
        String address = ConfigReader.get("customer.new.address");

        //mở form thêm khách hàng
        adminCustomerPage.clickAddCustomerButton();

        //nhập thông tin khách hàng
        adminCustomerPage.enterNewCustomerInfo(name, email, phone, address);

        //gửi form thêm khách hàng
        adminCustomerPage.submitAddCustomerForm();

        //kiểm tra chuyển hướng sau khi thêm thành công
        Assert.assertTrue(
                driver.getCurrentUrl().contains("success=added"),
                "Không chuyển hướng về trang quản lý khách hàng với tham số success=added");

        //kiểm tra thông báo thành công
        String actualMessage = adminCustomerPage.getAddCustomerSuccessMessage();

        Assert.assertTrue(
                actualMessage.contains("Khởi tạo tài khoản khách hàng thành công"),
                "Thông báo thêm khách hàng không chính xác");

        customerCreated = true;

        //tìm kiếm khách hàng vừa tạo bằng email
        adminCustomerPage.searchCustomer(email);

        //kiểm tra kết quả tìm kiếm
        int customerCount = adminCustomerPage.getCustomerCount();

        Assert.assertEquals(customerCount, 1,
                "Không tìm thấy khách hàng vừa được thêm");

        //kiểm tra thông tin khách hàng
        List<String> customerInfo = adminCustomerPage.getCustomerInfo(0);

        Assert.assertEquals(customerInfo.get(0), name,
                "Họ tên khách hàng không chính xác");

        Assert.assertEquals(customerInfo.get(1),
                email,
                "Email khách hàng không chính xác");

        Assert.assertEquals(customerInfo.get(3),
                address,
                "Địa chỉ khách hàng không chính xác");

        Assert.assertEquals(customerInfo.get(4),
                phone,
                "Số điện thoại khách hàng không chính xác");
    }

    @AfterMethod
    public void cleanUpCustomerTest() {

        if (customerCreated) {
            testDataCleaner.deleteCustomerByEmail(ConfigReader.get("customer.new.email"));
        }
    }

    // TC_ADMIN_CUSTOMER_05(Thêm khách hàng với email đã tồn tại trong hệ thống)
    @Test(priority = 5)
    public void testAddCustomerWithExistingEmail() {
        login();

        // mở trang quản lý khách hàng
        openAdMinCustomerPage();

        // lấy email đã tồn tại trong hệ thống
        String existingEmail = ConfigReader.get("customer.email");

        Assert.assertFalse(existingEmail.isBlank(),
                "Email kiểm thử không được để trống");

        //tìm khách hàng bằng email
        adminCustomerPage.searchCustomer(existingEmail);

        int initialCustomerCount = adminCustomerPage.getCustomerCount();

        Assert.assertEquals(initialCustomerCount, 1,
                "Không tìm thấy duy nhất một khách hàng với email kiểm thử");

        List<String> originalCustomerInfo = adminCustomerPage.getCustomerInfo(0);

        //chuẩn bị thông tin khách hàng mới
        String newName = ConfigReader.get("customer.new.name");
        String phone = ConfigReader.get("customer.new.phone");
        String address = ConfigReader.get("customer.new.address");

        // mở form thêm khách hàng
        adminCustomerPage.clickAddCustomerButton();

        // nhập thông tin với email đã tồn tại
        adminCustomerPage.enterNewCustomerInfo(newName, existingEmail, phone, address);
        adminCustomerPage.submitAddCustomerForm();

        //kiểm tra chuyển hướng với error=email_exists
        Assert.assertTrue(
                driver.getCurrentUrl().contains("error=email_exists"),
                "Hệ thống không chuyển hướng với tham số error=email_exists");

        //kiểm tra thông báo lỗi
        String actualMessage = adminCustomerPage.getAddCustomerErrorMessage();

        System.out.println("========== KIỂM TRA LỖI EMAIL TRÙNG ==========");
        System.out.println("URL hiện tại: " + driver.getCurrentUrl());
        System.out.println("Thông báo thực tế: [" + actualMessage + "]");
        System.out.println("Độ dài thông báo: " + actualMessage.length());
        System.out.println("=============================================");

        String expectedMessage = "Địa chỉ Email này đã tồn tại trên hệ thống";

        Assert.assertTrue(
                actualMessage.contains(expectedMessage),
                "Thông báo lỗi email đã tồn tại không chính xác. Thực tế: ["
                        + actualMessage + "]"
        );
        //tìm kiếm lại email để kiểm tra dữ liệu
        adminCustomerPage.searchCustomer(existingEmail);

        int finalCustomerCount = adminCustomerPage.getCustomerCount();

        Assert.assertEquals(finalCustomerCount, 1,
                "Hệ thống đã tạo thêm bản ghi khách hàng trùng email");

        //kiểm tra thông tin khách hàng cũ không bị thay đổi
        List<String> currentCustomerInfo = adminCustomerPage.getCustomerInfo(0);

        Assert.assertTrue(actualMessage.contains("Địa chỉ Email này đã tồn tại trên hệ thống"),
                "Thông báo lỗi email đã tồn tại không chính xác. Thực tế: ["
                        + actualMessage + "]");
    }

    //TC_ADMIN_CUSTOMER_06(Thêm khách hàng mới với email không đúng định dạng)
    @Test(priority = 6)
    public void testAddCustomerWithInvalidEmailFormat() {
        login();
        //mở trang quản lý khách hàng
        openAdMinCustomerPage();

        //lưu URL hiện tại để kiểm tra sau khi gửi form
        String currentUrl = driver.getCurrentUrl();

        //mở modal thêm khách hàng
        adminCustomerPage.clickAddCustomerButton();

        // nhập thông tin khách hàng với email sai định dạng
        String name = "Test";
        String email = "abc123";
        String phone = "0901234567";
        String address = "123 Trần Phú, TP. Ho Chi Minh";

        adminCustomerPage.enterNewCustomerInfo(name, email, phone, address);

        //nhấn nút khởi tạo tài khoản
        adminCustomerPage.clickSubmitAddCustomerFormButton();

        //kiểm tra email không đúng định dạng
        Assert.assertTrue(adminCustomerPage.isCustomerEmailFormatInvalid(),
                "Hệ thống không phát hiện email sai định dạng");

        //kiểm tra modal vẫn hiển thị
        Assert.assertTrue(adminCustomerPage.isAddCustomerModalDisplayed(),
                "Form thêm khách hàng đã bị đóng dù email không hợp lệ");

        //kiểm tra trang không bị chuyển hướng
        Assert.assertEquals(
                driver.getCurrentUrl(),
                currentUrl,
                "Form đã được gửi dù email không đúng định dạng");
    }

    //TC_ADMIN_CUSTOMER_07(Bỏ trống tên khi thêm)
    @Test(priority = 7)
    public void testAddCustomerWithEmptyName() {
        login();

        // mở trang quản lý khách hàng
        openAdMinCustomerPage();

        String currentUrl = driver.getCurrentUrl();

        //
        adminCustomerPage.clickAddCustomerButton();

        //nhập thông tin, bỏ trống họ tên
        String name = "";
        String email = "customer.test@example.com";
        String phone = "0901234567";
        String address = "123 Trần Phú, TP. Ho Chi Minh";

        adminCustomerPage.enterNewCustomerInfo(name, email, phone, address);

        //nhấn nút submit form khởi tạo tài khoản
        adminCustomerPage.clickSubmitAddCustomerFormButton();

        //kiểm tra trường họ tên bị bỏ trống
        Assert.assertTrue(adminCustomerPage.isCustomerNameEmpty(),
                "Hệ thống không phát hiện trường họ tên bị bỏ trống");

        //kiểm tra modal vẫn hiển thị
        Assert.assertTrue(adminCustomerPage.isAddCustomerModalDisplayed(),
                "Modal thêm khách hàng đã bị đóng");

        // kiểm tra URL không thay đổi
        Assert.assertEquals(driver.getCurrentUrl(),
                currentUrl,
                "Form đã được gửi dù họ tên bị bỏ trống");
    }

    //TC_ADMIN_CUSTOMER_08(Bỏ trống email khi thêm khách hàng mới)
    @Test(priority = 8)
    public void testAddCustomerWithEmptyEmail() {
        login();

        //mở trang quản lý khách hàng
       openAdMinCustomerPage();

        String currentUrl = driver.getCurrentUrl();
        //mở modal
        adminCustomerPage.clickAddCustomerButton();

        //nhập thông tin, bỏ trống email
        String name = "Nguyen Van Nam";
        String email = "";
        String phone = "0901234567";
        String address = "123 Trần Phú, TP. Ho Chi Minh";

        adminCustomerPage.enterNewCustomerInfo(name, email, phone, address);

        // nhấn nút khởi tạo
        adminCustomerPage.clickSubmitAddCustomerFormButton();

        //kiểm tra trường email bị bỏ trống
        Assert.assertTrue(adminCustomerPage.isCustomerEmailEmpty(),
                "Hệ thống không phát hiện trường email bị bỏ trống");

        //kiểm tra modal vẫn hiển thị
        Assert.assertTrue(adminCustomerPage.isAddCustomerModalDisplayed(),
                "Modal thêm khách hàng đã bị đóng");

        //kiểm tra URL không thay đổi
        Assert.assertEquals(driver.getCurrentUrl(),
                currentUrl,
                "Form đã được gửi dù email bị bỏ trống");
    }

    //TC_ADMIN_CUSTOMER_09(Khóa/Mở tài khaonr khách hàng)
    @Test(priority = 9)
    public void testLockAndUnlockCustomerAccount() {
        login();
        openAdMinCustomerPage();

        String email = "minhanh.tran@gmail.com";

        //tìm kiếm khách hàng
        adminCustomerPage.searchCustomer(email);

        //kiểm tra tìm thấy đúng một khách hàng
        Assert.assertEquals(adminCustomerPage.getCustomerCount(),
                1,
                "Không tìm thấy duy nhất một khách hàng");

        //kiểm tra trạng thái ban đầu
        List<String> customerInfo =
                adminCustomerPage.getCustomerInfo(0);

        Assert.assertEquals(customerInfo.get(1),
                email,
                "Email khách hàng không chính xác");

        Assert.assertEquals(
                customerInfo.get(5),
                "Hoạt động",
                "Khách hàng phải ở trạng thái hoạt động ban đầu");

        //thực hiện khóa tài khoản
        adminCustomerPage.changeCustomerLockStatus(email, "lock");
        adminCustomerPage.waitForAdminCustomer();

        //tìm kiếm lại khách hàng sau khi khóa
        adminCustomerPage.searchCustomer(email);

        customerInfo = adminCustomerPage.getCustomerInfo(0);

        //kiểm tra trạng thái đã chuyển thành bị khóa
        Assert.assertEquals(customerInfo.get(5),
                "Bị khóa",
                "Trạng thái tài khoản chưa được cập nhật thành bị khóa");

        //thực hiện mở khóa tài khoản
        adminCustomerPage.changeCustomerLockStatus(email, "unlock");

        adminCustomerPage.waitForAdminCustomer();

        //tìm kiếm lại khách hàng sau khi mở khóa
        adminCustomerPage.searchCustomer(email);

        customerInfo = adminCustomerPage.getCustomerInfo(0);

        //kiểm tra trạng thái đã trở lại Hoạt động
        Assert.assertEquals(customerInfo.get(5),
                "Hoạt động",
                "Trạng thái tài khoản chưa được cập nhật lại thành hoạt động");
    }

}
