package pl.lodz.p.it.ssbd2026.ssbd01.mcpclient.service;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import java.util.UUID;
import static org.junit.jupiter.api.Assertions.assertNotNull;

/**
 * Test integracyjny wymagający działającego serwera API na porcie 8081
 * oraz poprawnego klucza API Groq w secrets/groq_password.txt.
 */
@SpringBootTest
public class McpSummaryServiceTest {

    @Autowired
    private McpSummaryService mcpSummaryService;

    @Test
    void shouldContextLoadWithRealBeans() {
        assertNotNull(mcpSummaryService);
    }

    // Ten test można odkomentować podczas manualnej weryfikacji z działającym serwerem
    /*
    @Test
    void testRealSummary() {
        UUID reportId = UUID.fromString("..."); // tu wstawić ID z bazy
        String summary = mcpSummaryService.summarizeReport(reportId, "teacher_login");
        System.out.println("Podsumowanie: " + summary);
        assertNotNull(summary);
    }
    */
}
