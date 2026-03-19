package console;

import core.DataProcessor;
import core.FileUtils;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class ConsoleApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        String inputFile = "input02.txt";
        String outputFile = "output.txt";

        System.out.println("Конвейер");
        System.out.println("Доступные варианты: 2 (Глеб), 4 (Саня), 5 (Никита), 11 (Илья), 13 (Рома), 17 (Вадим), 21 (Антон), 23 (Андрей)");
        System.out.print("Введите номера вариантов через запятую в нужном порядке: ");
        String sequence = scanner.nextLine();

        List<String> rawLines = FileUtils.readLines(inputFile);
        if (rawLines.isEmpty()) {
            System.out.println("Файл " + inputFile + " пуст или не найден!");
            return;
        }

        List<Double> currentData = new ArrayList<>();
        for (String line : rawLines) {
            try {
                currentData.add(Double.parseDouble(line.trim()));
            } catch (NumberFormatException e) {
            }
        }

        System.out.println("Исходные данные: " + currentData);

        String[] steps = sequence.split(",");
        for (String step : steps) {
            step = step.trim();
            System.out.println("Применение варианта " + step + "...");

            switch (step) {
                case "2":  currentData = DataProcessor.processV2(currentData); break;
                case "4":  currentData = DataProcessor.processV4(currentData); break;
                case "5":  currentData = DataProcessor.processV5(currentData); break;
                case "11": currentData = DataProcessor.processV11(currentData); break;
                case "13": currentData = DataProcessor.processV13(currentData); break;
                case "17": currentData = DataProcessor.processV17(currentData); break;
                case "21": currentData = DataProcessor.processV21(currentData); break;
                case "23": currentData = DataProcessor.processV23(currentData); break;
                default:
                    System.out.println("Неизвестный вариант: " + step + "");
            }
            System.out.println("Текущий результат: " + currentData);

            if (currentData.isEmpty()) {
                System.out.println("данные закончились.");
                break;
            }
        }

        List<String> outputLines = new ArrayList<>();
        for (Double num : currentData) {
            if (num == Math.floor(num)) outputLines.add(String.format("%.0f", num));
            else outputLines.add(num.toString());
        }

        FileUtils.writeLines(outputFile, outputLines);
        System.out.println("готовый результат сохранен в " + outputFile);
    }
}