plugins {
    id("java")
    application
    id("org.openjfx.javafxplugin") version "0.1.0"
}

group = "message_queue.workspace"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(25))
    }
}

javafx {
    version = "25"
    modules = listOf("javafx.controls")
}

application {
    mainModule.set("message_queue.workspace")
    mainClass.set("message_queue.workspace.App")

    applicationDefaultJvmArgs = listOf(
        "--enable-native-access=javafx.graphics"
    )
}

dependencies {
    testImplementation(platform("org.junit:junit-bom:6.0.0"))
    testImplementation("org.junit.jupiter:junit-jupiter")
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}

tasks.named<JavaExec>("run") {
    args("MESSAGE_DATA=src/main/resources/message.properties")
    jvmArgs = listOf("--enable-native-access=javafx.graphics")
}