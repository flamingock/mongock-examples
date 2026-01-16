package io.mongock.examples.mongodb.springboot.quickstart.changes;

import io.flamingock.api.annotations.Apply;
import io.flamingock.api.annotations.Change;
import io.flamingock.api.annotations.Rollback;
import io.flamingock.api.annotations.TargetSystem;

/**
 * Empty placeholder change required by Flamingock.
 * Flamingock requires at least one change class in each stage.
 * This change does nothing but satisfies that requirement during migration from Mongock.
 */
@TargetSystem(id = "mongodb")
@Change(id = "initial-flamingock-placeholder", author = "flamingock")
public class _0001__InitialFlamingockChange {

    @Apply
    public void apply() {
        // Empty change - placeholder for Flamingock migration
    }

    @Rollback
    public void rollback() {
        // Empty rollback
    }
}
