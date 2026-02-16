import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class StubTests {

    // Test 11
    @Test
    void testScholarshipEligibilityStub() {
        ScholarshipService service = new ScholarshipServiceStub();

        boolean eligibleHigh = service.isEligible(3.7);
        boolean eligibleLow = service.isEligible(3.3);

        assertTrue(eligibleHigh);
        assertFalse(eligibleLow);
    }

    // Test 12
    @Test
    void testScholarshipAmountStub() {
        ScholarshipService service = new ScholarshipServiceStub();

        double highAmount = service.getAmount(3.85);
        double midAmount = service.getAmount(3.6);
        double lowAmount = service.getAmount(2.9);

        assertEquals(5000.0, highAmount);
        assertEquals(3000.0, midAmount);
        assertEquals(0.0, lowAmount);
    }
}
