package com.my_project.lovable_clone.entity;

import com.my_project.lovable_clone.enums.MessageRole;
import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;
@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
public class ChatMessage {

    Long id;
    ChatSession chatSession;

    String content;

    MessageRole MessageRole;

    String tokenCalls;// JSON Array of Tools Called

    Integer tokensUsed;

    Instant createdAt;
}
