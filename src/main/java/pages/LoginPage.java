package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
  private final By usernameField = By.id("user-name");
  private final By passwordField = By.id("password");
  private final By loginButton = By.id("login-button");
  private final By errorMassage = By.xpath("//h3[@data-test='error']");

  public LoginPage(WebDriver driver) {
    super(driver);
  }


  public void login(String username, String password) {
    submit(username, password);
  }

  public void submit(String username, String password) {
    sendKeys(usernameField, username);
    sendKeys(passwordField, password);
    click(loginButton);
  }

  public String getErrorText() {
    return getText(errorMassage);
  }
}
