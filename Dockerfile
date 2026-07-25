From eclipse-temurin:21-jre

WORKDIR /app

# COPY target/string-boot-app-0.0.1-SNAPSHOT.jar /app/app.jar
COPY target/*.jar app.jar

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "app.jar"]