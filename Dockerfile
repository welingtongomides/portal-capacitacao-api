#FROM registry.access.redhat.com/ubi9/openjdk-17 AS build
#FROM registry.access.redhat.com/ubi9/openjdk-17:1.18-1 AS build
FROM registry.access.redhat.com/ubi9/openjdk-17:1.18-1 AS build

WORKDIR /build

COPY pom.xml .
COPY src/ ./src

RUN mvn package --quiet

RUN rm -rf /root/.m2/repository /build/target/tmp

FROM registry.access.redhat.com/ubi9/openjdk-17:1.18-1 AS package

ENV LANG='en_US.UTF-8' LANGUAGE='en_US:en'

COPY --from=build /build/target/*.jar /deployments/

EXPOSE 8080

ENV JAVA_APP_JAR="/deployments/portal-capacitacao-api-1.0.0.jar"
