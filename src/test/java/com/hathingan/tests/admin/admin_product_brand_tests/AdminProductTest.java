
package com.hathingan.tests.admin.admin_product_brand_tests;

import com.hathingan.base.BaseTest;
import com.hathingan.pages.auth.LoginPage;
import com.hathingan.pages.admin.admin_product_category_brand.product.AdminProductCreatePage;
import com.hathingan.pages.admin.admin_product_category_brand.product.AdminProductEditPage;
import com.hathingan.pages.admin.admin_product_category_brand.product.AdminProductPage;
import com.hathingan.utils.ConfigReader;
import com.hathingan.utils.TestDataCleaner;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.List;

public class AdminProductTest extends BaseTest {

    private AdminProductPage adminProductPage;
    private LoginPage loginPage;
    private AdminProductCreatePage createPage;

    private TestDataCleaner testDataCleaner;

    // dữ liệu dùng chung cho TC05, TC06 và TC07
    private String productName;
    private String updatedProductName;

    @BeforeClass
    public void setUpProductTestData() {
        testDataCleaner = new TestDataCleaner();

        //tạo tên sản phẩm duy nhất cho chuỗi kiểm thử
        productName = "Sản phẩm Selenium Test";
        updatedProductName = productName + " Updated";
    }

    @BeforeMethod
    public void init() {
        adminProductPage = new AdminProductPage(driver);
        loginPage = new LoginPage(driver);
        createPage = new AdminProductCreatePage(driver);
        login();

    }

    public void login() {
        driver.get(ConfigReader.getUrl("loginPath"));
        loginPage.enterUsername(ConfigReader.get("admin.email"));
        loginPage.enterPassword(ConfigReader.get("admin.password"));
        loginPage.clickLogin();
        loginPage.waitForLoginSuccess();
        adminProductPage.openAdminProductsPage();

    }

    //TC_ADMIN_PRODUCT_01(Mở trang danh sách quản lý sản phẩm)
    @Test(priority = 1)
    public void testDisplayProductList() {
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

    //TC_ADMIN_PRODUCT_02(Tìm kiếm sản phẩm theo từ khóa)
    @Test(priority = 2)
    public void testSearchProductByName() {
        adminProductPage.openAdminProductsPage();

        //nhập tên
        String keyword = "Sữa bầu Similac";
        adminProductPage.searchProduct(keyword);

        //lấy danh sách sản phẩm
        List<WebElement> productRows = adminProductPage.getProductRows();

        //kiểm tra có sản phẩm được tìm thấy
        Assert.assertTrue(productRows.size() > 0,
                "Không tìm thấy sản phẩm phù hợp với từ khóa: " + keyword);

        //kiểm tra tên sản phẩm có chứa từ khóa
        Assert.assertTrue(adminProductPage.isProductNameContainsKeyword(keyword),
                "Sản phẩm hiển thị không phù hợp với từ khóa: " + keyword);
    }

    //TC_ADMIN_PRODUCT_03(Lọc sản phẩm theo danh mục)
    @Test(priority = 3)
    public void testFilterProductByCategory() {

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
    @Test(priority = 4)
    public void testFilterProductByStatus() {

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
                Assert.assertEquals(
                        productCount,
                        0,
                        "Có sản phẩm được hiển thị! "
                                + status);
            }
        }
    }

    //TC_ADMIN_PRODUCT_05(Thêm sản phẩm mới thành công)
    @Test(priority = 5)
    public void testAddNewProduct() {

        String description = "Sản phẩm được tạo tự động bằng Selenium";

        createPage.openCreateProductPage();

        //nhập thông tin cơ bản
        createPage.enterBasicInformation(
                productName,
                description);

        //chọn danh mục đầu tin
        createPage.selectFirstCategory();

        //chọn thương hiệu đầu tiên
        createPage.selectFirstBrand();

        //nhập thông tin biến thể
        createPage.enterFirstVariant(
                "900g",
                "350000",
                "380000",
                "300000",
                "10",
                "5"
        );

        createPage.clickSaveProduct();

        //kiểm tra chuyển hướng về trang quản lý sản phẩm
        Assert.assertTrue(
                createPage.isRedirectedToProductList(),
                "Thêm sản phẩm không thành công hoặc không chuyển về trang danh sách");

        //tìm kiếm sản phẩm vừa thêm
        adminProductPage.openAdminProductsPage();
        adminProductPage.searchProduct(productName);

        //kiểm tra sản phẩm có xuất hiện trong danh sách
        Assert.assertTrue(
                adminProductPage.isProductDisplayed(productName),
                "Sản phẩm mới không xuất hiện trong danh sách");
    }

