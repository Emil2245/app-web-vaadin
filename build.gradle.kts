plugins {
    id("java")
    id("org.springframework.boot") version "3.2.5"
    id("io.spring.dependency-management") version "1.1.4"
    id("com.vaadin") version "24.3.6"
}

group = "com.distribuida.app.vaadin"
version = "1.0.0"

java {
    toolchain {
        languageVersion.set(JavaLanguageVersion.of(21))
    }
}

repositories {
    mavenCentral()
}

extra["vaadinVersion"] = "24.3.6"

dependencies {

    implementation("com.vaadin:vaadin-spring-boot-starter")

    implementation("org.springframework.boot:spring-boot-starter-web")


    compileOnly("org.projectlombok:lombok")
    annotationProcessor("org.projectlombok:lombok")

    implementation("org.springframework.boot:spring-boot-starter-validation")

    testImplementation("org.springframework.boot:spring-boot-starter-test")
}

dependencyManagement {
    imports {
        mavenBom("com.vaadin:vaadin-bom:24.3.6")
    }
}

tasks.withType<Test> {
    useJUnitPlatform()
}
