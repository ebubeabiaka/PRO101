/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fitnessclubapp;

import java.util.List;

// MemberValidator checks the data staff type in BEFORE we create a member.
// Each method returns an error message, or "" (empty text) if the input is fine.
public class MemberValidator {

    // Allowed ranges (kept as constants so they are easy to change)
    private static final int MIN_AGE = 12;
    private static final int MAX_AGE = 100;
    private static final int MIN_MONTHS = 1;
    private static final int MAX_MONTHS = 24;

    // Runs all the checks in order and returns the first error found.
    public static String validate(String memberId, String name, String ageText,
                                  String durationText, List<Member> existingMembers) {

        // Check 1: missing input (trim() removes spaces so "   " counts as empty)
        if (memberId.trim().isEmpty() || name.trim().isEmpty()
                || ageText.trim().isEmpty() || durationText.trim().isEmpty()) {
            return "All fields must be filled in.";
        }
        // Check 1b: a name must contain at least one letter (so "123" is rejected)
        if (!containsLetter(name)) {
            return "Name must contain at least one letter.";
        }
        // Check 2: incorrect data type (age and duration must be whole numbers)
        if (!isWholeNumber(ageText) || !isWholeNumber(durationText)) {
            return "Age and duration must be whole numbers.";
        }

        // Now it is safe to convert the text to numbers
        int age = Integer.parseInt(ageText.trim());
        int months = Integer.parseInt(durationText.trim());

        // Check 3: invalid numeric ranges
        if (age < MIN_AGE || age > MAX_AGE) {
            return "Age must be between " + MIN_AGE + " and " + MAX_AGE + ".";
        }
        if (months < MIN_MONTHS || months > MAX_MONTHS) {
            return "Duration must be between " + MIN_MONTHS + " and " + MAX_MONTHS + " months.";
        }

        // Check 4: the member ID must be unique
        if (idExists(memberId, existingMembers)) {
            return "That member ID already exists.";
        }

        return ""; // no errors found
    }

    // Returns true if the text can be turned into a whole number.
    private static boolean isWholeNumber(String text) {
        try {
            Integer.parseInt(text.trim()); // throws an error if text is not a number
            return true;
        } catch (NumberFormatException e) {
            return false;
        }
    }
    // Returns true if the text has at least one letter in it.
    private static boolean containsLetter(String text) {
        for (int i = 0; i < text.length(); i++) {
            if (Character.isLetter(text.charAt(i))) {
                return true;
            }
        }
        return false;
    }
    // Returns true if a member with this ID is already in the list.
    private static boolean idExists(String memberId, List<Member> existingMembers) {
        for (Member member : existingMembers) {
            if (member.getMemberId().equalsIgnoreCase(memberId.trim())) {
                return true;
            }
        }
        return false;
    }
}