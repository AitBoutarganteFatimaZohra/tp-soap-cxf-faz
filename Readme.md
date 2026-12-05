# TP : Service SOAP avec Apache CXF (JAX-WS, JAXB, WSDL)

Ce projet est une implémentation d'un service web SOAP en Java pur (sans Spring Boot) en utilisant **Apache CXF**.

## 🚀 Fonctionnalités réalisées
- Création d'un service SOAP (`HelloService`) avec CXF.
- Sérialisation des objets Java en XML avec **JAXB** (classe `Person`).
- Exposition du service en local via un serveur embarqué Jetty.
- Génération et compréhension du fichier **WSDL**.
- Test du service via **SoapUI**.
- Consommation du service via un **client Java** minimal.
- *(En cours)* Ajout de la sécurité avec **WS-Security (UsernameToken)**.

---

## 📸 Captures d'écran et Explications

### 1. Structure du projet
![Structure du projet](images/2.png)
*Description : Organisation des packages (`api`, `client`, `impl`, `model`, `security`).*

### 2. Le WSDL généré
![WSDL dans le navigateur](images/3.png)
*Description : Le fichier WSDL généré par CXF est accessible à l'adresse `http://localhost:8080/services/hello?wsdl`.*

### 3. Test de l'opération SayHello avec SoapUI
![Test SayHello](images/4.png)
*Description : Envoi d'une requête SOAP depuis SoapUI avec un nom en paramètre. La réponse renvoie "Bonjour [Nom]".*

### 4. Test de l'opération FindPerson avec SoapUI
![Test FindPerson](images/5.png)
*Description : Appel de la méthode `FindPerson` avec un ID. La réponse affiche l'objet `Person` sérialisé en XML (grâce à JAXB).*

### 5. Consommation via le Client Java
![Client Java](images/11.png)
*Description : Exécution du client Java (`ClientDemo`). Le client instancie le proxy dynamique JAX-WS et affiche le résultat des méthodes `sayHello` et `findPersonById` dans la console.*

---

## 🛠️ Comment lancer le projet ?

### 1. Lancer le serveur
Exécutez la classe `Server.java` (ou `SecureServer.java` pour la version sécurisée).
Le service sera accessible sur : `http://localhost:8080/services/hello`

### 2. Tester avec SoapUI
Créez un nouveau projet SOAP dans SoapUI et importez l'URL du WSDL :
`http://localhost:8080/services/hello?wsdl`

### 3. Lancer le client Java
Exécutez la classe `ClientDemo.java` pour voir le résultat s'afficher dans la console d'IntelliJ.

---
*Projet réalisé dans le cadre du cours d'Architecture Microservices - TP 12.*