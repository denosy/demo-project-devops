package com.demo.pages;

import com.demo.utilities.Driver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CydeoLoginPage {

    public CydeoLoginPage() {
        PageFactory.initElements(Driver.getDriver(),this);
    }

    @FindBy(xpath = "//input[@data-qa='login-email']")
    public WebElement username;

    @FindBy(xpath="//input[@data-qa='login-password']")
    public WebElement password;

    @FindBy(xpath = "//input[@data-qa='login-password']")
    public WebElement continueButton;



}
