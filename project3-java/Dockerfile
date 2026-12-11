FROM eclipse-temurin:17-jdk

WORKDIR /app

RUN apt-get update && apt-get install -y --no-install-recommends curl \
    && curl -sSL -o /opt/mysql-connector-j.jar https://repo1.maven.org/maven2/com/mysql/mysql-connector-j/8.4.0/mysql-connector-j-8.4.0.jar \
    && apt-get purge -y curl && apt-get autoremove -y && rm -rf /var/lib/apt/lists/*

EXPOSE 8080

CMD ["sh", "-c", "javac -cp /opt/mysql-connector-j.jar Main.java && java -cp .:/opt/mysql-connector-j.jar Main"]