package com.techx.tradex.common.utils;


import java.sql.Timestamp;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.Calendar;
import java.util.Date;

public class TimeUtils {

    public static final long DAY_IN_MS = 86400000;

    public static Date todayBegin() {
        return startOfPrevious(0);
    }

    public static Date todayEnd() {
        return endOfPrevious(0);
    }

    public static Date yesterdayBegin() {
        return startOfPrevious(1);
    }

    public static Date yesterdayEnd() {
        return endOfPrevious(1);
    }

    public static Date previous(int range) {
        return new Date(System.currentTimeMillis() - ((long) range) * 86400000l);
    }

    public static Date endOfPrevious(int range) {
        return getEndOfDate(previous(range));
    }

    public static Date startOfPrevious(int range) {
        return getStartOfDate(previous(range));
    }

    public static Date getEndOfDate(Date date) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.set(Calendar.HOUR_OF_DAY, 23);
        c.set(Calendar.MINUTE, 59);
        c.set(Calendar.SECOND, 59);
        c.set(Calendar.MILLISECOND, 999);
        return c.getTime();
    }

    public static Date getStartOfDate(Date date) {
        Calendar c = Calendar.getInstance();
        c.setTime(date);
        c.set(Calendar.HOUR_OF_DAY, 0);
        c.set(Calendar.MINUTE, 0);
        c.set(Calendar.SECOND, 0);
        c.set(Calendar.MILLISECOND, 0);
        return c.getTime();
    }

    public static boolean sameDay(Timestamp t1, Timestamp t2) {
        return getStartOfDate(new Date(t1.getTime())).getTime() == getStartOfDate(new Date(t2.getTime())).getTime();
    }

    public static Date getCurrentDateFromTime(String time) {
        Calendar calendar = Calendar.getInstance();
        LocalTime localTime = LocalTime.parse(time, DateTimeFormatter.ofPattern("HH:mm:ss"));
        calendar.set(Calendar.HOUR_OF_DAY, localTime.getHour());
        calendar.set(Calendar.MINUTE, localTime.getMinute());
        calendar.set(Calendar.SECOND, localTime.getSecond());
        return calendar.getTime();
    }
}
