package com.hathingan.tests;

import com.hathingan.base.BaseTest;
import com.hathingan.pages.*;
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
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.time.Duration;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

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

    }

    //đăng nhập tài khoản
    public void login() {
        HomePage home = new HomePage(driver);
        home.clickIconUser();
        loginPage.enterUsername(ConfigReader.get("test.email"));
        loginPage.enterPassword(ConfigReader.get("test.password"));
        loginPage.clickLogin();
    }

    public void openCart() {
        driver.get(ConfigReader.getUrl("cartPath"));
    }


    //TC_ORDER_01 (Tạo đơn hàng với phương thức thanh toán COD)
    @Test
    public void testOrderWithCOD() {
        login();
        //chuẩn bị sản phẩm
        productPage.openProductList();
        productPage.waitForProducts();
        productPage.clickProduct(3);
        detailPage.waitForProductName();
        detailPage.clickAddToCart();
        openCart();
        cartPage.clickCheckout();
        checkoutPage.waitForCheckoutPage();
        checkoutPage.orderWithCOD();

        Assert.assertTrue(checkoutPage.isOrderSuccessPage(),
                "Không chuyển đến trang đặt hàng thành công");

    }

    //TC_ORDER_02 (Tạo đơn hàng với phương thức thanh toán VNPAY)
    @Test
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

        Assert.assertTrue(checkoutPage.isVNPAYPage() || checkoutPage.isVNPAYRedirect(),
                "Không chuyển đến trang thanh toán của VNPAY");

    }

    //TC_ORDER_03(Thanh toán thành công với VNPAY)

    @Test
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

        Assert.assertTrue(checkoutPage.isVNPAYPage() || checkoutPage.isVNPAYRedirect(),
                "Không chuyển đến trang thanh toán của VNPAY");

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
        Assert.assertTrue(paymentSuccessPage.isPaymentSuccessPage(),
                "Không hiển thị trang Thanh toán thành công"
        );

        paymentSuccessPage.clickViewOrderDetail();
        orderDetail.getPaymentStatus();
        Assert.assertTrue(orderDetail.isPaymentCompleted(),
                "Hiển thị trạng thái thanh toán không chính xác");


    }

    //TC_ORDER_04 ( Đặt hàng khi chưa có địa chỉ giao hàng)
    @Test
    public void testOrderWithNoAddress() {
        login();
        //chuẩn bị sản phẩm
        productPage.openProductList();
        productPage.waitForProducts();
        productPage.clickProduct(7);
        detailPage.waitForProductName();
        detailPage.clickAddToCart();
        openCart();
        cartPage.clickCheckout();
        checkoutPage.waitForCheckoutPage();
        checkoutPage.orderWithCOD();

//        Assert.assertTrue(checkoutPage.isNoAddressHintDisplayed(),
//                "Không hiển thị gợi ý thông báo chưa có địa chỉ trên giao diện");

        checkoutPage.orderWithCOD();

        String actualMess = checkoutPage.waitForMessageEnterAddress();

        Assert.assertTrue(actualMess.contains("Vui lòng nhập đầy đủ số điện thoại và địa chỉ giao hàng."),
                "Thông báo lỗi không đúng thực tế " + actualMess);

        //không chuyển đến trang đặt hàng thành công
        Assert.assertFalse(checkoutPage.isOrderSuccessPage(),
                "Chuyển đến trang đặt hàng thành công");
    }

    //TC_ORDER_05(Đặt hàng khi số điẹn thoại không hợp lệ)
    @Test
    public void testOrderWithInvalidPhone() {

        login();
        //chuẩn bị sản phẩm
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
        addressPage.enterStreetAddress("123 Duong Test");
        addressPage.enterPhone("1234567890"); //nhâpj sai định dnagj sdt
        addressPage.submitAddress();
        String actualMessage = addressPage.waitForPhoneError();

        Assert.assertTrue(
                actualMessage.contains("Số điện thoại không hợp lệ"),
                "Thông báo lỗi không đúng. Thực tế: " + actualMessage
        );

        // form vẫn mở để người dùng sửa thông tin
        Assert.assertTrue(
                addressPage.isAddressModalDisplayed(),
                "Form địa chỉ phải tiếp tục hiển thị để sửa số điện thoại."
        );

    }

    //TC_ORDER_06(Đặt hàng thanh toán khi chưa đăng nhập)
    @Test
    public void testCheckoutWithoutLogin(){
        productPage.openProductList();
        productPage.waitForProducts();
        productPage.clickProduct(7);
        detailPage.waitForProductName();
        detailPage.clickAddToCart();
        openCart();
        cartPage.clickCheckout();

        //trang login xuất hiện
        Assert.assertTrue(driver.getCurrentUrl().toLowerCase().contains("/login"),
                "Người dùng chưa đăng nhập phải chuyển đến trang đăng nhập");

        Assert.assertFalse(driver.getCurrentUrl().toLowerCase().contains("/thanh-toán"),
                "Người dùng chưa đăng nhập không thể thực hiện thanh toán");

    }

    //TC_ORDER_07(Thực hiện thanh toán khi giỏ hàng trống)
    @Test
    public void testCheckoutWithEmptyCart(){
        login();
        openCart();
        Assert.assertTrue(cartPage.isCartEmpty(),
                "Giỏ hàng phải trống");

        //kiểm tra người dùng vẫn ở trang giỏ hàng
        Assert.assertTrue(
                driver.getCurrentUrl().contains("/gio-hang"),
                "Người dùng không nên được chuyển sang trang thanh toán khi giỏ hàng trống"
        );

        //kiểm tra chuyển hướng đến trang thanh toán
        Assert.assertFalse(driver.getCurrentUrl().toLowerCase().contains("/thanh-toan"),
                "Không chuyển sang trang thanh toán khi giỏ hàng trống");

    }
    //TC_ORDER_08(Kiểm tra thông tin đặt hàng sau khi đặt hàng thanh toán bằng COD)
    @Test
    public void testOrderDetailAfterCOD(){
        login();
        //chuẩn bị sản phẩm
        productPage.openProductList();
        productPage.waitForProducts();
        productPage.clickProduct(7);
        detailPage.waitForProductName();
        detailPage.clickAddToCart();
        openCart();
        cartPage.clickCheckout();
        checkoutPage.waitForCheckoutPage();

        //lưu dữ liệu trước khi đặt hàng
        List<String> expectedNames = checkoutPage.getSumProductNames();

        List<String> expectedQuantities = checkoutPage.getSummaryQuantities();

        List<String> expectedSubtotals = checkoutPage.getSummarySubtotals();

        String expectedAddress = checkoutPage.getSummaryAddress();

        String expectedTotal = checkoutPage.getSummaryTotal();

        // kiểm tra dữ liệu đầu vào đã có
        Assert.assertFalse(expectedNames.isEmpty(),
                "Giỏ hàng phải có ít nhất một sản phẩm.");

        Assert.assertEquals(
                expectedNames.size(),
                expectedQuantities.size(),
                "Số lượng thông tin sản phẩm và số lượng hàng không khớp."
        );

        Assert.assertEquals(
                expectedNames.size(),
                expectedSubtotals.size(),
                "Số sản phẩm và danh sách thành tiền không khớp."
        );

        Assert.assertFalse(
                expectedAddress.isBlank(),
                "Địa chỉ giao hàng phải có dữ liệu."
        );

        checkoutPage.orderWithCOD();
        Assert.assertTrue(checkoutPage.isOrderSuccessPage(),
                "Không chuyển đến trang đặt hàng thành công");
        //lấy orderId từ url của trang
        String successUrl = driver.getCurrentUrl();

        Matcher matcher = Pattern
                .compile("[?&]orderId=(\\d+)")
                .matcher(successUrl);

        Assert.assertTrue(
                matcher.find(),
                "Không tìm thấy orderId trong URL trang thành công."
        );

        String orderId = matcher.group(1);
        //mở trang chi tiết
        String detailUrl =
                ConfigReader.getUrl("orderDetailPath")
                        + "?orderId=" + orderId;

        driver.get(detailUrl);

        OrderDetailPage orderDetailPage =
                new OrderDetailPage(driver);

        orderDetailPage.waitForPage();

        //so sánh tên sản phẩm
        Assert.assertEquals(
                orderDetailPage.getProductNames(),
                expectedNames,
                "Tên sản phẩm trong chi tiết đơn hàng không khớp."
        );
        //so sánh số lượng
        Assert.assertEquals(
                orderDetailPage.getProductQuantities(),
                expectedQuantities,
                "Số lượng sản phẩm trong chi tiết đơn hàng không khớp."
        );
        //so sánh thành tiên
        Assert.assertEquals(
                checkoutPage.normalizeMoneyList(
                        orderDetailPage.getProductSubtotals()
                ),
                checkoutPage.normalizeMoneyList(expectedSubtotals),
                "Thành tiền từng sản phẩm không khớp."
        );
        //so sánh địa chỉ giao hàng
        Assert.assertEquals(
                checkoutPage.normalizeText(orderDetailPage.getShippingAddress()),
                checkoutPage.normalizeText(expectedAddress),
                "Địa chỉ nhận hàng trong chi tiết đơn không khớp."
        );
        //kiểm tra phương thức thannh toán
        Assert.assertTrue(
                orderDetailPage.getPaymentMethod().contains("COD"),
                "Phương thức thanh toán phải là COD."
        );
        //kiểm tra trạng thái đơn hàng
        Assert.assertFalse(
                orderDetailPage.getOrderStatus().isBlank(),
                "Trang chi tiết phải hiển thị trạng thái đơn hàng."
        );
        Assert.assertFalse(
                orderDetailPage.isPaymentStatusDisplayed(),
                "Trang hiện tại không hiển thị trạng thái thanh toán cho COD."
        );
        //so sánh tổng tiền đơn hàng
        Assert.assertEquals(
                checkoutPage.normalizeMoney(orderDetailPage.getFinalAmount()),
                checkoutPage.normalizeMoney(expectedTotal),
                "Tổng tiền trong chi tiết đơn hàng không khớp."
        );


    }

    //TC_ORDER_09 (Thanh toán đơn hàng bằng VNPay thất bại khi người dùng hủy giao dịch)
   @Test
   public void testCancelVNPayPayment(){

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

       Assert.assertTrue(checkoutPage.isVNPAYPage() || checkoutPage.isVNPAYRedirect(),
               "Không chuyển đến trang thanh toán của VNPAY");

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
               "Tiêu đề trang thanh toán thất bại không đúng."
       );
       Assert.assertFalse(
               paymentFailurePage.getFailureMessage().isBlank(),
               "Trang phải hiển thị thông báo lý do giao dịch thất bại."
       );

       Assert.assertTrue(
               paymentFailurePage.isOrderInfoDisplayed(),
               "Trang thất bại phải hiển thị thông tin đơn hàng."
       );
       paymentFailurePage.clickViewOrderDetail();
       orderDetail.waitForPage();
       Assert.assertTrue(
               orderDetail.getPaymentMethod().contains("VNPay"),
               "Phương thức thanh toán của đơn hàng phải là VNPay."
       );
       Assert.assertEquals(
               orderDetail.getPaymentStatus(),
               "Thất bại",
               "Trạng thái thanh toán phải là Thất bại sau khi hủy giao dịch."
       );

   }

   //TC_ORDER_10(Hủy đơn hàng thanh toán bằng COD)
    @Test
    public void testCancelOrderCOD() {
        login();

        //thêm sản phẩm vào giỏ hàng
        productPage.openProductList();
        productPage.waitForProducts();
        productPage.clickProduct(3);

        detailPage.waitForProductName();
        detailPage.clickAddToCart();

        //mở trang thanh toán
        openCart();
        cartPage.clickCheckout();
        checkoutPage.waitForCheckoutPage();

        //tạo đơn COD và lấy orderId
        String orderId = checkoutPage.submitCodOrderAndGetId(checkoutPage);

        // mở trang chi tiết đơn vừa tạo
        driver.get(
                ConfigReader.getUrl("orderDetailPath")
                        + "?orderId=" + orderId
        );

        orderDetail.waitForPage();

        // kiểm tra thông tin trước khi hủy
        Assert.assertTrue(
                orderDetail.getPaymentMethod().contains("COD"),
                "Đơn hàng phải sử dụng phương thức thanh toán COD."
        );

        Assert.assertEquals(
                orderDetail.getOrderStatus(),
                "Chờ xử lý",
                "Đơn hàng mới tạo phải ở trạng thái Chờ xử lý."
        );

        Assert.assertTrue(
                orderDetail.isCancelButtonDisplayed(),
                "Nút Hủy đơn hàng phải hiển thị khi đơn đang chờ xử lý."
        );

        // nhấn hủy đơn hàng và xác nhận trên alert
        orderDetail.clickCancelOrderButton();
        orderDetail.acceptCancelOrderAlert();

        // chờ hệ thống cập nhật trạng thái
        orderDetail.waitForOrderStatus("Đã hủy");

        // kiểm tra kết quả
        Assert.assertEquals(
                orderDetail.getOrderStatus(),
                "Đã hủy",
                "Đơn hàng COD phải chuyển sang trạng thái Đã hủy."
        );

        Assert.assertFalse(
                orderDetail.isCancelButtonDisplayed(),
                "Nút Hủy đơn hàng không nên xuất hiện sau khi hủy thành công."
        );
    }
    //TC_ORDER_11(Hủy đơn hàng thanh toán bằng VNPay)
    @Test
    public void testCancelOrderVNPay() {
        login();

        // thêm sản phẩm vào giỏ hàng
        productPage.openProductList();
        productPage.waitForProducts();
        productPage.clickProduct(8);

        detailPage.waitForProductName();
        detailPage.clickAddToCart();

        // mở trang thanh toán và chọn VNPay
        openCart();
        cartPage.clickCheckout();
        checkoutPage.waitForCheckoutPage();

        checkoutPage.orderWithVNPAY();

        Assert.assertTrue(
                checkoutPage.isVNPAYPage()
                        || checkoutPage.isVNPAYRedirect(),
                "Không chuyển đến trang thanh toán VNPay."
        );

        // thực hiện các bước thanh toán trên VNPay
        vnPage.selectDomesticBankMethod();
        vnPage.selectNCB();

        vnPage.enterCardNumber(
                ConfigReader.get("vnpay.card.number")
        );

        vnPage.enterCardHolder(
                ConfigReader.get("vnpay.card.holder")
        );

        vnPage.enterCardDate(
                ConfigReader.get("vnpay.card.date")
        );

        vnPage.clickContinue();
        vnPage.clickAgree();
        vnPage.enterOtp(ConfigReader.get("vnpay.otp"));

        // mở chi tiết đơn hàng
        paymentSuccessPage.clickViewOrderDetail();
        orderDetail.waitForPage();

        Assert.assertTrue(
                orderDetail.getPaymentMethod().contains("VNPay"),
                "Đơn hàng phải sử dụng phương thức thanh toán VNPay."
        );
        //kiểm tra khả năng hủy đơn hàng
        Assert.assertEquals(
                orderDetail.getOrderStatus(),
                "Chờ xử lý",
                "Đơn hàng phải ở trạng thái chờ xử lý để thực hiện hủy."
        );

        Assert.assertTrue(
                orderDetail.isCancelButtonDisplayed(),
                "Nút hủy đơn hàng phải hiển thị."
        );

        //hủy đơn hàng
        orderDetail.clickCancelOrderButton();
        orderDetail.acceptCancelOrderAlert();

        orderDetail.waitForOrderStatus("Đã hủy");

        // xác nhận kết quả
        Assert.assertEquals(
                orderDetail.getOrderStatus(),
                "Đã hủy",
                "Đơn hàng VNPay phải chuyển sang trạng thái đã hủy."
        );

        Assert.assertFalse(
                orderDetail.isCancelButtonDisplayed(),
                "Nút Hủy đơn hàng không nên hiển thị sau khi hủy thành công."
        );
    }

    //TC_ORDER_12 (Kiểm tra đơn hàng trong lịch sử đơn hàng)
    @Test
    public void testOrderInHistory(){
        login();
        //chuẩn bị sản phẩm
        productPage.openProductList();
        productPage.waitForProducts();
        productPage.clickProduct(3);
        detailPage.waitForProductName();
        detailPage.clickAddToCart();
        openCart();
        cartPage.clickCheckout();
        checkoutPage.waitForCheckoutPage();
        String orderId = checkoutPage.submitCodOrderAndGetId(checkoutPage);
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

        OrderHistoryPage historyPage =
                new OrderHistoryPage(driver);

        historyPage.open();
        historyPage.waitForOrderCode(expectedOrderCode);

        // Kiểm tra đơn có xuất hiện
        Assert.assertTrue(
                historyPage.hasOrder(expectedOrderCode),
                "Đơn vừa tạo không xuất hiện trong lịch sử."
        );

        // Kiểm tra mã đơn
        Assert.assertEquals(
                historyPage.getOrderCode(expectedOrderCode),
                expectedOrderCode,
                "Mã đơn trong lịch sử không khớp."
        );

        // Kiểm tra trạng thái đơn có dữ liệu
        Assert.assertFalse(
                historyPage.getOrderStatus(expectedOrderCode).isBlank(),
                "Lịch sử phải hiển thị trạng thái đơn hàng."
        );

        // Kiểm tra tổng tiền
        Assert.assertEquals(
                checkoutPage.normalizeMoney(historyPage.getOrderTotal(expectedOrderCode)),
                checkoutPage.normalizeMoney(expectedTotal),
                "Tổng tiền trong lịch sử không khớp với chi tiết đơn."
        );

        // Kiểm tra ngày tạo
        Assert.assertFalse(
                historyPage.getOrderDate(expectedOrderCode).isBlank(),
                "Lịch sử phải hiển thị ngày tạo đơn."
        );

        // Xác nhận liên kết Chi tiết trỏ tới đúng orderId
        Assert.assertTrue(
                historyPage.getDetailHref(expectedOrderCode)
                        .contains("orderId=" + orderId),
                "Liên kết Chi tiết đang trỏ tới sai đơn hàng."
        );
    }

    // TC_ORDER_13(Mở chi tiết đơn hàng từ lịch sử đơn hàng)
    @Test(description = "TC_ORDER_12 - Mở chi tiết đơn hàng từ lịch sử")
    public void testOrderDetailsFromHistory() {
        login();
        //thêm sản phẩm vào giỏ hàng
        productPage.openProductList();
        productPage.waitForProducts();
        productPage.clickProduct(3);

        detailPage.waitForProductName();
        detailPage.clickAddToCart();
        openCart();
        cartPage.clickCheckout();
        checkoutPage.waitForCheckoutPage();

        String orderId =
                checkoutPage.submitCodOrderAndGetId(checkoutPage);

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

        // Kiểm tra dữ liệu kỳ vọng đã có
        Assert.assertFalse(
                expectedOrderCode.isBlank(),
                "Đơn hàng phải có mã đơn."
        );

        Assert.assertFalse(
                expectedProductNames.isEmpty(),
                "Đơn hàng phải có ít nhất một sản phẩm."
        );

        orderHistoryPage.open();
        orderHistoryPage.waitForOrderCode(expectedOrderCode);

        // xác nhận đơn vừa tạo xuất hiện trong lịch sử
        Assert.assertTrue(
                orderHistoryPage.hasOrder(expectedOrderCode),
                "Không tìm thấy đơn vừa tạo trong lịch sử."
        );

        // liên kết chi tiết trỏ đúng đơn hàng với orderId
        String detailHref =
                orderHistoryPage.getDetailHref(expectedOrderCode);

        Assert.assertTrue(
                detailHref.contains("orderId=" + orderId),
                "Liên kết chi tiết không trỏ đến đơn hàng đã chọn."
        );
        orderHistoryPage.clickOrderDetails(expectedOrderCode);

        // chờ URL mở đúng trang chi tiết và đúng orderId
        WebDriverWait wait =
                new WebDriverWait(
                        driver, java.time.Duration.ofSeconds(10)
                );

        wait.until(d ->
                d.getCurrentUrl().contains("/chi-tiet-don-hang")
                        && d.getCurrentUrl().contains("orderId=" + orderId)
        );

        // đọc dữ liệu trên trang chi tiết sau điều hướng
        orderDetail.waitForPage();

        // kiểm tra mã đơn
        Assert.assertEquals(
                orderDetail.getOrderCode(),
                expectedOrderCode,
                "Trang chi tiết hiển thị sai đơn hàng."
        );

        // kiểm tra trạng thái đơn hàng
        Assert.assertEquals(
                orderDetail.getOrderStatus(),
                expectedStatus,
                "Trạng thái đơn hàng không khớp."
        );

        // kiểm tra tên sản phẩm
        Assert.assertEquals(
                orderDetail.getProductNames(),
                expectedProductNames,
                "Danh sách sản phẩm không khớp."
        );

        // kiểm tra số lượng sản phẩm
        Assert.assertEquals(
                orderDetail.getProductQuantities(),
                expectedQuantities,
                "Số lượng sản phẩm không khớp."
        );

        // kiểm tra thành tiền từng sản phẩm
        Assert.assertEquals(
                checkoutPage.normalizeMoneyList(
                        orderDetail.getProductSubtotals()
                ),
                checkoutPage.normalizeMoneyList(expectedSubtotals),
                "Thành tiền từng sản phẩm không khớp."
        );

        // kiểm tra địa chỉ nhận hàng
        Assert.assertEquals(
                checkoutPage.normalizeText(
                        orderDetail.getShippingAddress()
                ),
                checkoutPage.normalizeText(expectedAddress),
                "Địa chỉ nhận hàng không khớp."
        );

        // kiểm tra tổng tiền
        Assert.assertEquals(
                checkoutPage.normalizeMoney(
                        orderDetail.getFinalAmount()
                ),
                checkoutPage.normalizeMoney(expectedTotal),
                "Tổng tiền đơn hàng không khớp."
        );

        // kiểm tra phương thức thanh toán
        Assert.assertEquals(
                orderDetail.getPaymentMethod(),
                expectedPaymentMethod,
                "Phương thức thanh toán không khớp."
        );

       //kiểm tra phương thức thanh toán COD
        Assert.assertTrue(
                orderDetail.getPaymentMethod().contains("COD"),
                "Đơn hàng phải sử dụng phương thức thanh toán COD."
        );
    }

}


