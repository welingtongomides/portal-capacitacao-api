FROM registry.access.redhat.com/ubi9/openjdk-17:1.18-1 AS build

USER 0 

WORKDIR /opt/app-root/src

COPY pom.xml .
COPY src/ ./src

RUN mkdir -p /opt/app-root/src/target/classes && chmod -R 777 /opt/app-root/src/target
#RUN mvn package --quiet
RUN mvn package

RUN rm -rf /root/.m2/repository /opt/app-root/src/target/tmp

FROM registry.access.redhat.com/ubi9/openjdk-17:1.18-1 AS package

USER 0

WORKDIR /deployments

ENV LANG='en_US.UTF-8' LANGUAGE='en_US:en'

COPY --from=build /opt/app-root/src/target/*.jar /deployments/
USER 1001

EXPOSE 8080
