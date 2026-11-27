# ---------- Etapa 1: compilar con Maven ----------
FROM maven:3.9.11-eclipse-temurin-25 AS build
WORKDIR /src
COPY . .
RUN mvn -B -DskipTests package

# ---------- Etapa 2: ejecutar solo el .jar ----------
FROM eclipse-temurin:25-jre-noble
WORKDIR /app
COPY --from=build /src/target/*.jar /app/app.jar
USER 10001:10001
EXPOSE 8081
ENTRYPOINT ["java", "-jar", "/app/app.jar"]