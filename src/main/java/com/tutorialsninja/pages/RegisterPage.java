package com.tutorialsninja.pages;

import com.tutorialsninja.pojo.RegistrationForm;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

public class RegisterPage {

    private final WebElement fnTextBox;
    private final WebElement lnTextBox;
    private final WebElement emailTextBox;
    private final WebElement telephoneTextBox;
    private final WebElement passwordTextBox;
    private final WebElement confirmPasswordTextBox;
    private final WebElement policyCheckBox;
    private final WebElement registerBtn;

    public RegisterPage(WebDriver driver) {

        this.fnTextBox = driver.findElement(By.id("input-firstname"));
        this.lnTextBox = driver.findElement(By.id("input-lastname"));
        this.emailTextBox = driver.findElement(By.id("input-email"));
        this.telephoneTextBox = driver.findElement(By.id("input-telephone"));
        this.passwordTextBox = driver.findElement(By.id("input-password"));
        this.confirmPasswordTextBox = driver.findElement(By.id("input-confirm"));
        this.policyCheckBox = driver.findElement(By.name("agree"));
        this.registerBtn = driver.findElement(By.xpath("//input[@value='Continue']"));
    }

    public void clickRegisterBtn() {
        registerBtn.click();
    }

    public void enterFirstName(String firstName) {
        fnTextBox.sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        lnTextBox.sendKeys(lastName);
    }

    public void enterEmail(String email) {
        emailTextBox.sendKeys(email);
    }

    public void enterTel(String tel) {
        telephoneTextBox.sendKeys(tel);
    }

    public void selectPolicy() {
        policyCheckBox.click();
    }

    public void enterPassword(String password) {
        passwordTextBox.sendKeys(password);
    }

    public void enterConfirmPassword(String confirmPassword) {
        confirmPasswordTextBox.sendKeys(confirmPassword);
    }

    public void userRegistration(String firstName, String lastName, String email, String tel, String password, String confirmPassword) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterEmail(email);
        enterTel(tel);
        selectPolicy();
        enterPassword(password);
        enterConfirmPassword(confirmPassword);
        clickRegisterBtn();
    }

    public void userRegistration(RegistrationForm registrationForm) {
        enterFirstName(registrationForm.getFirstName());
        enterLastName(registrationForm.getLastName());
        enterEmail(registrationForm.getEmail());
        enterTel(registrationForm.getTelephone());
        selectPolicy();
        enterPassword(registrationForm.getPassword());
        enterConfirmPassword(registrationForm.getPassword());
        clickRegisterBtn();
    }

}
