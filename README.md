# LeafMédia

Application Android Leaf en Kotlin et Jetpack Compose. Première version : fonctionnalités locales, interface française, données persistantes et icône Leaf. APK debug générée par GitHub Actions.

## Version 0.2.0 — veille et vérification des médias

Territoire clarifié depuis le code d'origine : LeafMédia est le carnet de
veille et d'analyse des médias — affirmations à examiner, sources et
fiabilité, recoupements, techniques de désinformation, grilles de lecture.
Ce n'est ni la TV en direct (LeafTV), ni les podcasts (LeafPodcast), ni les
photos (LeafPhoto), ni les GIF/mèmes (LeafGIF/LeafMeme) : ici, on vérifie ce
que les médias racontent.

- Panneau « Vérifier une affirmation » : 6 contrôles à cocher, score de
  vérification et verdict avant partage.
- États d'origine conservés : Confirmé, À vérifier, Contredit, Opinion ;
  catégories d'origine conservées et enrichies (Politique, Santé,
  Environnement, Sport, Sources à suivre, Techniques, Grilles).
- 36 contenus de départ modifiables (exemples d'affirmations, techniques de
  désinformation, grilles d'analyse, sources).
- Fiches complètes : source, confiance %, favori, note/preuves, lien ouvrable.
- Recherche, favoris, récents, aléatoire, personnalisation, mode sûr.
- Export/import JSON (fusion sans doublons), journal de crash intégré.
- Aucune perte de données : l'ancien format 0.1.0 (`leafmedia`/`records`,
  objets JSON en chaînes) est relu exactement et tenu à jour.

Limite honnête : LeafMédia ne vérifie rien tout seul ; il aide à classer,
recouper et garder les preuves. Le jugement final reste le tien.

## Version 0.3.0 — plus de fonctions, plus fluide

- Nouvelles catégories, modèles d'ajout rapide et 18 fiches de départ supplémentaires (ajoutées une seule fois à la mise à jour, sans toucher aux fiches existantes ni ressusciter les anciennes graines supprimées).
- Panneau spécial enrichi propre à ce Leaf (voir l'écran d'accueil).
- Fluidité : recherche différée et indexée (cache borné), liste paginée (60 par 60), sauvegarde et import/export en arrière-plan, curseur enregistré au lever du doigt, animations légères, mode calme et sûr.
- Enlevé : l'onglet Ajouter qui doublonnait le bouton +, le pied de territoire en bas de liste (reste dans les Réglages).
- Nouveaux filtres (À moi, Notés), tris (favoris d'abord, valeur ↑), nuage d'étiquettes cliquable, export CSV, copie de la liste, répartition par catégorie, alerte titres en double.
- Installer par-dessus l'ancienne version, sans désinstaller.
