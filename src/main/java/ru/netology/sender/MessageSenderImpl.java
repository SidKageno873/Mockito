package ru.netology.sender;

import ru.netology.entity.Country;
import ru.netology.entity.Location;
import ru.netology.geo.GeoService;
import ru.netology.i18n.LocalizationService;

import java.util.Map;

public class MessageSenderImpl implements MessageSender {
    public static final String IP_ADDRESS_HEADER = "x-real-ip";
    private final GeoService geoService;
    private final LocalizationService localizationService;

    public MessageSenderImpl(GeoService geoService, LocalizationService localizationService) {
        this.geoService = geoService;
        this.localizationService = localizationService;
    }

    public String send(Map<String, String> headers) {
        String ipAddress = headers.get(IP_ADDRESS_HEADER);
        if (ipAddress == null || ipAddress.isEmpty()) {
            return localizationService.locale(Country.USA);
        }

        Location location = geoService.byIp(ipAddress);
        if (location == null) {
            return localizationService.locale(Country.USA);
        }

        return localizationService.locale(location.getCountry());
    }
}