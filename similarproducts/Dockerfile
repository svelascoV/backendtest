# Use a builder image
FROM maven:3.9.6-eclipse-temurin-21 as build

# Copy source code
WORKDIR /app
COPY . .

RUN mvn clean package -DskipTests

FROM eclipse-temurin:21-jre-alpine

WORKDIR /app

COPY --from=build /app/target/*.jar app.jar

EXPOSE 5000

# Run the Spring Boot app
ENTRYPOINT ["java", "-jar", "app.jar"]
