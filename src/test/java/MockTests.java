import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;

public class MockTests {

    // Test 13
    @Test
    void testMockSetupBehavior() {
        ScholarshipService mockService = mock(ScholarshipService.class);

        when(mockService.isEligible(3.75)).thenReturn(true);

        boolean result = mockService.isEligible(3.75);

        assertTrue(result);
    }

    // Test 14
    @Test
    void testMockVerifyCallTimes() {
        ScholarshipService mockService = mock(ScholarshipService.class);

        mockService.isEligible(3.2);
        mockService.isEligible(3.2);

        verify(mockService, times(2)).isEligible(3.2);
    }

    // Test 15
    @Test
    void testMockVerifyParameters() {
        ScholarshipService mockService = mock(ScholarshipService.class);

        mockService.getAmount(3.95);

        verify(mockService).getAmount(3.95);
    }
}
