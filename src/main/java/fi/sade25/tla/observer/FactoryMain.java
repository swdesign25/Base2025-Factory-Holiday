package fi.sade25.tla.observer;

import fi.sade25.tla.observer.holidaydecorator.Holiday;
import fi.sade25.tla.observer.holidayfactory.HolidayFactory;
import fi.sade25.tla.observer.holidayfactory.HolidayFactory.AddOn;
import fi.sade25.tla.observer.utils.I18n;
import fi.sade25.tla.observer.utils.I18nLang;

import java.util.List;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class FactoryMain {
    public static void main(String[] args) {
        I18n i18n = I18n.INSTANCE;
        i18n.setDefault(I18nLang.EN);

        Holiday city1 = HolidayFactory.createHoliday(HolidayFactory.HolidayType.CITY, 5, List.of(AddOn.FLIGHT, AddOn.HOTEL, AddOn.HAMBURGER));
        helper(city1);

        i18n.setDefault(I18nLang.FI);

        Holiday budget = HolidayFactory.getHoliday("budget");
        budget = HolidayFactory.visitMuseum(budget);
        helper(budget);

        Holiday luxury = HolidayFactory.stayInHotel(HolidayFactory.flyAirplane(HolidayFactory.getHoliday("city")),7);
        helper(luxury);

        helper(HolidayFactory.takeTram(HolidayFactory.visitMuseum(HolidayFactory.getHoliday("budget"))));

        Holiday foo1 = HolidayFactory.getHoliday("foo");
        helper(foo1);
    }

    static void helper (Holiday holiday) {
        if (holiday == null) {
            return;
        }
        System.out.println(holiday.display());
        System.out.println(holiday.cost());
        System.out.println();
    }
}