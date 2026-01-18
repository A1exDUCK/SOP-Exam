# Build stage
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# First, build and install events-contract dependency
COPY events-contract /app/events-contract
WORKDIR /app/events-contract
RUN mvn clean install -DskipTests

# Then, build and install games-api-contract dependency
WORKDIR /app
COPY games-api-contract /app/games-api-contract
WORKDIR /app/games-api-contract
RUN mvn clean install -DskipTests

# Now build the demo-rest service
WORKDIR /app
COPY demo-rest/pom.xml .
COPY demo-rest/src ./src

# Build the application
RUN mvn clean package -DskipTests

# Runtime stage
FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

# Создаем пользователя 'javauser', чтобы не запускать приложение от root (Security Best Practice)
RUN addgroup -S javauser && adduser -S javauser -G javauser

# Copy JAR from build stage
COPY --from=build /app/target/*.jar app.jar

# Меняем владельца файла
RUN chown javauser:javauser /app/app.jar

# Переключаемся на пользователя
USER javauser

# Документируем порт (этот порт должен совпадать с server.port в properties)
EXPOSE 8080

# Запускаем приложение
# Использование exec формы ["..."] позволяет корректно передавать сигналы остановки (SIGTERM)
ENTRYPOINT ["java", "-jar", "app.jar"]