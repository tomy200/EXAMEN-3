# 1. Usamos una imagen base de Java 17
FROM eclipse-temurin:21-jdk-alpine

# 2. Información del autor
LABEL maintainer="TuNombre"

# 3. Definimos el puerto que expone este contenedor (Tu ms-canchas usa el 8083)
EXPOSE 8083

# 4. Copiamos el archivo .jar que genera Spring Boot al contenedor
ARG JAR_FILE=target/*.jar
COPY ${JAR_FILE} app.jar

# 5. El comando que se ejecutará cuando el contenedor se encienda
ENTRYPOINT ["java", "-jar", "/app.jar"]