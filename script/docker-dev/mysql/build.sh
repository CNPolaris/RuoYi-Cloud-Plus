#/bin/bash
set -e

version=2.7.4

if [ "$(uname -m)" == "x86_64" ]; then
  arch=amd64
elif [ "$(uname -m)" == "aarch64" ]; then
  arch=arm64
else
  arch=amd64
fi

mkdir -p ./db/
cp ../../sql/*.sql ./db/
#cp ../../sql/ry-cloud.sql ./db/
#cp ../../sql/ry-config.sql ./db/
#cp ../../sql/ry-job.sql ./db/
#cp ../../sql/ry-seata.sql ./db/
#cp ../../sql/ry-workflow.sql ./db/
#cp ../../sql/ry-iot.sql ./db/

docker build -t polaris-mysql:${version} .
rm -rf ./db/

docker tag polaris-mysql:${version} docker.cnb.cool/polaris-tian/ruoyi-cloud-plus/cloud-plus-mysql:dev
# docker tag polaris-mysql:${version} docker.cnb.cool/polaris-tian/ruoyi-cloud-plus/cloud-plus-mysql:${version}-linux-${arch}
# docker tag polaris-mysql:${version} docker.cnb.cool/polaris-tian/ruoyi-cloud-plus/cloud-plus-mysql:latest-linux-${arch}
