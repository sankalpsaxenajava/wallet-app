FROM openjdk:17-jdk-slim

VOLUME /tmp
COPY target/wallet-app-1.0.0.jar app.jar

ENV JAVA_OPTS=""

ENTRYPOINT ["sh", "-c", "java $JAVA_OPTS -jar /app.jar"]