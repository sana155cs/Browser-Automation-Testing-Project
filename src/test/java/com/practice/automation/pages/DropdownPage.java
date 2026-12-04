package com.practice.automation.pages;
import org.openqa.selenium.By; import org.openqa.selenium.WebDriver; import org.openqa.selenium.support.ui.Select; import com.practice.automation.core.SiteConfig;
public class DropdownPage { private final WebDriver d; public DropdownPage(WebDriver d){this.d=d;} public void open(){d.get(SiteConfig.page("dropdown"));} public Select select(){return new Select(d.findElement(By.id("dropdown")));} }
