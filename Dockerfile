# Step 1: build the jar
FROM maven:3-eclipse-temurin-25 AS build
WORKDIR /app
COPY pom.xml .
COPY src ./src
RUN mvn -q package -DskipTests

# Step 2: run it on a smaller image that has only Java
FROM eclipse-temurin:25-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
USER 1000
CMD ["java", "-XX:MaxRAMPercentage=70", "-jar", "app.jar"]
