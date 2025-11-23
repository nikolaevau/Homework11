package Homework11.pages;

import Homework11.elements.SearchBlock;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.$;

public class MainPage {
    private final SearchBlock searchBlock = new SearchBlock();

    public static MainPage open(){
        Selenide.open("https://ya.ru");
        return new MainPage();
    }

    public SearchBlock getSearchBlock() {
        return searchBlock;
    }

    public MainPage waitForPageLoad() {
        $("body").shouldBe(visible);
        return this;
    }
}
