FROM openjdk:21
COPY target/APISoldes-2.1.jar app.jar
ENTRYPOINT ["java", "-jar", "/app.jar"]