FROM MAVEN:3.9.6-eclipse-temurin-21 AS buil
COPY. .
RUN mvn clean package -DskipTests
FROM eclipse-temurin:21-jdk-alpine
COPY --from=build/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT["java","app.jar"]
