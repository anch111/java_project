package anchProject.app;

import anchProject.exception.InvalidTriangleException;
import anchProject.exception.TriangleNotFound;
import anchProject.model.*;
import anchProject.service.TriangleRepository;
import anchProject.service.TriangleService;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static final String MENU_HEADER = "ГЛАВНОЕ МЕНЮ";
    private static final String EXIT_MESSAGE = "Пока!";

    private final Scanner scanner = new Scanner(System.in);
    private final TriangleService service;

    public Main() {
        this.service = new TriangleService(new TriangleRepository());
    }

    public static void main(String[] args) {
        new Main().run();
    }

    public void run() {
        System.out.println("Программа работает с треугольниками четырёх типов:");
        System.out.println("прямоугольный, равносторонний, равнобедренный, разносторонний.");

        while (true) {
            showMenu();
            int command = readInt("Выберите пункт: ", 1, 9);

            switch (command) {
                case 1 -> createRightTriangle();
                case 2 -> createEquilateralTriangle();
                case 3 -> createIsoscelesTriangle();
                case 4 -> createScaleneTriangle();
                case 5 -> showTriangleInfo();
                case 6 -> showAllTriangles();
                case 7 -> sortTrianglesByArea();
                case 8 -> showAndSortVertices();
                case 9 -> {
                    System.out.println(EXIT_MESSAGE);
                    return;
                }
            }
        }
    }

    private void showMenu() {
        System.out.println("\n" + MENU_HEADER);
        System.out.println("1. Создать прямоугольный треугольник");
        System.out.println("2. Создать равносторонний треугольник");
        System.out.println("3. Создать равнобедренный треугольник");
        System.out.println("4. Создать разносторонний треугольник");
        System.out.println("5. Показать информацию о треугольнике по индексу");
        System.out.println("6. Показать все треугольники");
        System.out.println("7. Отсортировать все треугольники по площади");
        System.out.println("8. Показать и отсортировать вершины треугольника");
        System.out.println("9. Выход");
    }

    private void createRightTriangle() {
        System.out.println("\nПрямоугольный треугольник");
        System.out.println("Введите два катета и гипотенузу.");
        double cath1 = readPositiveDouble("Катет 1: ");
        double cath2 = readPositiveDouble("Катет 2: ");
        double hyp = readPositiveDouble("Гипотенуза: ");

        try {
            service.addTriangle(new RightTriangle(cath1, cath2, hyp));
            System.out.println("Треугольник добавлен под индексом " + (service.size() - 1));
        } catch (InvalidTriangleException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void createEquilateralTriangle() {
        System.out.println("\nРавносторонний треугольник");
        double side = readPositiveDouble("Сторона: ");

        try {
            service.addTriangle(new EquilateralTriangle(side));
            System.out.println("Треугольник добавлен под индексом " + (service.size() - 1));
        } catch (InvalidTriangleException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void createIsoscelesTriangle() {
        System.out.println("\nРавнобедренный треугольник");
        System.out.println("Введите боковую сторону и основание.");
        double equalSide = readPositiveDouble("Боковая сторона: ");
        double base = readPositiveDouble("Основание: ");

        try {
            service.addTriangle(new IsoscelesTriangle(equalSide, base));
            System.out.println("Треугольник добавлен под индексом " + (service.size() - 1));
        } catch (InvalidTriangleException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void createScaleneTriangle() {
        System.out.println("\nРазносторонний треугольник");
        System.out.println("Введите три разные стороны.");
        double a = readPositiveDouble("Сторона a: ");
        double b = readPositiveDouble("Сторона b: ");
        double c = readPositiveDouble("Сторона c: ");

        try {
            if (a == b || b == c || a == c) {
                throw new InvalidTriangleException("Все стороны должны быть разными!");
            }
            service.addTriangle(new ScaleneTriangle(a, b, c));
            System.out.println("Треугольник добавлен под индексом " + (service.size() - 1));
        } catch (InvalidTriangleException e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void showTriangleInfo() {
        if (service.isEmpty()) {
            System.out.println("\nСписок треугольников пуст. Сначала создайте хотя бы один.");
            return;
        }
        int idx = readInt("\nВведите индекс треугольника: ", 0, Integer.MAX_VALUE);

        try {
            Triagle t = service.getByIndex(idx);
            printTriangleInfo(t);
        } catch (TriangleNotFound e) {
            System.out.println("Ошибка: " + e.getMessage());
        }
    }

    private void printTriangleInfo(Triagle t) {
        System.out.println("Тип: " + t.getType().getDisplayName());
        System.out.println("Описание: " + t.getDescription());
        System.out.println("Формула площади: " + t.getAreaFormula());
        System.out.println("Свойства: " + t.getProperties());
        System.out.println("Периметр: " + String.format("%.3f", t.perimeter()));
        System.out.println("Площадь: " + String.format("%.3f", t.area()));
        System.out.println("toString: " + t);
    }

    private void showAllTriangles() {
        if (service.isEmpty()) {
            System.out.println("\nСписок треугольников пуст.");
            return;
        }
        System.out.println("\nВсе треугольники");
        for (int i = 0; i < service.size(); i++) {
            Triagle t = service.getAll().get(i);
            System.out.println("[" + i + "] " + t.getType().getDisplayName()
                    + " - площадь " + String.format("%.3f", t.area()));
        }
    }

    private void sortTrianglesByArea() {
        if (service.size() < 2) {
            System.out.println("\nНужно минимум 2 треугольника для сортировки.");
            return;
        }
        service.sortByArea();
        System.out.println("\nОтсортировано по возрастанию площади");
        for (int i = 0; i < service.size(); i++) {
            Triagle t = service.getAll().get(i);
            System.out.println("[" + i + "] " + t.getType().getDisplayName()
                    + " - площадь " + String.format("%.3f", t.area()));
        }
    }

    private void showAndSortVertices() {
        if (service.isEmpty()) {
            System.out.println("\nСписок треугольников пуст.");
            return;
        }
        int idx = readInt("\nИндекс треугольника: ", 0, service.size() - 1);
        Triagle t = service.getAll().get(idx);

        Point[] vertices = {t.getVA(), t.getVB(), t.getVC()};

        System.out.println("\nВершины до сортировки:");
        for (Point p : vertices) {
            System.out.println("  " + p + " (расстояние от начала координат: "
                    + String.format("%.3f", p.distanceFromStart()) + ")");
        }

        java.util.Arrays.sort(vertices);

        System.out.println("Вершины после сортировки по расстоянию:");
        for (Point p : vertices) {
            System.out.println("  " + p);
        }
    }

    private double readPositiveDouble(String prompt) {
        while (true) {
            System.out.print(prompt);
            if (scanner.hasNextDouble()) {
                double v = scanner.nextDouble();
                if (v > 0) return v;
                System.out.println("Число должно быть больше нуля!");
            } else {
                System.out.println("Это не число! Попробуйте снова.");
                scanner.next();
            }
        }
    }

    private int readInt(String prompt, int min, int max) {
        while (true) {
            System.out.print(prompt);
            try {
                int v = scanner.nextInt();
                if (v >= min && v <= max) return v;
                System.out.println("Введите число от " + min + " до " + max + ".");
            } catch (InputMismatchException e) {
                System.out.println("Это не целое число! Попробуйте снова.");
                scanner.next();
            }
        }
    }
}