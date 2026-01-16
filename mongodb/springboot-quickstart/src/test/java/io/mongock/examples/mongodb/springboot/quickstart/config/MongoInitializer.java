package io.mongock.examples.mongodb.springboot.quickstart.config;

import org.springframework.boot.test.util.TestPropertyValues;
import org.springframework.context.ApplicationContextInitializer;
import org.springframework.context.ConfigurableApplicationContext;

import java.util.Collections;
import java.util.List;

/**
 * Initializes MongoDB connection for tests.
 * Uses the local MongoDB replica set running on localhost:27017.
 */
public class MongoInitializer implements ApplicationContextInitializer<ConfigurableApplicationContext> {

    @Override
    public void initialize(ConfigurableApplicationContext context) {
        List<String> addedProperties = Collections.singletonList(
                "spring.data.mongodb.uri=mongodb://localhost:27017/test"
        );
        TestPropertyValues.of(addedProperties).applyTo(context.getEnvironment());
    }
}
