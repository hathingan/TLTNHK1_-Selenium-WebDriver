package com.hathingan.tests.admin.admin_product_brand_tests;

import com.hathingan.base.BaseTest;
import com.hathingan.pages.LoginPage;
import com.hathingan.pages.admin.admin_product_brand.AdminProductPage;
import com.hathingan.pages.admin.admin_user.AdminStaffPage;
import com.hathingan.utils.ConfigReader;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class AdminProductTest extends BaseTest {

    private AdminProductPage adminProductPage;
    private LoginPage loginPage;

    @BeforeMethod
    public void init() {
        adminProductPage = new AdminProductPage(driver);
        loginPage = new LoginPage(driver);
    }


    public void login() {
        driver.get(ConfigReader.getUrl("loginPath"));
        loginPage.enterUsername(ConfigReader.get("admin.email"));
        loginPage.enterPassword(ConfigReader.get("admin.password"));
        loginPage.clickLogin();
        loginPage.waitForLoginSuccess();
        System.out.println(
                "URL sau khi đăng nhập hoàn tất: "
                        + driver.getCurrentUrl());
    }

    //TC_ADMIN_PRODUCT_01(Mở trang danh sách quản lý sản phẩm)
        @Test
        public void testDisplayProductList() {
            login();
            adminProductPage.openAdminProductsPage();

            //kiểm tra tiêu đề trang
            Assert.assertEquals(
                    adminProductPage.getTitlePage(), "Quản lý sản phẩm",
                    "Tiêu đề trang quản lý sản phẩm không chính xác");

            //kiểm tra bảng sản phẩm
            Assert.assertTrue(
                    adminProductPage.isProductTableDisplayed(),
                    "Bảng danh sách sản phẩm không được hiển thị");

            //kiểm tra danh sách có sản phẩm
            Assert.assertTrue(
                    adminProductPage.getProductCount() > 0,
                    "Danh sách sản phẩm không có dữ liệu");

            //kiểm tra thông tin sản phẩm
            Assert.assertTrue(
                    adminProductPage.isProductInfoDisplayed(),
                    "Thông tin của một hoặc nhiều sản phẩm bị thiếu");

            //kiểm tra trạng thái sản phẩm
            Assert.assertTrue(
                    adminProductPage.isProductStatusDisplayed(),
                    "Trạng thái sản phẩm không được hiển thị đầy đủ");

            System.out.println(
                    "Số lượng sản phẩm đang hiển thị: "
                            + adminProductPage.getProductCount());
        }
     //TC_ADMIN_PRODUCT_02(Tìm kiếm sản phẩm theo tên)
      @Test
       public void testSearchProductByName() {
        login();
        adminProductPage.openAdminProductsPage();

        //nhập tên
        String keyword = "Sữa bầu Similac Mom hương vani";
        adminProductPage.searchProduct(keyword);

        //lấy danh sách sản phẩm
        List<WebElement> productRows = adminProductPage.getProductRows();

        //kiểm tra có sản phẩm được tìm thấy
        Assert.assertTrue(productRows.size() > 0,
                "Không tìm thấy sản phẩm phù hợp với từ khóa: " + keyword);

        //kiểm tra tên sản phẩm có chứa từ khóa
        Assert.assertTrue(adminProductPage.isProductNameContainsKeyword(keyword),
                "Sản phẩm hiển thị không phù hợp với từ khóa: " +  keyword);
    }

    //TC_ADMIN_PRODUCT_03(Lọc sản phẩm theo danh mục)
        @Test
        public void testFilterProductByCategory() {
            login();
            adminProductPage.openAdminProductsPage();

            //chọn danh mục và nhấn nút tìm kiếm
            String categoryId = "1"; //id thực tế trong db
            adminProductPage.filterProductByCategory(categoryId);

            //kiểm tra danh mục đã được chọn
            Assert.assertEquals(
                    adminProductPage.getSelectedCategoryId(), categoryId,
                    "Danh mục được chọn không chính xác");

            //kiểm tra danh sách sản phẩm sau khi lọc
            Assert.assertTrue(
                    adminProductPage.getProductCount() > 0,
                    "Không tìm thấy sản phẩm thuộc danh mục đã chọn");
        }

    //TC_ADMIN_PRODUCT_04(Lọc sản phẩm theo trạng thái)
        @Test
        public void testFilterProductByStatus() {
        login();

        //danh sách trạng thái cần kiểm tra
        String[] statuses = {
                "in_stock",
                "low_stock",
                "out_stock"
        };

        for (String status : statuses) {
            //mở lại trang danh sách sản phẩm
            adminProductPage.openAdminProductsPage();

            //lọc theo trạng thái
            adminProductPage.filterProductByStatus(status);

            //lấy số lượng sản phẩm sau khi lọc
            int productCount = adminProductPage.getProductCount();

            if (productCount > 0) {
                Assert.assertTrue(
                        adminProductPage.isAllProductsHaveStatus(status),
                        "Có sản phẩm không đúng trạng thái: " + status);

            } else {

                //nếu không có sản phẩm thì kiểm tra danh sách rỗng
                Assert.assertTrue(
                        adminProductPage.getProductCount() == 0,
                        "Có sản phẩm được hiển thị! "
                                + status);
            }
        }
    }
    }




