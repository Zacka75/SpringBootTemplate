#FROM openjdk:8-jre-alpine AS BUILD
FROM adoptopenjdk/openjdk8:alpine-slim AS BUILD

MAINTAINER Andrea

VOLUME /tmp

#The project JAR file is added to the container as app.jar and then #executed in the ENTRYPOINT
ADD target/APIGateway-1.0.0.jar APIGateway-1.0.0-docker.jar

#ARG JAR_FILE

#RUN command to “touch” the jar file so that it has a file #modification time
#RUN bash -c ‘touch /app.jar’
#RUN echo hello > /hello
#RUN echo world >> /hello
#RUN touch remove_me /remove_me
#RUN rm /remove_me
#RUN apk add --no-cache python g++ make
#RUN yarn install --production

#ENV HELLO=world

#WORKDIR /app

#on which port our application is listing
EXPOSE 8080

#CMD ["node", "src/index.js"]

# To reduce Tomcat startup time we added a system property pointing # to “/dev/urandom” as a source of entropy.
ENTRYPOINT ["java", "-jar", "APIGateway-1.0.0-docker.jar", "--spring.profiles.active=docker"]
#ENTRYPOINT ["java", "-jar", "APIGateway-1.0.0-docker.jar", "--spring.config.additional-location=/settings/"]
