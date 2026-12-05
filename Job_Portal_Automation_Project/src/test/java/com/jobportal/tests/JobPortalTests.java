package com.jobportal.tests;

import java.net.URL;
import java.nio.file.Path;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.Assert;
import org.testng.annotations.*;

public class JobPortalTests {
    private WebDriver driver;

    @BeforeMethod
    public void setUp() throws Exception {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--headless=new", "--no-sandbox", "--disable-dev-shm-usage", "--window-size=1365,900");
        driver = new ChromeDriver(options);
        URL page = getClass().getClassLoader().getResource("job-portal-demo.html");
        if (page == null) throw new IllegalStateException("Demo page not found in src/test/resources");
        driver.get(Path.of(page.toURI()).toAbsolutePath().toUri().toString());
    }

    // TC01: Valid candidate login
    @Test
    public void validLoginShowsSuccess() {
        driver.findElement(By.id("email")).sendKeys("candidate@test.com");
        driver.findElement(By.id("password")).sendKeys("Test@123");
        driver.findElement(By.id("loginBtn")).click();
        Assert.assertEquals(driver.findElement(By.id("loginMessage")).getText(), "Login successful");
    }

    // TC02: Invalid candidate login
    @Test
    public void invalidLoginShowsError() {
        driver.findElement(By.id("email")).sendKeys("wrong@test.com");
        driver.findElement(By.id("password")).sendKeys("wrong");
        driver.findElement(By.id("loginBtn")).click();
        Assert.assertEquals(driver.findElement(By.id("loginMessage")).getText(), "Invalid email or password");
    }

    // TC03: Login with empty fields
    @Test
    public void emptyLoginShowsError() {
        driver.findElement(By.id("loginBtn")).click();
        Assert.assertEquals(driver.findElement(By.id("loginMessage")).getText(), "Invalid email or password");
    }

    // TC04: Search for Java Developer
    @Test
    public void searchJavaJobs() {
        driver.findElement(By.id("keyword")).sendKeys("Java");
        driver.findElement(By.id("searchBtn")).click();
        Assert.assertEquals(driver.findElement(By.id("searchMessage")).getText(), "1 job(s) found");
    }

    // TC05: Search for QA Automation Tester
    @Test
    public void searchQaJobs() {
        driver.findElement(By.id("keyword")).sendKeys("QA");
        driver.findElement(By.id("searchBtn")).click();
        Assert.assertEquals(driver.findElement(By.id("searchMessage")).getText(), "1 job(s) found");
    }

    // TC06: Search for Python Intern
    @Test
    public void searchPythonJobs() {
        driver.findElement(By.id("keyword")).sendKeys("Python");
        driver.findElement(By.id("searchBtn")).click();
        Assert.assertEquals(driver.findElement(By.id("searchMessage")).getText(), "1 job(s) found");
    }

    // TC07: Search for a job that does not exist
    @Test
    public void searchNoMatchingJob() {
        driver.findElement(By.id("keyword")).sendKeys("Blockchain Architect");
        driver.findElement(By.id("searchBtn")).click();
        Assert.assertEquals(driver.findElement(By.id("searchMessage")).getText(), "0 job(s) found");
    }

    // TC08: Blank search displays all available jobs
    @Test
    public void blankSearchShowsAllJobs() {
        driver.findElement(By.id("searchBtn")).click();
        Assert.assertEquals(driver.findElement(By.id("searchMessage")).getText(), "3 job(s) found");
    }

    // TC09: Apply for the first listed job
    @Test
    public void applyForJavaDeveloper() {
        driver.findElements(By.className("applyBtn")).get(0).click();
        Assert.assertEquals(driver.findElement(By.id("applyMessage")).getText(),
                "Application submitted for Java Developer");
    }

    // TC10: Apply for the second listed job
    @Test
    public void applyForQaTester() {
        driver.findElements(By.className("applyBtn")).get(1).click();
        Assert.assertEquals(driver.findElement(By.id("applyMessage")).getText(),
                "Application submitted for QA Automation Tester");
    }

    // TC11: Apply for the third listed job
    @Test
    public void applyForPythonIntern() {
        driver.findElements(By.className("applyBtn")).get(2).click();
        Assert.assertEquals(driver.findElement(By.id("applyMessage")).getText(),
                "Application submitted for Python Intern");
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null) driver.quit();
    }
}
