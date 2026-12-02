plugins {
    kotlin("jvm")
    application
}

group = "com.zeljko"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    implementation(project(":utils"))
    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(21)
}

tasks.test {
    useJUnitPlatform()
}

application {
    mainClass.set(providers.gradleProperty("day").orElse("1").map { "zeljko.com.Day${it}Kt" })
}
