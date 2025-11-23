package Homework11.elements;

import com.codeborne.selenide.SelenideElement;

import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Condition.visible;

public class SearchBlock {
  public SelenideElement searchInput() {
      return $("#text");
  }
   public SelenideElement searchButton() {
       return $("button[type='submit']");
   }
    //ввести текст в строку поиска
    public void setSearchQuery(String query) {
        searchInput()
                .shouldBe(visible)
                .setValue(query);
    }

    //клик по кнопке
    public void clickSearch(){
        searchButton()
                .shouldBe(visible)
                .click();
    }

    public void searchFor(String query){
        setSearchQuery(query);
        clickSearch();
    }
}
