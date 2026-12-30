# SecureVault

Application de bureau de chiffrement de fichiers — **« Protect your files. Own your privacy. »**

- **Interface** : JavaFX 21 (FXML + CSS, thème clair/sombre maison)
- **Persistance** : SQLite (`sqlite-jdbc`)
- **Chiffrement visé** : AES-256-GCM + RSA-OAEP
- **Java** : 21 LTS (`maven.compiler.release=21`)
- **Tests** : JUnit 5

> État actuel : **squelette / phase 2**. La coquille principale (sidebar, barre de
> recherche, écran « Encrypt File ») est en place et les sélecteurs de fichiers
> (source + dossier de destination) sont câblés. Le bouton *Start encryption*
> reste désactivé en attendant le service de chiffrement (phase 6).

## Prérequis

- JDK 21 (`/usr/lib/jvm/java-21-openjdk` ; le JDK 17 par défaut du système ne suffit pas)
- Maven 3.9+

## Lancer

```bash
JAVA_HOME=/usr/lib/jvm/java-21-openjdk mvn javafx:run
```

## Compiler et tester

```bash
JAVA_HOME=/usr/lib/jvm/java-21-openjdk mvn test
JAVA_HOME=/usr/lib/jvm/java-21-openjdk mvn package
```

## Structure

```
securevault/
├── pom.xml
├── src/main/java/com/securevault/
│   ├── App.java                   # point d'entrée, composition racine
│   ├── controller/MainController.java  # écran principal (sélecteurs de fichiers)
│   ├── util/FileSizeFormatter.java      # formatage des tailles lisibles
│   ├── model/  repository/  security/  service/   # à venir
│   └── resources/
│       ├── fxml/MainView.fxml
│       ├── css/base.css, theme-vault.css
│       ├── db/  img/
└── src/test/java/com/securevault/       # tests JUnit 5 (à venir)
```

## Données locales

`data/`, `*.db`, `*.svlt`, `*.pem` et `*.key` sont ignorés par git : la base
locale, les clés et les fichiers chiffrés de test ne sont jamais versionnés.

## Feuille de route

- Phase 2 : sélecteurs de fichiers (fait)
- Phases suivantes : gestion des clés (RSA-OAEP), service de chiffrement
  AES-256-GCM par blocs, historique, écran de déchiffrement, tests.
