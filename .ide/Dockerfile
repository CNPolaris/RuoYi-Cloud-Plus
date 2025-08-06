# 帮助文档地址: https://docs.cnb.cool/zh/vscode/quick-start.html
# 可以去 dockerhub 上: https://hub.docker.com/_/maven 找到需要的 maven 和 jdk 版本
FROM ubuntu:22.04

# 腾讯云软件源使用示例: https://cnb.cool/examples/mirrors/mirrors.cloud.tencent.com

# 以及按需安装其他软件
RUN apt-get update && apt-get install -y git openjdk-17-jdk wget maven locales curl python3 python3-pip && locale-gen zh_CN.UTF-8

# 备份原始 Maven 配置
RUN mv /etc/maven/settings.xml /etc/maven/settings.xml.bak

# 配置腾讯云镜像源
COPY settings.xml /etc/maven/settings.xml
#RUN sed -i '/<mirrors>/a \
#    <mirror>\
#        <id>tencent-central</id>\
#        <name>Tencent Maven Mirror</name>\
#        <url>https://mirrors.cloud.tencent.com/nexus/repository/maven-public/</url>\
#        <mirrorOf>central</mirrorOf>\
#    </mirror>' /etc/maven/settings.xml

# 安装 ssh 服务，用于支持 VSCode 客户端通过 Remote-SSH 访问开发环境
RUN apt-get update && apt-get install -y wget unzip openssh-server

# 创建 /ide_cnb 目录，用于安装 IDE，注意安装路径必须是这个，便于自动识别环境中支持哪些 ide
RUN mkdir -p /ide_cnb
RUN wget https://download.jetbrains.com/idea/ideaIU-2025.1.3.tar.gz
RUN tar -zxvf ideaIU-2025.1.3.tar.gz -C /ide_cnb

# 安装 code-server 和 vscode 常用插件
RUN curl -fsSL https://code-server.dev/install.sh | sh \
  && code-server --install-extension cnbcool.cnb-welcome \
  && code-server --install-extension redhat.vscode-yaml \
  && code-server --install-extension orta.vscode-jest \
  && code-server --install-extension dbaeumer.vscode-eslint \
  && code-server --install-extension waderyan.gitblame \
  && code-server --install-extension mhutchie.git-graph \
  && code-server --install-extension donjayamanne.githistory

# 指定字符集支持命令行输入中文（根据需要选择字符集）
ENV LANG zh_CN.UTF-8
ENV LANGUAGE zh_CN:zh
ENV LC_ALL zh_CN.UTF-8

RUN apt-get clean && rm -rf /var/lib/apt/lists/*
