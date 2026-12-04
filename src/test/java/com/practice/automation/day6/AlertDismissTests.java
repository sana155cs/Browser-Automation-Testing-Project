package com.practice.automation.day6;
import org.testng.Assert; import org.testng.annotations.Test; import com.practice.automation.core.BaseTest; import com.practice.automation.pages.AlertsPage;
public class AlertDismissTests extends BaseTest { @Test public void promptCanBeDismissed(){AlertsPage p=new AlertsPage(driver); p.open(); p.clickPrompt(); driver.switchTo().alert().dismiss(); Assert.assertTrue(p.result().contains("null"));} }
