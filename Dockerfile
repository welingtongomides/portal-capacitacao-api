# Imagem base.
FROM openjdk:22-jdk-slim-buster

# Atualizando e instalando programas utilitários e
# criação do usuário que vai executar a aplicação.
# P.s.: Sempre evitar executar a aplicação como "root".
RUN apt-get update && \
    apt-get install --no-install-recommends --yes \
      vim \
      jq \
      curl \
      tzdata \
      telnet \
      htop \
      procps \
      zip \
      unzip \
      busybox && \
    apt-get autoremove --yes && \
    rm -rf /var/lib/apt/lists/* && \
    printf "password\npassword" | adduser java

# Variáveis de ambiente.
ENV TZ="America/Sao_Paulo"
ENV LOG_PATH="/home/java/logs"
ENV LOG_FILE="${LOG_PATH}/tarea-kube-sample.log"
ENV APP_DEPLOY_PACKAGE="build/libs/portal-capacitacao-api.jar"
ENV APP_PACKAGE="/home/java/app.jar"

# A partir deste ponto o usuário "java" vai "executar""
# os comandos.
USER java
WORKDIR /home/java

# Alias para facilitar a depuração do Pod/Container.
RUN echo '\n\n# outros comandos' >> ~/.bashrc && \
    echo 'export LOG_FILE="$LOG_FILE"' >> ~/.bashrc && \
    echo 'alias grep="grep --color=auto"' >> ~/.bashrc && \
    echo 'alias ll="ls -alFh --color=auto"' >> ~/.bashrc && \
    echo 'alias applogs="tail -F $LOG_FILE"' >> ~/.bashrc && \
    echo 'export PS1="\[\033[01;32m\][\h] \[\033[01;34m\]\W\[\033[00m\] \$ "' >> ~/.bashrc

# Copiando o pacote de deploy para a aplicação.
COPY $APP_DEPLOY_PACKAGE $APP_PACKAGE

# Descompacta a aplicação para permitir
# o uso, de forma eficiente, do Oracle JDK.
RUN cd /home/java && \
  mkdir /home/java/logs && \
  java -Djarmode=tools -jar app.jar extract && \
  rm app.jar

# Porta da aplicação.
EXPOSE 8080

# Comando para iniciar a aplicação.
CMD [ "java", "-XX:+UseStringDeduplication", "-XX:+HeapDumpOnOutOfMemoryError", "-Duser.timezone=America/Sao_Paulo", "-Djava.security.egd=file:/dev/./urandom", "-jar", "/home/java/app/app.jar" ]

#
# < EOF
#