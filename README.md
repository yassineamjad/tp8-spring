# TP 8 : Spring Boot, MySQL, DTO, Record, Mapper, API REST et Swagger

Les TP 215 et 362 partagent l’API, les DTO records, le mapper, les statistiques par année et les tests. Lancez `mvn verify` et `mvn spring-boot:run`. Swagger UI est disponible sur `http://127.0.0.1:18015/swagger-ui.html`.

```sh
curl -i -X POST http://127.0.0.1:18015/api/students \
  -H 'Content-Type: application/json' \
  -d '{"firstName":"Salma","lastName":"Aziz","email":"salma@example.test","major":"IA","enrollmentYear":2026}'
curl -fsS http://127.0.0.1:18015/api/students/stats/by-year
```

Le profil standard utilise H2. Pour le TP 217, renseignez `.env` depuis `.env.example`, puis utilisez `docker compose up -d --build --wait`. L’image déploie le JAR et les données MySQL sont conservées dans le volume du projet.

## Exploitation

- Cycle Bash — `bash scripts/deploy.sh` construit et démarre l’application. Contrôlez avec `bash scripts/healthcheck.sh`, affichez les journaux avec `bash scripts/logs.sh -f` et arrêtez avec `bash scripts/stop.sh`.
- Prometheus et Grafana — Activez aussi `docker compose -f compose.yaml -f monitoring/compose.yaml up -d --build`. Accédez à Prometheus sur le port 19090 et à Grafana sur 13000. Le tableau de bord MLIAEdu est provisionné automatiquement. Générez des requêtes sur `/api/hello` pour alimenter les séries.
- Kubernetes — Bâtissez `docker build -t mliaedu/student-api:local .`, puis lancez `minikube -p mliaedu start` et `minikube -p mliaedu image load mliaedu/student-api:local`. Créez le namespace `mliaedu`, appliquez `k8s/` dedans, attendez le déploiement et utilisez `minikube -p mliaedu service student-api -n mliaedu --url` pour ouvrir `/api/hello`.
