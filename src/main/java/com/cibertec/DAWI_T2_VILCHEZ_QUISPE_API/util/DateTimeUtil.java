package com.cibertec.DAWI_T2_VILCHEZ_QUISPE_API.util;

import java.time.LocalDate;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
public class DateTimeUtil {

    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private static final DateTimeFormatter TIME_FORMATTER = DateTimeFormatter.ofPattern("HH:mm:ss");

    public static boolean isValidDate(String dateString) {
        try {
            LocalDate.parse(dateString, DATE_FORMATTER);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public static boolean isValidTime(String timeString) {
        try {
            LocalTime.parse(timeString, TIME_FORMATTER);
            return true;
        } catch (DateTimeParseException e) {
            return false;
        }
    }

    public static boolean isTimeRangeValid(LocalTime inicio, LocalTime fin) {
        return fin.isAfter(inicio);
    }

    public static long calculateHoursBetween(LocalTime inicio, LocalTime fin) {
        return java.time.Duration.between(inicio, fin).toHours();
    }
}
