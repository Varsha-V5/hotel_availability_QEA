package com.pages;

import org.openqa.selenium.*;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HotelSearchPage {
    WebDriver driver;
    WebDriverWait wait;

    @FindBy(xpath = "//button[contains(., 'Accept all')]")
    WebElement cookieBtn;

    @FindBy(xpath = "//label[@for='input-auto-complete']")
    WebElement searchTrigger;

    @FindBy(id = "input-auto-complete")
    WebElement searchInput;

    @FindBy(xpath = "//button[@data-testid='calendar-checkin-datepicker']")
    WebElement dateTrigger;

    @FindBy(xpath = "//button[@data-testid='calendar-button-next']")
    WebElement nextMonthBtn;

    @FindBy(xpath = "//time[@datetime='2026-07-27']")
    WebElement checkInDate;

    @FindBy(xpath = "//time[@datetime='2026-07-28']")
    WebElement checkOutDate;

    @FindBy(name = "adults")
    WebElement adultInput;

    @FindBy(name = "rooms")
    WebElement roomsInput;

    @FindBy(xpath = "//button[@data-testid='guest-selector-apply']")
    WebElement applyGuestBtn;

    public HotelSearchPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    public void handleCookies() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(cookieBtn)).click();
        } catch (Exception e) {
            System.out.println("Cookie banner not detected.");
        }
    }

    public void enterDestination(String city) throws InterruptedException {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(searchTrigger)).click();
        } catch (Exception e) {
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", searchInput);
        }
        searchInput.clear();
        searchInput.sendKeys(city);
        Thread.sleep(1000);
        searchInput.sendKeys(Keys.ENTER);
    }

    public void selectDates() throws InterruptedException {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(dateTrigger)).click();
        } catch (Exception e) {}

        boolean monthFound = false;
        while (!monthFound) {
            try {
                WebElement monthHeader = driver.findElement(By.xpath("//h3[contains(text(), 'July 2026')]"));
                if (monthHeader.isDisplayed()) monthFound = true;
            } catch (NoSuchElementException e) {
                nextMonthBtn.click();
                Thread.sleep(500);
            }
        }
        checkInDate.click();
        checkOutDate.click();
    }

    public void setGuestsAndRooms(String adults, String rooms) {
        wait.until(ExpectedConditions.elementToBeClickable(adultInput)).clear();
        adultInput.sendKeys(adults);
        roomsInput.clear();
        roomsInput.sendKeys(rooms);
        applyGuestBtn.click();
    }
}