TP28 SonarQube en local avec Docker, creation d un projet, generation d un token, analyse d un projet Java Maven avec le scanner Maven puis lecture du Quality Gate, des issues et des mesures.

Le projet analyse s appelle student-class, il contient une entite Student et un service StudentService avec quelques defauts volontaires pour avoir des resultats a commenter, ainsi que six tests JUnit 5 et JaCoCo pour la couverture :

```console
pom.xml (java 17, junit 5.10.2, jacoco 0.8.12, sonar-maven-plugin 3.11.0.3922)
src/main/java/com/example/tp28/Student.java
src/main/java/com/example/tp28/StudentService.java
src/test/java/com/example/tp28/StudentServiceTest.java
```

Demarrage de SonarQube Community LTS dans Docker avec trois volumes de persistance :

```console
docker volume create sonarqube_data
docker volume create sonarqube_logs
docker volume create sonarqube_extensions
docker run -d --name sonarqube -p 9000:9000 ^
  -v sonarqube_data:/opt/sonarqube/data ^
  -v sonarqube_logs:/opt/sonarqube/logs ^
  -v sonarqube_extensions:/opt/sonarqube/extensions ^
  sonarqube:lts-community
```

SonarQube 9.9.8 demarre sur http://localhost:9000, identifiants par defaut admin / admin puis changement du mot de passe obligatoire. L API de statut confirme que le serveur est pret :

```console
http://localhost:9000/api/system/status -> {"status":"UP","version":"9.9.8.100196"}
```

Creation du projet en mode Manually dans l interface, nom Student_class_TP28 et cle student-class-tp28, puis generation du token dans My Account Security. Le token est un secret, il n est jamais commite dans le depot, la commande ci-dessous le masque :

```console
Project display name : Student_class_TP28
Project key          : student-class-tp28
Token                : squ_*** (stocke hors du depot)
```

Lancement de l analyse avec le scanner Maven, clean verify compile, execute les tests, genere le rapport JaCoCo puis sonar:sonar envoie le tout a SonarQube :

```console
$ mvn clean verify sonar:sonar -Dsonar.projectKey=student-class-tp28 -Dsonar.host.url=http://localhost:9000 -Dsonar.login=squ_***
Tests run: 6, Failures: 0, Errors: 0, Skipped: 0
ANALYSIS SUCCESSFUL, you can find the results at: http://localhost:9000/dashboard?id=student-class-tp28
BUILD SUCCESS
```

Sortie de l analyse Maven et du scanner Sonar :

![analyse](imgs/img4.png)

La page Overview affiche le Quality Gate, ici Passed, avec les compteurs globaux, 1 bug, 3 code smells, une couverture de 83.1 %, aucune vulnerabilite ni duplication et une dette de 25 minutes :

```console
Quality Gate : Passed
Bugs : 1        Vulnerabilities : 0      Code Smells : 3
Coverage : 83.1 % (49 lignes a couvrir)  Duplications : 0.0 %
Debt : 25 min   ncloc : 162
Reliability : C   Security : A   Security Review : A   Maintainability : A
```

Vue Overview apres analyse :

![overview](imgs/img1.png)

La page Issues liste les quatre anomalies, toutes de severite Major, avec le bug java:S4973 sur la comparaison de chaines avec ==, deux occurrences de System.out java:S106 et un bloc catch vide java:S108 :

```console
4 issues (1 bug, 3 code smells)
MAJOR  BUG        java:S4973  L25  Strings and Boxed types should be compared using "equals()"
MAJOR  CODE_SMELL java:S108   L39  Either remove or fill this block of code
MAJOR  CODE_SMELL java:S106   L61  Replace this use of System.out or System.err by a logger
MAJOR  CODE_SMELL java:S106   L62  Replace this use of System.out or System.err by a logger
```

Liste des issues dans SonarQube :

![issues](imgs/img2.png)

La vue Code montre la ligne 25 annotee dans StudentService.java, le test unitaire actuel ne detecte pas ce bug car il compare la meme reference de chaine, SonarQube le repere statiquement :

```console
if (etudiant.getNom() == nom) {   // java:S4973, comparer avec equals
```

Code annote avec l explication de la regle :

![code](imgs/img3.png)

Synthese des mesures et des issues :

![synthese](imgs/img5.png)

Ordre de correction conseille, d abord le bug de comparaison avec equals, puis le catch vide a remplacer par un log ou un traitement, puis les System.out a passer dans un logger, enfin la dette de maintenabilite. La couverture de 83.1 % est deja au dessus du seuil habituel de 80 %, les six tests passent et le Quality Gate reste vert malgre le bug car aucun nouveau code period n est configure sur ce projet local. Pour aller plus loin, on peut ajouter un fichier sonar-project.properties ou un SCM pour activer les conditions New Code et faire echouer le gate sur le bug.
