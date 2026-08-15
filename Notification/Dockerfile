FROM eclipse-temurin:21-jdk
WORKDIR /app
ADD target/notificationjar.jar app.jar
ENTRYPOINT [ "java","-jar","app.jar" ]