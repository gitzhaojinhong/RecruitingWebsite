package com.recruitingwebsite.ailangchain.factory;

import com.recruitingwebsite.ailangchain.service.AiCodeHelperService;
import dev.langchain4j.mcp.McpToolProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.chat.ChatModel;
import dev.langchain4j.model.chat.StreamingChatModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.service.AiServices;
import jakarta.annotation.Resource;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class AiCodeHelperServiceFactory {
    @Resource
    private ChatModel qwenChatModel;

    @Resource
    private McpToolProvider mcpToolProvider;
    @Resource
    private StreamingChatModel qwenStreamingChatModel;

    @Bean
    public AiCodeHelperService aiCodeHelperService(){
        //会话记忆
        MessageWindowChatMemory chatMemory = MessageWindowChatMemory.withMaxMessages(20);
        return AiServices.builder(AiCodeHelperService.class)
                .chatModel(qwenChatModel) //聊天模型
                .chatMemory(chatMemory) //会话记忆
                .chatMemoryProvider(memoryId -> MessageWindowChatMemory.withMaxMessages(20)) //为每个会话 ID（memoryId）提供独立的聊天历史记忆
                .toolProvider(mcpToolProvider)//mcp联网搜索工具调用
                .streamingChatModel(qwenStreamingChatModel)//流式模型
                .build();
    }

}
