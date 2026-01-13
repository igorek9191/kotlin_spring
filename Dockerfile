# Используем образ с JDK 17
FROM openjdk:17-jdk-slim AS build

# Устанавливаем Gradle
WORKDIR /app
COPY . .
RUN ./gradlew clean build

# Финальный образ
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY --from=build /app/build/libs/*.jar app.jar

# Запуск приложения
ENTRYPOINT ["java", "-jar", "app.jar"]