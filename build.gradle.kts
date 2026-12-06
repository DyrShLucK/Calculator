plugins {
    id("java")
}

group = "com"
version = "1.0-SNAPSHOT"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(17))
    }
}

tasks.register<JavaExec>("calculatorTest") {
    group = "verification"

    dependsOn(tasks.testClasses)

    classpath = sourceSets["test"].runtimeClasspath
    mainClass.set("com.CalculatorTest")
}

tasks.check {
    dependsOn("calculatorTest")
}

tasks.test {
    dependsOn("calculatorTest")
    failOnNoDiscoveredTests = false
}