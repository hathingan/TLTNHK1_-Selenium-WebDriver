package com.hathingan.tests;

import com.hathingan.base.BaseTest;
import com.hathingan.pages.*;
import com.hathingan.pages.order.CheckoutPage;
import com.hathingan.pages.order.OrderDetailPage;
import com.hathingan.pages.order.PaymentSuccessPage;
import com.hathingan.pages.order.VNPAYPage;
import com.hathingan.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class OrderTest extends BaseTest {

    private CheckoutPage checkoutPage;
    private ProductPage productPage;
    private ProductDetailPage detailPage;
    private CartPage cartPage;
    private LoginPage loginPage;
    private VNPAYPage vnPage;
    private OrderDetailPage orderDetail;
    private PaymentSuccessPage paymentSuccessPage;


    @BeforeMethod
    public void innit(){
        checkoutPage = new CheckoutPage(driver);
        productPage = new ProductPage(driver);
        detailPage = new ProductDetailPage(driver);
        cartPage = new CartPage(driver);
        loginPage = new LoginPage(driver);
        vnPage = new VNPAYPage(driver);
        orderDetail = new OrderDetailPage(driver);
        paymentSuccessPage = new PaymentSuccessPage(driver);

    }

    //đăng nhập tài khoản
    public void login(){
        HomePage home = new HomePage(driver);
        home.clickIconUser();
        loginPage.enterUsername(ConfigReader.get("test.email"));
        loginPage.enterPassword(ConfigReader.get("test.password"));
        loginPage.clickLogin();
    }
    public void openCart(){
        driver.get(ConfigReader.getUrl("cartPath"));
    }


    //TC_ORDER_01 (Tạo đơn hàng với phương thức thanh toán COD)
    @Test
    public void testOrderWithCOD(){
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
    public void testOrderWithVNPAY(){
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

        Assert.assertTrue(checkoutPage.isVNPAYPage()|| checkoutPage.isVNPAYRedirect(),
                "Không chuyển đến trang thanh toán của VNPAY");

    }

    //TC_ORDER_03(Thanh toán thành công với VNPAY)

    @Test
    public void testPaymentWithVNPAY(){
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

        Assert.assertTrue(checkoutPage.isVNPAYPage()|| checkoutPage.isVNPAYRedirect(),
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

        paymentSuccessPage.waitForSuccessPage();
        Assert.assertTrue(paymentSuccessPage.isPaymentSuccessPage(),
                "Không hiển thị trang Thanh toán thành công"
        );

        paymentSuccessPage.clickViewOrderDetail();
        orderDetail.getPaymentStatus();
        Assert.assertTrue(orderDetail.isPaymentCompleted(),
                "Hiển thị trạng thái thanh toán không chính xác");









    }
}
