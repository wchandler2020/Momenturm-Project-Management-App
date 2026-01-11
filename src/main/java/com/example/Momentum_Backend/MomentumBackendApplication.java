package com.example.Momentum_Backend;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.mongodb.config.EnableMongoAuditing;
import org.springframework.data.mongodb.core.MongoTemplate;

@SpringBootApplication
@EnableMongoAuditing
public class MomentumBackendApplication implements CommandLineRunner {

    @Autowired
    private MongoTemplate mongoTemplate;

	public static void main(String[] args) {
		SpringApplication.run(MomentumBackendApplication.class, args);
	}

    @Override
    public void run(String... args) throws Exception {
        String dbName = mongoTemplate.getDb().getName();
        System.out.println("=====================================");
        System.out.println("CONNECTED TO DATABASE: " + dbName);
        System.out.println("=====================================");
    }

}
