import io.flamingock.gradle.FlamingockTemplate.SQL
import io.flamingock.gradle.FlamingockTemplate.MONGODB

plugins {
    java
    id("org.springframework.boot") version "2.7.18"
    id("io.spring.dependency-management") version "1.0.15.RELEASE"
    id("io.flamingock") version "1.2.0-beta.1"
}

group = "io.flamingock.examples"
version = "1.0.0-SNAPSHOT"

java {
    sourceCompatibility = JavaVersion.VERSION_1_8
    targetCompatibility = JavaVersion.VERSION_1_8
}

flamingock {
    community()
    springboot()
    templates(SQL, MONGODB)
}

repositories {
    mavenCentral()
    mavenLocal()
}

dependencies {
    // Spring Boot
    implementation("org.springframework.boot:spring-boot-starter-web")
    implementation("org.springframework.boot:spring-boot-starter-data-mongodb")

    implementation("org.springframework.boot:spring-boot-starter-jdbc")
    runtimeOnly("org.postgresql:postgresql")

    // MongoDB target system + template
    implementation("io.flamingock:mongodb-sync-target-system")
    implementation("io.flamingock:flamingock-java-template-mongodb:1.0.0-SNAPSHOT")
    implementation("io.flamingock:flamingock-java-template-sql:1.0.0-SNAPSHOT")

    // Testing
    testImplementation("org.springframework.boot:spring-boot-starter-test")
//    testImplementation("org.testcontainers:mongodb:1.19.0")
    testImplementation("org.testcontainers:testcontainers:1.19.0")
    testImplementation("io.flamingock:flamingock-springboot-test-support")
}

tasks.withType<Test> {
    useJUnitPlatform()
}
