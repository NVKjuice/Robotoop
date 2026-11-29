package gui;

import org.junit.jupiter.api.Test;
import java.util.Locale;
import java.util.ResourceBundle;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;

public class I18nTest {


    @Test
    void testKeysAreIdenticalInBothLocales() {
        ResourceBundle ru = ResourceBundle.getBundle("I18n.Messages", new Locale("ru"));
        ResourceBundle en = ResourceBundle.getBundle("I18n.Messages", Locale.ENGLISH);

        assertEquals(ru.keySet(), en.keySet(), 
            "Ошибка: набор ключей в русском и английском файлах не совпадает");
    }


    @Test
    void testLocaleSwitching() {
        I18n.setLocale(new Locale("ru"));
        assertEquals("Режим отображения", I18n.get("menu.view"), 
            "Русский перевод для menu.view не совпдает");

        I18n.setLocale(Locale.ENGLISH);
        assertEquals("View Mode", I18n.get("menu.view"), 
            "Английский перевод для menu.view не совпадает");
    }
    

    @Test
    void testGetReturnsNonNull() {
        I18n.setLocale(Locale.ENGLISH);
        assertNotNull(I18n.get("window.game.title"), "Значение ключа не должно быть null");
    }
}