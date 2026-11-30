# Stage 1: Build JAR with Maven & Eclipse Temurin 21
FROM maven:3.9.8-eclipse-temurin-21-alpine AS builder
WORKDIR /workspace

# Copy Maven descriptor
COPY apps/pom.xml ./pom.xml

# Pre-fetch dependencies
RUN mvn dependency:go-offline -B || true

# Copy source code
COPY apps/src ./src

# Build production executable JAR
RUN mvn clean package -DskipTests

# Stage 2: Minimal Production JRE Runtime
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Create non-privileged user (UID 1000 for Hugging Face Spaces & standard cloud containers)
RUN adduser -u 1000 -D pprl && \
    mkdir -p /app/data /app/uploads && \
    chown -R 1000:1000 /app

USER 1000

# Copy built JAR from builder stage
COPY --from=builder /workspace/target/company-profile-*.jar app.jar

ENV PORT=8080
ENV PPRL_UPLOAD_DIR=/app/uploads

EXPOSE 8080

ENTRYPOINT ["java", "-XX:+UseContainerSupport", "-XX:MaxRAMPercentage=75.0", "-Djava.security.egd=file:/dev/./urandom", "-jar", "app.jar"]
