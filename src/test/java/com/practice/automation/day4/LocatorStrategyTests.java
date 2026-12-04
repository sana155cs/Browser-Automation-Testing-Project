package com.practice.automation.day4;
import org.openqa.selenium.By; import org.testng.Assert; import org.testng.annotations.Test; import com.practice.automation.core.BaseTest; import com.practice.automation.core.SiteConfig;
public class LocatorStrategyTests extends BaseTest { @Test public void findLoginFieldsByName(){driver.get(SiteConfig.page("login")); Assert.assertTrue(driver.findElement(By.name("username")).isDisplayed()); Assert.assertTrue(driver.findElement(By.name("password")).isDisplayed());} }
