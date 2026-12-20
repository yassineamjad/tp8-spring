# Microservices TP 28 · SonarQube

Ouvrez [le lab 272](https://mliaedu.toubkalit.com/student/courses/7/labs/272). Démarrez un SonarQube local, créez le projet `mliaedu-student-api`, puis configurez `SONAR_HOST_URL` et `SONAR_TOKEN` dans votre environnement. Exécutez ces commandes depuis le dossier de l’API étudiants.

```sh
mvn -B verify org.sonarsource.scanner.maven:sonar-maven-plugin:5.1.0.4751:sonar \
  -Dsonar.projectKey=mliaedu-student-api -Dsonar.qualitygate.wait=true
```

Ouvrez l’onglet **Issues** et relevez la gravité, le fichier et la ligne pour un exemple. Utilisez **Quality Gate** pour identifier les conditions satisfaites et **Measures** pour consulter notamment la couverture calculée à partir de JaCoCo.
