package com.practice.automation.pages;
import org.openqa.selenium.By; import org.openqa.selenium.WebDriver;
import com.practice.automation.core.SiteConfig;
public class HomePage { private final WebDriver driver; public HomePage(WebDriver d){driver=d;} public void open(){driver.get(SiteConfig.BASE_URL);} public boolean hasHeading(){return driver.findElement(By.tagName("h1")).getText().contains("Welcome");} }
