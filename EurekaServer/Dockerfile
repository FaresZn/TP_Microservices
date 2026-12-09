# ---------- Étape 1 : compilation avec Maven ----------
FROM maven:3.9-eclipse-temurin-21 AS build
WORKDIR /app
# On copie d'abord le pom seul : Docker met les dépendances en cache
COPY pom.xml .
RUN mvn -q dependency:go-offline
# Puis le code source, et on fabrique le .jar (sans lancer les tests)
COPY src ./src
RUN mvn -q clean package -DskipTests

# ---------- Étape 2 : image finale, légère (JRE seulement) ----------
FROM eclipse-temurin:21-jre
WORKDIR /app
COPY --from=build /app/target/*.jar app.jar
EXPOSE 8761
ENTRYPOINT ["java", "-jar", "app.jar"]
