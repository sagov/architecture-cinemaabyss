FROM eclipse-temurin:21-jre-alpine

# Устанавливаем рабочую директорию
WORKDIR /app

# Копируем JAR файл
COPY artifacts/cinemaabus-event-0.0.1-SNAPSHOT.jar app.jar

# Открываем порт
EXPOSE 8082

# Запускаем приложение
ENTRYPOINT ["java", "-jar", "app.jar"]