package com.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.ArrayList;
import java.util.List;

public class HotelResultsPage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(name = "sorting-filter")
    WebElement sortDropdown;

    @FindBy(xpath = "//input[@type='radio' and @value='3']")
    WebElement ratingRadio;

    @FindBy(xpath = "//button[@data-testid='filters-popover-apply-button']")
    WebElement applyFiltersBtn;

    @FindBy(css = "a[data-testid='item-name-link'] span[itemprop='name']")
    List<WebElement> hotelNames;

    @FindBy(css = "div[data-testid='recommended-price']")
    List<WebElement> hotelPrices;

    @FindBy(css = "span[itemprop='ratingValue']")
    List<WebElement> hotelRatings;

    @FindBy(xpath = "//button[@data-testid='next-result-page']")
    List<WebElement> nextButtons;

    public HotelResultsPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    public void sortByRating() throws InterruptedException {
        wait.until(ExpectedConditions.elementToBeClickable(sortDropdown)).click();
        wait.until(ExpectedConditions.elementToBeClickable(ratingRadio)).click();
        Thread.sleep(1000);
        applyFiltersBtn.click();
        Thread.sleep(1000);
    }

    public List<Double> collectHotelsAndPrint() {
        List<Double> allRatings = new ArrayList<>();
        boolean hasNextPage = true;

        System.out.println("\n" + "=".repeat(80));
        System.out.printf("%-45s | %-15s | %-10s%n", "HOTEL NAME", "PRICE", "RATING");
        System.out.println("-".repeat(80));

//        while (hasNextPage) {
//            wait.until(ExpectedConditions.visibilityOfAllElements(hotelNames));
//            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
//
//            for (int i = 0; i < hotelNames.size(); i++) {
//                try {
//                    String name = hotelNames.get(i).getText();
//                    String price = (i < hotelPrices.size()) ? hotelPrices.get(i).getText().trim() : "N/A";
//                    String ratingStr = (i < hotelRatings.size()) ? hotelRatings.get(i).getText().trim() : "0.0";
//
//                    allRatings.add(Double.parseDouble(ratingStr));
//                    System.out.printf("%-45s | %-15s | %-10s%n", truncate(name, 44), price, ratingStr);
//                } catch (Exception e) {}
//            }
//
//            try {
//                if (nextButtons.size() > 0 && nextButtons.get(0).isEnabled()) {
//                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", nextButtons.get(0));
//                    Thread.sleep(3000);
//                } else {
//                    hasNextPage = false;
//                }
//            } catch (Exception e) {
//                hasNextPage = false;
//            }
//        }
        
        int pageCount = 0;
        int maxPages = 4;

        while (hasNextPage && pageCount < maxPages) {
            wait.until(ExpectedConditions.visibilityOfAllElements(hotelNames));
            ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");

            for (int i = 0; i < hotelNames.size(); i++) {
                try {
                    String name = hotelNames.get(i).getText();
                    String price = (i < hotelPrices.size()) ? hotelPrices.get(i).getText().trim() : "N/A";
                    String ratingStr = (i < hotelRatings.size()) ? hotelRatings.get(i).getText().trim() : "0.0";

                    allRatings.add(Double.parseDouble(ratingStr));
                    System.out.printf("%-45s | %-15s | %-10s%n", truncate(name, 44), price, ratingStr);
                } catch (Exception e) {
            
                }
            }

            try {
                if (nextButtons.size() > 0 && nextButtons.get(0).isEnabled()) {
                    ((JavascriptExecutor) driver).executeScript("arguments[0].click();", nextButtons.get(0));
                    Thread.sleep(3000);
                    pageCount++; // increment after moving to next page
                } else {
                    hasNextPage = false;
                }
            } catch (Exception e) {
                hasNextPage = false;
            }
        }

        
        return allRatings;
    }

    private String truncate(String str, int size) {
        if (str.length() <= size) return str;
        return str.substring(0, size - 3) + "...";
    }
}