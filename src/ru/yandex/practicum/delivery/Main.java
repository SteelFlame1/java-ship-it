package ru.yandex.practicum.delivery;

public class Main {
    public static void main(String[] args) {
        Parcel standard = new StandardParcel("Книга", 1.0, "ул. Ленина, 10", 5);
        Parcel perishable = new PerishableParcel("Фрукты", 3.0, "пр. Мира, 15", 2, 5);
        FragileParcel fragile = new FragileParcel("Крушка", 0.5, "ул. Пушкина, 7", 3);


        fragile.reportStatus("Склад");

        standard.pack();
        perishable.pack();
        fragile.pack();



        System.out.println("Стоимость стандартной посылки: " + standard.calculateDeliveryCost());
        System.out.println("Стоимость скоропортящейся посылки: " + perishable.calculateDeliveryCost());
        System.out.println("Стоимость хрупкой посылки: " + fragile.calculateDeliveryCost());

        standard.deliver();
        perishable.deliver();
        fragile.deliver();
    }

}
