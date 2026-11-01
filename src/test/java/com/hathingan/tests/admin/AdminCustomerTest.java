package com.hathingan.tests.admin;

import com.hathingan.base.BaseTest;
import com.hathingan.pages.LoginPage;
import com.hathingan.pages.admin.AdminCustomerPage;
import com.hathingan.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;

public class AdminCustomerTest extends BaseTest {

    private AdminCustomerPage adminCustomerPage;
    private LoginPage loginPage;

    @BeforeMethod
    public void init() {
        adminCustomerPage = new AdminCustomerPage(driver);
        loginPage = new LoginPage(driver);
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

    // TC_ADMIN_CUSTOMER_01(Admin mở danh sách và kiểm tra thông tin khách hàng)
    @Test
    public void testAdminViewCustomerList() {
        login();

        // mở trang quản lý khách hàng
        adminCustomerPage.openAdminCustomer();
        adminCustomerPage.waitForAdminCustomer();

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
                "NGÀY ĐĂNG KÍ",
                "ĐỊA CHỈ",
                "SỐ ĐIỆN THOẠI",
                "TRẠNG THÁI",
                "THAO TÁC"
        );

        Assert.assertEquals(
                adminCustomerPage.getHeaders(),
                expectedHeaders,
                "Danh sách các cột thông tin khách hàng không đúng."
        );

        //kiểm tra danh sách có dữ liệu không
        int customerCount = adminCustomerPage.getCustomerCount();

        Assert.assertTrue(
                customerCount > 0,
                "Danh sách khách hàng không có dữ liệu."
        );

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
                            + " chưa hiển thị họ tên."
            );

            Assert.assertFalse(email.isBlank(),
                    "Khách hàng tại dòng " + (i + 1)
                            + " chưa hiển thị email."
            );

            Assert.assertFalse(registerDate.isBlank(),
                    "Khách hàng tại dòng " + (i + 1)
                            + " chưa hiển thị ngày đăng ký."
            );

            Assert.assertFalse(address.isBlank(),
                    "Khách hàng tại dòng " + (i + 1)
                            + " chưa hiển thị địa chỉ."
            );

            Assert.assertFalse(phone.isBlank(),
                    "Khách hàng tại dòng " + (i + 1)
                            + " chưa hiển thị số điện thoại."
            );

