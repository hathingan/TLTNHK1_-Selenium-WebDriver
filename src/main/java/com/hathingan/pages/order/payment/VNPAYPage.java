package com.hathingan.pages.order;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class VNPAYPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By domesticBankMethod = By.cssSelector(
            "div.list-method-button[data-bs-target='#accordionList2']"
            );
    private By cardNumber = By.id("card_number_mask");

    private By cardHolder = By.id("cardHolder");

    private By cardDate = By.id("cardDate");

    private By btnContinue = By.id("btnContinue");

    private By btnAgree = By.id("btnAgree");

    private By btnConfirm = By.id("btnConfirm");


    private  By otp = By.id("otpvalue");

    private By ncbBank = By.id("NCB");

    private By cancelPayment = By.xpath(
            "//a[contains(normalize-space(.), 'Hủy giao dịch')]"
                    + " | //button[contains(normalize-space(.), 'Hủy giao dịch')]"
                    + " | //a[contains(normalize-space(.), 'Hủy thanh toán')]"
                    + " | //button[contains(normalize-space(.), 'Hủy thanh toán')]"
    );
    public VNPAYPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }


    public void enterCardNumber(String number) {
        wait.until(ExpectedConditions.visibilityOfElementLocated(cardNumber)
        ).sendKeys(number);
    }

    public void enterCardHolder(String name){
        wait.until(ExpectedConditions.visibilityOfElementLocated(cardHolder)
                ).sendKeys(name);
    }

    public void enterCardDate(String date) {
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(cardDate)
        ).sendKeys(date);
    }

    public void enterOtp(String otpValue){
        wait.until(
                ExpectedConditions.visibilityOfElementLocated(otp)
        ).sendKeys(otpValue);
    }


    public void clickContinue(){
        wait.until(ExpectedConditions.elementToBeClickable(btnContinue)).click();
    }

    public void clickAgree(){
        wait.until(ExpectedConditions.elementToBeClickable(btnAgree)).click();
    }

    public void clickConfirm(){
        wait.until(ExpectedConditions.elementToBeClickable(btnConfirm)).click();
    }
    // Chờ và nhấn nút hủy giao dịch
    public void clickCancelPayment() {
        wait.until(ExpectedConditions.elementToBeClickable(cancelPayment)).click();
    }


    public boolean isVNPAYPage() {
        try {
            wait.until(
                    ExpectedConditions.urlContains("sandbox.vnpayment.vn")
            );
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    public void selectDomesticBankMethod() {

        WebElement content = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        By.id("accordionList2")
                )
        );

        String classes = content.getAttribute("class");

        // nếu chưa mở thì mới click
        if (classes == null || !classes.contains("show")) {

            wait.until(
                    ExpectedConditions.elementToBeClickable(
                            domesticBankMethod
                    )
            ).click();
        }
    }

    public void selectNCB() {
        WebElement bank = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                        ncbBank
                )
        );

        // Click thông qua JS để tránh trường hợp element
        // nằm trong vùng bị overlay hoặc animation
        ((JavascriptExecutor) driver).executeScript(
                "arguments[0].click();",
                bank
        );
    }

    public void waitForReturnToWebsite() {

        wait.until(driver ->
                !driver.getCurrentUrl()
                        .contains("sandbox.vnpayment.vn")
        );
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean isPaymentResponseSuccess() {

        String url = driver.getCurrentUrl();

        return url.contains("vnp_ResponseCode=00")
                || url.contains("vnp_ResponseCode%3D00");
    }
}


