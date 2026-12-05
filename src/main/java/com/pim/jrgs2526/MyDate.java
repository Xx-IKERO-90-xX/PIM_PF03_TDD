package com.pim.jrgs2526;

import java.time.Month;

public class MyDate {

    public static final String ERR_INVALID_YEAR = "Year value not valid";
    public static final String ERR_INVALID_MONTH = "Month value not valid";
    public static final String ERR_INVALID_DAY = "Day value not valid";
    public static final String ERR_INVALID_DATE = "Invalid date";

    private int day;
    private Months month;
    private int year;

    public MyDate(int day, Months month, int year) {
        if (!isValidDate(day, month, year)) {
            throw new IllegalArgumentException(ERR_INVALID_DATE);
        }
        this.day = day;
        this.month = month;
        this.year = year;
    }

    public MyDate() {
        this.day = 5;
        this.month = Months.APRIL;
        this.year = 2003;
    }

    public int getDay() {
        return day;
    }

    public void setDay(int day) {
        if (month == null || day < 1 || day > daysInMonth(month, this.year)) {
            throw new IllegalArgumentException(ERR_INVALID_DAY);
        }
        this.day = day;
    }

    public Months getMonth() {
        return month;
    }

    public void setMonth(Months month) {
        if (month == null || this.day > daysInMonth(month, this.year)) {
            throw new IllegalArgumentException(ERR_INVALID_MONTH);
        }
        this.month = month;
    }

    public int getYear() {
        return year;
    }

    public void setYear(int year) {
        if (this.month == null || !isValidDate(this.day, this.month, year)) {
            throw new IllegalArgumentException(ERR_INVALID_YEAR);
        }
        this.year = year;
    }

    /**
     * Función booleana que valida la fecha.
     *
     * @param day
     * @param month
     * @param year
     * @return
     */
    private static boolean isValidDate(int day, Months month, int year) {
        if (month == null) {
            return false;
        }
        return day >= 1 && day <= daysInMonth(month, year);
    }

    private static int daysInMonth(Months month, int year) {
        return switch (month) {
            case FEBRUARY -> isLeapYear(year) ? 29 : 28;
            case APRIL, JUNE, SEPTEMBER, NOVEMBER -> 30;
            case JANUARY, MARCH, MAY, JULY, AUGUST, OCTOBER, DECEMBER -> 31;
        };
    }

    private static boolean isLeapYear(int year) {
        return (year % 4 == 0 && year % 100 != 0) || (year % 400 == 0);
    }


    public enum Months {
        JANUARY(1),
        FEBRUARY(2),
        MARCH(3),
        APRIL(4),
        MAY(5),
        JUNE(6),
        JULY(7),
        AUGUST(8),
        SEPTEMBER(9),
        OCTOBER(10),
        NOVEMBER(11),
        DECEMBER(12);

        public final int monthNumber;

        private Months(int monthNumber) {
            this.monthNumber = monthNumber;
        }

        public static Months toMonth( int monthNumber ) {
            for (Months m : values())
                if (m.monthNumber == monthNumber)
                    return m;
            return null;
        }
    }
}
