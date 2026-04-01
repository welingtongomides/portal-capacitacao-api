FROM registry.access.redhat.com/ubi9/openjdk-17:1.18-1 AS build

USER 0
WORKDIR /opt/app-root/src

COPY pom.xml .
COPY src/ ./src

RUN mkdir -p /opt/app-root/src/target/classes && chmod -R 775 /opt/app-root/src/target
RUN mvn package

RUN chmod 755 /opt/app-root/src/target/*.jar
RUN rm -rf /root/.m2/repository /opt/app-root/src/target/tmp

FROM registry.access.redhat.com/ubi9/openjdk-17:1.18-1 AS package

WORKDIR /deployments

ENV LANG='en_US.UTF-8' LANGUAGE='en_US:en'

COPY --from=build /opt/app-root/src/target/*.jar app.jar

USER 1001

EXPOSE 8080

CMD ["java", "-jar", "/deployments/app.jar"]

