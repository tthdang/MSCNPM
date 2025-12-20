FROM eclipse-temurin:21-jdk-jammy

WORKDIR /app

# Copy file jar đã build
COPY target/customer-service-0.0.1-SNAPSHOT.jar app.jar

# Chạy ứng dụng
EXPOSE 8085

ENTRYPOINT ["java", "-jar", "app.jar"]