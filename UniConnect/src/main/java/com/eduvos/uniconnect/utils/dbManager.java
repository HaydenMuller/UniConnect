/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.eduvos.uniconnect.utils;

import com.eduvos.uniconnect.User;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

/**
 *
 * @author hayde
 */
public class dbManager {
    private static final String CONN = "mongodb://localhost:27017";
    private static final String DB_NAME = "UniConnect";
    
    private MongoClient mongoClient;
    private MongoDatabase database;
    private MongoCollection<Document> users;

    public dbManager() {
        mongoClient = MongoClients.create(CONN);
        database = mongoClient.getDatabase(DB_NAME);
        users = database.getCollection("users");
    }
    
    public boolean register(User user) {
        try {
        Document doc = new Document("username", user.getUsername())
                .append("email", user.getEmail())
                .append("password", user.getPassword());
        users.insertOne(doc);
        System.out.println("User inserted: " + doc.toJson());
        return true;
    } catch (Exception e) {
        e.printStackTrace();
        return false;
    }
    }
    
    public String reUsername(String email) {
        Document query = new Document("email", email);
        Document result = users.find(query).first();
        return result != null ? result.getString("username") : null;
    }
    
    public boolean doesExist(String email, String password) {
        Document query = new Document("email", email).append("password", password);
        return users.find(query).first() != null;
    }
}
