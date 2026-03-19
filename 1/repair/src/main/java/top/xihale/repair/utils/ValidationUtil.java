package top.xihale.repair.utils;

import java.util.regex.Pattern;

public final class ValidationUtil {

    private ValidationUtil() {
    }

    public static final String REGEX_STUDENT_ID = "^(3125|3225)\\d{6}$";
    public static final String REGEX_WORKER_ID = "^0025\\d{6}$";
    public static final String REGEX_PASSWORD = "^.{6,}$";
    public static final String REGEX_PHONE_NUMBER = "^1[3-9]\\d{9}$";
    public static final String REGEX_ACCOUNT = "^[a-zA-Z0-9_]{4,20}$";
    public static final String REGEX_BUILDING = "^[a-zA-Z0-9#-]{1,20}$";
    public static final String REGEX_ROOM = "^[a-zA-Z0-9#-]{1,20}$";

    public static boolean isStudentId(String input) {
        if (input == null) return false;
        return Pattern.matches(REGEX_STUDENT_ID, input);
    }

    public static boolean isWorkerId(String input) {
        if (input == null) return false;
        return Pattern.matches(REGEX_WORKER_ID, input);
    }

    public static boolean isPassword(String input) {
        if (input == null) return false;
        return Pattern.matches(REGEX_PASSWORD, input);
    }

    public static boolean isPhoneNumber(String input) {
        if (input == null) return false;
        return Pattern.matches(REGEX_PHONE_NUMBER, input);
    }

    public static boolean isAccount(String input) {
        if (input == null) return false;
        return Pattern.matches(REGEX_ACCOUNT, input);
    }

    public static boolean isBuilding(String input) {
        if (input == null) return false;
        return Pattern.matches(REGEX_BUILDING, input);
    }

    public static boolean isRoom(String input) {
        if (input == null) return false;
        return Pattern.matches(REGEX_ROOM, input);
    }

    public static String getIdRegexForRole(top.xihale.repair.enums.RoleEnum role) {
        if (role == null) return ".*";
        return role == top.xihale.repair.enums.RoleEnum.STUDENT 
            ? "^(3125|3225)\\d{6}$" 
            : "^0025\\d{6}$";
    }

    public static String getIdNameForRole(top.xihale.repair.enums.RoleEnum role) {
        if (role == null) return "ID";
        return role == top.xihale.repair.enums.RoleEnum.STUDENT ? "学号" : "工号";
    }

    public static String getIdPromptForRole(top.xihale.repair.enums.RoleEnum role) {
        if (role == null) return "";
        return role == top.xihale.repair.enums.RoleEnum.STUDENT 
            ? "(前缀3125/3225, 10位数字)" 
            : "(前缀0025, 10位数字)";
    }
}