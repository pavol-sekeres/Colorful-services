FROM eclipse-temurin:25-jre
ARG MODULE_NAME=colorful-server
ARG APP_PORT=8080
EXPOSE ${APP_PORT}
WORKDIR /app
COPY ${MODULE_NAME}/target/${MODULE_NAME}-1.0-SNAPSHOT.jar app.jar
ENTRYPOINT ["java", "-jar", "/app/app.jar"]