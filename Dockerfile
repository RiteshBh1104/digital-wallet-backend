# Stage 1: Docker ke andar Java 17 + Maven se application compile karke JAR banayege
FROM maven:3.9.6-eclipse-temurin-17-alpine AS builder
WORKDIR /app

# Dependency resolution
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Source code copy karke JAR package build karna
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Clean JRE 17 runtime image
FROM eclipse-temurin:17-jre-alpine
WORKDIR /app

# Stage 1 me bane hue JAR ko runtime image me copy karna
COPY --from=builder /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]