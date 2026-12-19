package com.hathingan.tests;

import com.hathingan.base.BaseTest;
import com.hathingan.pages.CartPage;
import com.hathingan.pages.SearchPage;
import com.hathingan.pages.product.ProductDetailPage;
import com.hathingan.pages.product.ProductPage;
import com.hathingan.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CartTest extends BaseTest {

    private CartPage cartPage;
    private ProductPage productPage;
    private ProductDetailPage detailPage;

    @BeforeMethod
    public void init(){
        cartPage = new CartPage(driver);
        detailPage = new ProductDetailPage(driver);
        productPage = new ProductPage(driver);
        driver.manage().deleteAllCookies();

    }
    //mỏ trang giỏ hàng
    public void openCart(){
        driver.get(ConfigReader.getUrl("cartPath"));
    }


    //TC_CART_01(Thêm 1 sản phẩm vào giỏ hàng)
    @Test
    public void testAddOneToCart(){
        productPage.openProductList();
        productPage.waitForProducts();
        productPage.clickFirstProduct();
        detailPage.waitForProductName();

        String productName = detailPage.getProductName();
        //kiểm tra số lượng mặc đinhj là 1
        Assert.assertEquals(detailPage.getQuantity(), 1,
                "Số lượng mặc định không phải là 1");

        detailPage.clickAddToCart();
        openCart();
        cartPage.waitForItems();

        Assert.assertEquals(cartPage.getItemCount(), 1, "Giỏ hàng không có đúng 1 sản phẩm");

        Assert.assertEquals(cartPage.getProductName(0), productName,
                "Tên sản phẩm không đúng với sản phẩm vừa thêm");

        Assert.assertEquals(cartPage.getQuantity(0), 1,
                "Số lượng sản phẩm trong giỏ khồn phải 1");
    }

    //TC_CART_02(Thêm sản phẩm với số lượng lớn hơn 1)
    @Test
    public void testAddMultipleQuantity(){

        productPage.openProductList();
        productPage.clickFirstProduct();
        detailPage.waitForProductName();
        String productName = detailPage.getProductName();
        detailPage.clickIncreaseQuantity();
        int quantity = detailPage.getQuantity();
        detailPage.clickAddToCart();
        openCart();
        cartPage.waitForItems();


        Assert.assertEquals(cartPage.getProductName(0), productName,
                "Tên sản phẩm không đúng với sản phẩm vừa thêm");

        Assert.assertEquals(cartPage.getQuantity(0), quantity,
                "Số lượng sản phẩm được thêm không đúng với số lượng muốn thêm");
    }
    //TC_CART_03(Thêm số lượng của 1 sản phẩm bằng số tồn kho)
    @Test
    public void testAddStockQuantity(){

        detailPage = new ProductDetailPage(driver);
        productPage = new ProductPage(driver);

        productPage.openProductList();
        productPage.clickProduct(3);
        detailPage.waitForProductName();
        String productName = detailPage.getProductName();
        int stock = detailPage.getStock();

        //sản phẩm phải còn hàng
        Assert.assertTrue(
                stock > 0,
                "Sản phẩm đang hết hàng");
        //tăng số lượng đến đúng bằng tồn kho
        detailPage.increaseQuantityToStock();
        int expectedQuantity = detailPage.getQuantity();

        // kiểm tra số lượng trên trang chi tiết
        Assert.assertEquals(
                expectedQuantity,
                stock,
                "Số lượng sản phẩm chưa bằng số lượng tồn kho");
        detailPage.clickAddToCart();
        openCart();
        cartPage.waitForItems();

        // kiểm tra đúng sản phẩm
        Assert.assertEquals(
                cartPage.getProductName(0),
                productName,
                "Tên sản phẩm trong giỏ không đúng với sản phẩm vừa thêm");

        //kiểm tra số lượng trong giỏ bằng tồn kho
        Assert.assertEquals(
                cartPage.getQuantity(0),
                stock,
                "Số lượng trong giỏ không bằng số lượng tồn kho");

        // kiểm tra tổng số lượng trong giỏ
        Assert.assertEquals(
                cartPage.getCartTotalQuantity(),
                stock,
                "Tổng số lượng sản phẩm trong giỏ không đúng");
    }

    //TC_CART_04(Thêm 1 sản phẩm vượt số lượng tồn kho)
    @Test
    public void testAddQuantityGreaterThanStock() {
        detailPage = new ProductDetailPage(driver);
        productPage = new ProductPage(driver);

        productPage.openProductList();
        productPage.clickProduct(3);

        detailPage.waitForProductName();

        int stock = detailPage.getStock();

        Assert.assertTrue(
                stock > 0,
                "Sản phẩm đang hết hàng");

        // tăng đến đúng tồn kho
        detailPage.increaseQuantityToStock();
        Assert.assertEquals(
                detailPage.getQuantity(),
                stock,
                "Số lượng chưa đạt mức tồn kho");

        detailPage.clickIncreaseQuantity();

        //số lượng không được vượt quá tồn kho
        Assert.assertEquals(
                detailPage.getQuantity(),
                stock,
                "Hệ thống cho phép số lượng vượt quá tồn kho");

        // kiểm tra thông báo
        Assert.assertEquals(
                detailPage.getQuantityLimitWarning(),
                "Đã đạt số lượng tối đa",
                "Không hiển thị đúng thông báo giới hạn số lượng");
    }

    // TC_CART_05(Thêm 1 sản phẩm 2 lần)
    @Test
    public void testAddSameProductTwice() {

        productPage.openProductList();
        productPage.clickProduct(3);

        detailPage.waitForProductName();

        String productName = detailPage.getProductName();
        int stock = detailPage.getStock();

        // sản phẩm phải có ít nhất 2 sản phẩm trong kho
        Assert.assertTrue(
                stock >= 2,
                "Tồn kho không đủ để thực hiện test");

        // Đảm bảo số lượng mỗi lần thêm là 1
        Assert.assertEquals(
                detailPage.getQuantity(),
                1,
                "Số lượng ban đầu không phải 1");
        // thêm lần 1 với số lượng mặc định là 1
        detailPage.clickAddToCart();

        // thêm lại chính sản phẩm đó lần 2
        detailPage.clickAddToCart();

        openCart();
        cartPage.waitForItems();

        // chỉ có 1 dòng sản phẩm
        Assert.assertEquals(
                cartPage.getItemCount(),
                1, "Cùng một sản phẩm bị tạo thành nhiều dòng trong giỏ hàng");

        // đúng sản phẩm
        Assert.assertEquals(
                cartPage.getProductName(0),
                productName,
                "Tên sản phẩm trong giỏ không đúng với sản phẩm vừa thêm");

        // số lượng phải được cộng thành 2
        Assert.assertEquals(
                cartPage.getQuantity(0),
                2,
                "Số lượng sản phẩm không được cộng sau khi thêm lần 2");

        // tổng số lượng trong giỏ
        Assert.assertEquals(
                cartPage.getCartTotalQuantity(),
                2,
                "Tổng số lượng trong giỏ không đúng");
    }

    // TC_CART_06(thêm 1 sản phẩm đã đạt tồn kho lần 2)
    @Test
    public void testAddProductAtStockLimitTwice() {

        // Chọn sản phẩm
        productPage.openProductList();
        productPage.clickProduct(3);

        detailPage.waitForProductName();

        String productName = detailPage.getProductName();
        int stock = detailPage.getStock();

        Assert.assertTrue(
                stock > 0 && stock < 99,
                "Sản phẩm không phù hợp để kiểm tra giới hạn tồn kho");
        //tăng số lượng lên bằng tồn kho
        detailPage.increaseQuantityToStock();

        Assert.assertEquals(detailPage.getQuantity(), stock,
                "Số lượng chưa bằng tồn kho");

        // thêm lần 1
        detailPage.clickAddToCart();
        //mở giỏ để xác nhận lần 1 đã thêm đủ tồn kho
        openCart();
        cartPage.waitForItems();

        Assert.assertEquals(
                cartPage.getProductName(0), productName,
                "Tên sản phẩm không đúng");

        Assert.assertEquals(
                cartPage.getQuantity(0), stock,
                "Số lượng trong giỏ chưa bằng tồn kho");

        //quay lại sản phẩm
        driver.navigate().back();
        detailPage.waitForProductName();
        //đặt số lượng thêm lần nữa = 1
        detailPage.setQuantity(1);
        // thử thêm cùng sản phẩm
        detailPage.clickAddToCartWithoutWait();
        detailPage.waitForStockNotEnoughWarning();

        // kiểm tra thông báo
        detailPage.waitForStockNotEnoughWarning();

        Assert.assertEquals(
                detailPage.getStockNotEnoughWarning(),
                "Kho không đủ hàng",
                "Thông báo khi kho không đủ hàng không đúng");

    }

    //TC_CART_07(Xóa tất cả sản phẩm trong giỏ)
    @Test
    public void testDeleteAllProduct(){

        //thêm sản phẩm thứ nhất
        productPage.openProductList();
        productPage.clickProduct(2);
        detailPage.waitForProductName();
        String productNameFirst = detailPage.getProductName();

        detailPage.clickAddToCart();
        openCart();
        cartPage.waitForItems();

        //thêm sản phẩm thứ hai
        productPage.openProductList();
        productPage.clickProduct(4);
        detailPage.waitForProductName();
        String productNameSecond = detailPage.getProductName();

        Assert.assertNotEquals(
                productNameFirst, productNameSecond,
                "hai sản phẩm được chọn bị trùng nhau");

        detailPage.clickAddToCart();
        openCart();
        cartPage.waitForItemCount(2);
        //kiểm tra giỏ hàng có đúng 2 sản phẩm
        Assert.assertEquals(cartPage.getItemCount(), 2,
        "Giỏ hàng không có đúng 2 sản phẩm");

        cartPage.clickClearAll();
        cartPage.waitForDeleteDialog();
        cartPage.confirmDelete();
        cartPage.waitForEmptyCart();

        Assert.assertEquals(cartPage.getItemCount(), 0,
                "Giỏ hàng vẫn còn sản phẩm");

        //kiểm tra giỏ hàng rỗng
        Assert.assertTrue(cartPage.isCartEmpty(), "Giỏ hàng chưa trở về trạng thái rỗng");

    }

    // TC_CART_08(Xóa sản phẩm duy nhất trong giỏ)
    @Test
    public void testDeleteOnlyProduct() {

        productPage.openProductList();
        productPage.clickProduct(3);

        detailPage.waitForProductName();

        String productName = detailPage.getProductName();

        //đảm bảo số lượng = 1
        Assert.assertEquals(
                detailPage.getQuantity(),
                1,
                "Số lượng ban đầu không phải 1");
        //thêm sản phẩm vào giỏ
        detailPage.clickAddToCart();
        openCart();
        //chờ sản phẩm xuất hiện
        cartPage.waitForItems();

        //kiểm tra giỏ có đúng 1 sản phẩm
        Assert.assertEquals(
                cartPage.getItemCount(),
                1,
                "Giỏ hàng không có đúng 1 sản phẩm");

        // 7. Kiểm tra đúng sản phẩm
        Assert.assertEquals(
                cartPage.getProductName(0),
                productName,
                "Sản phẩm trong giỏ không đúng");

        // xóa sản phẩm
        cartPage.clickRemoveProduct(0);
        cartPage.confirmDelete();

        //chờ trạng thái giỏ hàng rỗng
        cartPage.waitForEmptyCart();

        //kiểm tra giỏ hàng rỗng
        Assert.assertTrue(
                cartPage.isCartEmpty(),
                "Giỏ hàng vẫn còn sản phẩm");
    }
    //TC_CART_09(Xóa 1 sản phẩm trong giỏ hàng)
    @Test
    public void testDeleteSelectedProduct() {
        detailPage = new ProductDetailPage(driver);
        productPage = new ProductPage(driver);

        productPage.openProductList();
        productPage.clickProduct(3);

        detailPage.waitForProductName();

        String firstProduct = detailPage.getProductName();

        Assert.assertEquals(
                detailPage.getQuantity(),
                1,
                "Số lượng ban đầu không phải 1");

        detailPage.clickAddToCart();

        // thêm sản phẩm thứ hai
        productPage.openProductList();
        productPage.clickProduct(4);

        detailPage.waitForProductName();

        String secondProduct = detailPage.getProductName();

        Assert.assertNotEquals(
                firstProduct,
                secondProduct,
                "Hai sản phẩm được chọn bị trùng nhau");

        detailPage.clickAddToCart();
        openCart();

        // chờ giỏ hàng có 2 sản phẩm
        cartPage.waitForItemCount(2);

        // kiểm tra giỏ hàng có 2 sản phẩm
        Assert.assertEquals(
                cartPage.getItemCount(),
                2,
                "giỏ hàng không có đúng 2 sản phẩm");
        // kiểm tra cả hai sản phẩm đều có trong giỏ
        Assert.assertTrue(
                cartPage.hasProduct(firstProduct),
                "không tìm thấy sản phẩm thứ nhất trong giỏ");

        Assert.assertTrue(
                cartPage.hasProduct(secondProduct),
                "không tìm thấy sản phẩm thứ hai trong giỏ");
        // xóa đúng sản phẩm thứ nhất
        cartPage.clickRemoveProductByName(firstProduct);

        // xác nhận xóa
        cartPage.confirmDelete();
        // chờ giỏ hàng còn 1 sản phẩm
        cartPage.waitForItemCount(1);

        // kiểm tra sản phẩm thứ nhất đã bị xóa
        Assert.assertFalse(
                cartPage.hasProduct(firstProduct),
                "sản phẩm được chọn chưa được xóa");
        // kiểm tra sản phẩm thứ hai vẫn còn
        Assert.assertTrue(
                cartPage.hasProduct(secondProduct),
                "sản phẩm còn lại đã bị xóa");
    }

    //TC_CART_10(Giảm số lượng sản phẩm)
    @Test
    public void testDecreaseProductQuantity() {
        // chọn sản phẩm
        productPage.openProductList();
        productPage.clickProduct(3);
        detailPage.waitForProductName();

        String productName = detailPage.getProductName();
        int stock = detailPage.getStock();
        Assert.assertTrue(
                stock >= 2,
                "Tồn kho không đủ để thực hiện test");

        // tăng số lượng từ 1 lên 2
        detailPage.clickIncreaseQuantity();
        Assert.assertEquals(
                detailPage.getQuantity(),
                2,
                "Không tăng được số lượng lên 2");

        // thêm vào giỏ
        detailPage.clickAddToCart();
        openCart();
        cartPage.waitForItems();

        // kiểm tra sản phẩm
        Assert.assertEquals(
                cartPage.getProductName(0),
                productName,
                "Sản phẩm trong giỏ không đúng");

        Assert.assertEquals(
                cartPage.getQuantity(0),
                2,
                "Số lượng trong giỏ không bằng 2");
        // ghi nhận tổng tiền trước khi giảm
        double totalBefore = cartPage.getCartTotalAmount();

        // giảm số lượng
        cartPage.clickDecreaseIndex(0);

        // chờ số lượng giảm xuống 1
        cartPage.waitForQuantityChange(0, 1);

        // kiểm tra quantity
        Assert.assertEquals(
                cartPage.getQuantity(0),
                1,
                "Số lượng không giảm từ 2 xuống 1");

        // kiểm tra tổng tiền được tính lại
        double totalAfter = cartPage.getCartTotalAmount();

        Assert.assertTrue(
                totalAfter < totalBefore,
                "Tổng tiền chưa được giảm sau khi giảm số lượng");
    }
    //TC_CART_11(Tăng số lượng sản phẩm trong giỏ. Ví dụ sữa bầu có số lượng từ 1 thành 2)
    @Test
    public void testIncreaseProductQuantity() {
        // chọn sản phẩm
        productPage.openProductList();
        productPage.clickProduct(3);

        detailPage.waitForProductName();

        String productName = detailPage.getProductName();
        int stock = detailPage.getStock();

        // kiểm tra sản phẩm đủ tồn kho để tăng lên 2
        Assert.assertTrue(
                stock >= 2,
                "Tồn kho không đủ để thực hiện test");

        // đảm bảo số lượng ban đầu là 1
        Assert.assertEquals(
                detailPage.getQuantity(),
                1,
                "Số lượng ban đầu không phải 1");

        // thêm sản phẩm vào giỏ
        detailPage.clickAddToCart();

        // mở giỏ hàng
        openCart();
        cartPage.waitForItems();

        // kiểm tra sản phẩm và số lượng ban đầu
        Assert.assertEquals(
                cartPage.getProductName(0),
                productName,
                "Sản phẩm trong giỏ không đúng");

        Assert.assertEquals(
                cartPage.getQuantity(0),
                1,
                "Số lượng ban đầu trong giỏ không phải 1");

        // ghi nhận tổng tiền trước khi tăng
        double totalBefore = cartPage.getCartTotalAmount();

        // tăng số lượng từ 1 lên 2
        cartPage.clickIncreaseIndex(0);

        // chờ số lượng cập nhật
        cartPage.waitForQuantityChange(0, 2);

        // kiểm tra số lượng đã tăng thành 2
        Assert.assertEquals(
                cartPage.getQuantity(0),
                2,
                "Số lượng sản phẩm không tăng từ 1 lên 2");
        double totalAfter = cartPage.getCartTotalAmount();
        // kiểm tra tổng tiền tăng sau khi tăng số lượng
        Assert.assertTrue(
                totalAfter > totalBefore,
                "Tổng tiền chưa được tính lại sau khi tăng số lượng");
    }

    //TC_CART_12 (Thêm sản phẩm hết hàng vào giỏ)
    @Test
    public void testAddProductOutStock(){
        SearchPage searchPage = new SearchPage(driver);
        searchPage.enterSearchKey("Sữa bột Similac 5G");

        searchPage.waitForSearchSuggestions();
        searchPage.clickViewAllResults();
        searchPage.waitForSearchResultPage();

        // chọn sản phẩm đầu tiên trong kết quả tìm kiếm để mở trang chi tiết
        productPage.waitForProducts();
        productPage.clickFirstProduct();
        detailPage.waitForProductName();

        // kiểm tra sản phẩm có tồn kho = 0 và hiển thị thông báo tạm hết hàng
        Assert.assertEquals(detailPage.getStock(),
                0,
                "Sản phẩm kiểm thử phải có tồn kho bằng 0");

        Assert.assertTrue(detailPage.isOutOfStockHintDisplayed(),
                "Không hiển thị thông báo tạm hết hàng trên trang chi tiết");

        Assert.assertEquals(detailPage.getOutOfStockHintText(),
                "Tạm hết hàng",
                "Nội dung thông báo hết hàng không đúng");

       //cố tình thêm sản phẩm vào giỏ
        detailPage.clickAddToCartWithoutWait();

        openCart();
        Assert.assertTrue(cartPage.isCartEmpty(),
                "Giỏ hàng trống, không được thêm sản phẩm tạm hết hàng vào giỏ");
    }

}
