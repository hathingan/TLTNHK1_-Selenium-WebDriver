package com.hathingan.base;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.chrome.ChromeDriver;
import com.hathingan.utils.ConfigReader;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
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

        } else {
            throw new IllegalArgumentException(
                    "Trình duyệt không được hỗ trợ: " + browser);
        }

        driver.get(ConfigReader.getUrl("homePath"));
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        try {
            // Chụp ảnh màn hình nếu ca kiểm thử thất bại
            if (driver != null && result.getStatus() == ITestResult.FAILURE) {
                captureScreenshot(result.getName());
            }
        } finally {
            if (driver != null) {
                driver.quit();
            }
        }
    }

    private void captureScreenshot(String testName) {
        try {
            Path screenshotDir = Paths.get("target", "screenshots");
            Files.createDirectories(screenshotDir);

            String timestamp = LocalDateTime.now()
                    .format(DateTimeFormatter.ofPattern("yyyyMMdd_HHmmss"));
            String fileName = testName + "_" + timestamp + ".png";

            File srcFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
            Path destPath = screenshotDir.resolve(fileName);
            Files.copy(srcFile.toPath(), destPath, StandardCopyOption.REPLACE_EXISTING);

            System.out.println("[SCREENSHOT] Đã lưu ảnh lỗi tại: " + destPath.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("[SCREENSHOT] Không thể lưu ảnh chụp màn hình: " + e.getMessage());
        }
    }



    }
