package ru.yandex.practicum.delivery;

abstract class Parcel {
    protected String description; //описание посылки
    protected double weight; //вес посылки
    protected String deliveryAddress; //адрес доставки
    protected int sendDay; // день отправки посылки

    public Parcel(String description, double weight, String deliveryAddress, int sendDay) {
        this.description = description;
        this.weight = weight;
        this.deliveryAddress = deliveryAddress;
        this.sendDay = sendDay;

    }

    public abstract void pack();

    protected abstract double getBaseCost();

    public void deliver() {
        System.out.println("Посылка <<" + getDescription() + ">> доставлена по адресу: " + deliveryAddress);
    }

    public double calculateDeliveryCost() {
        return weight * getBaseCost();
    }

    public String getDescription() {
        return description;
    }

    public double getWeight() {
        return weight;
    }
}
