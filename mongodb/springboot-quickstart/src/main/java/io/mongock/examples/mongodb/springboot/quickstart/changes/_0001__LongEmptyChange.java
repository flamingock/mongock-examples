package io.mongock.examples.mongodb.springboot.quickstart.changes;

import io.flamingock.api.annotations.Apply;
import io.flamingock.api.annotations.Change;
import io.flamingock.api.annotations.Rollback;
import io.flamingock.api.annotations.TargetSystem;

import static io.mongock.examples.mongodb.springboot.quickstart.config.FlamingockConfig.SQL_TARGET_SYSTEM;

@TargetSystem(id = SQL_TARGET_SYSTEM)
@Change( id ="longEmptyChange", author = "antonio")
public class _0001__LongEmptyChange {

    @Apply
    public void apply() {
        if(true) throw new RuntimeException("My failure");

//        try {
//            Thread.sleep(30_000);
//        } catch (InterruptedException e) {
//            // Don't silently swallow interrupts; restore the flag and fail the Change.
//            Thread.currentThread().interrupt();
//            throw new RuntimeException("Interrupted while waiting 30 seconds", e);
//        }
    }

    @Rollback
    public void rollback() {

    }

}
