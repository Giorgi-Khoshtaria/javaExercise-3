package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class InvenrotyPage extends BasePage {

  private final By title = By.xpath("//span[@class='title']");
  private final By product = By.className("inventory_item");

  public InvenrotyPage(WebDriver driver) {
    super(driver);
  }


  public String getTitle() {
    return getText(title);
  }

  public List<WebElement> getProductCount() {
    return getElements(product);
  }

}
