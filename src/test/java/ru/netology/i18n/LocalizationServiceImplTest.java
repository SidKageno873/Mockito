package ru.netology.i18n;

import org.junit.jupiter.api.Test;
import ru.netology.entity.Country;

import static org.junit.jupiter.api.Assertions.*;

class LocalizationServiceImplTest {
    @Test
    void locale_russia_returnsRussianText() {
        LocalizationService localizationService = new LocalizationServiceImpl();
        String text = localizationService.locale(Country.RUSSIA);
        assertEquals("Добро пожаловать", text);
    }

    @Test
    void locale_usa_returnsEnglishText() {
        LocalizationService localizationService = new LocalizationServiceImpl();
        String text = localizationService.locale(Country.USA);
        assertEquals("Welcome", text);
    }
}