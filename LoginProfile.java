package com.profile.brightest.Pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginProfile {

    WebDriver driver;

   
    public LoginProfile(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    
    @FindBy(id = "Login")
    WebElement Username;

    @FindBy(id = "Password")
    WebElement Password;

    @FindBy(xpath = "//button[@type='submit']")
    WebElement loginBtn;

    
    public void login_Profile(String uname, String pass) {
        Username.sendKeys(uname);
        Password.sendKeys(pass);
        loginBtn.click();
    }
}