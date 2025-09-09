/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.eduvos.uniconnect;

import jakarta.websocket.OnClose;
import jakarta.websocket.OnMessage;
import jakarta.websocket.OnOpen;
import jakarta.websocket.Session;
import jakarta.websocket.server.ServerEndpoint;
import java.io.IOException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/**
 *
 * @author hayde
 */
@ServerEndpoint("/chat")
public class ChatEndpoint {

    private static final Set<Session> users = Collections.synchronizedSet(new HashSet<>());

    @OnOpen
    public void onOpen(Session session) {
        // when user opens the conversations page
        users.add(session);
        System.out.println("New connection: " + session.getId());
        sendMessageToAll("A new user joined the chat!");
    }

    @OnMessage
    public void onMessage(String message, Session session) {
        // sending messages
        System.out.println("Message from " + session.getId() + ": " + message);
        sendMessageToAll(message);
    }

    @OnClose
    public void onClose(Session session) {
        // when user leaves the conversations page
        users.remove(session);
        System.out.println("Connection closed: " + session.getId());
        sendMessageToAll("A user left the chat.");
    }

    private void sendMessageToAll(String message) {
        synchronized (users) {
            for (Session s : users) {
                if (s.isOpen()) {
                    try {
                        s.getBasicRemote().sendText(message);
                    } catch (IOException e) {
                        e.printStackTrace();
                    }
                }
            }
        }
    }

}
