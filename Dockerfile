# ---------- 1) Build stage ----------
FROM maven:3.9.9-eclipse-temurin-17 AS build

WORKDIR /app

# Copy pom.xml first to leverage Docker layer caching
COPY pom.xml .
RUN mvn -q dependency:go-offline

# Copy the rest of the project
COPY src ./src

# Build the Spring Boot fat jar
RUN mvn -q clean package -DskipTests


# ---------- 2) Runtime stage ----------
FROM eclipse-temurin:17-jre

WORKDIR /app

# Copy jar produced in the build stage
COPY --from=build /app/target/*.jar app.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app.jar"]
