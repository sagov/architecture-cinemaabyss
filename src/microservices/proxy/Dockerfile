FROM eclipse-temurin:21-jre-alpine

# Устанавливаем рабочую директорию
WORKDIR /app

# Копируем JAR файл
COPY artifacts/cinemaabus-0.0.1-SNAPSHOT.jar app.jar

# Открываем порт
EXPOSE 8000

# Запускаем приложение
ENTRYPOINT ["java", "-jar", "app.jar"]