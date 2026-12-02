FROM eclipse-temurin:26-jre
WORKDIR /app

# Create non-root user
RUN groupadd --system spring && useradd --system --gid spring spring
USER spring:spring

COPY target/*.jar app.jar

EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]