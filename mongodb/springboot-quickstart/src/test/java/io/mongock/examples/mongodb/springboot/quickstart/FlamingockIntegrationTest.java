package io.mongock.examples.mongodb.springboot.quickstart;

import com.mongodb.client.MongoDatabase;
import io.flamingock.springboot.testsupport.FlamingockSpringBootTest;
import io.flamingock.springboot.testsupport.FlamingockSpringBootTestSupport;
import io.flamingock.support.domain.AuditEntryDefinition;
import io.mongock.examples.mongodb.springboot.quickstart.client.ClientRepository;
import io.mongock.examples.mongodb.springboot.quickstart.config.MongoInitializer;
import io.mongock.examples.mongodb.springboot.quickstart.migration.ClientInitializerChangeUnit;
import io.mongock.examples.mongodb.springboot.quickstart.migration.ClientUpdaterChangeUnit;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.data.mongodb.MongoDatabaseFactory;
import org.springframework.test.context.ContextConfiguration;

import static io.flamingock.support.domain.AuditEntryDefinition.APPLIED;
import static io.mongock.examples.mongodb.springboot.quickstart.QuickStartApp.CLIENTS_COLLECTION_NAME;

/**
 * Integration test for Flamingock migration with Spring Boot.
 * <p>
 * Uses @FlamingockSpringBootTest which automatically configures:
 * - @SpringBootTest with flamingock.management-mode=DEFERRED
 * - Prevents auto-execution on startup, allowing controlled test execution
 */
@ContextConfiguration(initializers = MongoInitializer.class)
@FlamingockSpringBootTest(
        webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT
)
class FlamingockIntegrationTest {

    @Autowired
    private ClientRepository clientRepository;

    @Autowired
    private FlamingockSpringBootTestSupport flamingockTestSupport;

    private MongoDatabase mongoDatabase;

    @Autowired
    private void initDatabase(MongoDatabaseFactory mongoDatabaseFactory) {
        mongoDatabase = mongoDatabaseFactory.getMongoDatabase();
    }

    @AfterEach
    void afterEach() {
        mongoDatabase.getCollection(CLIENTS_COLLECTION_NAME).drop();
        // Clean up Flamingock audit collections
//        mongoDatabase.getCollection("flamingockAuditLog").drop();
        mongoDatabase.getCollection("flamingockLock").drop();
    }

    @Test
    void shouldSucceedFullyWhenCollectionIsNotCreatedYet() {
        flamingockTestSupport
                .givenBuilderFromContext()
                .whenRun()
                .thenExpectAuditFinalStateSequence(
                        APPLIED("system-change-00001_before"),
                        APPLIED("system-change-00001"),
                        APPLIED("client-initializer_before"),
                        APPLIED("client-initializer"),
                        APPLIED("client-updater"),
                        APPLIED("migration-mongock-to-flamingock-community")
                )
                .verify();

    }
}
