package utils;

import java.util.regex.Pattern;

public class DataValid {
    private static final Pattern PHONE_PATTERN = Pattern.compile("^0[35789][0-9]{8}$");
    private static final Pattern EMAIL_PATTERN = Pattern.compile("^[A-Za-z0-9+_.-]+@(.+)$");

    public static String nonblank(String string){
        if(string==null||string.trim().isEmpty()){
            throw new IllegalArgumentException("❌ YOU MUST FILL THE INFORMATION");
        }
        return string;
    }

    public static String validPhone(String phone){
        String cleanPhone=nonblank(phone);
        if(!PHONE_PATTERN.matcher(cleanPhone).matches()){
            throw new IllegalArgumentException("❌ INVALID PHONE (must start with 0 and have 10 digits)!");
        }
        return cleanPhone;
    }

    public static String validEmail(String email){
        String cleanEmail=nonblank(email);
        if(!EMAIL_PATTERN.matcher(cleanEmail).matches()){
            throw new IllegalArgumentException("❌ INVALID EMAIL (must contain '@')!");
        }
        return cleanEmail;
    }

    public static int noNegative(int number){
        if(number<0){
            throw new IllegalArgumentException("❌ INVALID THIS VALUE CANNOT BE NEGATIVE");
        }
        return number;
    }

    public static int validYear(int year,int min,int max){
        if(year<min||year>max){
            throw new IllegalArgumentException("❌ Error: Invalid publication year!");
        }
        return year;
    }

}
