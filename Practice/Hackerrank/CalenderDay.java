package Practice.Hackerrank;

import java.text.DateFormatSymbols;
import java.util.Calendar;
import java.util.GregorianCalendar;

public class CalenderDay {

    public static void main(String[] args) {
        int day =07;
        int month = 12;
        int year =2026;

        String resultDay = findDay(month,day, year);
        System.out.println(resultDay);

    }

    public static String findDay(int month, int day, int year) {
        int dayOfWeek = new GregorianCalendar(year, month - 1, day).get(Calendar.DAY_OF_WEEK);
        return new DateFormatSymbols().getWeekdays()[dayOfWeek].toUpperCase();

    }
}
