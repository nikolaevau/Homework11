package Homework11;

import Homework11.pages.MainPage;
import Homework11.pages.SearchResultPage;
import com.codeborne.selenide.Configuration;
import com.codeborne.selenide.Selenide;
import com.codeborne.selenide.logevents.SelenideLogger;
import io.qameta.allure.Allure;
import io.qameta.allure.selenide.AllureSelenide;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Condition.visible;
import static com.codeborne.selenide.Selenide.*;

public class Homework11 {

    MainPage mainPage;

    @BeforeAll
    static void setupAllure() {
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide()
                .screenshots(true)
                .savePageSource(false)
        );
    }

    @BeforeEach
    void setUp() {
        Configuration.browserSize = "1920x1080";
        Configuration.timeout = 10000;
        Configuration.screenshots = true;
        Configuration.savePageSource = false;
    }

    @Test
    void yandexSearchTest() {
        Allure.step("Открываем главную страницу Яндекс", () -> {
            mainPage = MainPage.open();
            mainPage.waitForPageLoad();
        });

        Allure.step("Вводим в поиск 'Базы отдыха Казань' и Нажимаем кнопку «Найти»", () -> {
            mainPage.getSearchBlock().searchFor("Базы отдыха Казань");
        });

        Allure.step("Проверяем, что в левом верхнем углу отображается красный значок", () -> {
            SearchResultPage searchPage = new SearchResultPage();
            searchPage.checkLogoIsDisplayed();
        });
    }

    @AfterEach
    void tearDown() {
        closeWebDriver();
    }
}