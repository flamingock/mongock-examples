package io.mongock.examples.mongodb.springboot.quickstart.config;

import io.flamingock.api.annotations.EnableFlamingock;
import io.flamingock.api.annotations.Stage;
import io.flamingock.support.mongock.annotations.MongockSupport;
import io.flamingock.targetsystem.mongodb.springdata.MongoDBSpringDataTargetSystem;
import io.flamingock.store.mongodb.sync.MongoDBSyncAuditStore;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;

@Configuration
@EnableFlamingock(
//    stages = {
//        @Stage(location = "io.mongock.examples.mongodb.springboot.quickstart.changes")
//    }
)
@MongockSupport(targetSystem = "mongodb")
public class FlamingockConfig {

    @Bean
    public MongoDBSpringDataTargetSystem mongoDBTargetSystem(MongoTemplate mongoTemplate) {
        return new MongoDBSpringDataTargetSystem("mongodb", mongoTemplate);
    }

    @Bean
    public MongoDBSyncAuditStore auditStore(MongoDBSpringDataTargetSystem targetSystem) {
        return MongoDBSyncAuditStore.from(targetSystem);
    }
}
