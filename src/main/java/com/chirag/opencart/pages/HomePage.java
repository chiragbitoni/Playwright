package com.chirag.opencart.pages;

import com.microsoft.playwright.Page;

public class HomePage {
    Page page;

    // String Locators
    private String search = "input[name='search']";
    private String searchIcon = "div#search button";
    private String searchPageHeader = "div#content h1";

    // Page Constructor
    public HomePage(Page page){
        this.page = page;
    }

    // Page Actions/Methods
    public String getHomePageTitle(){
        return page.title();
    }
    public String getHomePageURL(){
        return page.url();
    }

    public String doSearch(String productName){
        page.fill(search, productName);
        page.click(searchIcon);
        String header = page.textContent(searchPageHeader);
        System.out.println("search header: " + header);
        return header;
    }
}
