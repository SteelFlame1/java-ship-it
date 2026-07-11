package ru.yandex.practicum.delivery;

public class PerishableParcel extends Parcel { //скоропортящаяся посылка
    final double price = 3.0;
    private int timeToLive; //соклько дней посылка может храниться
    private boolean isExpired; //испольтлась ли посылка

    public PerishableParcel(String description, double weight, String deliveryAddress, int sendDay, int timeToLive) {
        super(description, weight, deliveryAddress, sendDay);

        if (timeToLive <= 0) {
            System.out.println("Срок годности должен быть положительным числом");
        }
        this.timeToLive = timeToLive;
    }

    public int getTimeToLive() {
        return timeToLive;
    }

    @Override
    public void pack() {
        System.out.println("Посылка <<" + description + ">> упакована");
        System.out.println("Срок годности: " + timeToLive  + " дней");
    }
    @Override
    protected double getBaseCost() {
        return price;
    }

    public boolean isExpired(int currentDay) {
        int expirationDate = sendDay + timeToLive;
        if (expirationDate < currentDay) {
            this.isExpired = true;
        }
        return  this.isExpired;
    }
}
