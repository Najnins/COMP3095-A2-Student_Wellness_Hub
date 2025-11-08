# ---------- Stage 1: Build the JAR ----------
FROM gradle:8.5-jdk21 AS builder
WORKDIR /app
COPY ../goal-tracking-service .
RUN gradle clean build -x test --no-daemon

# ---------- Stage 2: Run the Service ----------
FROM eclipse-temurin:21-jdk
WORKDIR /app

# Copy JAR file from build stage
COPY --from=builder /app/build/libs/*.jar app.jar

# Expose the service port
EXPOSE 8082

# Environment variables (you can override these later)
ENV SPRING_PROFILES_ACTIVE=default

ENTRYPOINT ["java", "-jar", "app.jar"]
