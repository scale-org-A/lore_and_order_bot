# Use an official OpenJDK runtime as the base image
FROM openjdk:21-jdk-slim

# Set the working directory inside the container
WORKDIR /app

# Copy the jar file into the container
COPY out/artifacts/lore_and_order_bot_jar/lore_and_order_bot_clean.jar app.jar

# Run the jar file
ENTRYPOINT ["java", "-jar", "app.jar"]