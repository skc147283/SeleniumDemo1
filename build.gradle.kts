plugins {
    id("java")
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation("io.github.bonigarcia:webdrivermanager:5.4.1")
    testImplementation(platform("org.junit:junit-bom:5.9.1"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    implementation("org.apache.logging.log4j:log4j-api:2.23.0")
    implementation("org.apache.logging.log4j:log4j-core:2.23.0")
    // https://mvnrepository.com/artifact/io.cucumber/cucumber-core
    implementation("io.cucumber:cucumber-core:7.15.0")
    // https://mvnrepository.com/artifact/io.cucumber/cucumber-html
    implementation("io.cucumber:cucumber-html:0.2.7")
    // https://mvnrepository.com/artifact/net.saliman/gradle-cobertura-plugin
    testImplementation("net.saliman:gradle-cobertura-plugin:4.0.0")
    // https://mvnrepository.com/artifact/org.junit.jupiter/junit-jupiter-api
    testImplementation("org.junit.jupiter:junit-jupiter-api:5.10.2")
// https://mvnrepository.com/artifact/io.cucumber/cucumber-java
    implementation("io.cucumber:cucumber-java:7.15.0")

// https://mvnrepository.com/artifact/net.masterthought/cucumber-reporting
    implementation("net.masterthought:cucumber-reporting:5.7.8")
// https://mvnrepository.com/artifact/org.hamcrest/hamcrest
    testImplementation("org.hamcrest:hamcrest:2.2")
// https://mvnrepository.com/artifact/io.cucumber/gherkin
    implementation("io.cucumber:gherkin:28.0.0")

// https://mvnrepository.com/artifact/org.seleniumhq.selenium/selenium-java
    implementation("org.seleniumhq.selenium:selenium-java:4.18.1")


}

tasks.test {
    useJUnitPlatform()
}