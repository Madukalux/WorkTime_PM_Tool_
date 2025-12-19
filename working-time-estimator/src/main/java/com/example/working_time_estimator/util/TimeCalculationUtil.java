package com.example.working_time_estimator.util;

import com.example.working_time_estimator.model.RecurringHoliday;
import com.example.working_time_estimator.model.WorkSettings;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.LocalDateTime;

public class TimeCalculationUtil {

    private TimeCalculationUtil() {}

    public static boolean isWeekend(LocalDate date) {
        DayOfWeek day = date.getDayOfWeek();
        return day == DayOfWeek.SATURDAY || day == DayOfWeek.SUNDAY;
    }

    public static boolean isHoliday(LocalDate date, WorkSettings settings) {
        if (settings.getOneTimeHolidays() != null &&
                settings.getOneTimeHolidays().contains(date)) {
            return true;
        }

        if (settings.getRecurringHolidays() != null) {
            for (RecurringHoliday h : settings.getRecurringHolidays()) {
                if (h.getDay() == date.getDayOfMonth()
                        && h.getMonth() == date.getMonthValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    public static boolean isWorkingDay(LocalDate date, WorkSettings settings) {
        return !isWeekend(date) && !isHoliday(date, settings);
    }

    public static boolean isWithinWorkingHours(LocalDateTime dt, WorkSettings settings) {
        return !dt.toLocalTime().isBefore(settings.getWorkStart()) &&
                !dt.toLocalTime().isAfter(settings.getWorkEnd());
    }
}