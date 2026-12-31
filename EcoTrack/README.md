# EcoTrack — Smart Waste Management
Mini-projet EPI-Polytec, 5ème GL, 2026/2027.

## Contenu
Backend organisé en quatre services (Waste, Collection, Treatment, Notification), infrastructure PostgreSQL/RabbitMQ/Keycloak, interface React de démonstration, collection Postman et rapport technique.

## Prérequis
JDK 21, Maven, Docker Desktop, Node.js 20+.

## Infrastructure
Depuis `infrastructure/` : `docker compose up -d`.
PostgreSQL : 5432 ; RabbitMQ : 5672 / console 15672 ; Keycloak : 8080.

## Lancement
Depuis la racine : `mvn clean package`.
Lancer ensuite chaque service avec `mvn spring-boot:run` dans son dossier.
Ports : Waste 8081, Collection 8082, Treatment 8083, Notification 8084.
Frontend : `cd frontend/ecotrack-ui && npm install && npm run dev`.

## Important
Ce pack est une base de réalisation à exécuter et valider. Vérifier la compatibilité exacte des versions Spring Boot/Spring Cloud et les configurations de sécurité avant le dépôt. Les captures et résultats du rapport doivent être ajoutés après des tests réels. Remplacer les secrets de démonstration et ne jamais publier de vrais mots de passe.
