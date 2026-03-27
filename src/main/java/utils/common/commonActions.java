package utils.common;

import java.util.List;

public class commonActions {

    public double sum(double... numbers) {
        double total = 0;

        for (double num : numbers) {
            total += num;
        }

        return total;
    }

    public boolean isSortedDescending(List<Double> numbers) {
        for (int i = 0; i < numbers.size() - 1; i++) {
            if (numbers.get(i) < numbers.get(i + 1)) {
                return false;
            }
        }
        return true;
    }
    public boolean isSortedAscending(List<Double> numbers) {
        for (int i = 0; i < numbers.size() - 1; i++) {
            if (numbers.get(i) > numbers.get(i + 1)) {
                return false;
            }
        }
        return true;
    }

    public boolean isDoubleEqual(double actual, double expected, double delta) {
        return Math.abs(actual - expected) < delta;
    }

    public int extractIntFromText(String text) {
        text = text.replaceAll("[^0-9]", "").trim();

        if (text.isEmpty()) {
            throw new RuntimeException("No integer value found in text");
        }

        return Integer.parseInt(text);
    }

    public double extractDoubleFromText(String text) {
        text = text.replaceAll("[^0-9.]", "").trim();

        if (text.isEmpty()) {
            throw new RuntimeException("No double value found in text");
        }

        return Double.parseDouble(text);
    }
}
