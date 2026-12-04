package com.practice.automation.pages;
import org.openqa.selenium.By; import org.openqa.selenium.WebDriver;
import com.practice.automation.core.SiteConfig; import com.practice.automation.support.Waits;
public class LoginPage { private final WebDriver d; private final By user=By.id("username"), pass=By.id("password"), submit=By.cssSelector("button[type='submit']"), flash=By.id("flash"); public LoginPage(WebDriver d){this.d=d;} public void open(){d.get(SiteConfig.page("login"));} public void login(String u,String p){Waits.visible(d,user).sendKeys(u); d.findElement(pass).sendKeys(p); d.findElement(submit).click();} public String message(){return Waits.visible(d,flash).getText();} }
