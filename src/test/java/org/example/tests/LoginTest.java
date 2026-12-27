package org.example.tests;

import dataObject.testData;
import org.example.base.BaseTest;
import org.example.utils.ConfigReader;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.InvenrotyPage;
import pages.LoginPage;

public class LoginTest extends BaseTest {


  @Test
  public void validLogin() {
    LoginPage loginPage = new LoginPage(driver);
    loginPage.login(testData.correctUserName, testData.correctUserpassword);

    InvenrotyPage invenrotyPage = new InvenrotyPage(driver);
    String actualTitle = invenrotyPage.getTitle();
    String expectedTitle = "Products";

    Assert.assertEquals(actualTitle, expectedTitle);
    Assert.assertTrue(driver.getCurrentUrl().contains("inventory.html"));
  }

  @Test
  public void wrongPassword() {
    LoginPage loginPage = new LoginPage(driver);
    loginPage.login(testData.correctUserName, testData.incorectPassword);

    String actualMassage = loginPage.getErrorText();
    Assert.assertEquals(actualMassage, testData.incorectPasswordErrorMassage);
    Assert.assertEquals(driver.getCurrentUrl(), ConfigReader.get("base.url"));
  }

  @Test
  public void emptyUsername() {
    LoginPage loginPage = new LoginPage(driver);
    loginPage.login("", testData.incorectPassword);
    String actualMassage = loginPage.getErrorText();

    Assert.assertEquals(actualMassage, testData.emptyUserNameErrorMassage);
    Assert.assertEquals(driver.getCurrentUrl(), ConfigReader.get("base.url"));


  }
}
