# Stage 1: Build the application
FROM eclipse-temurin:25-jdk AS build

# Set the working directory to /app
WORKDIR /app

# Copy the gradle configuration and wrapper
COPY gradlew .
COPY gradle gradle
COPY build.gradle settings.gradle ./
COPY lombok.config ./

# Copy the application source
COPY src src

# make the gradle wrapper executable
RUN chmod +x gradlew

# Build the application
RUN ./gradlew build --no-daemon

# Stage 2: run the application
FROM eclipse-temurin:25-jre

# Set the working directory to /app
WORKDIR /app

# Copy the built jar file from the build stage to the container
COPY --from=build app/build/libs/app.jar app.jar

# Expose port 8080 inside the container
EXPOSE 8080

# Spin up Spring Boot
CMD ["java", "-jar", "app.jar"]