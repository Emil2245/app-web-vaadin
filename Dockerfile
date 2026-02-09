# Stage 1: Build
# 
FROM gradle:8.7-jdk21 AS build
WORKDIR /app
COPY . .
# Vaadin requires Node.js for frontend build
RUN apt-get update && apt-get install -y nodejs npm

RUN gradle clean bootJar -Pvaadin.productionMode --no-daemon

# Stage 2: Run
FROM eclipse-temurin:21-jre-alpine
WORKDIR /app
COPY --from=build /app/build/libs/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
