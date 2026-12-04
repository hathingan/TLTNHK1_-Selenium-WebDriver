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

        //kiểm tra xem code có đang chạy trên GitHub Actions hoặc môi trường Linux CI không
        boolean isGitHubActions = "true".equalsIgnoreCase(System.getenv("GITHUB_ACTIONS"))
                || "true".equalsIgnoreCase(System.getenv("CI"))
                || System.getProperty("os.name").toLowerCase().contains("linux");

        System.out.println("baseUrl = " + baseUrl);
        System.out.println("homeUrl = " + homeUrl);
        System.out.println("isGitHubActions = " + isGitHubActions);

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
            prefs.put("safebrowsing.enabled", false);
            options.setExperimentalOption("prefs", prefs);

            if (baseUrl != null && baseUrl.startsWith("http://")) {
                java.net.URI uri = java.net.URI.create(baseUrl);
                String origin = uri.getScheme() + "://" + uri.getAuthority();
                options.addArguments("--unsafely-treat-insecure-origin-as-secure=" + origin);
            }

            if (isGitHubActions) {
                options.addArguments("--headless=new");
                options.addArguments("--window-size=1920,1080");
                options.addArguments("--no-sandbox");
                options.addArguments("--disable-dev-shm-usage");
                options.addArguments("--disable-gpu");
                options.addArguments("--remote-allow-origins=*");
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

            System.out.println("Đã lưu ảnh lỗi tại: " + destPath.toAbsolutePath());
        } catch (IOException e) {
            System.err.println("Không thể lưu ảnh chụp màn hình: " + e.getMessage());
        }
    }
}