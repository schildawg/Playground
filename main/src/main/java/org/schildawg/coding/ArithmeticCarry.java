package org.schildawg.coding;

public final class ArithmeticCarry {
    public int numberOfCarryOperations(final int first, final int second)  throws Exception {
        String firstString = reverse(first);
        String secondString = reverse(second);

        int totalLength = Math.max(firstString.length(), secondString.length());

        int count = 0;
        int previousCarry = 0;
        for (int i = 0; i < totalLength; i++) {
            int digit1 = digitAt(firstString, i);
            int digit2 = digitAt(secondString, i);

            int total = digit1 + digit2 + previousCarry;
            if (total > 9) {
                previousCarry = total / 10;
                count++;
            }
            else {
                previousCarry = 0;
            }

        }
        return count;
    }

    private int digitAt(String string, int position) {
        return Integer.parseInt(string.length() > position ? string.substring(position, position + 1) : "0");
    }

    private String reverse(int value) {
        return new StringBuilder(String.valueOf(value)).reverse().toString();
    }
}
