# Use a lightweight Java image
FROM eclipse-temurin:21-jdk-jammy

# Set working directory
WORKDIR /app

# Copy jar file into container
COPY target/clothing-store-1.0.0.jar app.jar

# Expose port (same as application.yaml)
EXPOSE 9000

# Run the application
ENTRYPOINT ["java", "-jar", "app.jar"]