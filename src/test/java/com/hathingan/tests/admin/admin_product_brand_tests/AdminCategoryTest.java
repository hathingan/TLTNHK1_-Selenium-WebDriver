
package com.hathingan.tests.admin.admin_product_brand_tests;

import com.hathingan.base.BaseTest;
import com.hathingan.pages.auth.LoginPage;
import com.hathingan.pages.admin.admin_product_category_brand.category.AdminCategoryPage;
import com.hathingan.utils.ConfigReader;
import com.hathingan.utils.TestDataCleaner;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import java.util.LinkedHashSet;
import java.util.Set;

public class AdminCategoryTest extends BaseTest {

    private AdminCategoryPage categoryPage;
    private LoginPage loginPage;
    private TestDataCleaner testDataCleaner;

    private Set<String> categorySlugsToClean;

    private final String iconUrl = "https://testcategory.com/icon.png";

    // id của danh mục cha có sẵn trong database
    private final String parentId = "1";


    public void login() {

        driver.get(ConfigReader.getUrl("loginPath"));

        loginPage.enterUsername(ConfigReader.get("admin.email"));
        loginPage.enterPassword(ConfigReader.get("admin.password"));

        loginPage.clickLogin();
        loginPage.waitForLoginSuccess();
    }

    @BeforeMethod
    public void init() {

        categoryPage = new AdminCategoryPage(driver);
        loginPage = new LoginPage(driver);
        testDataCleaner = new TestDataCleaner();

        // mỗi test case quản lý danh sách dữ liệu riêng
        categorySlugsToClean = new LinkedHashSet<>();
        login();
        categoryPage.openCategoryList();
    }

    // đăng ký slug và xóa dữ liệu cũ trước khi tạo dữ liệu mới
    private void prepareCategory(String slug) {
        categorySlugsToClean.add(slug);
        testDataCleaner.deleteCategoryBySlug(slug);
    }




    //TC_ADMIN_CATEGORY_01( kiểm tra danh sách danh mục được hiển thị)
    @Test(priority = 1)
    public void testDisplayCategoryList() {

        Assert.assertTrue(categoryPage.isCategoryListDisplayed(),
                "Danh sách danh mục không được hiển thị!");
    }




    //TC_ADMIN_CATEGORY_02(Thêm danh mục gốc với dữ liệu hợp lệ)
    @Test(priority = 2)
    public void testAddRootCategory() {

        String name = ConfigReader.get("category.root.name");
        String slug = ConfigReader.get("category.root.slug");

        prepareCategory(slug);

        categoryPage.clickAddCategory();

        categoryPage.enterCategoryInformation(name, slug,
                "0",
                ConfigReader.get("category.icon"));

        categoryPage.clickSaveCategory();

        Assert.assertTrue(categoryPage.waitForCategoryDisplayed(name),
                "Danh mục gốc không được thêm");

        Assert.assertTrue(
                categoryPage.getCategoryRowText(name).contains("Gốc"),
                "Danh mục gốc không hiển thị đúng trạng thái gốc");
    }


    //TC_ADMIN_CATEGORY_03(Kiểm tra không thể thêm danh mục khi bỏ trống tên)
    @Test(priority = 3)
    public void testAddCategoryWithEmptyName() {

        categoryPage.clickAddCategory();

        categoryPage.enterCategoryInformation(
                "",
                "category-empty",
                "0",
                iconUrl);

        categoryPage.clickSaveCategory();

        Assert.assertFalse(categoryPage.isCategoryFormValid(),
                "Form vẫn hợp lệ khi bỏ trống tên danh mục");

        Assert.assertFalse(categoryPage.isCategoryEditorHidden(),
                "Form bị đóng khi dữ liệu không hợp lệ");
    }

    //TC_ADMIN_CATEGORY_04(Kiểm tra slug được tạo tự động khi nhập tên danh mục)
    @Test(priority = 4)
    public void testAutoGenerateCategorySlug() {

        categoryPage.clickAddCategory();

        categoryPage.enterCategoryName("Sữa bột cho trẻ em");

        Assert.assertEquals(categoryPage.getCategorySlug(),
                "sua-bot-cho-tre-em",
                "Slug danh mục không được tạo tự động chính xác");
    }


    //TC_ADMIN_CATEGORY_05 (thêm danh mục con vào một danh mục cha có sẵn)
    @Test(priority = 5)
    public void testAddChildCategory() {

        String name = ConfigReader.get("category.child.name");
        String slug = ConfigReader.get("category.child.slug");

        prepareCategory(slug);

        categoryPage.clickAddCategory();

        categoryPage.enterCategoryInformation(name, slug,
                parentId,
                ConfigReader.get("category.icon"));

        categoryPage.clickSaveCategory();

        Assert.assertTrue(categoryPage.waitForCategoryDisplayed(name),
                "Danh mục con không được thêm");

        Assert.assertTrue(categoryPage.getCategoryRowText(name)
                        .contains("ID: " + parentId),
                "ID danh mục cha không được hiển thị chính xác");
    }

