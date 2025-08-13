# Place this file in your project's root directory

# Stage 1: Build the application using Maven
# Switched to a standard Ubuntu-based image that includes apt-get
FROM eclipse-temurin:17-jdk-jammy AS builder
WORKDIR /app

# Update package lists and install Maven and necessary certificates
# This is a more reliable way to ensure all build tools are present.
RUN apt-get update && \
    apt-get install -y maven ca-certificates

COPY pom.xml .
COPY src ./src
RUN mvn clean package -DskipTests

# Stage 2: Create the final, smaller image to run the application
FROM eclipse-temurin:17-jre-jammy
WORKDIR /app
# Copy the built .jar file from the 'builder' stage
COPY --from=builder /app/target/*.jar app.jar
# Expose the port your Spring Boot app runs on (if it's a web server)
# EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]
