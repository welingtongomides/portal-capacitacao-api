# Build stage com Maven
FROM maven:3.9-eclipse-temurin-17 AS build

USER 0
RUN apt-get update && \
    apt-get install -y --no-install-recommends findutils && \
    rm -rf /var/lib/apt/lists/*

WORKDIR /build
COPY pom.xml .
RUN mvn -B dependency:go-offline
COPY src/ ./src
RUN mvn -B -DskipTests package

# Runtime stage com JRE leve
FROM eclipse-temurin:17-jre
WORKDIR /deployments
COPY --from=build /build/target/*.jar /deployments/app.jar
EXPOSE 8080
CMD ["java", "-jar", "/deployments/app.jar"]
