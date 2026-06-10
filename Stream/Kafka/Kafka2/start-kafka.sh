#!/bin/bash -e

exec "/kafka/bin/kafka-server-start.sh" "/kafka/config/server.properties"

#exec "/kafka/bin/kafka-topics.sh --create --topic users --bootstrap-server kafka:9092 --partitions 1 --replication-factor 1"
