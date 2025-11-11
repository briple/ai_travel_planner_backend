package com.lll.travelplanner;

import com.lll.travelplanner.config.DoubaoConfig;
import com.volcengine.ark.runtime.model.completion.chat.ChatCompletionRequest;
import com.volcengine.ark.runtime.model.completion.chat.ChatMessage;
import com.volcengine.ark.runtime.model.completion.chat.ChatMessageRole;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
class TravelplannerApplicationTests {

    @Autowired
    DoubaoConfig doubaoConfig;

	@Test
	void contextLoads() {

	}

}
