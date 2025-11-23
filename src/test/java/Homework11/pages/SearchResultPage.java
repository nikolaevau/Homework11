package Homework11.pages;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class SearchResultPage {

    SelenideElement logo = $("path[fill='#F8604A']");
    SelenideElement searchResults = $("body");

    public SearchResultPage(){
        waitForPageLoad();
    }

    private void waitForPageLoad() {
        searchResults.shouldBe(visible);
        logo.shouldBe(visible);
    }

    public void checkLogoIsDisplayed(){
        logo.shouldBe(visible);
    }

    public String getPageTitle() {
        return com.codeborne.selenide.Selenide.title();
    }
}
