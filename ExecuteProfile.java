package com.profile.brightest.TestCases;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.Test;

import com.profile.brightest.Pages.LoginProfile;

import Helper.BrowserFactory;


public class ExecuteProfile {

    @Test
    public void CheckProfileLogin() {

        WebDriver driver = BrowserFactory.BrowserOptions
        		("Chrome " ,
                "https://profile.brightest.org/accounts/login/"
        );

       LoginProfile loginPageProfile = PageFactory.initElements(driver, LoginProfile.class);
       loginPageProfile.login_Profile("testuser@gmail.com", "223232");
    }
}