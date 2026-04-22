FROM mosipid/openjdk-21-jre:21.0.4

WORKDIR /app

COPY target/basics-0.0.1-SNAPSHOT.jar app_new.jar

EXPOSE 8080

ENTRYPOINT ["java", "-jar", "app_new.jar"]