plugins {
    java
    id("org.springframework.boot") version "2.7.18"
    id("io.spring.dependency-management") version "1.0.15.RELEASE"
    id("io.flamingock") version "1.0.0-cloud.beta.1"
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
//    mongock()
}

repositories {
    mavenCentral()
    mavenLocal()
}

dependencies {
    // Spring Boot
    implementation("org.springframework.boot:spring-boot-starter-web")
//    implementation("org.springframework.boot:spring-boot-starter-data-mongodb")

    implementation("org.springframework.boot:spring-boot-starter-jdbc")
    runtimeOnly("com.mysql:mysql-connector-j")

    // Testing
    testImplementation("org.springframework.boot:spring-boot-starter-test")
//    testImplementation("org.testcontainers:mongodb:1.19.0")
    testImplementation("org.testcontainers:testcontainers:1.19.0")
    testImplementation("io.flamingock:flamingock-springboot-test-support")
}

tasks.withType<Test> {
    useJUnitPlatform()
}
