package ru.netology.sender;

import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import ru.netology.entity.Country;
import ru.netology.entity.Location;
import ru.netology.geo.GeoService;
import ru.netology.i18n.LocalizationService;

import java.util.HashMap;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;

class MessageSenderImplTest {

    @Test
    void send_russianIp_returnsRussianText() {
        // Arrange
        GeoService geoService = Mockito.mock(GeoService.class);
        Mockito.when(geoService.byIp(eq("172.123.12.19")))
                .thenReturn(new Location("Moscow", Country.RUSSIA, null, 0));

        LocalizationService localizationService = Mockito.mock(LocalizationService.class);
        Mockito.when(localizationService.locale(eq(Country.RUSSIA)))
                .thenReturn("Добро пожаловать");

        MessageSender messageSender = new MessageSenderImpl(geoService, localizationService);
        Map<String, String> headers = new HashMap<>();
        headers.put(MessageSenderImpl.IP_ADDRESS_HEADER, "172.123.12.19");

        // Act
        String result = messageSender.send(headers);

        // Assert
        assertEquals("Добро пожаловать", result);
        Mockito.verify(localizationService, Mockito.only()).locale(Country.RUSSIA);
    }

    @Test
    void send_americanIp_returnsEnglishText() {
        // Arrange
        GeoService geoService = Mockito.mock(GeoService.class);
        Mockito.when(geoService.byIp(eq("96.44.183.149")))
                .thenReturn(new Location("New York", Country.USA, null, 0));

        LocalizationService localizationService = Mockito.mock(LocalizationService.class);
        Mockito.when(localizationService.locale(eq(Country.USA)))
                .thenReturn("Welcome");

        MessageSender messageSender = new MessageSenderImpl(geoService, localizationService);
        Map<String, String> headers = new HashMap<>();
        headers.put(MessageSenderImpl.IP_ADDRESS_HEADER, "96.44.183.149");

        // Act
        String result = messageSender.send(headers);

        // Assert
        assertEquals("Welcome", result);
        Mockito.verify(localizationService, Mockito.only()).locale(Country.USA);
    }

    @Test
    void send_nonRussianNonAmericanIp_returnsEnglishText() {
        // Arrange
        GeoService geoService = Mockito.mock(GeoService.class);
        Mockito.when(geoService.byIp(eq("93.44.183.149")))
                .thenReturn(new Location("Berlin", Country.GERMANY, null, 0));

        LocalizationService localizationService = Mockito.mock(LocalizationService.class);
        Mockito.when(localizationService.locale(eq(Country.GERMANY)))
                .thenReturn("Welcome");

        MessageSender messageSender = new MessageSenderImpl(geoService, localizationService);
        Map<String, String> headers = new HashMap<>();
        headers.put(MessageSenderImpl.IP_ADDRESS_HEADER, "93.44.183.149");

        // Act
        String result = messageSender.send(headers);

        // Assert
        assertEquals("Welcome", result);
        Mockito.verify(localizationService, Mockito.only()).locale(Country.GERMANY);
    }

    @Test
    void send_noIpHeader_returnsEnglishText() {
        // Arrange
        GeoService geoService = Mockito.mock(GeoService.class);
        LocalizationService localizationService = Mockito.mock(LocalizationService.class);
        Mockito.when(localizationService.locale(eq(Country.USA)))
                .thenReturn("Welcome");

        MessageSender messageSender = new MessageSenderImpl(geoService, localizationService);
        Map<String, String> headers = new HashMap<>();

        // Act
        String result = messageSender.send(headers);

        // Assert
        assertEquals("Welcome", result);
        Mockito.verify(localizationService, Mockito.only()).locale(Country.USA);
        Mockito.verify(geoService, Mockito.never()).byIp(anyString());
    }
}