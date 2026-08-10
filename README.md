# Alarm Clock — Réveil en Java Pur avec Gestion Audio Avancée

> Un réveil en ligne de commande écrit entièrement en Java pur (aucune dépendance externe), démontrant une maîtrise de la concurrence, du traitement audio bas niveau et de la gestion robuste des erreurs.

<p align="left">
  <img src="https://img.shields.io/badge/Java-ED8B00?style=flat&logo=openjdk&logoColor=white" alt="Java" />
  <img src="https://img.shields.io/badge/Concurrency-ScheduledExecutorService-4479A1?style=flat" alt="Concurrency" />
  <img src="https://img.shields.io/badge/Audio-javax.sound-informational?style=flat" alt="Audio" />
  <img src="https://img.shields.io/badge/Dependencies-None-brightgreen?style=flat" alt="No dependencies" />
  <img src="https://img.shields.io/badge/status-active-success" alt="Status" />
</p>

---

## Aperçu du projet

Ce projet a été conçu pour approfondir des sujets souvent survolés dans les projets académiques classiques : la planification temporelle précise, la lecture audio bas niveau en Java et la gestion défensive des erreurs runtime. Plutôt que de s'appuyer sur un framework, **Alarm Clock** est écrit en Java pur et manipule directement les API `javax.sound` et `java.util.concurrent`, ce qui en fait un bon exemple de code utilitaire propre, autonome et sans dépendance externe.

Ce projet s'adresse à toute personne souhaitant évaluer une compréhension fine de la JVM sur des sujets précis : gestion du temps, threads planifiés et flux audio — des compétences transférables à des contextes bien plus larges (jobs planifiés, traitement de flux, systèmes temps réel légers).

---

## Points forts techniques à retenir

> Un projet volontairement petit dans son périmètre (outil CLI), mais qui illustre des compétences précises et vérifiables à l'ouverture du code :

- **Planification précise avec `ScheduledExecutorService`** — calcul du délai exact jusqu'à la prochaine occurrence de l'heure demandée, avec bascule automatique sur le lendemain si l'heure est déjà passée
- **Manipulation audio bas niveau** — décodage WAV vers du PCM 16 bits pour garantir la compatibilité de lecture, gestion propre de l'ouverture/fermeture des ressources `Clip` et `AudioInputStream`
- **Gestion défensive des erreurs** — repli automatique sur des bips système si le fichier audio est introuvable ou si la lecture échoue, pour ne jamais laisser l'utilisateur sans alerte
- **Zéro dépendance externe** — l'intégralité du projet repose sur la bibliothèque standard Java, sans framework

---

## Fonctionnalités clés

- Planification d'alarme à une heure précise (format 24h, `HH:mm`)
- Lecture audio en boucle continue au déclenchement de l'alarme
- Fonction "snooze" (répétition différée, 5 minutes par défaut, configurable dans le code)
- Affichage d'un compte à rebours lisible ("in 1h 12m 03s")
- Interface console simple et interactive (snooze / dismiss)

---

## Architecture & Stack technique

| Catégorie | Détail |
|---|---|
| **Langage** | Java (aucune dépendance externe) |
| **Concurrence** | `java.util.concurrent.ScheduledExecutorService` |
| **Audio** | `javax.sound.sampled` (Clip, AudioInputStream, décodage PCM) |
| **Interface** | Console (CLI) |
| **Build** | Projet IntelliJ IDEA (`.iml`) |

---

## Configuration

| Paramètre | Description | Valeur par défaut |
|---|---|---|
| `WAV_PATH` | Chemin vers le fichier audio de l'alarme (format WAV) | `src/A.wav` |
| `SNOOZE_MINUTES` | Durée du snooze | `5` |

Le fichier WAV peut être remplacé par tout fichier PCM 16 bits ou de meilleure qualité ; la conversion est gérée automatiquement lorsque c'est possible.

---

## Fonctionnement

1. L'utilisateur saisit une heure cible (ex. `07:30`)
2. Le délai jusqu'à la prochaine occurrence de cette heure est calculé
3. Un `ScheduledExecutorService` déclenche l'alarme au moment voulu
4. Le fichier WAV configuré est joué en boucle continue
5. L'utilisateur choisit alors :
   - **Snooze** → arrêt du son en cours, nouvelle alarme programmée 5 minutes plus tard
   - **Dismiss** → arrêt du son et fin propre du programme
6. En cas d'échec de lecture audio, un repli sur des bips système est déclenché automatiquement

---

## Guide d'installation & Démarrage rapide

### Prérequis

- JDK 8+ (Java)
- IntelliJ IDEA (ou tout IDE Java)

### 1. Cloner le projet

```bash
git clone https://github.com/ELGHAD/Alarm_Clock.git
cd Alarm_Clock
```

### 2. Ouvrir le projet

Ouvrir le dossier dans IntelliJ IDEA (le fichier `Alarm-Clock.iml` est déjà configuré).

### 3. Lancer l'application

Exécuter la classe principale du dossier `src/`, puis saisir une heure au format `HH:mm` lorsque le programme le demande.

> Le dépôt actuel ne contient pas de fichier de build Maven/Gradle. Pour un projet destiné à des recruteurs, pense à ajouter des instructions de compilation en ligne de commande (`javac`) ou un build system, afin que n'importe qui puisse exécuter le projet sans dépendre d'IntelliJ.

---

## Bonnes pratiques mises en œuvre

- **Gestion propre des ressources audio** — ouverture et fermeture systématiques de `Clip` et `AudioInputStream`
- **Robustesse** — repli automatique en cas d'échec audio plutôt qu'un plantage silencieux
- **Code sans dépendance** — favorise la portabilité et la lisibilité du projet

---

## Références

- [Java Sound API (javax.sound.sampled)](https://docs.oracle.com/javase/8/docs/api/javax/sound/sampled/package-summary.html)
- [ScheduledExecutorService — java.util.concurrent](https://docs.oracle.com/javase/8/docs/api/java/util/concurrent/ScheduledExecutorService.html)

---

<p align="center">N'hésitez pas à mettre une étoile si ce projet vous a été utile !</p>
