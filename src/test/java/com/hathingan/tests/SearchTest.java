package com.hathingan.tests;

import com.hathingan.base.BaseTest;
import com.hathingan.pages.HomePage;
import com.hathingan.pages.SearchPage;
import com.hathingan.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import org.testng.asserts.Assertion;

public class SearchTest extends BaseTest {

    private SearchPage searchPage;

    @BeforeMethod
    public void initPage (){
        searchPage = new SearchPage(driver);
        driver.get(ConfigReader.getUrl("homePath"));


    }

    //TC_SEARCH_01(Từ khóa hợp lệ)
    @Test (priority = 1)
    public void testKeyWordValid(){
        searchPage.enterSearchKey("Sữa bầu");
        searchPage.waitForSearchSuggestions();
        searchPage.clickViewAllResults();
        searchPage.waitForSearchResultPage();

        Assert.assertTrue(searchPage.isSearchResultPageDisplayed(),
                "Không chuyển đến trang kết quả tìm kiếm");

    }

    //TC_SEARCH_02(Từ khóa không tồn tại)
    @Test (priority = 2)
    public void testKeyWordNotExist(){
        searchPage.enterSearchKey("abc643");
        searchPage.waitForNoSearchResult();
        Assert.assertTrue(searchPage.isNoSearchResult(),
                "Không tìm thấy sản phẩm phù hợp");

    }


    //TC_SEARCH_03(Từ khóa rỗng)
    @Test (priority = 3)
    public void testKeyWordEmpty(){
        searchPage.enterSearchKey("");
        searchPage.waitForSuggestionsHidden();
        Assert.assertFalse(
                searchPage.isSuggestionBoxDisplayed(),
                "Danh sách gợi ý vẫn được hiển thị khi từ khóa rỗng");

    }

    //TC_SEARCH_04 (Từ khóa chỉ có một phần)
    @Test (priority = 4)
    public void testKeyWordPartial(){
        searchPage.enterSearchKey("bột");
        searchPage.waitForSearchSuggestions();

        Assert.assertTrue(
                searchPage.hasSearchSuggestions(),
                "Không hiển thị sản phẩm gợi ý");

    }

    //TC_SEARCH_05(Từ khoá chỉ có một ký tự)
    @Test(priority = 5)
    public void testKeyWordOneCharacter(){
        searchPage.enterSearchKey("S");

        searchPage.waitForSuggestionsHidden();

        Assert.assertFalse(
                searchPage.isSuggestionBoxDisplayed(),
                "Danh sách gợi ý vẫn được hiển thị với từ khóa chỉ có một ký tự"
        );

    }
    //TC_SEARCH_06(Từ khóa chứa khoảng trắng giữa các ký tự. Ví dụ: s u a, )
    @Test (priority = 6)
    public void testKeyWordWhiteSpace(){

        searchPage.enterSearchKey("s ư a");

        searchPage.waitForNoSearchResult();

        Assert.assertTrue(searchPage.isNoSearchResult(),
                "Không hiển thị thông báo khi từ khóa chứa khoảng trắng giữa các ký tự");
    }

    //TC_SEARCH_07 (Lọc sản phẩm theo danh mục -> chuyển hướng đến trang sản phẩm theo danh mục đã chọn)
    @Test (priority = 7)
    public void testFilterByCategory() {
        String categoryName = "Sữa bột cho bé";
        searchPage.clickCategory(categoryName);
        searchPage.waitForCategoryPage();

        Assert.assertTrue(searchPage.getCurrentUrl().contains("category?slug="),
                "Không chuyển đến trang sản phẩm theo danh mục");

        Assert.assertTrue(searchPage.getBreadcrumbText().contains(categoryName),
                "Tên danh mục không hiển thị chính xác");
    }

    //TC_SAERCH_08( Lọc sản phẩm theo brand -> Chuyển hướng đến trang sản phẩm theo tên brand đã chọn)
    @Test (priority = 8)
    public void testFilterByBrand() {
        String brandName = "Similac";

        searchPage.clickBrand(brandName);
        searchPage.waitForBrandPage();

        Assert.assertTrue(searchPage.getCurrentUrl().contains("brand?slug="),
                "Không chuyển đến trang sản phẩm theo thương hiệu");

        Assert.assertTrue(searchPage.getBreadcrumbText().contains(brandName),
                "Tên thương hiệu không hiển thị chính xác");
    }

    //TC_SEARCH_09( Lọc sản phẩm theo thương hiệu không có sản phẩm)
    @Test (priority = 9)
    public void testFilterBrandNoProducts() {
        String brandName = "Pediasure";
        searchPage.clickBrand(brandName);
        searchPage.waitForBrandPage();

        searchPage.waitForNoProducts();

        Assert.assertEquals(searchPage.getNoProductsMessage(),
                "Không tìm thấy sản phẩm nào.",
                "Thông báo không có sản phẩm không chính xác");
    }
}
