FROM ghcr.io/graalvm/jdk:21 AS build
MAINTAINER "Ramazan"
ENTRYPOINT ["java", "-jar","MidDemo-0.0.1-SNAPSHOT.jar"]