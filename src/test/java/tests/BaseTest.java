package tests;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

public abstract class BaseTest {
    protected WebDriver driver;

    @BeforeEach
    public void setUp() {
        String browser = System.getProperty("browser", "chrome");
        if ("yandex".equalsIgnoreCase(browser)) {
            driver = createYandexDriver();
        } else {
            WebDriverManager.chromedriver().setup();
            driver = new ChromeDriver();
        }
        driver.manage().window().maximize();
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    private WebDriver createYandexDriver() {
        ChromeOptions options = new ChromeOptions();
        String binary = resolveYandexBinary();
        options.setBinary(binary);
        options.addArguments("--remote-allow-origins=*");
        try {
            Path profileDir = Files.createTempDirectory("yb-profile-" + UUID.randomUUID());
            options.addArguments("--user-data-dir=" + profileDir.toAbsolutePath());
        } catch (IOException e) {
            throw new IllegalStateException("Не удалось создать временный профиль Яндекс.Браузера", e);
        }

        String driverPath = System.getProperty("yandex.driver.path");
        if (driverPath != null && !driverPath.isBlank()) {
            System.setProperty("webdriver.chrome.driver", driverPath);
        } else {
            // Версия Chromium внутри Яндекс.Браузера (можно переопределить: -Dyandex.chrome.version=136)
            String chromiumVersion = System.getProperty("yandex.chrome.version", "136");
            WebDriverManager.chromedriver()
                    .browserVersion(chromiumVersion)
                    .setup();
        }
        return new ChromeDriver(options);
    }

    private String resolveYandexBinary() {
        String configured = System.getProperty("yandex.browser.path");
        if (configured != null && !configured.isBlank() && Files.isRegularFile(Paths.get(configured))) {
            return configured;
        }

        String localAppData = System.getenv("LOCALAPPDATA");
        String[] candidates = {
                "C:\\Program Files (x86)\\Yandex\\YandexBrowser\\Application\\browser.exe",
                "C:\\Program Files\\Yandex\\YandexBrowser\\Application\\browser.exe",
                localAppData == null ? null : localAppData + "\\Yandex\\YandexBrowser\\Application\\browser.exe"
        };

        for (String candidate : candidates) {
            if (candidate == null) {
                continue;
            }
            Path path = Paths.get(candidate);
            if (Files.isRegularFile(path)) {
                return candidate;
            }
        }
        throw new IllegalStateException(
                "Не найден Яндекс.Браузер. Укажите путь: -Dyandex.browser.path=C:\\Path\\to\\browser.exe");
    }
}
