
package org.example.hotel.util;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;

public final class DateUtils {
    public static final String PATTERN = "MM/dd/yyyy";
    private DateUtils() {}

    public static Date parse(String input) throws ParseException {
        SimpleDateFormat sdf = new SimpleDateFormat(PATTERN);
        sdf.setLenient(false);
        return sdf.parse(input);
    }

    public static String format(Date d) {
        return new SimpleDateFormat(PATTERN).format(d);
    }

    public static Date addDays(Date d, int days) {
        Calendar c = Calendar.getInstance();
        c.setTime(d);
        c.add(Calendar.DATE, days);
        return c.getTime();
    }
}
