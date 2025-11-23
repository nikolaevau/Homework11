package Homework11;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;

public class Homework12 {
    @Test
    void exception() {


        try {
            String text = null;
            text.length();
        } catch (NullPointerException e) {
            System.out.println("Исключение: NullPointerException");
        }


        try {
            Assertions.assertTrue(false);
        } catch (AssertionError e) {
            System.out.println("Исключение: AssertionError");
        }
    }
}
