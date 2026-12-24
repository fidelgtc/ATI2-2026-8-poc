FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY build/libs/lab2springboot-0.0.1-SNAPSHOT.jar app.jar
ENV HOLA_MENSAJE="¡Hola mundo, ahora desde Docker Fidel Toro!"
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
