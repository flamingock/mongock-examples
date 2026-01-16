# Mongock to Flamingock Migration: Challenges & Documentation Feedback

This document describes the challenges encountered while migrating the `springboot-quickstart` example from Mongock to Flamingock, along with suggestions for improving the documentation.

## Summary

The migration was successful, but several issues caused delays that could be avoided with clearer documentation.

---

## Challenge 1: Incorrect Package Names in Documentation

**Problem**: The documentation doesn't clearly specify the exact package names for Flamingock annotations and classes.

**What happened**: I initially used incorrect package names:
- Used `io.flamingock.core.api.annotations.*` instead of `io.flamingock.api.annotations.*`
- Had to manually inspect JAR files to find the correct packages

**Correct imports**:
```java
// Annotations
import io.flamingock.api.annotations.EnableFlamingock;
import io.flamingock.api.annotations.Stage;
import io.flamingock.api.annotations.Apply;
import io.flamingock.api.annotations.Change;
import io.flamingock.api.annotations.Rollback;
import io.flamingock.api.annotations.TargetSystem;

// Mongock Support
import io.flamingock.support.mongock.annotations.MongockSupport;

// Target System
import io.flamingock.targetsystem.mongodb.springdata.MongoDBSpringDataTargetSystem;

// Audit Store
import io.flamingock.store.mongodb.sync.MongoDBSyncAuditStore;

// Test Support
import io.flamingock.springboot.testsupport.FlamingockSpringBootTest;
import io.flamingock.springboot.testsupport.FlamingockSpringBootTestSupport;
```

**Suggestion**: Add a dedicated "Import Reference" section in the documentation with all commonly used imports grouped by functionality.

---

## Challenge 2: Required Stage with At Least One Change

**Problem**: Flamingock requires at least one `@Change` annotated class in each stage location, but this requirement isn't prominently documented.

**What happened**: When migrating from Mongock, if there are no Flamingock-native changes (only Mongock legacy changes), the pipeline won't work without adding at least one empty Flamingock change.

**Solution**: Created an empty placeholder change:
```java
@TargetSystem(id = "mongodb")
@Change(id = "initial-flamingock-placeholder", author = "flamingock")
public class _0001__InitialFlamingockChange {
    @Apply
    public void apply() {
        // Empty change - placeholder for migration
    }

    @Rollback
    public void rollback() {
        // Empty rollback
    }
}
```

**Suggestion**:
1. Document this requirement prominently in the migration guide
2. Consider allowing empty stages when only using Mongock legacy changes
3. Provide a code snippet for a placeholder change in the migration docs

---

## Challenge 3: Test Support Annotation Usage

**Problem**: The `@FlamingockSpringBootTest` annotation's `webEnvironment` parameter requires using Spring Boot's `WebEnvironment` enum, not a Flamingock-specific one.

**What happened**: Initially tried:
```java
@FlamingockSpringBootTest(
    webEnvironment = FlamingockSpringBootTest.WebEnvironment.RANDOM_PORT  // WRONG
)
```

**Correct usage**:
```java
import org.springframework.boot.test.context.SpringBootTest;

@FlamingockSpringBootTest(
    classes = QuickStartApp.class,
    webEnvironment = SpringBootTest.WebEnvironment.RANDOM_PORT  // CORRECT
)
```

**Suggestion**: Add explicit code examples for test configuration in the testing documentation.

---

## Challenge 4: Configuration Class Requirements

**Problem**: The documentation doesn't provide a complete example of the configuration class structure for Spring Boot with MongoDB.

**What was needed**:
```java
@Configuration
@EnableFlamingock(
    stages = {
        @Stage(location = "com.example.changes")
    }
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
```

**Key points that weren't immediately clear**:
1. The `@MongockSupport` annotation's `targetSystem` parameter must match the target system bean's ID (e.g., "mongodb")
2. Two beans are required: the target system and the audit store
3. The audit store is created from the target system using `.from()`

**Suggestion**: Add a complete "Quick Start" configuration example for each supported database in the documentation.

---

## Challenge 5: Gradle Plugin DSL

**Problem**: The Gradle plugin DSL is straightforward but not all options are documented together.

**Working configuration**:
```kotlin
plugins {
    id("io.flamingock") version "1.0.0-beta.9"
}

flamingock {
    community()
    springboot()
    mongock()  // Required for Mongock migration support
}
```

**Suggestion**: Add a complete Gradle configuration example including all common combinations (community vs enterprise, different frameworks, database options).

---

## Challenge 6: Application.yml Configuration

**Problem**: The minimal required configuration for application.yml isn't clearly documented.

**Working configuration**:
```yaml
flamingock:
  lockAcquiredForMillis: 60000
  runnerType: ApplicationRunner

spring:
  data:
    mongodb:
      database: test
```

**Suggestion**: Document which properties are required vs optional, with default values.

---

## Overall Documentation Suggestions

1. **Complete Migration Checklist**: Add a step-by-step migration checklist with all required changes.

2. **Copy-Paste Examples**: Provide complete, copy-paste-ready examples for common setups (Spring Boot + MongoDB, Spring Boot + SQL, etc.).

3. **Import Quick Reference**: Add a dedicated page with all imports organized by use case.

4. **IDE Configuration**: Document any IDE-specific setup needed (annotation processor configuration, etc.).

5. **Troubleshooting Section**: Add common errors and their solutions, especially:
   - Missing imports
   - Empty stage errors
   - Target system ID mismatches

6. **Version Compatibility Matrix**: Document which Flamingock versions work with which Spring Boot versions.

---

## Migration Summary

### Files Changed

| File                                  | Change                           |
|---------------------------------------|----------------------------------|
| `build.gradle.kts`                    | New file (replaced pom.xml)      |
| `settings.gradle.kts`                 | New file                         |
| `pom.xml`                             | Deleted                          |
| `QuickStartApp.java`                  | Removed `@EnableMongock`         |
| `FlamingockConfig.java`               | New configuration class          |
| `_0001__InitialFlamingockChange.java` | New empty placeholder change     |
| `application.yml`                     | Updated for Flamingock           |
| `FlamingockIntegrationTest.java`      | New test (replaced Mongock test) |
| `MongockIntegrationTest.java`         | Deleted                          |
| `MongoInitializer.java`               | Simplified for local MongoDB     |

### Key Takeaways

1. The Flamingock Gradle plugin handles most dependency management automatically
2. Legacy Mongock `@ChangeUnit` classes continue to work without modification
3. The migration support (`@MongockSupport`) imports the existing Mongock audit log
4. A placeholder Flamingock change is required if you don't have native Flamingock changes yet
