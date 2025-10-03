FROM openjdk:18-jdk
LABEL authors="syed-javith"
ADD target/rsj-cloud-server.jar rsj-cloud-server.jar
ENTRYPOINT ["java", "-jar", "rsj-cloud-server.jar"]