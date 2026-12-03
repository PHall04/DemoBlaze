package com.sparta.DemoBlaze.steps;

import com.sparta.DemoBlaze.pages.HomePage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import net.serenitybdd.junit5.SerenityJUnit5Extension;
import net.thucydides.core.annotations.Managed;
import org.hamcrest.MatcherAssert;
import org.hamcrest.Matchers;
import org.junit.jupiter.api.extension.ExtendWith;

@ExtendWith(SerenityJUnit5Extension.class)
public class HomeStepDefs {

    @Managed
    private HomePage homePage;

    @Given("I am on the DemoBlaze home page")
    public void iAmOnTheDemoBlazeHomePage() {
        homePage.open();
    }

    @Then("the page title should be {string}")
    public void thePageTitleShouldBe(String expectedTitle) {
        MatcherAssert.assertThat(homePage.getTitle(), Matchers.is(expectedTitle));
    }
}
