package ru.yandex.practicum.delivery;

import java.util.ArrayList;
import java.util.List;

public class ParcelBox {
    private double maxWeight; // максимальный вес коробки
    private List<Parcel> parcels; // список посылок в коробке


    public ParcelBox(double maxWeight) {
        this.maxWeight = maxWeight;
        this.parcels = new ArrayList<>();
    }

    public void addParcel(Parcel parcel) {
        double currentTotalWeight = calculateTotalWeight();


        if (currentTotalWeight + parcel.getWeight() > maxWeight) {
            System.out.println("Не удалось добавить посылку <<" + parcel.getDescription() +
                    ">>. Превышен максимальный вес коробки (" + maxWeight + " кг).");
            return;
        }

        parcels.add(parcel);
        System.out.println("Посылка <<" + parcel.getDescription() + ">> успешно добавлена в коробку.");
    }

    public List<Parcel> getAllParcels() {
        return new ArrayList<>(parcels);
    }

    private double calculateTotalWeight() {
        double totalWeight = 0;
        for (Parcel parcel : parcels) {
            totalWeight += parcel.getWeight();
        }
        return totalWeight;
    }

    public double getMaxWeight() {
        return maxWeight;
    }
}
