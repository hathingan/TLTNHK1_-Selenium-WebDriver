
package com.hathingan.tests.admin.admin_product_brand_tests;

import com.hathingan.base.BaseTest;
import com.hathingan.pages.auth.LoginPage;
import com.hathingan.pages.admin.admin_product_category_brand.brand.AdminBrandPage;
import com.hathingan.utils.ConfigReader;
import com.hathingan.utils.TestDataCleaner;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.LinkedHashSet;
import java.util.Set;

public class AdminBrandTest extends BaseTest {

    private AdminBrandPage brandPage;
    private LoginPage loginPage;
    private TestDataCleaner testDataCleaner;

    private Set<String> brandSlugsToClean;

    // dữ liệu phục vụ kiểm thử
    private final String brandName = "Thương hiệu Selenium Test";

    private final String brandSlug = "thuong-hieu-selenium-test";

    private final String updatedBrandName = "Thương hiệu Selenium Updated";

    private final String updatedBrandSlug = "thuong-hieu-selenium-updated";

    private final String logoUrl = "https://testbrand.com/logo.png";

    private final String origin = "Việt Nam";


    public void login() {

        driver.get(ConfigReader.getUrl("loginPath"));

        loginPage.enterUsername(ConfigReader.get("admin.email"));
        loginPage.enterPassword(ConfigReader.get("admin.password"));

        loginPage.clickLogin();
        loginPage.waitForLoginSuccess();
    }

    @BeforeMethod
    public void init() {

        brandPage = new AdminBrandPage(driver);
        loginPage = new LoginPage(driver);
        testDataCleaner = new TestDataCleaner();

        // mỗi test case quản lý dữ liệu riêng
        brandSlugsToClean = new LinkedHashSet<>();
        login();

        brandPage.openBrandList();
    }

    // đăng ký slug và xóa dữ liệu cũ trước khi tạo dữ liệu mới
    private void prepareBrand(String slug) {
        brandSlugsToClean.add(slug);

        testDataCleaner.deleteBrandBySlug(slug);
    }

    // tạo thương hiệu phục vụ các test chỉnh sửa và xóa
    private void createTestBrand(String name, String slug) {

        brandPage.clickAddBrand();
        brandPage.enterBrandInformation(name, slug, logoUrl, origin);
        brandPage.clickSaveBrand();
    }




    // TC_ADMIN_BRAND_01(kiểm tra danh sách thương hiệu được hiển thị)
    @Test(priority = 1)
    public void testDisplayBrandList() {

        Assert.assertTrue(brandPage.isBrandListDisplayed(),
                "Danh sách thương hiệu không được hiển thị!");
    }


    //TC_ADMIN_BRAND_02( thêm thương hiệu với dữ liệu hợp lệ)
    @Test(priority = 2)
    public void testAddBrand() {

        prepareBrand(brandSlug);

        createTestBrand(brandName, brandSlug);

        Assert.assertTrue(brandPage.waitForBrandDisplayed(brandName),
                "Thương hiệu không được thêm");

        Assert.assertTrue(brandPage.getBrandRowText(brandName).contains(brandSlug),
                "Slug thương hiệu không được lưu chính xác!");
    }


    //TC_ADMIN_BRAND_03( kiểm tra không thể thêm thương hiệu khi bỏ trống tên)
    @Test(priority = 3)
    public void testAddBrandWithEmptyName() {

        brandPage.clickAddBrand();

        brandPage.enterBrandInformation(
                "",
                "brand-empty",
                logoUrl,
                origin);

        brandPage.clickSaveBrand();

        Assert.assertFalse(brandPage.isBrandFormValid(),
                "Form vẫn hợp lệ khi bỏ trống tên thương hiệu");

        Assert.assertFalse(brandPage.isBrandEditorHidden(),
                "Form bị đóng khi dữ liệu không hợp lệ");
    }


    //TC_ADMIN_BRAND_04( kiểm tra slug được tạo tự động khi nhập tên thương hiệu)
    @Test(priority = 4)
    public void testAutoGenerateBrandSlug() {
        brandPage.clickAddBrand();
        brandPage.enterBrandName("Thương hiệu kiểm thử tự động");
        Assert.assertEquals(
                brandPage.getBrandSlug(),
                "thuong-hieu-kiem-thu-tu-dong",
                "Slug thương hiệu không được tạo tự động chính xác");
    }


