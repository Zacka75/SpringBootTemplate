docker-compose build
docker-compose up
docker-compose down

docker exec -it Kafka1 /bin/sh
docker exec -it Kafka2 /bin/sh
/kafka/bin/kafka-topics.sh --create --topic users --bootstrap-server kafka1:9092 --partitions 1 --replication-factor 1
/kafka/bin/kafka-topics.sh --list --bootstrap-server kafka1:9092
/kafka/bin/kafka-topics.sh --create --topic users --bootstrap-server kafka2:9092 --partitions 1 --replication-factor 1
/kafka/bin/kafka-topics.sh --list --bootstrap-server kafka2:9092



docker build --no-cache .
docker run -p 9093:9092 -d 8a3abefe3cd6
docker logs 1cbd3c8ce42 --follow

