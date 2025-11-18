package util;

public class InputValidator {

    public static boolean isValidName(String name) {
        return name != null && !name.trim().isEmpty();
    }

    public static boolean isValidAge(int age) {
        return age > 0 && age <= 120;
    }

    public static boolean isValidEmail(String email) {
        return email != null && email.matches("^[\\w.-]+@[\\w.-]+\\.\\w{2,}$");
    }

    public static boolean isValidContact(String contact) {
        return contact != null && contact.matches("\\d{10}");
    }

    public static boolean isValidTime(String time) {
        return time != null && !time.trim().isEmpty();
    }
}
