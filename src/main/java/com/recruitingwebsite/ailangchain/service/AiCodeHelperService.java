package com.recruitingwebsite.ailangchain.service;

import com.recruitingwebsite.ailangchain.interceptor.SafeInputGuardrail;
import dev.langchain4j.service.MemoryId;
import dev.langchain4j.service.SystemMessage;
import dev.langchain4j.service.UserMessage;
import dev.langchain4j.service.guardrail.InputGuardrails;
import reactor.core.publisher.Flux;

//@AiService注释掉，改为手动调用，更灵活
@InputGuardrails(SafeInputGuardrail.class)//使用输入过滤器
public interface AiCodeHelperService {

    @SystemMessage(fromResource = "system-prompt.txt")
    Flux<String> chatStream(@MemoryId Long memoryId, @UserMessage String msg);

}
