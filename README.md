# Sommeil Malin — Sleep Smart

**Projet de Développement Mobile — Groupe LSI3 2.1**
**Yassine Lamouchi & Mohamed Khabou**
Faculté des Sciences de Sfax — Département d'informatique et des Communications

Application Android en **Java** (sans Kotlin), **minSdk 24 (API 24 « Nougat » / Android 7.0)**, construite avec le **pattern MVC** et les méthodes vues en cours et en TP.

> **APK compilée et signée disponible** dans le dossier `apk/` du projet
> (`SommeilMalin_v1.0.apk`, 6,8 Mo). Elle a été construite avec
> `./gradlew assembleRelease`, alignée avec `zipalign` puis signée avec
> `apksigner` (schémas v2 et v3).

---

## 1. À quoi sert l'application ?

L'utilisateur indique :

- l'heure à laquelle il doit se réveiller (2 `SeekBar` : heures + minutes),
- son âge (1 `SeekBar`),
- son profil : **du matin** ou **du soir** (`RadioGroup`).

L'application calcule l'heure idéale pour se coucher, en respectant les **cycles de sommeil de 90 minutes** :

```
heure de coucher = heure de réveil − (nombre de cycles × 90 min) − 15 min d'endormissement
```

Nombre de cycles selon l'âge : **6 cycles** si `age < 18`, sinon **5 cycles**.
Si le résultat est négatif, on ajoute 24 h (1440 minutes) : on se couche donc la veille.

**Exemple :** réveil 06:00, 25 ans → 5 × 90 + 15 = 465 min → 360 − 465 = −105 → −105 + 1440 = 1335 min → **coucher à 22:15**.

---

## 2. Architecture MVC (comme le TP4)

```
app/src/main/java/com/example/sommeil_malin/
├── model/
│     └── Sommeil.java            // données + méthode calculer()
├── controller/
│     └── Controller.java         // createSommeil(), getHeureCoucher(), getNbCycles()
├── vue/
│     ├── HomeActivity.java       // écran d'accueil + Intent sans retour
│     ├── MainActivity.java       // saisie + Intent avec retour
│     └── ConsultActivity.java    // résultat + bouton BACK
└── utils/                        // ajouté seulement pour la langue et le thème
      ├── BaseActivity.java       // classe mère : applique langue + thème, affiche le menu
      ├── LocalHelper.java        // langue : en (défaut) / fr / ar
      └── ThemeHelper.java        // thème : sombre (défaut) / clair
```

Le package `utils` ne contient **aucune** logique métier : il sert uniquement aux deux
fonctionnalités de design demandées, pour que les activités restent courtes et lisibles.

---

## 3. Les 3 écrans

| Écran             | Contenu                                                                                         | Technique du cours                                                                                                                           |
| ----------------- | ----------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `HomeActivity`    | titre, sous‑titre, bouton **START**, noms des étudiants + groupe                                | `RelativeLayout`, `drawable` de fond, `Intent` sans retour, filtre `LAUNCHER` (TP5.1)                                                        |
| `MainActivity`    | 2 `SeekBar` pour l'heure, 1 `SeekBar` pour l'âge, `RadioGroup` matin/soir, bouton **CALCULATE** | `init()` + `findViewById()`, `SeekBar.OnSeekBarChangeListener`, listener explicite `View.OnClickListener`, `Log.i("Information", ...)` (TP3) |
| `ConsultActivity` | heure de coucher, nombre de cycles, conseil personnalisé, bouton **BACK**                       | `startActivityForResult()`, `putExtra()`, `onActivityResult()`, `RESULT_CANCELED` + `Toast` (TP5.2)                                          |

---

## 4. Langue et thème (Chapitre 3)

| Réglage    | Valeur par défaut | Comment                                                              |
| ---------- | ----------------- | -------------------------------------------------------------------- |
| **Langue** | **Anglais**       | `res/values/strings.xml` (défaut) · `values-fr/` · `values-ar/`      |
| **Thème**  | **Sombre**        | `values-night/colors.xml` (sombre) · `res/values/colors.xml` (clair) |

