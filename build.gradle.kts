plugins {
	java
	id("org.springframework.boot") version "3.5.4"
	id("io.spring.dependency-management") version "1.1.7"
	id("io.freefair.lombok") version "8.6"  // Добавляем lombok для удобства
}

group = "com.example"
version = "0.0.1-SNAPSHOT"

java {
	toolchain {
		languageVersion = JavaLanguageVersion.of(17)
	}
}

repositories {
	mavenCentral()
}

dependencies {
	// Основные зависимости
	implementation("org.springframework.boot:spring-boot-starter-web")
	implementation("org.springframework.boot:spring-boot-starter-actuator")

	// Работа с JSON
	implementation("com.fasterxml.jackson.core:jackson-databind")
	implementation("com.fasterxml.jackson.datatype:jackson-datatype-jsr310")

	// Документация API
	implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.5.0")

	// Тестирование
	testImplementation("org.springframework.boot:spring-boot-starter-test") {
		exclude(group = "org.junit.vintage", module = "junit-vintage-engine")
	}
	testImplementation("org.junit.jupiter:junit-jupiter-api")
	testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine")
	testImplementation("org.mockito:mockito-core")

	// Spring Boot Starters
	implementation("org.springframework.boot:spring-boot-starter-web") // Веб-функциональность (MVC)
	implementation("org.springframework.boot:spring-boot-starter-data-jpa") // JPA + Hibernate
	implementation("org.springframework.boot:spring-boot-starter-validation") // Валидация (@Valid и другие аннотации)

	// База данных
	runtimeOnly("com.h2database:h2") // Драйвер PostgreSQL
	runtimeOnly("org.postgresql:postgresql")

	// Документация API
	implementation("org.springdoc:springdoc-openapi-starter-webmvc-ui:2.7.0") // Swagger UI + OpenAPI 3

	// Утилиты
	compileOnly("org.projectlombok:lombok") // Генерация boilerplate-кода
	annotationProcessor("org.projectlombok:lombok") // Обработка аннотаций Lombok
	implementation("org.mapstruct:mapstruct:1.5.5.Final") // Маппинг DTO <-> Entity
	annotationProcessor("org.mapstruct:mapstruct-processor:1.5.5.Final") // Генерация мапперов

	// Тестирование
	testImplementation("org.springframework.boot:spring-boot-starter-test") {
		exclude(group = "org.junit.vintage", module = "junit-vintage-engine")
	}
	testImplementation("org.junit.jupiter:junit-jupiter-api") // JUnit 5
	testRuntimeOnly("org.junit.jupiter:junit-jupiter-engine") // Движок JUnit 5
	testRuntimeOnly("org.junit.platform:junit-platform-launcher") // Запуск тестов в IDE
	testImplementation("com.h2database:h2") // In-memory БД для тестов
	testImplementation("org.mockito:mockito-core:5.11.0") // Mockito для моков

	// Add these for better testing support
	testImplementation("org.mockito:mockito-junit-jupiter") // Better Mockito integration with JUnit 5
	testImplementation("org.assertj:assertj-core") // Fluent assertions for tests
	testImplementation("org.hamcrest:hamcrest-library") // Hamcrest matchers

	// For JSON testing in MockMvc
	testImplementation("org.springframework:spring-test")
	testImplementation("com.jayway.jsonpath:json-path")

	// For logging in tests (if you want to use SLF4J)
	testImplementation("org.slf4j:slf4j-api")
	testRuntimeOnly("ch.qos.logback:logback-classic")

	// For testing with @AutoConfigureMockMvc
	testImplementation("org.springframework.boot:spring-boot-test-autoconfigure")

	// Micrometer for metrics
	implementation("org.springframework.boot:spring-boot-starter-actuator")
	implementation("io.micrometer:micrometer-core")
	implementation("io.micrometer:micrometer-registry-prometheus")

	// Загрузка переменных из .env
	implementation("io.github.cdimascio:dotenv-java:3.0.0")
}

tasks.withType<Test> {
	useJUnitPlatform()
}

tasks.bootJar {
	archiveFileName.set("currency-service.jar")
	mainClass.set("com.example.currencies.CurrencyApplication")
}