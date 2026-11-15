
package com.hathingan.base;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.chrome.ChromeDriver;
import com.hathingan.utils.ConfigReader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.HashMap;
import java.util.Map;

public class BaseTest {

    protected WebDriver driver;

    //khởi tạo trình duyệt trước mỗi test case
    @BeforeMethod
    public void setUp() {
        ConfigReader.loadConfig();

        String browser = ConfigReader.get("browser");

        if (browser.equalsIgnoreCase("chrome")) {

            String downloadPath = Paths.get("target", "downloads")
                    .toAbsolutePath().toString();

            try {
                Files.createDirectories(Paths.get(downloadPath));
            } catch (IOException e) {
                throw new RuntimeException("Không thể tạo thư mục tải file", e);
            }

            ChromeOptions options = new ChromeOptions();

            Map<String, Object> prefs = new HashMap<>();
            prefs.put("download.default_directory", downloadPath);
            prefs.put("download.prompt_for_download", false);
            prefs.put("download.directory_upgrade", true);

            options.setExperimentalOption("prefs", prefs);

            driver = new ChromeDriver(options);

        } else {
            throw new IllegalArgumentException(
                    "Trình duyệt không được hỗ trợ: " + browser);
        }
    }

    //đóng trình duyệt sau mỗi test case
    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}
