FROM openjdk:25-ea-slim

COPY . /app

WORKDIR /app

COPY target/*.jar app.jar

EXPOSE 8089

CMD ["java", "-jar", "app.jar"]