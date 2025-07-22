FROM mysql:8.0.42

# 系统时区
ARG TZ=Asia/Shanghai
# 设置时区
RUN ln -sf /usr/share/zoneinfo/${TZ} /etc/localtime && \
  echo '${TZ}' > /etc/timezone
# 复制配置
COPY ./conf/my.cnf /etc/mysql/conf.d/my.cnf

# 复制初始化脚本
COPY ./db/privileges.sql /tmp
COPY ./db/ry-cloud.sql /tmp
COPY ./db/ry-config.sql /tmp
COPY ./db/ry-job.sql /tmp
COPY ./db/ry-seata.sql /tmp
COPY ./db/ry-workflow.sql /tmp

# 设置初始化脚本
RUN cat /tmp/privileges.sql >> /tmp/init.sql && \
    cat /tmp/ry-cloud.sql >> /tmp/init.sql && \
    cat /tmp/ry-config.sql >> /tmp/init.sql && \
    cat /tmp/ry-job.sql >> /tmp/init.sql && \
    cat /tmp/ry-seata.sql >> /tmp/init.sql && \
    cat /tmp/ry-workflow.sql >> /tmp/init.sql && \
    cp /tmp/init.sql /docker-entrypoint-initdb.d