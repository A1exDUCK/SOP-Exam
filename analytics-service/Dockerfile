# Build stage
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Runtime stage
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
RUN addgroup -S javauser && adduser -S javauser -G javauser
COPY --from=build /app/target/*.jar app.jar
RUN chown javauser:javauser /app/app.jar
USER javauser

# Порт gRPC
EXPOSE 9090
# Порт HTTP для Actuator метрик
EXPOSE 8081

ENTRYPOINT ["java", "-jar", "app.jar"]