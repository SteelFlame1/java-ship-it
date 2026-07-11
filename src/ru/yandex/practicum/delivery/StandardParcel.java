package ru.yandex.practicum.delivery;

public class StandardParcel extends Parcel { //стандартная посылка
    final double price = 2.0;

    public StandardParcel(String description, double weight, String deliveryAddress, int sendDay) {
        super(description, weight, deliveryAddress, sendDay);

    }

    @Override
    public void pack() {
        System.out.println("Посылка <<" + description + ">> упакована");
    }

    @Override
    protected double getBaseCost() {
        return price;
    }

}
