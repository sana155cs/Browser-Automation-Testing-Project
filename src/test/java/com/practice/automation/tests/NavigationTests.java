package com.practice.automation.tests;
import org.testng.Assert; import org.testng.annotations.Test; import com.practice.automation.core.BaseTest; import com.practice.automation.core.SiteConfig;
public class NavigationTests extends BaseTest {
 @Test public void opensHomePage(){driver.get(SiteConfig.BASE_URL); Assert.assertTrue(driver.getTitle().contains("The Internet"));}
 @Test public void refreshKeepsCurrentPage(){driver.get(SiteConfig.page("checkboxes")); driver.navigate().refresh(); Assert.assertTrue(driver.getCurrentUrl().contains("checkboxes"));}
 @Test public void browserBackAndForward(){driver.get(SiteConfig.BASE_URL); driver.get(SiteConfig.page("login")); driver.navigate().back(); Assert.assertEquals(driver.getCurrentUrl(),SiteConfig.BASE_URL+"/"); driver.navigate().forward(); Assert.assertTrue(driver.getCurrentUrl().contains("/login"));}
}