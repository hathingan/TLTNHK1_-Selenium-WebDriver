package com.hathingan.tests.admin;

import com.hathingan.base.BaseTest;
import com.hathingan.pages.auth.LoginPage;
import com.hathingan.pages.admin.AdminOrderPage;
import com.hathingan.utils.ConfigReader;
import com.hathingan.utils.TestDataCleaner;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.Arrays;
import java.util.List;

public class AdminOrderTest extends BaseTest {
    private AdminOrderPage adminOrderPage;
    private LoginPage loginPage;
    private TestDataCleaner testDataCleaner;

    @BeforeMethod
    public void init(){

        adminOrderPage = new AdminOrderPage(driver);
        loginPage = new LoginPage(driver);
        testDataCleaner = new TestDataCleaner();
        login();

    }
    //đăng nhập tài khoản admin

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

    //TC_ADMIN_ORDER_01(Kiểm tra trang quản lý đơn hàng hiển thị đầy đủ thông tin)
    @Test(priority = 1)
    public void testOpenAdminOrders(){
        adminOrderPage.openOrders();

        System.out.println("URL sau khi mở trang quản trị: "
                + driver.getCurrentUrl());


        //kiẻm tra tiêu đề trang
        Assert.assertEquals(adminOrderPage.getTitle(), "Quản lý đơn hàng",
                "Tiêu đề không trùng khớp");

        //kiểm tra bảng đơn hàng được hiển thị
        Assert.assertTrue(adminOrderPage.isOrdersTableDisplayed(),"Bảng danh sách đơn hàng không được hiển thị");

        //kiểm tra tiêu đề các cột
        List<String> headers = Arrays.asList(
                "Mã đơn",
                "Khách hàng",
                "Ngày đặt",
                "Tổng tiền",
                "Phương thức TT",
                "Trạng thái đơn",
                "Trạng thái thanh toán",
                "Thao tác" );
        Assert.assertEquals(adminOrderPage.getHeaders(), headers,
                "Tên các cột không đúng");

        //kiểm tra thông báo lỗi
        Assert.assertFalse(adminOrderPage.isErrorBoxDisplayed(),
                "Thông báo lỗi: " +adminOrderPage.getErrorMessage());

        //kiểm tra danh sách đơn hàng
        int orderCount = adminOrderPage.getOrderRowCount();
        Assert.assertTrue(orderCount  > 0 ,
                "Danh sách đơn hàng không có dữ liệu");

        //kiểm tra thông tin của từng đơn hàng
        String[] fieldNames = {
                "Mã đơn",
                "Khách hàng",
                "Ngày đặt",
                "Tổng tiền",
                "Phương thức thanh toán",
                "Trạng thái đơn",
                "Trạng thái thanh toán"
        };

        for (int rowIndex = 0; rowIndex < orderCount; rowIndex++) {
            for (int columnIndex = 0;
                 columnIndex < fieldNames.length;
                 columnIndex++) {

                String actualValue = adminOrderPage.getOrderCellText(
                        rowIndex,
                        columnIndex);

                Assert.assertFalse(actualValue.isBlank(),
                        "Đơn hàng tại dòng " + (rowIndex + 1)
                                + " bị thiếu thông tin: "
                                + fieldNames[columnIndex]);
            }
        }

    }

    //TC_ADMIN_ORDER_02(Tìm kiếm đơn hàng theo mã đơn, tên khách hàng)
    @Test(priority = 2)
    public void testSearchOrderByCodeOrCusName(){

        //mỏ danh sach đơn
        adminOrderPage.openOrders();

        //tìm kiếm đơn hàng theo mã đơn
        String expectedOrderCode = "ORD17921642877284641";
        adminOrderPage.searchOrders(expectedOrderCode);
        List<String>orderCodes = adminOrderPage.getOrderCodes();
        Assert.assertEquals(orderCodes.size(), 1,
                "Kết quả tìm kiếm theo mã đơn phải có đúng 1 hàng");

        //mã đơn hiển thị trùng khớp với mã tìm kiếm
        Assert.assertEquals(orderCodes.get(0), expectedOrderCode,
                "Mã đơn được hiênr thị phải trungf khớp");

        //tìm theo tên khách hàng
        String expectedName = "Nam";
        adminOrderPage.searchOrders(expectedName);
        List<String>cusNames = adminOrderPage.getCustomerNames();

        //kiểm tra danh sách hiển thị
        Assert.assertFalse(cusNames.isEmpty(), "Không tìm thấy đơn hàng theo tên khách hàng được chọn");

        for(String name: cusNames){
            Assert.assertTrue(name.toLowerCase().contains(expectedName.toLowerCase()),
                    "Tên khách hàng không khớp với từ khóa: " +name);
        }
    }

    //TC_ADMIN_ORDER_03(Lọc đơn hàng theo trạng thái)
    @Test(priority = 3)
    public void testFilterOrderByStatus(){
        adminOrderPage.openOrders();

        //kiểm tra bảng danh sách đơn hàng được hiển thị
        Assert.assertTrue(adminOrderPage.isOrdersTableDisplayed(),
                "Bảng danh sách đơn hàng không được hiên thị");

        //lọc đơn hàng
        String expectedStatus = "Chờ xử lý";
        adminOrderPage.filterOrderByStatus("pending");

        //lấy số lượng đơn sau khi lọc
        int orderCount = adminOrderPage.getOrderRowCount();
        Assert.assertTrue(orderCount >0 , "" +
                "Không tìm thấy đơn hàng ở trạng thái " + expectedStatus );

        //kiểm tra trạng thái của tất cả các đơn sau khi lọc
        for(int row = 0; row <orderCount; row++){
            String actualStatus = adminOrderPage.getOrderCellText(row, 5);

            Assert.assertEquals(actualStatus, expectedStatus,
                    "Đơn hàng tại dòng "+ (row+1) +" không thuộc trạng thái được lọc"
                    );
        }
    }

