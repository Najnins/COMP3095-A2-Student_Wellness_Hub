plugins {
    id("org.springframework.boot") version "3.3.3" apply false
    id("io.spring.dependency-management") version "1.1.5" apply false
}

subprojects {
    apply(plugin = "java")
    apply(plugin = "io.spring.dependency-management")

    group = "com.gbc"
    version = "0.0.1-SNAPSHOT"

    extensions.configure<JavaPluginExtension> {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }

    repositories {
        mavenCentral()
    }
    dependencies {
        "implementation"("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.5.0")
        "testImplementation"("org.springframework.boot:spring-boot-starter-test")
    }
    tasks.withType<Test> {
        useJUnitPlatform()
    }
}
