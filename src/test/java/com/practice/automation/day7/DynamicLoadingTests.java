package com.practice.automation.day7;
import org.testng.Assert; import org.testng.annotations.Test; import com.practice.automation.core.BaseTest; import com.practice.automation.pages.DynamicLoadingPage;
public class DynamicLoadingTests extends BaseTest { @Test public void waitsForDynamicallyLoadedText(){DynamicLoadingPage p=new DynamicLoadingPage(driver); p.openExampleOne(); p.start(); Assert.assertEquals(p.finishText(),"Hello World!");} }
