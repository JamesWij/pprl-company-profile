# Production JRE Runtime using pre-built optimized JAR
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app

# Create non-privileged user
RUN adduser -u 1000 -D pprl && \
    mkdir -p /app/data /app/uploads && \
    chown -R 1000:1000 /app

USER 1000

# Copy pre-built production JAR
COPY app.jar app.jar

ENV PORT=10000
ENV PPRL_UPLOAD_DIR=/app/uploads

EXPOSE 10000 8080

# Tuned specifically for Back4App 256MB RAM container
ENTRYPOINT ["java", "-Xms64m", "-Xmx180m", "-XX:+TieredCompilation", "-XX:TieredStopAtLevel=1", "-Djava.security.egd=file:/dev/./urandom", "-jar", "app.jar"]
