FROM maven:3.9.8-eclipse-temurin-21 AS build
WORKDIR /app

# Copy pom.xml to current working directory
copy pom.xml .

# Downlaod deps
RUN mvn -q -e -B dependency:go-offline

# Copy the source code to src folder in workdir
COPY src ./src

# Build the application
RUN mvn -q -e -B clean package -DskipTests


# Layer 2
FROM eclipse-temurin:21-jre
WORKDIR /app

# Copy from build
COPY --from=build /app/target/*.jar app.jar

ENV JAVA_OPTS="-XX:MaxRAMPercentage=75.0 -XX:UseContainerSupport"

EXPOSE 8081

#ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar app.jar"]
ENTRYPOINT ["sh", "-c", "java ${JAVA_OPTS} -jar app.jar"]