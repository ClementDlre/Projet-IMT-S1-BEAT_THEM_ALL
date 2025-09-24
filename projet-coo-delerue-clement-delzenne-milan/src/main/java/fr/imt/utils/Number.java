package fr.imt.utils;

public class Number {
    public static boolean isInteger(String string) {
        if (string == null || string.isEmpty()) {
            return false;
        }
        try {
            Integer.parseInt(string);
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }

    public static boolean isBetween(int number, int start, int end) {
        return !(number < start || number > end);
    }
}
