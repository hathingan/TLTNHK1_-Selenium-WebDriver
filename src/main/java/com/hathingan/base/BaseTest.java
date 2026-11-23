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

    // khởi tạo trình duyệt trước test
    @BeforeMethod
    public void setUp() {
        ConfigReader.loadConfig();
        String browser = ConfigReader.get("browser");
        String baseUrl = ConfigReader.get("baseUrl");
        String homeUrl = ConfigReader.getUrl("homePath");

        //kiểm tra xem code có đang chạy trên GitHub Actions không
        boolean isGitHubActions = "true".equalsIgnoreCase(System.getenv("GITHUB_ACTIONS"));

        // In cấu hình để kiểm tra trên log GitHub Actions
        System.out.println("[CONFIG] baseUrl = " + baseUrl);
        System.out.println("[CONFIG] homeUrl = " + homeUrl);
        System.out.println("[CONFIG] isGitHubActions = " + isGitHubActions);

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

            //bật Headless và các cờ tối ưu Linux khi chạy trên GitHub Actions
            if (isGitHubActions) {
                options.addArguments("--headless=new");
                options.addArguments("--window-size=1920,1080");
                options.addArguments("--no-sandbox"); // vo hiẹu cơ chế bảo mật sandbox
                options.addArguments("--disable-dev-shm-usage");
                options.addArguments("--disable-gpu");
            }

            driver = new ChromeDriver(options);

            //trên local mới gọi maximize()
            if (!isGitHubActions) {
                driver.manage().window().maximize();
            }

        } else {
            throw new IllegalArgumentException(
                    "Trình duyệt không được hỗ trợ: " + browser);
        }

        driver.get(ConfigReader.getUrl("homePath"));
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }
}