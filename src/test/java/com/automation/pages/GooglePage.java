package com.automation.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;



public class GooglePage {

    WebDriver driver;

    By searchBox = By.xpath("//input[@name='email']");
    By searchBoxPassword = By.xpath("//input[@name='password']");
    By submitLogin = By.xpath("//button[contains(@class, 'submit-btn')]");

        @FindBy(xpath = "//input[@name='email']")
          WebElement SEARCH_BOX;
          @FindBy(xpath="//input[@name='password']") WebElement SEARCH_BOX_PASSWORD;
          @FindBy(xpath= "//button[contains(@class, 'submit-btn')]")
          WebElement SUBMIT_LOGIN;


   


    public GooglePage(WebDriver driver) {
        PageFactory.initElements(driver, this);
      
    
        
    }

    public void search(String text) {
     SEARCH_BOX.sendKeys(text);
    }

    public void searchPassword(String text) {
       SEARCH_BOX_PASSWORD.sendKeys(text);
    }

        public void submitData() {
        SUBMIT_LOGIN.click();
    }
}
