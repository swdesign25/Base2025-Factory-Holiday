package fi.sade25.tla.observer.holidaydecorator;

public abstract class HolidayDecorator extends Holiday {
    protected Holiday holiday;

    public HolidayDecorator(Holiday holiday) {
        super();
        this.holiday = holiday;
    }
}

