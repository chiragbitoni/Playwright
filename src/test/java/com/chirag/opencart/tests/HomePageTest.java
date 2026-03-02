package com.chirag.opencart.tests;

import com.chirag.opencart.factory.PlayWrightFactory;
import com.chirag.opencart.pages.HomePage;
import com.microsoft.playwright.Page;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class HomePageTest {
    PlayWrightFactory pf;
    Page page;

    HomePage homePage;

    @BeforeTest
    public void setup(){
        pf = new PlayWrightFactory();
        page = pf.initBrowser("chromium");
        homePage = new HomePage(page);
    }

    @Test
    public void homePageTitleTest(){
        String actualTitle = homePage.getHomePageTitle();
        Assert.assertEquals(actualTitle, "Your Store");
    }

    @Test
    public void homePageURLTest(){
        String actualURL = homePage.getHomePageURL();
        Assert.assertEquals(actualURL, "https://naveenautomationlabs.com/opencart/");
    }

    @Test
    public void searchTest(){
        String actualSearchHeader = homePage.doSearch("Macbook");
        Assert.assertEquals(actualSearchHeader, "Search - Macbook");
    }

    @AfterTest
    public void tearDown(){
        page.context().close();
    }
}
