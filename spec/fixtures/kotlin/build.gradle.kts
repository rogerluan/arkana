plugins {
    kotlin("jvm") version "2.5.0"
    application
}

group = "com.arkanakeys"

repositories {
    mavenCentral()
}

dependencies {
    testImplementation(kotlin("test"))
}

tasks.test {
    useJUnitPlatform()
}

kotlin {
    jvmToolchain(11)
}
