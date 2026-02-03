import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PerishableParcelTest {

    @Test
    void isExpired_borderCase_sumEqualsCurrentDay_notExpired() {
        PerishableParcel p = new PerishableParcel("Еда", 1, "Тула", 10, 5);
        // 10 + 5 = 15, currentDay = 15 => НЕ испортилась
        assertFalse(p.isExpired(15));
    }

    @Test
    void isExpired_afterBorder_expired() {
        PerishableParcel p = new PerishableParcel("Еда", 1, "Тула", 10, 5);
        // 10 + 5 = 15, currentDay = 16 => испортилась
        assertTrue(p.isExpired(16));
    }
}
