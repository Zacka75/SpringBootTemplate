#FROM openjdk:8-jre-alpine AS BUILD
FROM adoptopenjdk/openjdk8:alpine-slim AS BUILD

MAINTAINER Andrea

ADD target/SecurityServer-1.0.0.jar SecurityServer-1.0.0.jar-docker.jar

EXPOSE 8081

ENTRYPOINT ["java", "-jar", "SecurityServer-1.0.0.jar-docker.jar", "--spring.profiles.active=docker"]
#ENTRYPOINT ["java", "-jar", "SecurityServer-1.0.0.jar-docker.jar", "--spring.config.additional-location=/settings/"]
