package com.my_project.lovable_clone.entity;

import lombok.AccessLevel;
import lombok.Getter;
import lombok.Setter;
import lombok.experimental.FieldDefaults;

import java.time.Instant;



// it will make more sense if we maintain one chat session for any given project per user
// and then all the chat messages will go under/ belong to that chat session
@FieldDefaults(level = AccessLevel.PRIVATE)
@Getter
@Setter
public class ChatSession {

    Project project;

    User user;

    String title; // maybe user can give title or AI Aissistant can give title to the chat session based on the chat messages

    Instant createdAt;

    Instant updatedAt;

    Instant deletedAt; // soft delete


}
