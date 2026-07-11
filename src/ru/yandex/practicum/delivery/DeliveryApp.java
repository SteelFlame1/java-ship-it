package ru.yandex.practicum.delivery;

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

public class DeliveryApp {

    private static final Scanner scanner = new Scanner(System.in);
    private static List<Parcel> allParcels = new ArrayList<>();

    public static void main(String[] args) {
        boolean running = true;
        while (running) {
            showMenu();
            int choice = Integer.parseInt(scanner.nextLine());

            switch (choice) {
                case 1:
                    addParcel();
                    break;
                case 2:
                    sendParcels();
                    break;
                case 3:
                    calculateCosts();
                    break;
                case 0:
                    running = false;
                    break;
                default:
                    System.out.println("Неверный выбор.");
            }
        }
    }

    private static void showMenu() {
        System.out.println("Выберите действие:");
        System.out.println("1 — Добавить посылку");
        System.out.println("2 — Отправить все посылки");
        System.out.println("3 — Посчитать стоимость доставки");
        System.out.println("0 — Завершить");
    }

    // реализуйте методы ниже

    private static void addParcel() {
        System.out.println("Выберите тип посылки:");
        System.out.println("1 — Стандартная");
        System.out.println("2 — Скоропортящаяся");
        System.out.println("3 — Хрупкая");

        int typeChoice = Integer.parseInt(scanner.nextLine());
        System.out.print("Введите описание посылки: ");
        String description = scanner.nextLine();
        System.out.print("Введите вес посылки: ");
        double weight = Double.parseDouble(scanner.nextLine());
        System.out.print("Введите адрес доставки: ");
        String deliveryAddress = scanner.nextLine();
        System.out.print("Введите день доставки: ");
        int sendDay = Integer.parseInt(scanner.nextLine());

        switch (typeChoice) {
            case 1:
                allParcels.add(new StandardParcel(description, weight, deliveryAddress, sendDay));
                break;
            case 2:
                System.out.print("Введите срок годности (в днях): ");
                int timeToLive = Integer.parseInt(scanner.nextLine());
                allParcels.add(new PerishableParcel(description, weight, deliveryAddress, sendDay, timeToLive));
                break;
            case 3:
                allParcels.add(new FragileParcel(description, weight, deliveryAddress, sendDay));
                break;
            default:
                System.out.println("Неверный тип посылки.");
        }
    }


    private static void sendParcels() {
        if (allParcels.isEmpty()) {
            System.out.println("Нет посылок для отправки.");
            return;
        }

        for (Parcel parcel : allParcels) {
            parcel.pack();
            parcel.deliver();
        }
        allParcels.clear();
    }

    private static void calculateCosts() {
        double totalCost = 0.0;

        if (allParcels.isEmpty()) {
            System.out.println("Посылок нет, стоимость доставки — 0.");
            return;
        }

        System.out.println("Стоимость доставки каждой посылки:");
        for (int i = 0; i < allParcels.size(); i++) {
            double cost = allParcels.get(i).calculateDeliveryCost();
            totalCost += cost;
            System.out.printf("Посылка %d: %.2f руб.%n", i + 1, cost);
        }

        System.out.printf("Общая стоимость доставки всех посылок: %.2f руб.%n", totalCost);
    }






}
