package test.ru.yandex.practicum;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.FragileParcel;
import ru.yandex.practicum.delivery.PerishableParcel;
import ru.yandex.practicum.delivery.StandardParcel;

import static org.junit.jupiter.api.Assertions.*;

class CalculateCostTest {
    @Test
    void testStandardParcelCost() {
        StandardParcel parcel = new StandardParcel("Книга", 1.0, "ул. Ленина", 1);
        double expectedCost = 2.0;
        assertEquals(expectedCost, parcel.calculateDeliveryCost(), 0.001);
    }

    @Test
    void testFragileParcelCost() {
        FragileParcel parcel = new FragileParcel("Крушка", 0.5, "пр. Мира", 1);
        double expectedCost = 2.0;
        assertEquals(expectedCost, parcel.calculateDeliveryCost(), 0.001);
    }

    @Test
    void testPerishableParcelCost() {
        PerishableParcel parcel = new PerishableParcel("Фрукты", 4.0, "ул. Садовая", 1, 7);
        double expectedCost = 12.0;
        assertEquals(expectedCost, parcel.calculateDeliveryCost(), 0.001);
    }

    @Test
    void testEdgeCaseZeroWeight() {
        StandardParcel parcel = new StandardParcel("Лёгкий предмет", 0.0, "ул. Ленина", 1);
        assertEquals(0.0, parcel.calculateDeliveryCost(), 0.001);
    }
}
