package com.alibou.websocket;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.time.LocalDate;
import java.time.LocalDateTime;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import com.alibou.websocket.chat.ChatMessage;
import com.alibou.websocket.chat.ChatMessageService;

@SpringBootTest
class ChatApplicationTests {

	@Autowired
	private ChatMessageService chatRoomService;

	

	@Test
	void contextLoads() {
	}


}
