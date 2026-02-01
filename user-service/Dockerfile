FROM openjdk:25-ea-slim

WORKDIR /app

COPY target/*.jar app.jar

EXPOSE 8095

CMD ["java", "-jar", "app.jar"]