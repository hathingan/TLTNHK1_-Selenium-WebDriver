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
        String baseUrl = ConfigReader.get("baseUrl");
        String homeUrl = ConfigReader.getUrl("homePath");

        // In cấu hình để kiểm tra trên log GitHub Actions
        System.out.println("[CONFIG] baseUrl = " + baseUrl);
        System.out.println("[CONFIG] homeUrl = " + homeUrl);

        if (browser.equalsIgnoreCase("chrome")) {
            driver = new ChromeDriver();
        }
        driver.get(ConfigReader.getUrl("homePath"));

    }

    @AfterMethod
    public void tearDown() throws InterruptedException {
        Thread.sleep(5000);
        {
            driver.quit();
        }


    }
}
