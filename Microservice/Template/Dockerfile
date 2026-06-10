ARG BASE_IMAGE

#FROM openjdk:8-jre-alpine AS BUILD
FROM adoptopenjdk/openjdk8:alpine-slim AS BUILD
#FROM openjdk:8-jdk-alpine
#FROM java:java8
#FROM busybox
#FROM maven AS BUILD  #oppure RELEASE
#FROM ${BASE_IMAGE} AS build

MAINTAINER Andrea

VOLUME /tmp

#The project JAR file is added to the container as app.jar and then #executed in the ENTRYPOINT
ADD target/Template-1.0.0.jar Template-1.0.0-docker.jar
#ADD target/Template-0.0.1-SNAPSHOT.jar target/app.jar
#ARG JAR_FILE

#RUN command to “touch” the jar file so that it has a file #modification time
#RUN bash -c ‘touch /app.jar’
#RUN echo hello > /hello
#RUN echo world >> /hello
#RUN touch remove_me /remove_me
#RUN rm /remove_me
#RUN apk add --no-cache python g++ make
#RUN yarn install --production
#RUN apt-get update && apt-get install -y curl

#ENV HELLO=world
#ENV SPRING_PROFILES_ACTIVE=test-prod

#WORKDIR /app

#COPY target/Template-0.0.1-SNAPSHOT.jar target/Template-0.0.1-SNAPSHOT.jar
#COPY target/lib target/lib

#on which port our application is listing
EXPOSE 8080 80

#RITARDO DI 5 SECONDI PER PERMETTERE AGLI ALTRI THREAD PRIORITARI DI AVVIARSI PRIMA
#CMD ["/bin/sleep 5000"] 
COPY sleep.sh /usr/bin
ADD sleep.sh /usr/bin
RUN chmod +x  /usr/bin/sleep.sh
#CMD ["/usr/bin/sleep.sh"]
#RUN "/usr/bin/sleep.sh"

#USER nonroot:nonroot

#HEALTHCHECK CMD curl --fail http://localhost:80

# To reduce Tomcat startup time we added a system property pointing # to “/dev/urandom” as a source of entropy.
#ENTRYPOINT ["java", "-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=8002", "-jar", "consumer-docker.jar"]
#ENTRYPOINT ["java", "-jar", "code-couple-docker.jar"]
#ENTRYPOINT ["java","-Djava.security.egd=file:/dev/./urandom" ,"-jar","target/SSM_Voucher-1.0.0.jar"]
#ENTRYPOINT ["java", "-jar", "Template-1.0.0-docker.jar", "--spring.profiles.active=docker"]
ENTRYPOINT ["java", "-jar", "Template-1.0.0-docker.jar"]
#ENTRYPOINT ["java", "-jar", "Template-1.0.0-docker.jar", "--spring.profiles.active=docker,mysql,jpa,configuration,eureka,discovery"]
#ENTRYPOINT ["java", "-jar", "Template-1.0.0-docker.jar", "--spring.config.additional-location=/settings/"]
#Check that the value '/settings/' is correct, or prefix it with 'optional:'
#ENTRYPOINT ["/usr/bin/sleep.sh"]


# COMANDI
# sudo docker build -t template .
# sudo docker run -p 8080:8080 -v logs:/home/<user>/logs template
# sudo docker image ls
# sudo docker image rm template
# sudo docker system prune -a
# sudo docker exec -it a9785574558d pwd
# sudo docker exec -ti a9785574558d bash


# IN CASI DI COMPILAZIONE E RELEASE

## Build stage 
#FROM ${BASE_IMAGE} AS build
#WORKDIR /app
#COPY pom_cloud.xml /app/pom_cloud.xml
#COPY src /app/src
#RUN mvn -X -e --debug clean package -f pom_cloud.xml
#RUN mvn clean package -f pom_cloud.xml

## Package stage
#FROM openjdk:11-jre-slim AS DEPLOY
#WORKDIR /home/<user>/jar
#ARG TARGET=/app/target
#COPY --from=build ${TARGET}/template.jar Template-1.0.0-docker.jar
#VOLUME /home/<user>/logs
