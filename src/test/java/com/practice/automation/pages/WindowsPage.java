package com.practice.automation.pages;
import org.openqa.selenium.By; import org.openqa.selenium.WebDriver; import com.practice.automation.core.SiteConfig;
public class WindowsPage { private final WebDriver d; public WindowsPage(WebDriver d){this.d=d;} public void open(){d.get(SiteConfig.page("windows"));} public void clickLink(){d.findElement(By.linkText("Click Here")).click();} }
