# Stage 1: Build the application
FROM maven:3.9-eclipse-temurin-17 AS build

# Set working directory
WORKDIR /app

# Copy pom.xml and download dependencies (cached layer)
COPY pom.xml .
RUN mvn dependency:go-offline -B

# Copy source code
COPY src ./src

# Build the application (skip tests for faster build)
RUN mvn clean package -DskipTests

# Stage 2: Create the runtime image
FROM eclipse-temurin:17-jre-alpine

# Set working directory
WORKDIR /app

# Copy the JAR from build stage
COPY --from=build /app/target/task-manager-*.jar app.jar

# Expose port 8080
EXPOSE 8080

# Set environment variables (will be overridden by Kubernetes)
ENV SPRING_DATA_MONGODB_HOST=localhost
ENV SPRING_DATA_MONGODB_PORT=27017
ENV SPRING_DATA_MONGODB_DATABASE=kaiburr_taskmanager

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]