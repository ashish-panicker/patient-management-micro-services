# BUILD STAGE
FROM maven:3.9.6-eclipse-temurin-21 AS build
WORKDIR /app

# Copy pom.xml first to leverage Docker layer caching
COPY pom.xml .

# Download dependencies (cached unless pom.xml changes)
RUN mvn -B dependency:go-offline

# Now copy the source code
COPY src ./src

# Build the application (skip tests for faster build)
RUN mvn -B package -DskipTests

# RUNTIME
FROM eclipse-temurin:21-jre
WORKDIR /app

# Copy only the built JAR from stage 1
COPY --from=build /app/target/*.jar app.jar

# Expose application port
EXPOSE 8081

# JVM optimization flags for containers
ENTRYPOINT ["java", "-XX:+UseContainerSupport", "-XX:MaxRAMPercentage=75", "-jar", "app.jar"]
