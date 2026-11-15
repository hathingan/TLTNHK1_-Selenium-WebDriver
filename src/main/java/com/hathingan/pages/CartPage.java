package com.hathingan.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class CartPage {
       private By cartItems = By.cssSelector(".cart-item");
       private By productName = By.cssSelector(".cart-item .pname");
       private By buttonRemove = By.cssSelector(".cart-item__remove-txt");
       private By quantityControls = By.cssSelector(".qty-ctrl");
       // Ô nhập số lượng
       private By quantityInputs = By.cssSelector(".qty-input");
       private By buttonIncrease = By.cssSelector(".qty-plus");

       private By buttonDecrease = By.cssSelector(".qty-trash");

       //tổng tiền của từng sản phẩm
       private By lineTotals = By.cssSelector(".line-total-amount");

       //tổng số lượng sản phẩm trong giỏ
       private By cartTotalQuantity = By.id("cartTotalQty");

       // tổng tiền hàng
       private By cartMerchandiseTotal = By.id("cartMerchandiseTotal");

       // tổng thanh toán
       private By cartTotalAmount = By.id("cartTotalAmount");
       // thông báo giỏ hàng trống
       private By emptyCartMessage = By.cssSelector(".cart-empty-msg");

       private By clearAllButton = By.cssSelector(".cart-clear-all");

       // hộp xác nhận xóa
       private By confirmDialog = By.id("cartConfirmBackdrop");

       private By confirmDeleteButton = By.id("cartConfirmOk");

       private By cancelDeleteButton = By.cssSelector("[data-cart-confirm-cancel]");
        //nút thanh toán
       private By checkouButton = By.cssSelector("a.js-go-checkout");

       private WebDriver driver;
       private WebDriverWait wait;

       public CartPage(WebDriver driver) {
              this.driver = driver;
              this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
       }

       //chờ xem sản phẩm có trong giỏ
       public void waitForItems() {
              wait.until(ExpectedConditions.visibilityOfElementLocated(cartItems)
              );

       }
       //lấy số lượng sản phẩm trong giỏ
       public int getItemCount() {
        return  driver.findElements(cartItems).size();

       }
       //lấy số lượng sản phẩm theo vị trí
       public int getQuantity(int index){
              return Integer.parseInt(driver.findElements(quantityInputs).get(index).getAttribute("value"));
       }

       //lấy tên sản phẩm
       public String getProductName(int index){
              return driver.findElements(productName).get(index).getText().trim();
       }

       //Kiểm tra gior hàng có rỗng không
       public boolean isCartEmpty(){
              return driver.findElements(cartItems).isEmpty();
       }

       // nhấn tăng số lượng
       public void clickIncreaseIndex(int index) {
              wait.until(
                      ExpectedConditions.elementToBeClickable(driver.findElements(buttonIncrease).get(index))).click();
       }

       //nhấn giảm số lượng theo vị trí
       public void clickDecreaseIndex(int index){
              wait.until(ExpectedConditions.elementToBeClickable(
                              driver.findElements(buttonDecrease).get(index))
              ).click();
       }
       // chờ số lượng sản phẩm thay đổi
       public void waitForQuantityChange(int index, int expectedQuantity) {
              wait.until(driver ->
                      getQuantity(index) == expectedQuantity
              );
       }

       //lấy tổng số lượng
       public int getCartTotalQuantity() {
              String quantity = wait.until(
                      ExpectedConditions.visibilityOfElementLocated(cartTotalQuantity)
              ).getText().trim();

              return Integer.parseInt(quantity);
       }

       public void clickRemoveProduct(int index) {
              wait.until(
                      ExpectedConditions.elementToBeClickable(
                              driver.findElements(buttonRemove).get(index)
                      )
              ).click();
       }

       // chờ hộp xác nhận xóa hiển thị
       public void waitForDeleteDialog() {
              wait.until(
                      ExpectedConditions.visibilityOfElementLocated(confirmDialog)
              );
       }
       //nhấn xóa tất cả
       public void clickClearAll() {
              wait.until(
                      ExpectedConditions.elementToBeClickable(clearAllButton)
              ).click();
       }

       // xóa sản phẩm theo tên
       public void clickRemoveProductByName(String name) {
              var items = driver.findElements(cartItems);

              for (var item : items) {
                     String actualName = item.findElement(
                             By.cssSelector(".pname")
                     ).getText().trim();

                     if (actualName.equals(name)) {
                            wait.until(ExpectedConditions.elementToBeClickable(
                                    item.findElement(By.cssSelector(".cart-item__remove-txt")
                                            )
                                    )
                            ).click();
                            return;
                     }
              }

              throw new RuntimeException(
                      "không tìm thấy sản phẩm cần xóa: " + name
              );
       }

       public void confirmDelete() {
              wait.until(
                      ExpectedConditions.elementToBeClickable(confirmDeleteButton)
              ).click();
       }

       public void waitForEmptyCart() {
              wait.until(
                      ExpectedConditions.visibilityOfElementLocated(emptyCartMessage)
              );
       }

       public void waitForItemCount(int expectedCount) {
              wait.until(
                      ExpectedConditions.numberOfElementsToBe(
                              cartItems,
                              expectedCount
                      )
              );
       }
       // kiểm tra sản phẩm có trong giỏ
       public boolean hasProduct(String productName) {
              return driver.findElements(this.productName)
                      .stream()
                      .anyMatch(element ->
                              element.getText().trim().equals(productName)
                      );
       }
       // lấy danh sách tên sản phẩm
       public List<String> getProductNames() {
              return driver.findElements(productName)
                      .stream()
                      .map(element -> element.getText().trim())
                      .toList();
       }
       // lấy tổng thanh toán
       public double getCartTotalAmount() {
              String text = wait.until(
                      ExpectedConditions.visibilityOfElementLocated(cartTotalAmount)
              ).getText().trim();

              String number = text.replaceAll("[^0-9]", "");

              return Double.parseDouble(number);
       }
       //chờ số lượng sản phẩm trong giỏ hàng đạt mức mong đợi
       public void waitForItemCountGreaterThan(int previousCount) {
              wait.until(driver -> driver.findElements(cartItems).size() > previousCount);
       }

       //nhấn thanh toám
       public void clickCheckout(){
              waitForItems();
              wait.until(ExpectedConditions.elementToBeClickable(checkouButton)).click();
       }



}
