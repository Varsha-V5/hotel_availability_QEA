package com.tests;

import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;

import com.pages.HotelResultsPage;
import com.pages.HotelSearchPage;

import java.time.Duration;
import java.util.*;

public class TrivagoTest {
    WebDriver driver;
    WebDriverWait wait;
    HotelSearchPage searchPage;
    HotelResultsPage resultsPage;
    Scanner sc;

    @BeforeClass
    public void setup() {
        sc = new Scanner(System.in);
        System.out.println("Enter Browser (Chrome/Edge/Firefox):");
        String browser = sc.nextLine();
        
        if (browser.equalsIgnoreCase("Chrome")) driver = new ChromeDriver();
        else if (browser.equalsIgnoreCase("Edge")) driver = new EdgeDriver();
        else if (browser.equalsIgnoreCase("Firefox"))driver = new FirefoxDriver();
        else System.out.println("Try with browser mentioned above!");

        driver.manage().window().maximize();
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        
        searchPage = new HotelSearchPage(driver, wait);
        resultsPage = new HotelResultsPage(driver, wait);
    }

    @Test(priority = 1)
    public void findHotelsTest() throws InterruptedException {
        driver.get("https://www.trivago.in/");
        searchPage.handleCookies();
        searchPage.enterDestination("Mumbai");
        searchPage.selectDates();
        searchPage.setGuestsAndRooms("1", "1");
        resultsPage.sortByRating();
    }

//    @Test(priority = 2)
//    public void verifyHotelsAndPrint() {
//        List<Double> actualRatings = resultsPage.collectHotelsAndPrint();
//        
//        List<Double> expectedRatings = new ArrayList<>(actualRatings);
//        Collections.sort(expectedRatings, Collections.reverseOrder());
//
//        if (actualRatings.equals(expectedRatings) && !actualRatings.isEmpty()) {
//            System.out.println("SUCCESS: Ratings are in descending order.");
//        } else {
//            System.err.println("FAILURE: Ratings mismatch. Actual: " + actualRatings);
//            System.err.println("FAILURE: Ratings are NOT correctly sorted across pages.");
//        }
//    }
    
    @Test(priority = 2)
    public void verifyHotelsAndPrint() {
        List<Double> actualRatings = resultsPage.collectHotelsAndPrint();

        Assert.assertFalse(actualRatings.isEmpty(), "No ratings collected from results page!");

        // Create a sorted copy in descending order
        List<Double> expectedRatings = new ArrayList<>(actualRatings);
        expectedRatings.sort(Collections.reverseOrder());

        for (int i = 0; i < actualRatings.size(); i++) {
            Double actual = actualRatings.get(i);
            Double expected = expectedRatings.get(i);

            Assert.assertEquals(actual, expected,
                "Ratings mismatch at index " + i + " → Actual: " + actual + ", Expected: " + expected);
        }

        System.out.println("SUCCESS: Ratings are in descending order.");
    }


    @AfterClass
    public void tearDown() {
    	    if(sc != null) sc.close();
        if (driver != null) driver.quit();
    }
}