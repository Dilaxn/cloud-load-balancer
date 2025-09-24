# Use the official OpenJDK image
FROM openjdk:17-jdk-slim

# Set the working directory
WORKDIR /app

# Copy the application JAR file into the container
COPY cloud-load-balancer.jar cloud-load-balancer.jar

# Expose the application's port
EXPOSE 8080

# Command to run the application
CMD ["java", "-jar", "cloud-load-balancer.jar"]
