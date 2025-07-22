# 帮助文档地址: https://docs.cnb.cool/zh/vscode/quick-start.html
# 可以去 dockerhub 上: https://hub.docker.com/_/maven 找到需要的 maven 和 jdk 版本
FROM maven:3.8.5-openjdk-17

# 腾讯云软件源使用示例: https://cnb.cool/examples/mirrors/mirrors.cloud.tencent.com

# 以及按需安装其他软件
RUN apt-get update && apt-get install -y git locales

# 安装 code-server 和 vscode 常用插件
RUN curl -fsSL https://code-server.dev/install.sh | sh \
  && code-server --install-extension redhat.vscode-yaml \
  && code-server --install-extension tencent-cloud.coding-copilot \
  && code-server --install-extension vscjava.vscode-java-pack \
  && echo done


# 安装 ssh 服务，用于支持 VSCode 客户端通过 Remote-SSH 访问开发环境
RUN apt-get update && apt-get install -y wget unzip openssh-server

#RUN wget -qO- https://raw.githubusercontent.com/creationix/nvm/v0.33.11/install.sh | bash \
#  && /bin/sh /root/.bashrc \
#  && nvm install 18 \
#  && echo done

#RUN git clone https://cnb.cool/polaris-tian/polaris-cloud-ui.git \
#  && cd polaris-cloud-ui \
#  && npm install -g yarn \
#  && yarn --registry=https://registry.npmmirror.com

# 指定字符集支持命令行输入中文（根据需要选择字符集）
ENV LANG en_US.UTF-8
ENV LANGUAGE en_US.UTF-8