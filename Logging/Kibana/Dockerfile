#FROM openjdk:8-jre-alpine
#FROM openjdk:8-jdk-alpine
#FROM java:java8
#FROM busybox
#FROM maven AS BUILD  #oppure RELEASE
#FROM bitnami/kafka:latest
#FROM wurstmeister/kafka:latest
#FROM openjdk:11.0.10-jre-buster
FROM docker.elastic.co/kibana/kibana:7.15.2

MAINTAINER Andrea

#VOLUME /tmp

#The project JAR file is added to the container as app.jar and then #executed in the ENTRYPOINT
#ADD target/Template-0.0.1-SNAPSHOT.jar Template-0.0.1-docker.jar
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
#RUN /opt/bitnami/kafka/bin/kafka-topics.sh --create --topic users --bootstrap-server 127.0.0.1:9092 --partitions 1 --replication-factor 1
#RUN /opt/kafka/bin/kafka-topics.sh --create --topic users --bootstrap-server 127.0.0.1:9092 --partitions 1 --replication-factor 1
#RUN apt-get update && apt-get install -y curl

#ENV HELLO=world
#ENV KAFKA_VERSION 2.7.0
#ENV SCALA_VERSION 2.13

#RUN  mkdir /tmp/kafka && \
#    curl "https://archive.apache.org/dist/kafka/${KAFKA_VERSION}/kafka_${SCALA_VERSION}-${KAFKA_VERSION}.tgz" \
#    -o /tmp/kafka/kafka.tgz && \
#    mkdir /kafka && cd /kafka && \
#    mkdir /media/D/workspaceJ2EE/Spring/SpringBootTemplate/Stream/Kafka/kafka && cd /media/D/workspaceJ2EE/Spring/SpringBootTemplate/Stream/Kafka/kafka && \
#    tar -xvzf /tmp/kafka/kafka.tgz --strip 1

#WORKDIR /app

#COPY target/Template-0.0.1-SNAPSHOT.jar target/Template-0.0.1-SNAPSHOT.jar
#COPY target/lib target/lib
#COPY start-kafka.sh  /usr/bin
#COPY server.properties /kafka/config/
#ADD kibana.yml kibana-4.3.1-linux-x64/config/kibana.yml

#RUN chmod +x  /usr/bin/start-kafka.sh

#on which port our application is listing
#EXPOSE 8080

#CMD ["node", "src/index.js"]
#CMD ["/opt/bitnami/kafka/bin/kafka-topics.sh --create --topic users --bootstrap-server kafka:9092 --partitions 1 --replication-factor 1"]
#CMD ["/opt/kafka/bin/kafka-topics.sh --create --topic users --bootstrap-server kafka:9092 --partitions 1 --replication-factor 1"]
#CMD ["start-kafka.sh"]

#USER nonroot:nonroot

# To reduce Tomcat startup time we added a system property pointing # to “/dev/urandom” as a source of entropy.
#ENTRYPOINT ["java", "-agentlib:jdwp=transport=dt_socket,server=y,suspend=n,address=8002", "-jar", "consumer-docker.jar"]
#ENTRYPOINT ["java", "-jar", "code-couple-docker.jar"]
#ENTRYPOINT ["java","-Djava.security.egd=file:/dev/./urandom" ,"-jar","target/SSM_Voucher-1.0.0.jar"]
#ENTRYPOINT ["java", "-jar", "Template-0.0.1-docker.jar"]
#ENTRYPOINT ["/opt/bitnami/kafka/bin/kafka-topics.sh --create --topic users --bootstrap-server kafka:9092 --partitions 1 --replication-factor 1"]
#ENTRYPOINT ["/kafka/bin/kafka-topics.sh --create --topic users --bootstrap-server kafka:9092 --partitions 1 --replication-factor 1"]
