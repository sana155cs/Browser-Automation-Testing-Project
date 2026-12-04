package com.practice.automation.day1;
import org.testng.Assert; import org.testng.annotations.Test; import com.practice.automation.core.BaseTest; import com.practice.automation.pages.HomePage;
public class PageNavigationTests extends BaseTest { @Test public void homePageDisplaysWelcomeHeading(){HomePage page=new HomePage(driver); page.open(); Assert.assertTrue(page.hasHeading());} }
