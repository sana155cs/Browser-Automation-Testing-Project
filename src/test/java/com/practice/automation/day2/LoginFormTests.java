package com.practice.automation.day2;
import org.testng.Assert; import org.testng.annotations.Test; import com.practice.automation.core.BaseTest; import com.practice.automation.pages.LoginPage;
public class LoginFormTests extends BaseTest { @Test public void loginPageLoads(){LoginPage p=new LoginPage(driver); p.open(); Assert.assertTrue(driver.getCurrentUrl().endsWith("/login")); Assert.assertTrue(driver.getPageSource().contains("Login Page"));} }
