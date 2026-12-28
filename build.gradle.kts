plugins {
    java
    application

    // Crea il jar eseguibile in build/libs/scopa-all.jar
    id("com.gradleup.shadow") version "9.6.1"
    // Strumenti di controllo del codice
    id("org.danilopianini.gradle-java-qa") version "1.200.0"
}

repositories {
    mavenCentral()
}

dependencies {
    // Suppressions for SpotBugs
    compileOnly("com.github.spotbugs:spotbugs-annotations:4.10.5")

    // JUnit API and testing engine
    testImplementation(platform("org.junit:junit-bom:6.1.3"))
    testImplementation("org.junit.jupiter:junit-jupiter-api")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
    testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine")
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

application {
    mainClass.set("it.unibo.scopa.App")
}

tasks.withType<Test>().configureEach {
    useJUnitPlatform()
    testLogging {
        events(*org.gradle.api.tasks.testing.logging.TestLogEvent.entries.toTypedArray())
        showStandardStreams = true
    }
}

tasks.withType<Javadoc>().configureEach {
    isFailOnError = false
}