#!/bin/bash
set -e

mkdir -p ./vol/mysql/data
chmod -R 777 ./vol/mysql/data

mkdir -p ./vol/redis/data
chmod -R 777 ./vol/redis/data

mkdir -p ./vol/kafka/data
chmod -R 777 ./vol/kafka/data

mkdir -p ./vol/rabbitmq/data
mkdir -p ./vol/rabbitmq/log
chmod -R 777 ./vol/rabbitmq/data
chmod -R 777 ./vol/rabbitmq/log

mkdir -p ./vol/minio/config
mkdir -p ./vol/minio/data
chmod -R 777 ./vol/minio/config
chmod -R 777 ./vol/minio/data

mkdir -p ./vol/grafana
chmod -R 777 ./vol/grafana

mkdir -p ./vol/emqx/data
mkdir -p ./vol/emqx/log
chmod -R 777 ./vol/emqx/data
chmod -R 777 ./vol/emqx/log

mkdir -p ./vol/taos/dnode/data
chmod -R 777 ./vol/taos/dnode/data

docker compose up
