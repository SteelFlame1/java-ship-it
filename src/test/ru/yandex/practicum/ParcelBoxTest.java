package test.ru.yandex.practicum;

import org.junit.jupiter.api.Test;
import ru.yandex.practicum.delivery.Parcel;
import ru.yandex.practicum.delivery.ParcelBox;
import ru.yandex.practicum.delivery.StandardParcel;

import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ParcelBoxTest {
    @Test
    void testAddParcelWithinLimit() {
        ParcelBox box = new ParcelBox(10.0);
        Parcel lightParcel = new StandardParcel("Книга", 2.5, "ул. Ленина", 1);

        box.addParcel(lightParcel);
        List<Parcel> parcels = box.getAllParcels();

        assertEquals(1, parcels.size(), "В коробку должна добавиться одна посылка");
        assertTrue(parcels.contains(lightParcel), "Добавленная посылка должна присутствовать в списке");
    }

    @Test
    void testAddParcelExceedingLimit() {
        ParcelBox box = new ParcelBox(5.0);
        Parcel heavyParcel = new StandardParcel("Шкаф", 6.0, "пр. Мебельщиков", 1);

        box.addParcel(heavyParcel);
        List<Parcel> parcels = box.getAllParcels();

        assertTrue(parcels.isEmpty(),
                "Посылку тяжелее лимита нельзя добавить — список должен остаться пустым");
    }

    @Test
    void testMultipleParcelsWithinLimit() {
        ParcelBox box = new ParcelBox(10.0);

        box.addParcel(new StandardParcel("Книга", 3.0, "ул. Ленина", 1));
        box.addParcel(new StandardParcel("Тетрадь", 4.0, "пр. Мира", 2));

        assertEquals(2, box.getAllParcels().size(),
                "Две посылки в пределах лимита должны успешно добавиться");
    }
}
