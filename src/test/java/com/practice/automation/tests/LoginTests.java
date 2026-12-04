package com.practice.automation.tests;
import org.testng.Assert; import org.testng.annotations.Test; import com.practice.automation.core.BaseTest; import com.practice.automation.pages.LoginPage; import com.practice.automation.support.TestData;
public class LoginTests extends BaseTest {
 @Test public void validCredentialsShowSuccess(){LoginPage p=new LoginPage(driver); p.open(); p.login(TestData.VALID_USERNAME,TestData.VALID_PASSWORD); Assert.assertTrue(p.message().contains("You logged into a secure area!"));}
 @Test public void invalidPasswordShowsError(){LoginPage p=new LoginPage(driver); p.open(); p.login(TestData.VALID_USERNAME,TestData.INVALID_PASSWORD); Assert.assertTrue(p.message().contains("Your password is invalid!"));}
}