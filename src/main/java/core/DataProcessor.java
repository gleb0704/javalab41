package core;

import java.util.*;
import java.util.stream.Collectors;

public class DataProcessor {

    // ВАРИАНТ 2 (Глеб)
    public static List<Double> processV2(List<Double> input) {
        if (input == null || input.isEmpty()) return new ArrayList<>();
        List<Double> sorted = new ArrayList<>(input);
        Collections.sort(sorted);
        List<Double> result = new ArrayList<>();
        for (int i = 0; i < input.size(); i++) {
            if (input.get(i).equals(sorted.get(i))) {
                result.add(input.get(i));
            }
        }
        return result;
    }

    // ВАРИАНТ 13 (Рома)
    public static List<Double> processV13(List<Double> input) {
        if (input == null || input.isEmpty()) return new ArrayList<>();
        List<Double> positives = new ArrayList<>();
        List<Double> negatives = new ArrayList<>();
        for (Double num : input) {
            if (num >= 0) positives.add(num);
            else negatives.add(num);
        }
        List<Double> result = new ArrayList<>();
        int posIndex = 0, negIndex = 0;
        while (posIndex < positives.size() && negIndex < negatives.size()) {
            result.add(negatives.get(negIndex++));
            result.add(positives.get(posIndex++));
        }
        while (negIndex < negatives.size()) result.add(negatives.get(negIndex++));
        while (posIndex < positives.size()) result.add(positives.get(posIndex++));
        return result;
    }

    // ВАРИАНТ 5 (Никита)
    public static List<Double> processV5(List<Double> input) {
        int n = 2;
        Map<Double, Integer> counts = new LinkedHashMap<>();
        for (Double val : input) counts.put(val, counts.getOrDefault(val, 0) + 1);

        List<Double> result = new ArrayList<>();
        for (Map.Entry<Double, Integer> entry : counts.entrySet()) {
            if (entry.getValue() >= n) result.add(entry.getKey());
        }
        return result;
    }

    // ВАРИАНТ 4 (Саня)
    public static List<Double> processV4(List<Double> input) {
        if (input.isEmpty()) return input;
        List<Double> sorted = new ArrayList<>(input);
        Collections.sort(sorted);
        double sum = sorted.stream().mapToDouble(Double::doubleValue).sum();
        System.out.printf("Кол-во: %d | Сумма: %.2f | Среднее: %.2f%n",
                sorted.size(), sum, sum / sorted.size());
        return sorted;
    }

    // ВАРИАНТ 21 (Антон)
    public static List<Double> processV21(List<Double> input) {
        if (input.isEmpty()) return input;
        Map<Double, Integer> counts = new HashMap<>();
        input.forEach(val -> counts.put(val, counts.getOrDefault(val, 0) + 1));

        int maxFreq = Collections.max(counts.values());
        List<Double> duplicates = counts.entrySet().stream()
                .filter(e -> e.getValue() == maxFreq)
                .map(Map.Entry::getKey)
                .sorted()
                .collect(Collectors.toList());
        return List.of(duplicates.get(0)); // Возвращаем 1 элемент как список
    }

    // ВАРИАНТ 11 (Ильманбек)
    public static List<Double> processV11(List<Double> input) {
        if (input.isEmpty()) return input;
        int n = input.size();
        int[] dp = new int[n];
        int[] prev = new int[n];
        Arrays.fill(dp, 1);
        Arrays.fill(prev, -1);

        for (int i = 1; i < n; i++) {
            for (int j = 0; j < i; j++) {
                if (input.get(i) > input.get(j) && dp[i] < dp[j] + 1) {
                    dp[i] = dp[j] + 1;
                    prev[i] = j;
                }
            }
        }
        int maxLength = 0, lastIndex = 0;
        for (int i = 0; i < n; i++) {
            if (dp[i] > maxLength) {
                maxLength = dp[i];
                lastIndex = i;
            }
        }
        List<Double> result = new ArrayList<>();
        while (lastIndex != -1) {
            result.add(0, input.get(lastIndex));
            lastIndex = prev[lastIndex];
        }
        return result;
    }

    // ВАРИАНТ 23 (Андрей)
    public static List<Double> processV23(List<Double> input) {
        if (input.isEmpty()) return input;
        Double candidate = null;
        int count = 0;
        for (Double num : input) {
            if (count == 0) { candidate = num; count = 1; }
            else if (num.equals(candidate)) count++;
            else count--;
        }
        int occurrences = Collections.frequency(input, candidate);
        return occurrences > input.size() / 2 ? List.of(candidate) : new ArrayList<>();
    }

    // ВАРИАНТ 17 (Вадим)
    public static List<Double> processV17(List<Double> input) {
        if (input.size() < 2) return new ArrayList<>();
        double maxProduct = Double.NEGATIVE_INFINITY;
        Double f1 = null, f2 = null;
        for (int i = 0; i < input.size(); i++) {
            for (int j = i + 1; j < input.size(); j++) {
                double prod = input.get(i) * input.get(j);
                if (prod > maxProduct) {
                    maxProduct = prod; f1 = input.get(i); f2 = input.get(j);
                }
            }
        }
        return List.of(f1, f2, maxProduct);
    }
}