package com.tutorialsninja.pages;

import com.tutorialsninja.pojo.LoginCri;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;


public class LoginPage {


    private final WebElement emailField;

    private final WebElement passwordField;

    private final WebElement loginButton;

    public LoginPage(WebDriver driver) {
        this.emailField = driver.findElement(By.id("input-email"));
        this.passwordField = driver.findElement(By.id("input-password"));
        this.loginButton = driver.findElement(By.xpath("//input[@value='Login']"));
    }

    public void clickLoginButton() {
        loginButton.click();
    }

    public void enterEmail(String email) {
        emailField.sendKeys(email);
    }

    public void enterPassword(String password) {
        passwordField.sendKeys(password);
    }

    public void performLogin(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }
    public void performLogin(LoginCri loginCre) {
        enterEmail(loginCre.getEmail());
        enterPassword(loginCre.getPassword());
        clickLoginButton();
    }

}
