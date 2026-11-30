# Image de base légère avec Java 17 JRE (on n'a pas besoin du jdk complet complet)
FROM eclipse-temurin:17-jre-alpine

# Répertoire de travail dans le conteneur
WORKDIR /app

# On copie simplement le binaire exécutable généré par mvn package
COPY target/*.jar app.jar

# Port d'écoute par défaut de Spring Boot
EXPOSE 8080

# Commande de démarrage(pour lancer l'application)
ENTRYPOINT ["java", "-jar", "app.jar"]
