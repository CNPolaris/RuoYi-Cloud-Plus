
#!/bin/bash
set -e
version=3.13.3

docker build -t polaris-cloud-rabbitmq:${version} .
docker tag polaris-cloud-rabbitmq:${version} docker.cnb.cool/polaris-tian/ruoyi-cloud-plus/cloud-plus-rabbitmq:${version}
