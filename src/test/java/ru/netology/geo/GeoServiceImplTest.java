package ru.netology.geo;

import org.junit.jupiter.api.Test;
import ru.netology.entity.Country;
import ru.netology.entity.Location;

import static org.junit.jupiter.api.Assertions.*;

class GeoServiceImplTest {
    @Test
    void byIp_russianIp_returnsRussia() {
        GeoService geoService = new GeoServiceImpl();
        Location location = geoService.byIp("172.0.32.11");
        assertEquals(Country.RUSSIA, location.getCountry());
    }

    @Test
    void byIp_americanIp_returnsUsa() {
        GeoService geoService = new GeoServiceImpl();
        Location location = geoService.byIp("96.44.183.149");
        assertEquals(Country.USA, location.getCountry());
    }
}