# -----------------------------
# STAGE 1 — BUILD
# -----------------------------
FROM eclipse-temurin:21-jdk AS build
WORKDIR /app

COPY mvnw mvnw.cmd pom.xml ./
COPY .mvn .mvn
RUN chmod +x mvnw && ./mvnw -q -V -e -DskipTests dependency:go-offline || true
COPY src src
RUN ./mvnw -q -DskipTests package

# -----------------------------
# STAGE 2 — RUNTIME
# -----------------------------
# Etapa final usando JRE 21
FROM eclipse-temurin:21-jre
WORKDIR /app

ENV SPRING_PROFILES_ACTIVE=dev

COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java","-XX:MaxRAMPercentage=75.0","-jar","/app/app.jar"]
