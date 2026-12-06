/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fitnessclubapp;

// FeeCalculator holds all the fee rules for the fitness club.
// Keeping them here makes it easy to change and test.
public class FeeCalculator {

    // Monthly fees for each membership type
    private static final double BASIC_FEE = 30.0;
    private static final double STANDARD_FEE = 50.0;
    private static final double PREMIUM_FEE = 80.0;

    // Discount rules: 10% off if the member signs up for 12 months or more
    private static final int DISCOUNT_MIN_MONTHS = 12;
    private static final double DISCOUNT_RATE = 0.10;

    // Returns the monthly fee for a membership type.
    public static double getMonthlyFee(String membershipType) {
        if (membershipType.equals("Basic")) {
            return BASIC_FEE;
        } else if (membershipType.equals("Standard")) {
            return STANDARD_FEE;
        } else if (membershipType.equals("Premium")) {
            return PREMIUM_FEE;
        } else {
            // Should never happen because the GUI uses a dropdown,
            // but we stop with a clear message if it does.
            throw new IllegalArgumentException("Unknown membership type: " + membershipType);
        }
    }

    // Fee before any discount: monthly fee x number of months
    public static double calculateSubtotal(String membershipType, int months) {
        return getMonthlyFee(membershipType) * months;
    }

    // Discount amount in dollars (0 if the member doesn't qualify)
    public static double calculateDiscount(String membershipType, int months) {
        if (months >= DISCOUNT_MIN_MONTHS) {
            return calculateSubtotal(membershipType, months) * DISCOUNT_RATE;
        }
        return 0.0;
    }

    // Final fee: subtotal minus discount
    public static double calculateTotal(String membershipType, int months) {
        return calculateSubtotal(membershipType, months)
                - calculateDiscount(membershipType, months);
    }
}