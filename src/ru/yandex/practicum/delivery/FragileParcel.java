package ru.yandex.practicum.delivery;

public class FragileParcel extends Parcel implements Trackable { //хрупкая посылка
    final double price = 4.0;
    public  FragileParcel(String description, double weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);
    }
    @Override
    public void pack() {
        System.out.println("Посылка <<" + description + ">> обёрнута в защитную плёнку");
        System.out.println("Посылка <<" + description + ">> упакована");
    }
    @Override
    protected double getBaseCost() {
        return price;
    }

    @Override
    public void reportStatus(String newLocation) {
        System.out.println("Хрупкая посылка <<" + getDescription() + ">> изменила местоположение на " + newLocation);
    }
}
