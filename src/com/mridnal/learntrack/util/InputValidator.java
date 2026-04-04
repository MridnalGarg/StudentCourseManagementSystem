package com.mridnal.learntrack.util;

public class InputValidator {

    public static boolean isValidEmail(String email) {
        if (email == null) return false;
        // Matches most real-world emails while enforcing no consecutive dots
        String emailRegex = "^[a-zA-Z0-9_+&*-]+(?:\\.[a-zA-Z0-9_+&*-]+)*@" +
                "(?:[a-zA-Z0-9-]+\\.)+[a-zA-Z]{2,7}$";
        return email.matches(emailRegex);
    }

    public static boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    public static boolean isValidCourseName(String courseName) {
        return courseName != null && !courseName.trim().isEmpty();
    }

    public static boolean isValidDuration(int durationInWeeks) {
        return durationInWeeks > 0 && durationInWeeks <= 52;
    }
}
