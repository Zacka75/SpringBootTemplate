#!/bin/bash
#

set -e
  
host="$1"
port="$2"
app="$3"
shift

echo $host
echo $port
echo $app

#while ! nc -z rabbitmq 5672; do sleep 3; done
#while ! nc -z $host $port; do sleep 3; done
  
#until PGPASSWORD=$POSTGRES_PASSWORD psql -h "$host" -U "postgres" -c '\q'; do
until nc -z $host $port; do
  >&2 echo "ConfigurationServer is unavailable - sleeping"
  sleep 1
done
  
>&2 echo "ConfigurationServer is up - executing command"

#exec "$@" -> /mnt/wait-for-process.sh: exec: line 23: 8888: not found
# run the command
#exec $cmd
exec java -jar $app
