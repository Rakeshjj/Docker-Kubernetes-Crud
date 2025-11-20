FROM eclipse-temurin:17-jdk-jammy
COPY target/Docker.jar .

EXPOSE 8080

ENTRYPOINT ["java", "-jar" ,"/Docker.jar"]