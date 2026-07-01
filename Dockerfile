FROM eclipse-temurin:17-jre
LABEL maintainer="devops@example.com"
WORKDIR /app
COPY target/mon-blog-1.0.0.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
