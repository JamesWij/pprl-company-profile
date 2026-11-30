# Stage 1: Build JAR with Maven & Eclipse Temurin 21
FROM maven:3.9.8-eclipse-temurin-21-alpine AS builder
WORKDIR /workspace

# Copy POM and sources together
COPY apps/pom.xml ./pom.xml
COPY apps/src ./src

# Build production executable JAR (fast, no bloated offline plugin downloads)
RUN mvn -B clean package -DskipTests

# Stage 2: Minimal Production JRE Runtime
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Create non-privileged user
RUN adduser -u 1000 -D pprl && \
    mkdir -p /app/data /app/uploads && \
    chown -R 1000:1000 /app

USER 1000

# Copy built JAR from builder stage
COPY --from=builder /workspace/target/company-profile-*.jar app.jar

ENV PORT=8080
ENV PPRL_UPLOAD_DIR=/app/uploads

EXPOSE 8080

# Tuned specifically for Back4App 256MB RAM container
ENTRYPOINT ["java", "-Xms64m", "-Xmx180m", "-XX:+TieredCompilation", "-XX:TieredStopAtLevel=1", "-Djava.security.egd=file:/dev/./urandom", "-jar", "app.jar"]
