package Homework11;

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

    @BeforeAll
    static void setupAllure() {
        SelenideLogger.addListener("AllureSelenide", new AllureSelenide());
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
            open("https://ya.ru");
        });

        Allure.step("Вводим в поиск 'Базы отдыха Казань'", () -> {
            $("#text").setValue("Базы отдыха Казань");
        });

        Allure.step("Нажимаем кнопку «Найти»", () -> {
            $("button[type='submit']").click();
        });

        Allure.step("Проверяем, что в левом верхнем углу отображается красный значок", () -> {
            $("path[fill='#F8604A']").shouldBe(visible);
        });
    }

    @AfterEach
    void tearDown() {
        Selenide.closeWebDriver();
    }
}