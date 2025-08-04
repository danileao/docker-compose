# Etapa 1: Build com maven

FROM maven:3.9.2-eclipse-temurin-17 AS build
WORKDIR  /app

COPY pom.xml .
RUN mvn dependency:go-offline

COPY src ./src/
RUN mvn clean package -DskipTests

# Etapa 2: Imagem leve com Java
FROM openjdk:17-jdk-slim
WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT [ "java", "-jar", "app.jar" ]