    //TC_ADMIN_ORDER_04(Xác nhận hủy đơn hàng)
    @Test(priority = 4)
    public void testCancelOrderUpdatesStatusToCancelled() {
        //lấy mã đơn hàng
        String orderCode = ConfigReader.get("cancelOrderCode");

        Assert.assertFalse(orderCode.trim().isEmpty(),
                "Mã đơn hàng kiểm thử không được để trống");

        //khôi phục trạng thái đơn hàng trước khi kiểm thử
        testDataCleaner.restoreOrderStatus(orderCode);

        adminOrderPage.openOrders();
        adminOrderPage.waitForOrdersLoaded();

        adminOrderPage.searchOrders(orderCode);

        //kiểm tra trạng thái ban đầu
        String initialStatus = adminOrderPage.getOrderStatusByCode(orderCode);

        Assert.assertEquals(initialStatus,
                "Chờ xử lý",
                "Đơn hàng phải ở trạng thái Chờ xử lý trước khi hủy");
        //nhấn hủy
        adminOrderPage.clickCancelOrder(orderCode);

       //xác nhận hủy
        adminOrderPage.confirmCancelOrder();

        //chờ cập nhật trạng thái
        String updatedStatus = adminOrderPage.waitForOrderStatus(orderCode,
                "Đã hủy");

        //kiểm tra trạng thái "Đã hủy"
        Assert.assertEquals(updatedStatus,
                "Đã hủy",
                "Trạng thái đơn hàng chưa được cập nhật thành Đã hủy");
    }

    //TC_ADMIN_ORDER_05(Xác nhận đơn đối với các đơn ở trạng thái chờ xử lý)
    @Test(priority = 7)
    public void testConfirmOrderUpdatesStatusToConfirmed() {

        String orderCode = ConfigReader.get("confirmOrderCode");
        Assert.assertNotNull(orderCode,
                "Chưa cấu hình mã đơn hàng cần xác nhận");
        Assert.assertFalse(orderCode.trim().isEmpty(),
                "Mã đơn hàng không được để trống");

        //khôi phục trạng thái đơn hàng trước khi kiểm thử
        testDataCleaner.restoreOrderStatus(orderCode);

        System.out.println("[DEBUG] Mã đơn hàng kiểm thử: " + orderCode);
        adminOrderPage.openOrders();
        adminOrderPage.waitForOrdersLoaded();

        //tìm đơn hàng theo mã
        adminOrderPage.searchOrders(orderCode);

        // Kiểm tra trạng thái ban đầu
        String initialStatus = adminOrderPage.getOrderStatusByCode(orderCode);

        System.out.println("[DEBUG] Trạng thái trước khi xác nhận: "
                + initialStatus);

        Assert.assertEquals(initialStatus,
                "Chờ xử lý",
                "Đơn hàng phải ở trạng thái Chờ xử lý trước khi xác nhận");

        //mở menu thao tác và nhấn xác nhận
        adminOrderPage.clickConfirmOrder(orderCode);
        String updatedStatus = adminOrderPage.waitForOrderStatus(orderCode,
                "Đã xác nhận");

        // kiểm tra kết quả
        Assert.assertEquals(
                updatedStatus,
                "Đã xác nhận",
                "Trạng thái đơn hàng chưa chuyển thành Đã xác nhận");
    }

    //TC_ADMIN_ORDER_06(Tìm tên khách hàng không tồn tại trong danh sách)
    @Test(priority = 6)
    public void testSearchOrderByCusnameNotExist(){
        adminOrderPage.openOrders();
        adminOrderPage.waitForOrdersLoaded();

        String cusName = "Ngân";
        adminOrderPage.searchOrders(cusName);
        int orderCount = adminOrderPage.getOrderRowCount();

        //kiểm tra dữ liệu hiển thị
        Assert.assertEquals(orderCount, 0 ,
                "Tìm thấy đơn hàng");


        Assert.assertEquals(adminOrderPage.getMessegeEmpty(),
                "Không có dữ liệu phù hợp",
                "Thông báo không khớp với mong đợi");

        Assert.assertFalse(adminOrderPage.isErrorBoxDisplayed(),
                "Không hiển thị thông báo khi không tìm thấy khách hàng");
    }

    //TC_ADMIN_ORDER_07(Tìm đơn hàng với mã đơn không tồn tại trong hệ thống)
    @Test(priority = 5)
    public void testSearchOrderByOrderCodeNotExist(){
        adminOrderPage.openOrders();
        adminOrderPage.waitForOrdersLoaded();

        String expectedOrderCode = "ORD123";
        adminOrderPage.searchOrders(expectedOrderCode);
        int orderCount = adminOrderPage.getOrderRowCount();

        //kiểm tra dữ liệu hiển thị
        Assert.assertEquals(orderCount, 0 ,
                "Tìm thấy đơn hàng");


        Assert.assertEquals(adminOrderPage.getMessegeEmpty(),
                "Không có dữ liệu phù hợp",
                "Thông báo không khớp với mong đợi");

        Assert.assertFalse(adminOrderPage.isErrorBoxDisplayed(),
                "Không hiển thị thông báo khi không tìm thấy khách hàng");
    }
}
