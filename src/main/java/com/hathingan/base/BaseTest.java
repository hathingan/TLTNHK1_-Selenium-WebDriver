package com.hathingan.base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;//chạy sau test case
import org.testng.annotations.BeforeMethod;//chạy trước mỗi test case
import org.openqa.selenium.chrome.ChromeDriver;
import com.hathingan.utils.ConfigReader;

public class BaseTest {

    protected WebDriver driver;


    //khởi tạo trình duyệt trước test
    @BeforeMethod
    public void setUp() {
        ConfigReader.loadConfig();
        String browser = ConfigReader.get("browser");
        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }
        driver.get(ConfigReader.get("baseUrl"));

    }

    @AfterMethod
    public void tearDown() throws InterruptedException {
        Thread.sleep(5000);
        {
            driver.quit();
        }


    }
}
