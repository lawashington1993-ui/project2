FROM eclipse-temurin:25-jre-alpine
WORKDIR /app
COPY target/patient-service-1.0.0-SNAPSHOT.jar app.jar
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "/app/app.jar"]