    //TC_ADMIN_PRODUCT_06(Sửa thông tin sản phẩm)
    @Test(dependsOnMethods = "testAddNewProduct", priority = 6)
    public void testUpdateProduct() {

        // dữ liệu kiểm thử
        String newSlug = "selenium-product-updated-";
        String newDescription = "Sản phẩm được cập nhật bằng Selenium WebDriver";

        // Tìm sản phẩm được tạo từ TC05
        adminProductPage.openAdminProductsPage();
        adminProductPage.searchProduct(productName);

        Assert.assertTrue(
                adminProductPage.isProductDisplayed(productName),
                "Không tìm thấy sản phẩm cần cập nhật");

        //mở trang edit
        adminProductPage.clickEditProduct(productName);
        AdminProductEditPage editPage = new AdminProductEditPage(driver);

        Assert.assertTrue(
                editPage.isEditFormDisplayed(),
                "Trang chỉnh sửa sản phẩm không hiển thị");

        // cập nhật thông tin
        editPage.enterProductName(updatedProductName);
        editPage.enterProductSlug(newSlug);
        editPage.enterDescription(newDescription);

        editPage.clickSaveChanges();

        //kiểm tra chuyển hướng về trang danh sách sau khi cập nhật
        Assert.assertTrue(
                editPage.isRedirectedToProductList(),
                "Không chuyển về trang danh sách sản phẩm sau khi cập nhật");

        //tìm lại sản phẩm bằng tên vừa cập nhật
        adminProductPage.searchProduct(updatedProductName);

        Assert.assertTrue(
                adminProductPage.isProductDisplayed(updatedProductName),
                "Tên sản phẩm chưa được cập nhật");

        //mở lại xem sản phẩm đã lưu
        adminProductPage.clickEditProduct(updatedProductName);

        Assert.assertEquals(
                editPage.getProductName(),
                updatedProductName,
                "Tên sản phẩm cập nhật không chính xác");

        Assert.assertEquals(
                editPage.getProductSlug(),
                newSlug,
                "Slug sản phẩm cập nhật không chính xác");

        Assert.assertEquals(
                editPage.getDescription(),
                newDescription,
                "Mô tả sản phẩm cập nhật không chính xác");
    }

    //TC_ADMIN_PRODUCT_07(Xóa sản phẩm theo tên)
    @Test(dependsOnMethods = "testUpdateProduct", priority = 7)
    public void testDeleteProduct() {

        //tìm sản phẩm đã được cập nhật ở TC06
        adminProductPage.openAdminProductsPage();
        adminProductPage.searchProduct(updatedProductName);

        Assert.assertTrue(adminProductPage.isProductDisplayed(updatedProductName),
                "Sản phẩm không tồn tại trước khi thực hiện xóa");

        adminProductPage.clickDeleteProduct(updatedProductName);
        adminProductPage.confirmDeleteProduct();

        adminProductPage.searchProduct(updatedProductName);

        Assert.assertFalse(
                adminProductPage.isProductDisplayed(updatedProductName),
                "Sản phẩm vẫn còn xuất hiện sau khi xóa");
    }

    //TC_ADMIN_PRODUCT_08(Tìm sản phẩm không tồn tại trong hệ thống)
    @Test(priority = 8)
    public void testSearchProductNotExist() {
        String keyword = "sanphamkhongtontai";

        adminProductPage.openAdminProductsPage();
        adminProductPage.searchProduct(keyword);

        Assert.assertEquals(
                adminProductPage.getProductCount(),
                0,
                "Danh sách vẫn hiển thị sản phẩm khi tìm kiếm từ khóa không tồn tại!");

        Assert.assertTrue(
                adminProductPage.isEmptyProductMessageDisplayed(),
                "Không hiển thị thông báo 'Chưa có sản phẩm nào.'!");
    }

    // TC_PRODUCT_09(Thêm sản phẩm khi bỏ trống dữ liệu bắt buộc)
    @Test(priority = 9)
    public void testAddProductWithEmptyRequiredFields() {

        adminProductPage.openAdminProductsPage();
        adminProductPage.clickAddProductButton();
        createPage.clickSaveProduct();

        //kiểm tra biểu mẫu không hợp lệ
        Assert.assertFalse(
                createPage.isFormValid(),
                "Biểu mẫu vẫn hợp lệ khi chưa nhập các trường bắt buộc");

        //kiểm tra vẫn ở trang thêm sản phẩm
        Assert.assertTrue(
                createPage.isCreateProductPageDisplayed(),
                "Hệ thống vẫn chuyển trang khi dữ liệu bắt buộc chưa được nhập");
    }

    @AfterClass(alwaysRun = true)
    public void cleanUpProductTest() {
        if (testDataCleaner == null) {
            return;
        }

        try {
            if (updatedProductName != null) {
                testDataCleaner.deleteProductByName(updatedProductName);
            }

            if (productName != null) {
                testDataCleaner.deleteProductByName(productName);
            }

        } catch (Exception e) {
            throw new RuntimeException(
                    "Lỗi khi dọn dẹp sản phẩm kiểm thử: "
                            + e.getMessage(), e);
        }
    }
}
