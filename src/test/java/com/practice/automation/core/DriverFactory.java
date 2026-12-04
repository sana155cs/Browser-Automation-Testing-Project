package com.practice.automation.core;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
public final class DriverFactory {
 private DriverFactory() {}
 public static WebDriver createChromeDriver() {
  WebDriverManager.chromedriver().setup();
  return new ChromeDriver();
 }
}
