#FROM openjdk:8-jre-alpine
#FROM openjdk:8-jdk-alpine
#FROM java:java8
#FROM busybox
#FROM maven AS BUILD  #oppure RELEASE
#FROM bitnami/kafka:latest
#FROM wurstmeister/kafka:latest
#FROM openjdk:11.0.10-jre-buster
FROM docker.elastic.co/elasticsearch/elasticsearch:7.15.2
#FROM ubuntu:20.10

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
#bootstrap check failure [2] of [2]: the default discovery settings are unsuitable for production use; at least one of [discovery.seed_hosts, discovery.seed_providers, cluster.initial_master_nodes] must be configured
#ENV discovery.type=single-node

#RUN  mkdir /tmp/kafka && \
#    curl "https://archive.apache.org/dist/kafka/${KAFKA_VERSION}/kafka_${SCALA_VERSION}-${KAFKA_VERSION}.tgz" \
#    -o /tmp/kafka/kafka.tgz && \
#    mkdir /kafka && cd /kafka && \
#    mkdir /media/D/workspaceJ2EE/Spring/SpringBootTemplate/Stream/Kafka/kafka && cd /media/D/workspaceJ2EE/Spring/SpringBootTemplate/Stream/Kafka/kafka && \
#    tar -xvzf /tmp/kafka/kafka.tgz --strip 1

#RUN apt-get update
#RUN apt-get install -y python-software-properties software-properties-common
#RUN apt-get install -y software-properties-common
#RUN echo oracle-java8-installer shared/accepted-oracle-license-v1-1 select true | debconf-set-selections
#RUN add-apt-repository -y ppa:webupd8team/java
#RUN apt-get update
#RUN apt-get install -y oracle-java8-installer

WORKDIR /opt

#RUN mkdir /opt/ElasticSearch

#RUN useradd -d /home/esuser -m esuser

#RUN \
# wget https://download.elasticsearch.org/elasticsearch/release/org/elasticsearch/distribution/tar/elasticsearch/2.1.1/elasticsearch-2.1.1.tar.gz && \
# tar xvzf elasticsearch-2.1.1.tar.gz && \
# rm -f elasticsearch-2.1.1.tar.gz && \
# chown -R esuser:esuser elasticsearch-2.1.1

# elasticsearch.yml and Dockerfile are on same location
ADD elasticsearch.yml /opt/elasticsearch-2.1.1/config/elasticsearch.yml

#ENTRYPOINT /opt/elasticsearch-2.1.1/bin/elasticsearch

#WORKDIR /app

#COPY target/Template-0.0.1-SNAPSHOT.jar target/Template-0.0.1-SNAPSHOT.jar
#COPY target/lib target/lib
#COPY start-kafka.sh  /usr/bin
#COPY server.properties /kafka/config/
#COPY --chown=elasticsearch:elasticsearch elasticsearch.yml /usr/share/elasticsearch/config/

#RUN chmod +x  /usr/bin/start-kafka.sh

RUN echo "vm.max_map_count=262144" >> /etc/sysctl.conf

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
