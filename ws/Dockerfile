# Build stage
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app

# First, build and install events-contract dependency
COPY events-contract /app/events-contract
WORKDIR /app/events-contract
RUN mvn clean install -DskipTests

# Now build the notification-service
WORKDIR /app
COPY ws/pom.xml .
COPY ws/src ./src

# Build the application
RUN mvn clean package -DskipTests

# Runtime stage
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN addgroup -S javauser && adduser -S javauser -G javauser

# Copy JAR from build stage
COPY --from=build /app/target/*.jar app.jar

RUN chown javauser:javauser /app/app.jar
USER javauser

# Порт сервиса
EXPOSE 8083

ENTRYPOINT ["java", "-jar", "app.jar"]