package com.practice.automation.pages;
import java.nio.file.Path; import org.openqa.selenium.By; import org.openqa.selenium.WebDriver; import com.practice.automation.core.SiteConfig;
public class UploadPage { private final WebDriver d; public UploadPage(WebDriver d){this.d=d;} public void open(){d.get(SiteConfig.page("upload"));} public void chooseFile(Path p){d.findElement(By.id("file-upload")).sendKeys(p.toAbsolutePath().toString());} public void submit(){d.findElement(By.id("file-submit")).click();} public String uploadedName(){return d.findElement(By.id("uploaded-files")).getText();} }
