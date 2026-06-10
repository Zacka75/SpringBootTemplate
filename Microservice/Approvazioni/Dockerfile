FROM adoptopenjdk/openjdk8:alpine-slim AS BUILD

MAINTAINER Andrea

ADD target/Approvazioni-1.0.0.jar approvazioni-docker.jar

#on which port our application is listing
EXPOSE 8193

ENTRYPOINT ["java", "-jar", "approvazioni-docker.jar"]
