package com.practice.automation.pages;
import org.openqa.selenium.By; import org.openqa.selenium.WebDriver; import com.practice.automation.core.SiteConfig; import com.practice.automation.support.Waits;
public class DynamicLoadingPage { private final WebDriver d; public DynamicLoadingPage(WebDriver d){this.d=d;} public void openExampleOne(){d.get(SiteConfig.page("dynamic_loading/1"));} public void start(){d.findElement(By.cssSelector("#start button")).click();} public String finishText(){return Waits.visible(d,By.id("finish")).getText();} }
