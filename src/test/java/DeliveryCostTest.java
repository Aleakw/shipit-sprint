import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class DeliveryCostTest {

    @Test
    void standardCost_weightTimes2() {
        StandardParcel p = new StandardParcel("Книга", 10, "Москва", 5);
        assertEquals(20, p.calculateDeliveryCost());
    }

    @Test
    void fragileCost_weightTimes4() {
        FragileParcel p = new FragileParcel("Ваза", 3, "СПб", 7);
        assertEquals(12, p.calculateDeliveryCost());
    }

    @Test
    void perishableCost_weightTimes3() {
        PerishableParcel p = new PerishableParcel("Пирог", 4, "Казань", 10, 2);
        assertEquals(12, p.calculateDeliveryCost());
    }
}
