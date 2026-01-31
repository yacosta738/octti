plugins {
    kotlin("jvm") version "2.2.21"
}

group = "com.yap.algorithms.staircase"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}