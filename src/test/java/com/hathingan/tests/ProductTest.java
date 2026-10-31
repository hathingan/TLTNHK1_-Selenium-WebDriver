package com.hathingan.tests;

import com.hathingan.base.BaseTest;
import com.hathingan.pages.product.ProductDetailPage;
import com.hathingan.pages.product.ProductPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class ProductTest extends BaseTest {

    private ProductPage productPage;
    private ProductDetailPage detailPage;

    @BeforeMethod
    public void initPage (){
        productPage = new ProductPage(driver);
        detailPage = new ProductDetailPage(driver);

    }
    //TC_PRODUCT_01(Mở trang chi tiết của sane phẩm được chọn)
    @Test
    public void testShowDetailPage(){
        productPage.openProductList();
        productPage.waitForProducts();
        Assert.assertTrue(productPage.isHasProduct(),
                "Không có sản phẩm để hiển thị");

     String productName = productPage.getFirstProductName();
     productPage.clickFirstProduct();
     detailPage.waitForProductName();
     Assert.assertEquals(detailPage.getProductName(), productName,
      "Tên sản phẩm trên trang chi tiết không đúng");

    }
    //TC_PRODUCT_02(Kiểm tra tên, hình ảnh sản phẩm)
    @Test
    public void testProductInfomation(){
        productPage.openProductList();
        productPage.waitForProducts();
        productPage.clickFirstProduct();
        detailPage.waitForProductName();

        Assert.assertFalse(detailPage.getProductName().trim().isEmpty(),
                "Tên sản phẩm không được hiển thị");

        Assert.assertFalse(
               detailPage.getProductPrice().trim().isEmpty(),
                "Giá sản phẩm bị rỗng"
        );

        Assert.assertTrue(
                detailPage.isMainImageDisplayed(),
                "Ảnh sản phẩm không được hiển thị"
        );

        Assert.assertFalse(
                detailPage.getProductStock().trim().isEmpty(),
                "Trạng thái tồn kho không được hiển thị"
        );

        Assert.assertFalse(
                detailPage.getProductSoldCount().trim().isEmpty(),
                "Số lượng bán ra không được hiển thị"
        );


    }
    //TC_PRODUCT_03(Thông tin sản phẩm và trên chi tiết phải khớp nhau)
    @Test
    public void testProductInfomationSame(){

        productPage.openProductList();
        productPage.waitForProducts();


        String productName = productPage.getFirstProductName();
        String productPrice = productPage.getPriceOfFirstProduct();
        String productImage = productPage.getMainImageOfFirstProduct();

        productPage.clickFirstProduct();

        Assert.assertEquals(productName, detailPage.getProductName(),"Tên sản phẩm không khớp");
        Assert.assertEquals(productPrice, detailPage.getProductPrice(),"Giá sản phẩm không khớp");
        Assert.assertEquals(productImage, detailPage.getMainImageSrc(),"Ảnh sản phẩm không khớp");
    }

    //TC_PRODUCT_04(Thông tin mô tả và thành phần dinh dưỡng của sản phẩm được hiển thị)
    @Test
    public void testProductDescription(){

        productPage.openProductList();
        productPage.waitForProducts();
        productPage.clickFirstProduct();
        detailPage.waitForProductName();
        detailPage.clickDescriptionTab();
        Assert.assertTrue(detailPage.isDescriptionDisplayed(), "Không hiển thị mô tả sản phẩm");
        Assert.assertFalse(detailPage.getDescriptionText().trim().isEmpty(), "Nội dung mô tả bị rỗng");

        detailPage.clickNutritionTab();
        Assert.assertTrue(detailPage.isNutritionTableDisplayed(), "Không hiển thị thành phần dinh dưỡng");
        Assert.assertTrue(detailPage.hasNutritionRows(), "Không có dữ liệu về thành phần dinh dưỡng");

    }

}