    // TC_ADMIN_CATEGORY_06(tạo danh mục riêng rồi kiểm tra chức năng chỉnh sửa)
    @Test(priority = 6)
    public void testEditCategory() {

        String oldName = ConfigReader.get("category.edit.old.name");
        String oldSlug = ConfigReader.get("category.edit.old.slug");

        String newName = ConfigReader.get("category.edit.new.name");
        String newSlug = ConfigReader.get("category.edit.new.slug");

        // lưu cả hai slug để xử lý khi chỉnh sửa thành công hoặc thất bại
        categorySlugsToClean.add(oldSlug);
        categorySlugsToClean.add(newSlug);

        testDataCleaner.deleteCategoryBySlug(oldSlug);
        testDataCleaner.deleteCategoryBySlug(newSlug);

        // tạo dữ liệu riêng cho test case chỉnh sửa
        categoryPage.clickAddCategory();
        categoryPage.enterCategoryInformation(
                oldName,
                oldSlug,
                "0",
                ConfigReader.get("category.icon"));

        categoryPage.clickSaveCategory();

        Assert.assertTrue(categoryPage.waitForCategoryDisplayed(oldName),
                "Không tạo được danh mục thử nghiệm để chỉnh sửa");

        // thực hiện chỉnh sửa danh mục
        categoryPage.editCategory(oldName, newName, newSlug,
                "0",
                ConfigReader.get("category.icon"));

        Assert.assertTrue(categoryPage.waitForCategoryDisplayed(newName),
                "Danh mục chưa được cập nhật");

        Assert.assertFalse(categoryPage.isCategoryDisplayed(oldName),
                "Tên danh mục cũ vẫn còn trong danh sách");

        Assert.assertTrue(categoryPage.getCategoryRowText(newName).contains(newSlug),
                "Slug danh mục chưa được cập nhật");
    }


    //TC_ADMIN_CATEGORY_07(Tạo danh mục riêng rồi kiểm tra chức năng xóa)
    @Test(priority = 7)
    public void testDeleteCategory() {

        String name = ConfigReader.get("category.delete.name");
        String slug = ConfigReader.get("category.delete.slug");

        prepareCategory(slug);

        // tạo danh mục trước khi thực hiện xóa
        categoryPage.clickAddCategory();

        categoryPage.enterCategoryInformation(name, slug,
                "0",
                ConfigReader.get("category.icon"));

        categoryPage.clickSaveCategory();

        Assert.assertTrue(categoryPage.waitForCategoryDisplayed(name),
                "Không tạo được danh mục thử nghiệm để xóa");

        // xác nhận xóa trên giao diện
        categoryPage.deleteCategory(name, true);

        Assert.assertFalse(categoryPage.isCategoryDisplayed(name),
                "Danh mục vẫn còn hiển thị sau khi xóa");
    }

    //TC_ADMIN_CATEGORY_08(tìm kiếm danh mục theo tên)
    @Test(priority = 8)
    public void testSearchCategory() {

        String keyword = categoryPage.getFirstCategoryName();

        Assert.assertNotNull(keyword,
                "Không có danh mục để thực hiện kiểm thử tìm kiếm");

        categoryPage.searchCategory(keyword);

        Assert.assertTrue(categoryPage.getVisibleCategoryCount() > 0,
                "Không tìm thấy danh mục phù hợp với từ khóa");

        Assert.assertTrue(categoryPage.getFirstVisibleCategoryRowText()
                        .contains(keyword),
                "Kết quả tìm kiếm không đúng danh mục cần tìm");
    }


    //TC_ADMIN_CATEGORY_09(tìm kiếm danh mục với từ khóa không tồn tại)
    @Test(priority = 9)
    public void testSearchCategoryNotExist() {
        String keyword = "category-khong-ton-tai";

        categoryPage.searchCategory(keyword);

        Assert.assertEquals(categoryPage.getVisibleCategoryCount(),
                0,
                "Vẫn hiển thị danh mục khi từ khóa không tồn tại");

        Assert.assertTrue(categoryPage.isCategorySearchEmptyDisplayed(),
                "Không hiển thị thông báo khi không tìm thấy danh mục");
    }


    @AfterMethod(alwaysRun = true)
    public void cleanUpCategoryTest() {

        // dọn dẹp những danh mục do test case hiện tại tạo ra
        if (categorySlugsToClean != null && testDataCleaner != null) {

            for (String slug : categorySlugsToClean) {
                testDataCleaner.deleteCategoryBySlug(slug);
            }

            categorySlugsToClean.clear();
        }
    }
}
