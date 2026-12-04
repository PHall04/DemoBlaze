package com.sparta.DemoBlaze.pages;

import lombok.experimental.FieldNameConstants;
import net.serenitybdd.core.annotations.findby.FindBy;
import net.serenitybdd.core.pages.WebElementFacade;
import net.thucydides.core.annotations.DefaultUrl;
import net.thucydides.core.pages.PageObject;

// Home page: navbar, category list (Phones, Laptops, Monitors), product grid, carousel
@DefaultUrl("https://www.demoblaze.com/index.html")
public class HomePage extends PageObject {

    @FindBy(css = "#navbarExample > ul > li:nth-child(2) > a")
    private WebElementFacade contactNavItem;

    @FindBy(css = "#exampleModal > div > div")
    private WebElementFacade contactPopUp;

    @FindBy(css = "#carouselExampleIndicators > a.carousel-control-next > span.carousel-control-next-icon")
    private WebElementFacade carouselNext;

    @FindBy(css = "#carouselExampleIndicators > a.carousel-control-prev > span.carousel-control-prev-icon")
    private WebElementFacade carouselPrev;

    @FindBy(xpath = "/html/body/div[5]/div/div[1]/div/a[2]")
    private WebElementFacade categoryPhones;

    @FindBy(xpath = "/html/body/div[5]/div/div[1]/div/a[3]")
    private WebElementFacade categoryLaptops;

    @FindBy(xpath = "/html/body/div[5]/div/div[1]/div/a[4]")
    private WebElementFacade categoryMonitor;

    public void clickContactNavItem() {
        contactNavItem.click();
    }

    public boolean isContactPopUpVisible() {
        try {
            contactPopUp.waitUntilVisible();
            return true;
        } catch (Exception e) {
            return false;
        }
    }

    // TODO: add @FindBy locators (navbar links, categories, product cards, pagination)

    // TODO: add page actions

}
