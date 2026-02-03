import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class ParcelBoxTest {

    @Test
    void addParcel_whenFits_adds() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);
        boolean added = box.addParcel(new StandardParcel("A", 6, "X", 1));
        assertTrue(added);
        assertEquals(1, box.getAllParcels().size());
    }

    @Test
    void addParcel_whenExceeds_doesNotAdd() {
        ParcelBox<StandardParcel> box = new ParcelBox<>(10);
        assertTrue(box.addParcel(new StandardParcel("A", 6, "X", 1)));
        assertFalse(box.addParcel(new StandardParcel("B", 5, "X", 1))); // 6 + 5 = 11 > 10
        assertEquals(1, box.getAllParcels().size());
    }
}
