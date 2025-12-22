FROM eclipse-temurin:11-jre-jammy
 
WORKDIR /app
 
COPY target/gestionProf-0.0.1-SNAPSHOT.jar app.jar
 
EXPOSE 8082
 
ENTRYPOINT ["java", "-jar", "app.jar"]