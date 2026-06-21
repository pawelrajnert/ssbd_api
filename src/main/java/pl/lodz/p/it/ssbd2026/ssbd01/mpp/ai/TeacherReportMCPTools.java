package pl.lodz.p.it.ssbd2026.ssbd01.mpp.ai;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.ai.mcp.annotation.McpTool;
import org.springframework.ai.mcp.annotation.McpToolParam;
import org.springframework.stereotype.Service;
import pl.lodz.p.it.ssbd2026.ssbd01.dto.mpp.TeacherReportDetailsDTO;
import pl.lodz.p.it.ssbd2026.ssbd01.mpp.services.ReportService;

import java.util.UUID;

@Service
@RequiredArgsConstructor
@Slf4j
public class TeacherReportMCPTools {
    private final ReportService reportService;

    @McpTool(name = "getReportDetails", description = "Pobiera szczegóły raportu plagiatowego jPlag dla wskazanego nauczyciela w celu analizy LLM")
    public String getReportDetailsForLLMAnalysis(
            @McpToolParam(description = "Identyfikator raportu (UUID)", required = true) UUID reportId,
            @McpToolParam(description = "Login zalogowanego nauczyciela zlecającego podsumowanie", required = true) String login
    ) {
        try {
            ObjectMapper objectMapper = new ObjectMapper();
            TeacherReportDetailsDTO reportDetails = reportService.getTeacherReportDetails(reportId, login);
            return objectMapper.writeValueAsString(reportDetails);
        } catch (JsonProcessingException e) {
            log.error("Error serializing report details to JSON", e);
            throw new RuntimeException("Error serializing report details to JSON", e);
        }
    }
}