    // TC_ADMIN_BRAND_05(Tạo thương hiệu riêng rồi kiểm tra chức năng chỉnh sửa)
    @Test(priority = 5)
    public void testEditBrand() {

        brandSlugsToClean.add(brandSlug);
        brandSlugsToClean.add(updatedBrandSlug);

        testDataCleaner.deleteBrandBySlug(brandSlug);
        testDataCleaner.deleteBrandBySlug(updatedBrandSlug);

        // tạo thương hiệu ban đầu
        createTestBrand(brandName, brandSlug);

        Assert.assertTrue(brandPage.waitForBrandDisplayed(brandName),
                "Không tạo được thương hiệu thử nghiệm để chỉnh sửa");

        // thực hiện chỉnh sửa
        brandPage.editBrand(brandName, updatedBrandName, updatedBrandSlug,
                logoUrl, origin);

        Assert.assertTrue(brandPage.waitForBrandDisplayed(updatedBrandName),
                "Thương hiệu chưa được cập nhật!");

        Assert.assertFalse(brandPage.isBrandDisplayed(brandName),
                "Tên thương hiệu cũ vẫn còn trong danh sách");

        Assert.assertTrue(brandPage.getBrandRowText(updatedBrandName)
                        .contains(updatedBrandSlug),
                "Slug thương hiệu chưa được cập nhật");
    }


    // TC_ADMIN_BRAND_06(Tạo thương hiệu riêng rồi kiểm tra chức năng xóa)
    @Test(priority = 6)
    public void testDeleteBrand() {

        prepareBrand(brandSlug);

        // tạo thương hiệu trước khi thực hiện xóa
        createTestBrand(brandName, brandSlug);

        Assert.assertTrue(brandPage.waitForBrandDisplayed(brandName),
                "Không tạo được thương hiệu thử nghiệm để xóa");

        // xác nhận xóa trên giao diện
        brandPage.deleteBrand(brandName, true);

        Assert.assertFalse(brandPage.isBrandDisplayed(brandName),
                "Thương hiệu vẫn còn hiển thị sau khi xóa");
    }

    //TC_ADMIN_BRAND_07 (tìm kiếm thương hiệu theo tên)
    @Test(priority = 7)
    public void testSearchBrand() {
        String keyword = brandPage.getFirstBrandName();

        Assert.assertNotNull(keyword,
                "Không có thương hiệu để thực hiện kiểm thử tìm kiếm");

        brandPage.searchBrand(keyword);

        Assert.assertTrue(brandPage.getVisibleBrandCount() > 0,
                "Không tìm thấy thương hiệu phù hợp với từ khóa");

        Assert.assertTrue(brandPage.getFirstVisibleBrandRowText().contains(keyword),
                "Kết quả tìm kiếm không đúng thương hiệu cần tìm");
    }

    //TC_ADMIN_BRAND_08( tìm kiếm thương hiệu với từ khóa không tồn tại)
    @Test(priority = 8)
    public void testSearchBrandNotExist() {

        String keyword = "brand-khong-ton-tai";

        brandPage.searchBrand(keyword);

        Assert.assertEquals(brandPage.getVisibleBrandCount(),
                0,
                "Vẫn hiển thị thương hiệu khi từ khóa không tồn tại");

        Assert.assertTrue(brandPage.isBrandSearchEmptyDisplayed(),
                "Không hiển thị thông báo khi không tìm thấy thương hiệu");
    }


    //dọn dẹp dữ liệu kiểm thử
    @AfterMethod(alwaysRun = true)
    public void cleanUpBrandTest() {

        // dọn dẹp những thương hiệu do test case hiện tại tạo ra
        if (brandSlugsToClean != null && testDataCleaner != null) {

            for (String slug : brandSlugsToClean) {
                testDataCleaner.deleteBrandBySlug(slug);
            }

            brandSlugsToClean.clear();
        }
    }
}
