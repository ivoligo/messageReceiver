FROM eclipse-temurin:21-jdk-alpine
LABEL authors="ivoligo"
WORKDIR /app-receiver
COPY . .
RUN chmod +x ./gradlew
RUN ./gradlew build
EXPOSE 8081
ENTRYPOINT ["java"]
CMD ["-jar", "build/libs/MessageReceiver-0.0.1-SNAPSHOT.jar"]