Le choix se fait dans le menu ☰ présent sur les 3 écrans (il est gonflé une seule fois,
dans `BaseActivity`). Le choix est mémorisé avec `SharedPreferences`.

- **Langue** : `Locale` + `updateConfiguration()` + `setLayoutDirection()` (l'arabe passe en RTL), puis `recreate()`.
- **Thème** : `AppCompatDelegate.setDefaultNightMode(MODE_NIGHT_YES / MODE_NIGHT_NO)`.

C'est Android qui choisit tout seul le bon fichier de ressources : **un seul layout**, six apparences possibles.

---

## 5. Ouvrir le projet dans Android Studio

1. Décompresser / copier le dossier `SommeilMalin_Lamouchi_Khabou_LSI3_2_1`.
2. Android Studio → **File ▸ Open** → choisir ce dossier (celui qui contient `settings.gradle`).
3. Attendre la synchronisation Gradle (les dépendances `appcompat`, `material` et `constraintlayout` sont standards).
4. Lancer sur un émulateur **API 24 ou supérieur**.

Paramètres déjà configurés :

- `compileSdk 34`, `minSdk 24`, `targetSdk 34`
- Java 1.8, `namespace com.example.sommeil_malin`
- `AndroidManifest.xml` : le filtre `LAUNCHER` est sur `.vue.HomeActivity`

> Si Android Studio propose de mettre à jour le plugin Gradle / l'AGP, accepter : le code Java ne change pas.

---

## 6. Tester les fonctionnalités demandées

1. Lancer l'application → elle s'ouvre en **mode sombre** et en **anglais**.
2. Menu ☰ ▸ **Language ▸ French** → l'interface passe en français (l'écran se recharge).
3. Menu ☰ ▸ **Language ▸ Arabic** → interface en arabe, **alignée de droite à gauche**.
4. Menu ☰ ▸ **Theme ▸ Light mode** → mode clair ; **Theme ▸ Dark mode** → retour au sombre.
5. Régler 06:00, 25 ans, « Morning person » → **CALCULATE** → `ConsultActivity` affiche **22:15** et **5 cycles**.
6. Bouton **BACK** → retour normal (`RESULT_OK`). Touche retour du téléphone → `RESULT_CANCELED` et un `Toast` s'affiche.

---

## 7. Correspondance avec les cours et les TP

| Cours / TP                   | Élément réutilisé dans le projet                                                                                        |
| ---------------------------- | ----------------------------------------------------------------------------------------------------------------------- |
| TP2 — Création d'interface   | `LinearLayout`, `RelativeLayout`, `padding`, `SeekBar`, `RadioGroup`, `EditText`/`TextView`, `colors.xml`, `dimens.xml` |
| TP3 — Logique d'une activité | attributs de vues, `init()`, `findViewById()`, `onProgressChanged()`, listener explicite `onClick()`, `Log.i`           |
| TP4 — Pattern MVC            | packages `model` / `controller` / `vue`, classe `Patient` → `Sommeil`, `createXxx()`, getters                           |
| TP5.1 — Intent sans retour   | `HomeActivity` avec le filtre `LAUNCHER`, `startActivity()`                                                             |
| TP5.2 — Intent avec retour   | `startActivityForResult()`, `putExtra()`, `onActivityResult()`, `RESULT_CANCELED`, `Toast`                              |
| Chapitre 3 — Ressources      | `colors.xml`, `values-night`, `strings.xml` + `values-fr` / `values-ar`, `dimens.xml`, `drawable/`, `mipmap/`           |

---

## 8. Captures d'écran

Les maquettes et les diagrammes utilisés dans la présentation sont dans le dossier
`assets/deck/` à la racine du dépôt de travail (fichiers `ecrans_3.png`,
`options_langue_theme.png`, `diagram_*.png`).
