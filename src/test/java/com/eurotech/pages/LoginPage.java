package com.eurotech.pages;


import com.eurotech.utilities.ConfigurationReader;
import com.eurotech.utilities.Driver;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage{

    @FindBy(id="email")
    private WebElement emailBox;

    @FindBy(id="yourPassword")
    private WebElement passwordBox;

    @FindBy (xpath = "//button")
    private WebElement loginBtn;

    @FindBy(xpath = "//span[text()='Login']")
    private WebElement loginLink;


    public void login(){
        emailBox.sendKeys(ConfigurationReader.get("email"));
        passwordBox.sendKeys(ConfigurationReader.get("password"));
        loginBtn.click();
    }
    public void login(String email, String password){
        emailBox.sendKeys(email);
        passwordBox.sendKeys(password);
        loginBtn.click();
    }
    public String getWarningMessage(String messageText){
      return   Driver.get().findElement(By.xpath("//div[contains(text(),'"+messageText+"')]")).getText();

    }
    public void verifyWarningMessage(String exceptedMessage){
        Assert.assertEquals(exceptedMessage,getWarningMessage(exceptedMessage));
    }
    public WebElement getLoginLink(){
        return loginLink;

    }
    public void setUpUI(){
        Driver.get().manage().window().maximize();
        Driver.get().get(ConfigurationReader.get("url"));
        login();
    }

}
