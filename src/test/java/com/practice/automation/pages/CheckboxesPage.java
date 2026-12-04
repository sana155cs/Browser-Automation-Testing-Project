package com.practice.automation.pages;
import java.util.List; import org.openqa.selenium.By; import org.openqa.selenium.WebDriver; import org.openqa.selenium.WebElement; import com.practice.automation.core.SiteConfig;
public class CheckboxesPage { private final WebDriver d; public CheckboxesPage(WebDriver d){this.d=d;} public void open(){d.get(SiteConfig.page("checkboxes"));} public List<WebElement> all(){return d.findElements(By.cssSelector("input[type='checkbox']"));} }