            Assert.assertTrue(
                    status.equals("Hoạt động")
                            || status.equals("Bị khóa"),
                    "Trạng thái tài khoản không hợp lệ tại dòng "
                            + (i + 1) + ": " + status
            );
        }
    }

    //TC_ADMIN_CUSTOMER_02(Tìm tiếm khách hàng bằng tên, email, sdt)
    @Test
    public void testSearchCustomerByNameEmailAndPhone() {
        login();

        //mở trang quản lý khách hàng
        adminCustomerPage.openAdminCustomer();
        adminCustomerPage.waitForAdminCustomer();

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
                "Không tìm thấy khách hàng theo tên: " + name
        );

        //tìm kiếm theo email
        adminCustomerPage.searchCustomer(email);

        Assert.assertTrue(adminCustomerPage.hasCustomerMatching(email, 1),
                "Không tìm thấy khách hàng theo email: " + email
        );

        //tìm kiếm theo số điện thoại
        adminCustomerPage.searchCustomer(phone);

        Assert.assertTrue(
                adminCustomerPage.hasCustomerMatching(phone, 4),
                "Không tìm thấy khách hàng theo số điện thoại: " + phone
        );
    }

    //TC_ADMIN_CUSTOMER(Lọc khách hàng theo trang trạng thái tài khoản)
    @Test
    public void testFilterCustomerByStatus() {
        login();
        //ở trang quản lý khách hàng
        adminCustomerPage.openAdminCustomer();
        adminCustomerPage.waitForAdminCustomer();

        //lọc khách hàng ở trạng thái hoạt động
        adminCustomerPage.filterCustomerByStatus("active");

        int activeCount = adminCustomerPage.getCustomerCount();

        Assert.assertTrue(activeCount > 0,
                "Không tìm thấy khách hàng đang hoạt động."
        );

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
                "Không tìm thấy khách hàng bị khóa."
        );

        // kiểm tra trạng thái của từng khách hàng
        for (int i = 0; i < lockedCount; i++) {

            List<String> customerInfo =
                    adminCustomerPage.getCustomerInfo(i);

            String status = customerInfo.get(5);

            Assert.assertEquals(status,
                    "Bị khóa",
                    "Tìm thấy khách hàng không ở trạng thái Bị khóa."
            );
        }
    }

    //TC_ADMIN_CUSTOMER(Thêm khách hàng mới thành công)
    @Test
    public void testAdminAddNewCustomer() {
        login();
        //mở trang quản lý khách hàng
        adminCustomerPage.openAdminCustomer();
        adminCustomerPage.waitForAdminCustomer();

        //tạo dữ liệu kiểm thử duy nhất
        String suffix = String.valueOf(System.currentTimeMillis());

        String name = "Khách hàng mới " + suffix;

        String email = "22130177@st.hcmuaf.edu.vn";
        String phone = "0901234567";
        String address = "123 Trần Phú, TP. Ho Chi Minh";

        //mở form thêm khách hàng
        adminCustomerPage.clickAddCustomerButton();

        //nhập thông tin khách hàng
        adminCustomerPage.enterNewCustomerInfo(name, email, phone, address);

        //gửi form thêm khách hàng
        adminCustomerPage.submitAddCustomerForm();

        //kiểm tra chuyển hướng sau khi thêm thành công
        Assert.assertTrue(
                driver.getCurrentUrl().contains("success=added"),
                "Không chuyển hướng về trang quản lý khách hàng với tham số success=added"
        );

        //kiểm tra thông báo thành công
        String actualMessage = adminCustomerPage.getAddCustomerSuccessMessage();

        Assert.assertTrue(
                actualMessage.contains("Khởi tạo tài khoản khách hàng thành công"),
                "Thông báo thêm khách hàng không chính xác"
        );

        //tìm kiếm khách hàng vừa tạo bằng email
        adminCustomerPage.searchCustomer(email);

        //kiểm tra kết quả tìm kiếm
        int customerCount = adminCustomerPage.getCustomerCount();

        Assert.assertTrue(customerCount > 0,
                "Không tìm thấy khách hàng vừa được thêm"
        );

        //kiểm tra thông tin khách hàng
        List<String> customerInfo = adminCustomerPage.getCustomerInfo(0);

        Assert.assertEquals(customerInfo.get(0), name,
                "Họ tên khách hàng không chính xác"
        );

        Assert.assertEquals(customerInfo.get(1),
                email,
                "Email khách hàng không chính xác"
        );

        Assert.assertEquals(customerInfo.get(3),
                address,
                "Địa chỉ khách hàng không chính xác"
        );

        Assert.assertEquals(customerInfo.get(4),
                phone,
                "Số điện thoại khách hàng không chính xác"
        );
    }

    // TC_ADMIN_CUSTOMER_05(Thêm khách hàng với email đã tồn tại trong hệ thống)
    @Test
    public void testAddCustomerWithExistingEmail() {
        login();

        // mở trang quản lý khách hàng
        adminCustomerPage.openAdminCustomer();
        adminCustomerPage.waitForAdminCustomer();

        // lấy email đã tồn tại trong hệ thống
        String existingEmail = "22130177@st.hcmuaf.edu.vn";

        Assert.assertFalse(existingEmail.isBlank(),
                "Email kiểm thử không được để trống");

        //tìm khách hàng bằng email
        adminCustomerPage.searchCustomer(existingEmail);

        int initialCustomerCount = adminCustomerPage.getCustomerCount();

        Assert.assertEquals(initialCustomerCount, 1,
                "Không tìm thấy duy nhất một khách hàng với email kiểm thử");

        List<String> originalCustomerInfo = adminCustomerPage.getCustomerInfo(0);

        //chuẩn bị thông tin khách hàng mới
        String newName = "Email đã có"
                + System.currentTimeMillis();

        String phone = "0901234567";
        String address = "123 Tran Phu, TP. Ho Chi Minh";

        // mở form thêm khách hàng
        adminCustomerPage.clickAddCustomerButton();

        // nhập thông tin với email đã tồn tại
        adminCustomerPage.enterNewCustomerInfo(newName, existingEmail, phone, address);

        adminCustomerPage.submitAddCustomerForm();

        //kiểm tra chuyển hướng với error=email_exists
        Assert.assertTrue(
                driver.getCurrentUrl().contains("error=email_exists"),
                "Hệ thống không chuyển hướng với tham số error=email_exists"
        );

        //kiểm tra thông báo lỗi
        String actualMessage = adminCustomerPage.getAddCustomerErrorMessage();

        Assert.assertTrue(
                actualMessage.contains("Địa chỉ Email này đã tồn tại trong hệ thống"),
                "Thông báo lỗi email đã tồn tại không chính xác"
        );

        //tìm kiếm lại email để kiểm tra dữ liệu
        adminCustomerPage.searchCustomer(existingEmail);

        int finalCustomerCount = adminCustomerPage.getCustomerCount();

        Assert.assertEquals(finalCustomerCount,
                1,
                "Hệ thống đã tạo thêm bản ghi khách hàng trùng email"
        );

        //kiểm tra thông tin khách hàng cũ không bị thay đổi
        List<String> currentCustomerInfo = adminCustomerPage.getCustomerInfo(0);

        Assert.assertEquals(currentCustomerInfo,
                originalCustomerInfo,
                "Thông tin khách hàng cũ đã bị thay đổi sau khi thêm thất bại"
        );
    }

}
