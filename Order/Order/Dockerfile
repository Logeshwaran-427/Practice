FROM eclipse-temurin:21-jdk
WORKDIR /app
ADD target/Ordersjar.jar app.jar

ENV SPRING_H2_CONSOLE_ENABLED=true

ENV SPRING_H2_CONSOLE_SETTINGS_WEB_ALLOW_OTHERS=true
ENTRYPOINT [ "java","-jar", "app.jar"]