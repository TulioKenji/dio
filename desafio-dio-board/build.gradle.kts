plugins {
    id("java")
    id("org.flywaydb.flyway") version "11.11.2"
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {

    implementation("mysql:mysql-connector-java:8.0.33")

    compileOnly("org.projectlombok:lombok:1.18.34")
    annotationProcessor("org.projectlombok:lombok:1.18.34")
}

flyway {
    url = "jdbc:mysql://localhost:3306/desafioboard"
    user = "root"
    password = ""
    locations = arrayOf("filesystem:src/main/resources/db/migration")
}
