FROM mysql:8.0.42

# 系统时区
ARG TZ=Asia/Shanghai
# 设置时区
RUN ln -sf /usr/share/zoneinfo/${TZ} /etc/localtime && \
  echo '${TZ}' > /etc/timezone
# 复制配置
COPY ./conf/my.cnf /etc/mysql/conf.d/my.cnf

# 复制初始化脚本
COPY ./db/ry-cloud.sql /tmp
COPY ./db/ry-config.sql /tmp
COPY ./db/ry-job.sql /tmp
COPY ./db/ry-seata.sql /tmp
COPY ./db/ry-workflow.sql /tmp
COPY ./db/ry-iot.sql /tmp
COPY ./db/ry-cloud-update.sql /tmp
COPY ./db/ry-business_0.sql /tmp
COPY ./db/ry-business_1.sql /tmp

# 设置初始化脚本
RUN cat /tmp/ry-cloud.sql >> /tmp/init.sql && \
    cat /tmp/ry-config.sql >> /tmp/init.sql && \
    cat /tmp/ry-job.sql >> /tmp/init.sql && \
    cat /tmp/ry-seata.sql >> /tmp/init.sql && \
    cat /tmp/ry-workflow.sql >> /tmp/init.sql && \
    cat /tmp/ry-iot.sql >> /tmp/init.sql && \
    cat /tmp/ry-cloud-update.sql >> /tmp/init.sql && \
    cat /tmp/ry-business_0.sql >> /tmp/init.sql && \
    cat /tmp/ry-business_1.sql >> /tmp/init.sql && \
    cp /tmp/init.sql /docker-entrypoint-initdb.d
