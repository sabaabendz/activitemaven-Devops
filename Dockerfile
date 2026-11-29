# Image de base légère avec Java 17 JRE
FROM eclipse-temurin:17-jre-alpine

# Répertoire de travail dans le conteneur
WORKDIR /app

# Copie du fichier JAR généré lors du packaging Maven
COPY target/*.jar app.jar

# Port d'écoute par défaut de Spring Boot
EXPOSE 8080

# Commande de démarrage
ENTRYPOINT ["java", "-jar", "app.jar"]
