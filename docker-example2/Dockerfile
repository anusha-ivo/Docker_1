from eclipse-temurin:17-jdk
workdir /app
copy target/docker-example2-0.0.1-SNAPSHOT.jar app.jar
expose 8080
entrypoint ["java","-jar","app.jar"]