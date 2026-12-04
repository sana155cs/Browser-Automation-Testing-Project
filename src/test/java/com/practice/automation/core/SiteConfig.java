package com.practice.automation.core;
public final class SiteConfig {
 public static final String BASE_URL="https://the-internet.herokuapp.com";
 private SiteConfig() {}
 public static String page(String path) { return BASE_URL + (path.startsWith("/") ? path : "/"+path); }
}
