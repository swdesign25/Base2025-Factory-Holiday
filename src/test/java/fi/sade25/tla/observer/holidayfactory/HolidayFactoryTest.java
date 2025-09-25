package fi.sade25.tla.observer.holidayfactory;
import fi.sade25.tla.observer.holidaydecorator.Holiday;
import fi.sade25.tla.observer.holidayfactory.HolidayFactory.AddOn;

import fi.sade25.tla.observer.utils.I18n;
import fi.sade25.tla.observer.utils.I18nLang;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class HolidayFactoryTest {
    double budgetPrice = 5.0;
    double cityPrice = 275.0;
    double hotelNight = 133.0;
    double flightPrice = 400.0;
    double museumPrice = 13.0;
    double tramPrice = 2.5;

    I18n i18n = I18n.INSTANCE; // THe I18n is implemented as an Enum based singleton

    @BeforeEach
    void setUp() {
        i18n.setDefault(I18nLang.FI);
    }

    @Test
    void testaaBudjettiLoma() {
        Holiday holiday = HolidayFactory.createHoliday(HolidayFactory.HolidayType.BUDGET, List.of(AddOn.TRAM, AddOn.MUSEUM));

        assertEquals(budgetPrice + museumPrice + tramPrice, holiday.cost());
        assertEquals("Edullinen loma + Ratikkamatka + Vapriikki-museo, Jippii", holiday.display());
    }

    @Test
    void testBudgetHolidayAndMuseum() {
        i18n.setDefault(I18nLang.EN);
        Holiday holiday = HolidayFactory.createHoliday(HolidayFactory.HolidayType.BUDGET, List.of(AddOn.TRAM, AddOn.MUSEUM));

        assertEquals(budgetPrice + museumPrice + tramPrice, holiday.cost());
        assertEquals("Budget holiday + Coasy Tram + Vapriikki-museum, Huray", holiday.display());
    }

    @Test
    void testaaLuksusLoma() {
        Holiday holiday = HolidayFactory.createHoliday(HolidayFactory.HolidayType.CITY, 5, List.of(AddOn.FLIGHT, AddOn.HOTEL, AddOn.HAMBURGER));

        assertEquals(cityPrice + flightPrice + 5*hotelNight, holiday.cost());
        assertEquals("Kaupunkiloma + Lento + Yöpyminen hotellissa (5 yötä)", holiday.display());
    }

}