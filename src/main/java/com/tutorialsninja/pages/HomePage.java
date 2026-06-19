package com.tutorialsninja.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;


public class HomePage {

    private final WebDriver driver;
    private final By myAccountLink;
    private final By registerLink;

    private final By loginLink;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.myAccountLink = By.xpath("//span[contains(text(),'My Account')]");
        this.registerLink = By.xpath("//a[contains(text(),'Register')]");
        this.loginLink = By.linkText("Login");
    }

    public void clickRegisterLink() {
        driver.findElement(myAccountLink).click();
        driver.findElement(registerLink).click();
    }

    public void clickLoginLink() {
        driver.findElement(myAccountLink).click();
        driver.findElement(loginLink).click();
    }


}
