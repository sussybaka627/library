package utils;


import java.time.DateTimeException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

public class DateValid {
    private static final String DATE_FORMAT = "dd/MM/yyyy";
    private static final DateTimeFormatter FORMATTER=DateTimeFormatter.ofPattern(DATE_FORMAT);

    public static LocalDate parsDate(String date){
        if(date==null||date.trim().isEmpty()){
            throw new IllegalArgumentException("❌ Error: Date cannot be blank!");
        }

        try{
            return LocalDate.parse(date.trim(),FORMATTER);
        }catch (DateTimeException e){
            throw new IllegalArgumentException("❌ Error: Invalid date format. Must be " +DATE_FORMAT);
        }

    }

    public static String formatDate(LocalDate date){
        if(date==null){
            return "PENDING";
        }
        return date.format(FORMATTER);
    }
}
