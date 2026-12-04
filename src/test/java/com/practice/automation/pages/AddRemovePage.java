package com.practice.automation.pages;
import org.openqa.selenium.By; import org.openqa.selenium.WebDriver; import com.practice.automation.core.SiteConfig;
public class AddRemovePage { private final WebDriver d; public AddRemovePage(WebDriver d){this.d=d;} public void open(){d.get(SiteConfig.page("add_remove_elements/"));} public void add(){d.findElement(By.xpath("//button[text()='Add Element']")).click();} public int deleteButtonCount(){return d.findElements(By.className("added-manually")).size();} }
