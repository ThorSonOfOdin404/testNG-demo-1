import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

public class TestBrowserLaunch {
    private WebDriver driver;

    @BeforeMethod
    @Parameters({"browser"})
    public void setUp(String browser) {
        browser= browser.toLowerCase();
        switch (browser){
            case "chrome":
                driver = new ChromeDriver(new ChromeOptions().addArguments("--incognito", "--headless"));
            case "firefox":
                driver = new FirefoxDriver(new FirefoxOptions().addArguments());
        }
    }

    @Test
    public void TestGoogleLaunch() {
        System.out.println("TestGoogleLaunch");
        driver.get("https://www.google.com");
        assertTrue(driver.getTitle().contains("Google"));
    }

    @Test
    public void TestBBCLaunch() {
        System.out.println("TestBBCLaunch");
        driver.get("https://www.bbc.com");
        assertTrue(driver.getTitle().contains("BBC"));
    }

    @Test
    public void TestImageDisplayed() {
        driver.get("http://localhost:8800/image");
        WebElement image1 = driver.findElement(By.id("image1"));
        WebElement image2 = driver.findElement(By.id("image2"));
        JavascriptExecutor js = (JavascriptExecutor) driver;
        Boolean isImageLoaded = (Boolean) js.executeScript("return arguments[0].complete " +
                "&& arguments[0].naturalWidth != 0 " +
                "&& arguments[0].naturalHeight != 0", image1);

        if (isImageLoaded != null)
            assertTrue(isImageLoaded);
        isImageLoaded = (Boolean) js.executeScript("return arguments[0].complete " +
                "&& arguments[0].naturalWidth != 0 " +
                "&& arguments[0].naturalHeight != 0", image2);

        if (isImageLoaded != null)
            assertFalse(isImageLoaded);
        assertFalse(image2.getAttribute("alt").isEmpty(),
                "Unloaded image doesn't have an alt text");
    }

    @AfterMethod
    public void cleanUp() {
        driver.quit();
    }
}
