#!/bin/sh

# SCRIPT DI AVVIO RITARDATO

echo 'Sleep 20 secondi'
/bin/sleep 20

echo 'Avvio Template'
#java -jar Template-1.0.0-docker.jar --spring.profiles.active=docker
java -jar Template-1.0.0-docker.jar
