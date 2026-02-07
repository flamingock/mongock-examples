package io.mongock.examples.mongodb.springboot.quickstart.config;

import com.zaxxer.hikari.HikariConfig;
import com.zaxxer.hikari.HikariDataSource;
import io.flamingock.api.annotations.EnableFlamingock;
import io.flamingock.api.annotations.Stage;
import io.flamingock.externalsystem.sql.api.SqlExternalSystem;
import io.flamingock.springboot.annotations.FlamingockCliExcluded;
import io.flamingock.springboot.annotations.FlamingockCliOnly;
import io.flamingock.store.sql.SqlAuditStore;
import io.flamingock.support.mongock.annotations.MongockSupport;
import io.flamingock.targetsystem.mongodb.springdata.MongoDBSpringDataTargetSystem;
import io.flamingock.targetsystem.sql.SqlTargetSystem;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.mongodb.core.MongoTemplate;

import javax.sql.DataSource;

@Configuration
@EnableFlamingock(
    stages = {
        @Stage(location = "io.mongock.examples.mongodb.springboot.quickstart.changes")
    }
)
@MongockSupport(targetSystem = "mongodb")
public class FlamingockConfig {

    public static final String SQL_TARGET_SYSTEM = "sql-target-system";
    public static final String MONGODB_TARGET_SYSTEM = "mongodb";


    @Bean
    @FlamingockCliOnly
    public String myBean() {
        System.out.println("\n\n\n\nSOMETHING\n\n\n\n\n");
        return "should be excluded in CLI";
    }

    @Bean
    public MongoDBSpringDataTargetSystem mongoDBTargetSystem(MongoTemplate mongoTemplate) {
        return new MongoDBSpringDataTargetSystem(MONGODB_TARGET_SYSTEM, mongoTemplate);
    }

    @Bean
    public SqlTargetSystem sqlTargetSystem(DataSource dataSource) {
        return new SqlTargetSystem(SQL_TARGET_SYSTEM, dataSource);
    }

    @Bean
    public SqlAuditStore auditStore(SqlExternalSystem sqlExternalSystem) {
        return SqlAuditStore.from(sqlExternalSystem);
    }

    @Bean
    public DataSource dataSource() {
        HikariConfig cfg = new HikariConfig();

        // Si tu MySQL está en Docker mapeado a 3306 del host:
        cfg.setJdbcUrl("jdbc:mysql://localhost:3306/appdb?useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=UTC");

        cfg.setUsername("app");       // o "root"
        cfg.setPassword("apppass");   // o "rootpass"

        // Pool tuning mínimo razonable
        cfg.setMaximumPoolSize(10);
        cfg.setMinimumIdle(1);
        cfg.setConnectionTimeout(10_000);
        cfg.setPoolName("sql-pool");

        return new HikariDataSource(cfg);
    }

//    @Bean
//    public MongoDBSyncAuditStore auditStore(MongoDBExternalSystem mongoDBExternalSystem) {
//        return MongoDBSyncAuditStore.from(mongoDBExternalSystem);
//    }
}
