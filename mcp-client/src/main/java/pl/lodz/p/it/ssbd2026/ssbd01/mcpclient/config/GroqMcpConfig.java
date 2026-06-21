package pl.lodz.p.it.ssbd2026.ssbd01.mcpclient.config;

import io.modelcontextprotocol.client.McpClient;
import io.modelcontextprotocol.client.McpSyncClient;
import org.springframework.ai.chat.client.ChatClient;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.mcp.SyncMcpToolCallbackProvider;
import org.springframework.ai.mcp.client.webflux.transport.WebClientStreamableHttpTransport;
import org.springframework.ai.openai.OpenAiChatModel;
import org.springframework.ai.tool.ToolCallbackProvider;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.reactive.function.client.WebClient;

import java.time.Duration;
import java.util.List;

@Configuration
public class GroqMcpConfig {

    @Value("${spring.ai.mcp.server.url:http://localhost:8081/api/mcp/sse}")
    private String mcpServerUrl;

    @Bean
    public WebClient.Builder webClientBuilder() {
        return WebClient.builder();
    }

    @Bean(initMethod = "initialize", destroyMethod = "close")
    public McpSyncClient mcpClient(WebClient.Builder webClientBuilder) {
        var transport = WebClientStreamableHttpTransport
                .builder(webClientBuilder.baseUrl(mcpServerUrl))
                .build();

        return McpClient.sync(transport)
                .requestTimeout(Duration.ofSeconds(30))
                .initializationTimeout(Duration.ofSeconds(30))
                .build();
    }

    @Bean
    public ToolCallbackProvider mcpToolCallbackProvider(McpSyncClient mcpClient) {
        return SyncMcpToolCallbackProvider.builder()
                .mcpClients(List.of(mcpClient))
                .build();
    }

    @Bean
    public ChatClient chatClient(ChatClient.Builder chatClientBuilder,
                                 ChatModel chatModel,
                                 ToolCallbackProvider mcpToolCallbackProvider) {
        return chatClientBuilder
                .defaultTools(mcpToolCallbackProvider)
                .build();
    }
}