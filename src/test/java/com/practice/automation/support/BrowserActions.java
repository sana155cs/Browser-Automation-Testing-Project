package com.practice.automation.support;
import org.openqa.selenium.WebDriver;
public final class BrowserActions {
 private BrowserActions() {}
 public static void open(WebDriver driver,String url) { driver.get(url); }
 public static String title(WebDriver driver) { return driver.getTitle(); }
 public static String currentUrl(WebDriver driver) { return driver.getCurrentUrl(); }
}
