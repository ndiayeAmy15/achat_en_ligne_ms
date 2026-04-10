# 1. Prend une image Java 17 légère comme base
FROM amazoncorretto:17-alpine

VOLUME /tmp
# 2. Définit le dossier de travail dans le conteneur
WORKDIR /app

# 3. Copie votre .jar (produit par Maven) dans le conteneur
COPY target/achat-en-ligne-ms-0.0.1-SNAPSHOT.jar achat_en_ligne.jar

# 4. Indique que l'application écoute sur le port 8080
EXPOSE 8084

# 5. Commande lancée au démarrage du conteneur
ENTRYPOINT ["java", "-jar", "achat_en_ligne.jar"]