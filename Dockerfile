FROM ubuntu:latest
LABEL authors="dnexu"

ENTRYPOINT ["top", "-b"]

FROM node:22 AS frontend
WORKDIR /frontend
COPY frontend/package*.json ./
RUN npm ci
COPY frontend/ .
RUN npm run build

FROM maven:3.9-eclipse-temurin-24 AS backend
WORKDIR /app
COPY pom.xml .
COPY src ./src
COPY --from=frontend /frontend/dist ./src/main/resources/static
RUN mvn clean package -DskipTests

FROM eclipse-temurin:24-jre
WORKDIR /app
COPY --from=backend /app/target/WorkoutPlan-1.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]