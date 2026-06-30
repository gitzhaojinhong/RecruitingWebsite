package com.recruitingwebsite.ailangchain.controller;

import com.recruitingwebsite.ailangchain.service.AiCodeHelperService;
import com.recruitingwebsite.utils.UserContext;
import jakarta.annotation.Resource;
import org.springframework.http.codec.ServerSentEvent;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import reactor.core.publisher.Flux;

@RestController
@RequestMapping("/ai")
public class AiController {

    @Resource
    private AiCodeHelperService aiCodeHelperService;

    @GetMapping("/chat")
    public Flux<ServerSentEvent<String>> chat(String message) {
        Long memoryId = UserContext.getUserId();
        return aiCodeHelperService.chatStream(memoryId, message)
                .map(chunk -> ServerSentEvent.<String>builder()//使用 map 将每个文本块转换为 SSE 事件
                        .data(chunk)
                        .build());
    }
}