FROM openjdk:27-ea-oracle
WORKDIR /app
ADD target/consumer-0.0.1-SNAPSHOT.jar consumer-0.0.1-SNAPSHOT.jar
ENTRYPOINT ["java","-jar","consumer-0.0.1-SNAPSHOT.jar"] 