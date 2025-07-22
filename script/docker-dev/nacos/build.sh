
#!/bin/bash
set -e
version=dev

docker build -t polaris-cloud-nacos:${version} .
docker tag polaris-cloud-nacos:${version} docker.cnb.cool/polaris-tian/ruoyi-cloud-plus/cloud-plus-nacos:${version}