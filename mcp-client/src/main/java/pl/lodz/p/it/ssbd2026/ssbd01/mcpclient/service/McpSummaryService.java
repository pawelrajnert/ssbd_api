package pl.lodz.p.it.ssbd2026.ssbd01.mcpclient.service;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@RequiredArgsConstructor
public class McpSummaryService {

    private final ChatClient chatClient;

    public String summarizeReport(UUID reportId, String teacherLogin) {
        return chatClient.prompt()
                .user(String.format("Przeanalizuj i podsumuj raport plagiatowy o ID %s dla nauczyciela o loginie %s. " +
                        "Użyj narzędzia getReportDetails, aby pobrać szczegółowe dane z serwera.", reportId, teacherLogin))
                .call()
                .content();
    }
}