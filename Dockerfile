# Get the java 25 docker image
FROM eclipse-temurin:25-jre

# Set the working directory to /app
WORKDIR /app

# Copy the jar file from the computer to the container
COPY build/libs/*.jar app.jar

# Expose port 8080 inside the container
EXPOSE 8080

# Spin up Spring Boot
CMD ["java", "-jar", "app.jar"]