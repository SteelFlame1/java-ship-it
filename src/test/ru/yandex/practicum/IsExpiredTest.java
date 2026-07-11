package test.ru.yandex.practicum;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.PerishableParcel;

import static org.junit.jupiter.api.Assertions.*;

class IsExpiredTest {
    @Test
    void testNotExpired() {
        PerishableParcel parcel = new PerishableParcel("Фрукты", 1.0, "ул. Садовая", 1, 7);
        assertFalse(parcel.isExpired(3));
    }

    @Test
    void testExpired() {
        PerishableParcel parcel = new PerishableParcel("Молоко", 1.0, "ул. Молочная", 1, 3);
        assertTrue(parcel.isExpired(5));
    }

    @Test
    void testEdgeCaseSameDay() {
        PerishableParcel parcel = new PerishableParcel("Хлеб", 1.0, "ул. Хлебная", 5, 2);
        assertFalse(parcel.isExpired(5));
    }

    @Test
    void testLongShelfLife() {
        PerishableParcel parcel = new PerishableParcel("Консервы", 2.0, "ул. Консервная", 1, 30);
        assertFalse(parcel.isExpired(10));
    }
}
