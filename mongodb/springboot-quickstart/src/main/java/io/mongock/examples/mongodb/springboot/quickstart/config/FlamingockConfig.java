package io.mongock.examples.mongodb.springboot.quickstart.config;

import com.mongodb.client.MongoClient;
import io.flamingock.api.annotations.EnableFlamingock;
import io.flamingock.api.annotations.Stage;
import io.flamingock.externalsystem.sql.api.SqlExternalSystem;
import io.flamingock.store.sql.SqlAuditStore;
import io.flamingock.targetsystem.mongodb.sync.MongoDBSyncTargetSystem;
import io.flamingock.targetsystem.sql.SqlTargetSystem;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import javax.sql.DataSource;

@Configuration
@EnableFlamingock(
        stages = {
                @Stage(location = "io.mongock.examples.mongodb.springboot.quickstart.changes")
        }
)
public class FlamingockConfig {

    public static final String SQL_TARGET_SYSTEM = "sql-target-system";
    @Bean
    public SqlTargetSystem sqlTargetSystem(DataSource dataSource) {
        return new SqlTargetSystem(SQL_TARGET_SYSTEM, dataSource);
    }

    @Bean
    public SqlAuditStore auditStore(SqlExternalSystem sqlExternalSystem) {
        return SqlAuditStore.from(sqlExternalSystem);
    }

    @Bean
    public MongoDBSyncTargetSystem mongoDBSyncTargetSystem(MongoClient mongoClient) {
        return new MongoDBSyncTargetSystem("mongodb", mongoClient, "quickstart");
    }
}
