package com.finsec.accounting;

import com.finsec.accounting.model.Role;
import com.finsec.accounting.model.User;
import com.mongodb.client.MongoClients;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.data.mongodb.core.SimpleMongoClientDatabaseFactory;
import org.springframework.data.mongodb.core.query.Criteria;
import org.springframework.data.mongodb.core.query.Query;

import java.util.Set;

public class QuickStart {
    public static void main(String[] args) {
        // Replace <username> and <password> with your Atlas DB credentials
        String uri = "mongodb://finsec_user:zoMcWY9aVVMkNMZB@ac-v604wkf-shard-00-00.6wdjyen.mongodb.net:27017,ac-v604wkf-shard-00-01.6wdjyen.mongodb.net:27017,ac-v604wkf-shard-00-02.6wdjyen.mongodb.net:27017/finsec_db?ssl=true&replicaSet=atlas-2k1vc7-shard-0&authSource=admin&appName=Cluster0";

        MongoTemplate mongoTemplate = new MongoTemplate(
                new SimpleMongoClientDatabaseFactory(MongoClients.create(uri), "finsec_db"));

        // 1. Create a test user entity
        String testUsername = "test_finsec_admin";
        User newUser = new User();
        newUser.setUsername(testUsername);
        newUser.setEmail("admin@finsec.org");
        newUser.setPassword("hashed_secret_password");

        // 2. Save user into the 'users' collection in Atlas
        User savedUser = mongoTemplate.save(newUser);
        System.out.println("✅ Saved User to Atlas! Document ID: " + savedUser.getId());

        // 3. Query the user back from Atlas
        User fetchedUser = mongoTemplate.findOne(
                Query.query(Criteria.where("username").is(testUsername)), User.class);

        if (fetchedUser != null) {
            System.out.println("🎉 Retrieved User from Atlas -> Username: "
                    + fetchedUser.getUsername() + " | Email: " + fetchedUser.getEmail());
        } else {
            System.out.println("❌ Query failed to find the user.");
        }
    }
}