
package com.hathingan.tests;

import com.hathingan.base.BaseTest;
import com.hathingan.pages.*;
import com.hathingan.pages.auth.LoginPage;
import com.hathingan.pages.order.AddressPage;
import com.hathingan.pages.order.CheckoutPage;
import com.hathingan.pages.order.OrderDetailPage;
import com.hathingan.pages.order.OrderHistoryPage;
import com.hathingan.pages.order.payment.PaymentFailurePage;
import com.hathingan.pages.order.payment.PaymentSuccessPage;
import com.hathingan.pages.order.payment.VNPAYPage;
import com.hathingan.pages.product.ProductDetailPage;
import com.hathingan.pages.product.ProductPage;
import com.hathingan.utils.ConfigReader;
import com.hathingan.utils.TestDataCleaner;

import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class OrderTest extends BaseTest {

    private CheckoutPage checkoutPage;
    private ProductPage productPage;
    private ProductDetailPage detailPage;
    private CartPage cartPage;
    private LoginPage loginPage;
    private VNPAYPage vnPage;
    private OrderDetailPage orderDetail;
    private PaymentSuccessPage paymentSuccessPage;

    private AddressPage addressPage;

    private PaymentFailurePage paymentFailurePage;

    private OrderHistoryPage orderHistoryPage;

    private TestDataCleaner testDataCleaner;

    // Lưu ID của những đơn hàng do test case hiện tại tạo ra
    private Set<String> orderIdsToClean;


    @BeforeMethod
    public void innit() {

        checkoutPage = new CheckoutPage(driver);
        productPage = new ProductPage(driver);
        detailPage = new ProductDetailPage(driver);
        cartPage = new CartPage(driver);
        loginPage = new LoginPage(driver);
        vnPage = new VNPAYPage(driver);
        orderDetail = new OrderDetailPage(driver);
        paymentSuccessPage = new PaymentSuccessPage(driver);
        addressPage = new AddressPage(driver);
        paymentFailurePage = new PaymentFailurePage(driver);
        orderHistoryPage = new OrderHistoryPage(driver);

        testDataCleaner = new TestDataCleaner();

        // Mỗi test case quản lý danh sách ID đơn hàng riêng
        orderIdsToClean = new LinkedHashSet<>();
    }


    // Đăng nhập tài khoản
    public void login() {

        driver.get(ConfigReader.getUrl("loginPath"));

        loginPage.enterUsername(ConfigReader.get("customer.email"));
        loginPage.enterPassword(ConfigReader.get("customer.password"));

        loginPage.clickLogin();
        loginPage.waitForLoginSuccess();
    }


    // Ghi nhận ID đơn hàng cần dọn dẹp
    private void registerOrderId(String orderId) {

        if (orderId != null && !orderId.trim().isEmpty()) {

            orderIdsToClean.add(orderId.trim());

            System.out.println(
                    "[CLEANUP] Đã ghi nhận orderId: " + orderId
            );
        }
    }


    // lấy ID đơn hàng từ URL hiện tại của ứng dụng
    private void registerCurrentOrderId() {

        String currentUrl = driver.getCurrentUrl();

        if (currentUrl == null || currentUrl.isBlank()) {
            return;
        }

        try {
            java.net.URI uri = java.net.URI.create(currentUrl);
            String query = uri.getRawQuery();

            if (query == null || query.isBlank()) {
                return;
            }

            for (String param : query.split("&")) {

                String[] parts = param.split("=", 2);

                if (parts.length == 2
                        && "orderId".equals(parts[0])) {

                    String orderId =
                            java.net.URLDecoder.decode(
                                    parts[1],
                                    java.nio.charset.StandardCharsets.UTF_8
                            );

                    registerOrderId(orderId);
                    return;
                }
            }

        } catch (IllegalArgumentException e) {

            System.out.println(
                    "[CLEANUP] Không thể đọc orderId từ URL hiện tại: "
                            + currentUrl
            );
        }
    }


    // Ghi nhận ID đơn hàng sau khi mở trang chi tiết
    private void registerCurrentOrderIdFromDetail() {

        registerCurrentOrderId();
    }


    public void openCart() {

        driver.get(ConfigReader.getUrl("cartPath"));
    }


    // TC_ORDER_01 (Tạo đơn hàng với phương thức thanh toán COD)
    @Test(priority = 2)
    public void testOrderWithCOD() {

        login();

        // Chuẩn bị sản phẩm
        productPage.openProductList();
        productPage.waitForProducts();
        productPage.clickProduct(4);

        detailPage.waitForProductName();
        detailPage.clickAddToCart();

        openCart();
        cartPage.clickCheckout();

        checkoutPage.waitForCheckoutPage();
        checkoutPage.orderWithCOD();

        // Ghi nhận ID đơn hàng từ trang thành công
        registerOrderId(checkoutPage.getOrderIdFromCurrentUrl());

        Assert.assertTrue(
                checkoutPage.isOrderSuccessPage(),
                "Không chuyển đến trang đặt hàng thành công"
        );
    }


    // TC_ORDER_02 (Tạo đơn hàng với phương thức thanh toán VNPAY)
    @Test(priority = 3)
    public void testOrderWithVNPAY() {

        login();

        productPage.openProductList();
        productPage.waitForProducts();
        productPage.clickProduct(8);

        detailPage.waitForProductName();
        detailPage.clickAddToCart();

        openCart();
        cartPage.clickCheckout();

        checkoutPage.waitForCheckoutPage();
        checkoutPage.orderWithVNPAY();

        Assert.assertTrue(
                checkoutPage.isVNPAYPage()
                        || checkoutPage.isVNPAYRedirect(),
                "Không chuyển đến trang thanh toán của VNPAY"
        );

        /*
         * Lưu ý:
         * URL PaymentMethod.html?token=... của VNPay không chứa orderId.
         * Cần bổ sung cơ chế lấy orderId ngay sau khi Backend tạo đơn hàng
         * và trước khi chuyển hướng sang VNPay.
         */


    }


    // TC_ORDER_03 (Thanh toán thành công với VNPAY)
    @Test(priority = 4)
    public void testPaymentWithVNPAY() {

        login();

        productPage.openProductList();
        productPage.waitForProducts();
        productPage.clickProduct(6);

        detailPage.waitForProductName();
        detailPage.clickAddToCart();

        openCart();
        cartPage.clickCheckout();

        checkoutPage.waitForCheckoutPage();
        checkoutPage.orderWithVNPAY();

        Assert.assertTrue(
                checkoutPage.isVNPAYPage()
                        || checkoutPage.isVNPAYRedirect(),
                "Không chuyển đến trang thanh toán của VNPAY"
        );

        vnPage.selectDomesticBankMethod();
        vnPage.selectNCB();

        vnPage.enterCardNumber(ConfigReader.get("vnpay.card.number"));
        vnPage.enterCardHolder(ConfigReader.get("vnpay.card.holder"));
        vnPage.enterCardDate(ConfigReader.get("vnpay.card.date"));

        vnPage.clickContinue();
        vnPage.clickAgree();

        vnPage.enterOtp(ConfigReader.get("vnpay.otp"));
        vnPage.clickConfirm();

        paymentSuccessPage.waitForPaymentSuccessPage();

        Assert.assertTrue(
                paymentSuccessPage.isPaymentSuccessPage(),
                "Không hiển thị trang Thanh toán thành công"
        );

        paymentSuccessPage.clickViewOrderDetail();

        orderDetail.waitForPage();

        // Ghi nhận ID nếu URL chi tiết có tham số orderId
        registerCurrentOrderIdFromDetail();

        orderDetail.getPaymentStatus();

        Assert.assertTrue(
                orderDetail.isPaymentCompleted(),
                "Hiển thị trạng thái thanh toán không chính xác"
        );
    }


    // TC_ORDER_04 (Đặt hàng khi chưa có địa chỉ giao hàng)
    @Test(priority = 5)
    public void testOrderWithNoAddress() {

        driver.get(ConfigReader.getUrl("loginPath"));

        loginPage.enterUsername(ConfigReader.get("customer1.email"));
        loginPage.enterPassword(ConfigReader.get("customer1.password"));

        loginPage.clickLogin();
        loginPage.waitForLoginSuccess();

        System.out.println(
                "URL sau khi đăng nhập hoàn tất: "
                        + driver.getCurrentUrl()
        );

        // Chuẩn bị sản phẩm
        productPage.openProductList();
        productPage.waitForProducts();
        productPage.clickProduct(7);

        detailPage.waitForProductName();
        detailPage.clickAddToCart();

        openCart();
        cartPage.clickCheckout();

        checkoutPage.waitForCheckoutPage();
        checkoutPage.orderWithCOD();

        String actualMess = checkoutPage.waitForMessageEnterAddress();

        Assert.assertTrue(
                actualMess.contains("Bạn chưa có địa chỉ giao hàng"),
                "Thông báo lỗi không đúng thực tế: " + actualMess
        );

        Assert.assertFalse(
                checkoutPage.isOrderSuccessPage(),
                "Chuyển đến trang đặt hàng thành công"
        );
    }


    // TC_ORDER_05 (Đặt hàng khi số điện thoại không hợp lệ)
    @Test(priority = 6)
    public void testOrderWithInvalidPhone() {

        driver.get(ConfigReader.getUrl("loginPath"));

        loginPage.enterUsername(ConfigReader.get("customer1.email"));
        loginPage.enterPassword(ConfigReader.get("customer1.password"));

        loginPage.clickLogin();
        loginPage.waitForLoginSuccess();

        // Chuẩn bị sản phẩm
        productPage.openProductList();
        productPage.waitForProducts();
        productPage.clickProduct(7);

        detailPage.waitForProductName();
        detailPage.clickAddToCart();

        openCart();
        cartPage.clickCheckout();

        checkoutPage.waitForCheckoutPage();

        checkoutPage.clickAddressLink();
        addressPage.waitForAddressModal();

        addressPage.enterName("Nam");
        addressPage.selectFirstAvailableLocation();
        addressPage.enterStreetAddress("123 đường Trần Phú");
        addressPage.enterPhone("1234567890");

        addressPage.submitAddress();

        String actualMessage = addressPage.waitForPhoneError();

        Assert.assertTrue(
                actualMessage.contains("Số điện thoại không hợp lệ"),
                "Thông báo lỗi không đúng. Thực tế: " + actualMessage
        );

        Assert.assertTrue(
                addressPage.isAddressModalDisplayed(),
                "Form địa chỉ phải tiếp tục hiển thị để sửa số điện thoại."
        );
    }


    // TC_ORDER_06 (Đặt hàng thanh toán khi chưa đăng nhập)
    @Test(priority = 1)
    public void testCheckoutWithoutLogin() {

        productPage.openProductList();
        productPage.waitForProducts();
        productPage.clickProduct(7);

        detailPage.waitForProductName();
        detailPage.clickAddToCart();

        openCart();
        cartPage.clickCheckout();

        Assert.assertTrue(
                driver.getCurrentUrl().toLowerCase().contains("/login"),
                "Người dùng chưa đăng nhập phải chuyển đến trang đăng nhập"
        );

        Assert.assertFalse(
                driver.getCurrentUrl().toLowerCase().contains("/thanh-toán"),
                "Người dùng chưa đăng nhập không thể thực hiện thanh toán"
        );
    }


    // TC_ORDER_07 (Thực hiện thanh toán khi giỏ hàng trống)
    @Test(priority = 8)
    public void testCheckoutWithEmptyCart() {

        login();
        openCart();

        Assert.assertTrue(
                cartPage.isCartEmpty(),
                "Giỏ hàng phải trống"
        );

        Assert.assertTrue(
                driver.getCurrentUrl().contains("/gio-hang"),
                "Người dùng không nên được chuyển sang trang thanh toán khi giỏ hàng trống"
        );

        Assert.assertFalse(
                driver.getCurrentUrl().toLowerCase().contains("/thanh-toan"),
                "Không chuyển sang trang thanh toán khi giỏ hàng trống"
        );
    }


    // TC_ORDER_08 (Kiểm tra thông tin đặt hàng sau khi đặt hàng thanh toán bằng COD)
    @Test(priority = 7)
    public void testOrderDetailAfterCOD() {

        login();

        // Chuẩn bị sản phẩm
        productPage.openProductList();
        productPage.waitForProducts();
        productPage.clickProduct(7);

        detailPage.waitForProductName();
        detailPage.clickAddToCart();

        openCart();
        cartPage.clickCheckout();

        checkoutPage.waitForCheckoutPage();

        // Lưu dữ liệu trước khi đặt hàng
        List<String> expectedNames = checkoutPage.getSumProductNames();
        List<String> expectedQuantities = checkoutPage.getSummaryQuantities();
        List<String> expectedSubtotals = checkoutPage.getSummarySubtotals();

        String expectedAddress = checkoutPage.getSummaryAddress();
        String expectedTotal = checkoutPage.getSummaryTotal();

        Assert.assertFalse(
                expectedNames.isEmpty(),
                "Giỏ hàng phải có ít nhất một sản phẩm."
        );

        Assert.assertEquals(
                expectedNames.size(),
                expectedQuantities.size(),
                "Số lượng thông tin sản phẩm và số lượng hàng không khớp"
        );

        Assert.assertEquals(
                expectedNames.size(),
                expectedSubtotals.size(),
                "Số sản phẩm và danh sách thành tiền không khớp"
        );

        Assert.assertFalse(
                expectedAddress.isBlank(),
                "Địa chỉ giao hàng phải có dữ liệu"
        );

        checkoutPage.orderWithCOD();

        Assert.assertTrue(
                checkoutPage.isOrderSuccessPage(),
                "Không chuyển đến trang đặt hàng thành công"
        );

        String orderId = checkoutPage.getOrderIdFromCurrentUrl();

        registerOrderId(orderId);

        // Mở trang chi tiết
        String detailUrl = ConfigReader.getUrl("orderDetailPath")
                + "?orderId=" + orderId;

        driver.get(detailUrl);

        OrderDetailPage orderDetailPage = new OrderDetailPage(driver);
        orderDetailPage.waitForPage();

        Assert.assertEquals(
                orderDetailPage.getProductNames(),
                expectedNames,
                "Tên sản phẩm trong chi tiết đơn hàng không khớp."
        );

        Assert.assertEquals(
                orderDetailPage.getProductQuantities(),
                expectedQuantities,
                "Số lượng sản phẩm trong chi tiết đơn hàng không khớp."
        );

        Assert.assertEquals(
                checkoutPage.normalizeMoneyList(
                        orderDetailPage.getProductSubtotals()
                ),
                checkoutPage.normalizeMoneyList(expectedSubtotals),
                "Thành tiền từng sản phẩm không khớp"
        );

        Assert.assertEquals(
                checkoutPage.normalizeText(
                        orderDetailPage.getShippingAddress()
                ),
                checkoutPage.normalizeText(expectedAddress),
                "Địa chỉ nhận hàng trong chi tiết đơn không khớp"
        );

        Assert.assertTrue(
                orderDetailPage.getPaymentMethod().contains("COD"),
                "Phương thức thanh toán phải là COD"
        );

        Assert.assertFalse(
                orderDetailPage.getOrderStatus().isBlank(),
                "Trang chi tiết phải hiển thị trạng thái đơn hàng"
        );

        Assert.assertFalse(
                orderDetailPage.isPaymentStatusDisplayed(),
                "Trang hiện tại không hiển thị trạng thái thanh toán cho COD"
        );

        Assert.assertEquals(
                checkoutPage.normalizeMoney(
                        orderDetailPage.getFinalAmount()
                ),
                checkoutPage.normalizeMoney(expectedTotal),
                "Tổng tiền trong chi tiết đơn hàng không khớp"
        );
    }


    // TC_ORDER_09 (Thanh toán VNPay thất bại khi người dùng hủy giao dịch)
    @Test(priority = 9)
    public void testCancelVNPayPayment() {

        login();

        productPage.openProductList();
        productPage.waitForProducts();
        productPage.clickProduct(8);

        detailPage.waitForProductName();
        detailPage.clickAddToCart();

        openCart();
        cartPage.clickCheckout();

        checkoutPage.waitForCheckoutPage();
        checkoutPage.orderWithVNPAY();

        Assert.assertTrue(
                checkoutPage.isVNPAYPage()
                        || checkoutPage.isVNPAYRedirect(),
                "Không chuyển đến trang thanh toán của VNPAY"
        );

        vnPage.selectDomesticBankMethod();
        vnPage.selectNCB();

        vnPage.enterCardNumber(ConfigReader.get("vnpay.card.number"));
        vnPage.enterCardHolder(ConfigReader.get("vnpay.card.holder"));
        vnPage.enterCardDate(ConfigReader.get("vnpay.card.date"));

        vnPage.clickContinue();
        vnPage.clickAgree();

        vnPage.enterOtp(ConfigReader.get("vnpay.otp"));
        vnPage.clickCancelPayment();
        vnPage.waitForCancelConfirmationAndClickCancel();

        paymentFailurePage.waitForPage();

        Assert.assertEquals(
                paymentFailurePage.getFailureTitle(),
                "Thanh toán chưa thành công",
                "Tiêu đề trang thanh toán thất bại không đúng"
        );

        Assert.assertFalse(
                paymentFailurePage.getFailureMessage().isBlank(),
                "Trang phải hiển thị thông báo lý do giao dịch thất bại"
        );

        Assert.assertTrue(
                paymentFailurePage.isOrderInfoDisplayed(),
                "Trang thất bại phải hiển thị thông tin đơn hàng"
        );

        paymentFailurePage.clickViewOrderDetail();

        orderDetail.waitForPage();

        // Ghi nhận ID nếu URL trang chi tiết chứa orderId
        registerCurrentOrderIdFromDetail();

        Assert.assertTrue(
                orderDetail.getPaymentMethod().contains("VNPay"),
                "Phương thức thanh toán của đơn hàng phải là VNPay"
        );

        Assert.assertEquals(
                orderDetail.getPaymentStatus(),
                "Thất bại",
                "Trạng thái thanh toán phải là Thất bại sau khi hủy giao dịch"
        );
    }


    // TC_ORDER_10 (Hủy đơn hàng thanh toán bằng COD)
    @Test(priority = 10)
    public void testCancelOrderCOD() {

        login();

        // Thêm sản phẩm vào giỏ hàng
        productPage.openProductList();
        productPage.waitForProducts();
        productPage.clickProduct(3);

        detailPage.waitForProductName();
        detailPage.clickAddToCart();

        // Mở trang thanh toán
        openCart();
        cartPage.clickCheckout();

        checkoutPage.waitForCheckoutPage();

        // Tạo đơn COD và lấy orderId
        String orderId = checkoutPage.submitCodOrderAndGetId(checkoutPage);

        registerOrderId(orderId);

        // Mở trang chi tiết đơn vừa tạo
        driver.get(
                ConfigReader.getUrl("orderDetailPath")
                        + "?orderId=" + orderId
        );

        orderDetail.waitForPage();

        Assert.assertTrue(
                orderDetail.getPaymentMethod().contains("COD"),
                "Đơn hàng phải sử dụng phương thức thanh toán COD"
        );

        Assert.assertEquals(
                orderDetail.getOrderStatus(),
                "Chờ xử lý",
                "Đơn hàng mới tạo phải ở trạng thái chờ xử lý"
        );

        Assert.assertTrue(
                orderDetail.isCancelButtonDisplayed(),
                "Nút Hủy đơn hàng phải hiển thị khi đơn đang chờ xử lý"
        );

        orderDetail.clickCancelOrderButton();
        orderDetail.acceptCancelOrderAlert();

        orderDetail.waitForOrderStatus("Đã hủy");

        Assert.assertEquals(
                orderDetail.getOrderStatus(),
                "Đã hủy",
                "Đơn hàng COD phải chuyển sang trạng thái đã hủy"
        );

        Assert.assertFalse(
                orderDetail.isCancelButtonDisplayed(),
                "Nút Hủy đơn hàng không nên xuất hiện sau khi hủy thành công"
        );
    }


    // TC_ORDER_11 (Hủy đơn hàng thanh toán bằng VNPay)
    @Test(priority = 11)
    public void testCancelOrderVNPay() {

        login();

        // Thêm sản phẩm vào giỏ hàng
        productPage.openProductList();
        productPage.waitForProducts();
        productPage.clickProduct(8);

        detailPage.waitForProductName();
        detailPage.clickAddToCart();

        // Mở trang thanh toán và chọn VNPay
        openCart();
        cartPage.clickCheckout();

        checkoutPage.waitForCheckoutPage();
        checkoutPage.orderWithVNPAY();

        Assert.assertTrue(
                checkoutPage.isVNPAYPage()
                        || checkoutPage.isVNPAYRedirect(),
                "Không chuyển đến trang thanh toán VNPay"
        );

        // Thực hiện các bước thanh toán trên VNPay
        vnPage.selectDomesticBankMethod();
        vnPage.selectNCB();

        vnPage.enterCardNumber(ConfigReader.get("vnpay.card.number"));
        vnPage.enterCardHolder(ConfigReader.get("vnpay.card.holder"));
        vnPage.enterCardDate(ConfigReader.get("vnpay.card.date"));

        vnPage.clickContinue();
        vnPage.clickAgree();

        vnPage.enterOtp(ConfigReader.get("vnpay.otp"));
        vnPage.clickConfirm();

        paymentSuccessPage.waitForPaymentSuccessPage();
        paymentSuccessPage.clickViewOrderDetail();

        orderDetail.waitForPage();

        // Ghi nhận ID nếu URL trang chi tiết chứa orderId
        registerCurrentOrderIdFromDetail();

        Assert.assertTrue(
                orderDetail.getPaymentMethod().contains("VNPay"),
                "Đơn hàng phải sử dụng phương thức thanh toán VNPay"
        );

        Assert.assertEquals(
                orderDetail.getOrderStatus(),
                "Chờ xử lý",
                "Đơn hàng phải ở trạng thái chờ xử lý để thực hiện hủy"
        );

        Assert.assertTrue(
                orderDetail.isCancelButtonDisplayed(),
                "Nút hủy đơn hàng phải hiển thị"
        );

        orderDetail.clickCancelOrderButton();
        orderDetail.acceptCancelOrderAlert();

        orderDetail.waitForOrderStatus("Đã hủy");

        Assert.assertEquals(
                orderDetail.getOrderStatus(),
                "Đã hủy",
                "Đơn hàng VNPay phải chuyển sang trạng thái đã hủy"
        );

        Assert.assertFalse(
                orderDetail.isCancelButtonDisplayed(),
                "Nút Hủy đơn hàng không nên hiển thị sau khi hủy thành công"
        );
    }


    // TC_ORDER_12 (Kiểm tra đơn hàng trong lịch sử đơn hàng)
    @Test(priority = 12)
    public void testOrderInHistory() {

        login();

        // Chuẩn bị sản phẩm
        productPage.openProductList();
        productPage.waitForProducts();
        productPage.clickProduct(3);

        detailPage.waitForProductName();
        detailPage.clickAddToCart();

        openCart();
        cartPage.clickCheckout();

        checkoutPage.waitForCheckoutPage();

        String orderId = checkoutPage.submitCodOrderAndGetId(checkoutPage);

        registerOrderId(orderId);

        driver.get(
                ConfigReader.getUrl("orderDetailPath")
                        + "?orderId=" + orderId
        );

        orderDetail.waitForPage();

        String expectedOrderCode = orderDetail.getOrderCode();
        String expectedTotal = orderDetail.getFinalAmount();

        Assert.assertTrue(
                orderDetail.getPaymentMethod().contains("COD"),
                "Đơn vừa tạo phải sử dụng phương thức COD."
        );

        OrderHistoryPage historyPage = new OrderHistoryPage(driver);

        historyPage.open();
        historyPage.waitForOrderCode(expectedOrderCode);

        Assert.assertTrue(
                historyPage.hasOrder(expectedOrderCode),
                "Đơn vừa tạo không xuất hiện trong lịch sử"
        );

        Assert.assertEquals(
                historyPage.getOrderCode(expectedOrderCode),
                expectedOrderCode,
                "Mã đơn trong lịch sử không khớp"
        );

        Assert.assertFalse(
                historyPage.getOrderStatus(expectedOrderCode).isBlank(),
                "Lịch sử phải hiển thị trạng thái đơn hàng"
        );

        Assert.assertEquals(
                checkoutPage.normalizeMoney(
                        historyPage.getOrderTotal(expectedOrderCode)
                ),
                checkoutPage.normalizeMoney(expectedTotal),
                "Tổng tiền trong lịch sử không khớp với chi tiết đơn"
        );

        Assert.assertFalse(
                historyPage.getOrderDate(expectedOrderCode).isBlank(),
                "Lịch sử phải hiển thị ngày tạo đơn"
        );

        Assert.assertTrue(
                historyPage.getDetailHref(expectedOrderCode)
                        .contains("orderId=" + orderId),
                "Liên kết Chi tiết đang trỏ tới sai đơn hàng"
        );
    }


    // TC_ORDER_13 (Mở chi tiết đơn hàng từ lịch sử đơn hàng)
    @Test(priority = 13)
    public void testOrderDetailsFromHistory() {

        login();

        // Thêm sản phẩm vào giỏ hàng
        productPage.openProductList();
        productPage.waitForProducts();
        productPage.clickProduct(3);

        detailPage.waitForProductName();
        detailPage.clickAddToCart();

        openCart();
        cartPage.clickCheckout();

        checkoutPage.waitForCheckoutPage();

        String orderId = checkoutPage.submitCodOrderAndGetId(checkoutPage);

        registerOrderId(orderId);

        driver.get(
                ConfigReader.getUrl("orderDetailPath")
                        + "?orderId=" + orderId
        );

        orderDetail.waitForPage();

        String expectedOrderCode = orderDetail.getOrderCode();
        String expectedStatus = orderDetail.getOrderStatus();

        List<String> expectedProductNames =
                orderDetail.getProductNames();

        List<String> expectedQuantities =
                orderDetail.getProductQuantities();

        List<String> expectedSubtotals =
                orderDetail.getProductSubtotals();

        String expectedAddress = orderDetail.getShippingAddress();
        String expectedTotal = orderDetail.getFinalAmount();
        String expectedPaymentMethod = orderDetail.getPaymentMethod();

        Assert.assertFalse(
                expectedOrderCode.isBlank(),
                "Đơn hàng phải có mã đơn"
        );

        Assert.assertFalse(
                expectedProductNames.isEmpty(),
                "Đơn hàng phải có ít nhất một sản phẩm"
        );

        orderHistoryPage.open();
        orderHistoryPage.waitForOrderCode(expectedOrderCode);

        Assert.assertTrue(
                orderHistoryPage.hasOrder(expectedOrderCode),
                "Không tìm thấy đơn vừa tạo trong lịch sử"
        );

        String detailHref =
                orderHistoryPage.getDetailHref(expectedOrderCode);

        Assert.assertTrue(
                detailHref.contains("orderId=" + orderId),
                "Liên kết chi tiết không trỏ đến đơn hàng đã chọn"
        );

        orderHistoryPage.clickOrderDetails(expectedOrderCode);

        WebDriverWait wait = new WebDriverWait(
                driver, java.time.Duration.ofSeconds(10)
        );

        wait.until(d ->
                d.getCurrentUrl().contains("/chi-tiet-don-hang")
                        && d.getCurrentUrl().contains("orderId=" + orderId)
        );

        orderDetail.waitForPage();

        Assert.assertEquals(
                orderDetail.getOrderCode(),
                expectedOrderCode,
                "Trang chi tiết hiển thị sai đơn hàng"
        );

        Assert.assertEquals(
                orderDetail.getOrderStatus(),
                expectedStatus,
                "Trạng thái đơn hàng không khớp"
        );

        Assert.assertEquals(
                orderDetail.getProductNames(),
                expectedProductNames,
                "Danh sách sản phẩm không khớp"
        );

        Assert.assertEquals(
                orderDetail.getProductQuantities(),
                expectedQuantities,
                "Số lượng sản phẩm không khớp"
        );

        Assert.assertEquals(
                checkoutPage.normalizeMoneyList(
                        orderDetail.getProductSubtotals()
                ),
                checkoutPage.normalizeMoneyList(expectedSubtotals),
                "Thành tiền từng sản phẩm không khớp."
        );

        Assert.assertEquals(
                checkoutPage.normalizeText(
                        orderDetail.getShippingAddress()
                ),
                checkoutPage.normalizeText(expectedAddress),
                "Địa chỉ nhận hàng không khớp"
        );

        Assert.assertEquals(
                checkoutPage.normalizeMoney(
                        orderDetail.getFinalAmount()
                ),
                checkoutPage.normalizeMoney(expectedTotal),
                "Tổng tiền đơn hàng không khớp"
        );

        Assert.assertEquals(
                orderDetail.getPaymentMethod(),
                expectedPaymentMethod,
                "Phương thức thanh toán không khớp"
        );

        Assert.assertTrue(
                orderDetail.getPaymentMethod().contains("COD"),
                "Đơn hàng phải sử dụng phương thức thanh toán COD"
        );
    }


    // Dọn dẹp các đơn hàng do test case hiện tại tạo ra
    @AfterMethod(alwaysRun = true)
    public void cleanUpOrderTestData() {

        if (testDataCleaner == null || orderIdsToClean == null) {
            return;
        }
        RuntimeException cleanupError = null;
        //xóa đơn hàng theo ID
        for (String orderId : orderIdsToClean) {

            try {

                testDataCleaner.deleteOrderById(orderId);

            } catch (RuntimeException e) {

                if (cleanupError == null) {
                    cleanupError = new RuntimeException(
                            "Có lỗi khi dọn dẹp đơn hàng kiểm thử"
                    );
                }

                cleanupError.addSuppressed(e);
            }
        }
        orderIdsToClean.clear();

        // Báo lỗi nếu có đơn hàng không được dọn dẹp
        if (cleanupError != null) {
            throw cleanupError;
        }
    }
}
