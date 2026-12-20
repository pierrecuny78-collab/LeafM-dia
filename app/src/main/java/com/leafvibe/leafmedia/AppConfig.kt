package com.leafvibe.leafmedia

import androidx.compose.ui.graphics.Color

object AppConfig {
    const val name = "LeafMédia"
    const val version = "0.3.0"
    const val tagline = "Veille et vérification des médias"
    const val glyph = "📰"
    const val prefsName = "leafmedia"
    const val legacyKey = "records"
    const val legacyKind = "records"
    const val thirdTheme = "Papier"
    const val searchHint = "Rechercher une affirmation, une source, un sujet…"
    const val addLabel = "Analyser"
    const val addTitle = "Analyser une information"
    const val addHint = "Note l'affirmation exacte, le média ou la source, puis classe : confirmé, à vérifier, contredit ou opinion. Recoupe avant de partager."
    const val activeLabel = "suivis"
    const val hasToggle = true
    const val toggleLabel = "Sujet suivi activement"
    const val hasValue = true
    const val valueLabel = "Confiance"
    const val valueUnit = "%"
    const val valueMin = 0.0
    const val valueMax = 100.0
    const val extraLabel = "Lien de l'article ou de la source"
    const val subLabel = "Média ou source"
    const val extraTitle = "🔎 Vérifier une affirmation"
    val darkBg = Color(0xFF1D1712)
    val darkPanel = Color(0xFF2B211A)
    val accents = listOf(Color(0xFFD9A66F), Color(0xFF38BDF8), Color(0xFF4ADE80),
        Color(0xFFFB7185), Color(0xFFF59E0B), Color(0xFFA78BFA))
    val categories = listOf("Actualité", "Science", "Culture", "Technologie", "Économie",
        "Politique", "Santé", "Environnement", "Sport", "Sources à suivre",
        "Techniques de désinformation", "Grilles d'analyse", "Autre", "International", "Faits divers", "Réseaux sociaux", "Publicité & influence", "Éducation")
    val statuses = listOf("Confirmé", "À vérifier", "Contredit", "Opinion")
    const val territory = "Territoire : la veille et l'analyse des médias — affirmations à examiner, sources et leur fiabilité, recoupements, techniques de désinformation et grilles de lecture. Ce n'est ni la TV en direct (LeafTV), ni les podcasts (LeafPodcast), ni les photos (LeafPhoto), ni les GIF/mèmes : ici on vérifie ce que les médias racontent."
    const val limits = "Limite honnête : LeafMédia ne vérifie rien tout seul et ne lit pas les articles à ta place. Il t'aide à classer, recouper et garder les preuves ; le jugement final reste le tien. Le score de confiance est ton estimation, pas une vérité automatique."

    val quickAdds = listOf(
        Triple("Affirmation à vérifier", "Actualité", "Source"),
        Triple("Source à évaluer", "Sources à suivre", "Type de média"),
        Triple("Technique repérée", "Techniques de désinformation", "Exemple vu"),
        Triple("Grille d'analyse", "Grilles d'analyse", "Question"),
        Triple("Sujet à suivre", "Actualité", "Depuis quand"))

    fun categoryGlyph(category: String): String = when (category) {
        "Actualité" -> "🗞"; "Science" -> "🔬"; "Culture" -> "🎭"; "Technologie" -> "💻"
        "Économie" -> "📈"; "Politique" -> "🏛"; "Santé" -> "🩺"; "Environnement" -> "🌍"
        "Sport" -> "🏟"; "Sources à suivre" -> "📡"
        "Techniques de désinformation" -> "🎭"; "Grilles d'analyse" -> "🧭"; "International" -> "🌐"; "Faits divers" -> "🚨"; "Réseaux sociaux" -> "📱"; "Publicité & influence" -> "📣"; "Éducation" -> "🎓"; else -> "📰"
    }

    private fun s(id: Long, title: String, cat: String, sub: String, desc: String,
                  tags: String, status: String, on: Boolean, value: Double) = LeafItem(
        id = 3000 + id, title = title, category = cat, sub = sub, desc = desc,
        tags = tags.split(",").map { it.trim() }, status = status, on = on,
        value = value, updated = 3000 + id, seed = true)

    fun seeds(): List<LeafItem> = listOf(
        s(1, "Exemple : « Un remède miracle découvert »", "Santé", "Réseaux sociaux", "Affirmation type à examiner : qui l'affirme ? Une étude publiée où ? Sur combien de personnes ? Cherche la source primaire avant de partager.", "exemple,santé,miracle", "À vérifier", true, 10.0),
        s(2, "Exemple : photo choc d'un événement", "Actualité", "Partagée sans contexte", "La photo est-elle récente ? Recherche d'image inversée, détails incohérents (panneaux, météo, vêtements), première publication retrouvée ?", "exemple,photo,contexte", "À vérifier", true, 20.0),
        s(3, "Exemple : « Les prix ont doublé en un an »", "Économie", "Titre d'article", "Quels prix, mesurés par qui, sur quelle période ? Lis l'article : le titre exagère souvent le contenu.", "exemple,chiffres,titre", "À vérifier", false, 30.0),
        s(4, "Exemple : citation attribuée à un célèbre", "Culture", "Image avec citation", "La personne a-t-elle vraiment dit ça ? Cherche la citation exacte entre guillemets et sa première source.", "exemple,citation", "À vérifier", false, 25.0),
        s(5, "Titre trompeur (clickbait)", "Techniques de désinformation", "Technique", "Titre qui promet plus que l'article, question dont la réponse est « non », émotion avant information. Réflexe : lire avant de réagir.", "titre,émotion", "Confirmé", true, 90.0),
        s(6, "Image sortie de son contexte", "Techniques de désinformation", "Technique", "Vraie photo, faux récit : ancienne image présentée comme actuelle, autre lieu, autre événement.", "photo,contexte", "Confirmé", true, 90.0),
        s(7, "Fausse équivalence", "Techniques de désinformation", "Technique", "Mettre au même niveau un consensus scientifique et une opinion isolée, comme si les deux se valaient.", "débat,science", "Confirmé", false, 85.0),
        s(8, "Chiffre sans source ni période", "Techniques de désinformation", "Technique", "« +300 % » sans dire par rapport à quoi, ni qui a compté. Un chiffre sans méthode ne prouve rien.", "chiffres,méthode", "Confirmé", false, 85.0),
        s(9, "Témoignage contre statistique", "Techniques de désinformation", "Technique", "Une histoire marquante ne remplace pas des données sur des milliers de cas. Les deux comptent, pas pour la même chose.", "témoignage,données", "Confirmé", false, 80.0),
        s(10, "Montage et vidéo coupée", "Techniques de désinformation", "Technique", "Phrase sortie de son contexte, réaction filmée à un autre moment. Cherche la vidéo complète et la date.", "vidéo,montage", "Confirmé", false, 85.0),
        s(11, "Faux compte / usurpation", "Techniques de désinformation", "Technique", "Nom presque identique à un média connu, logo imité. Vérifie l'adresse exacte du site et l'ancienneté du compte.", "usurpation,compte", "Confirmé", false, 90.0),
        s(12, "Rumeur en chaîne", "Techniques de désinformation", "Technique", "« On m'a dit que… » transféré mille fois devient « tout le monde le sait ». Remonte à la première source.", "rumeur,chaîne", "Confirmé", false, 85.0),
        s(13, "Grille : qui parle ?", "Grilles d'analyse", "Question 1", "Qui publie, qui finance, quel intérêt à ce que je croie ça ? Un média, un parti, une marque, un anonyme ?", "grille,source", "Confirmé", true, 95.0),
        s(14, "Grille : quelles preuves ?", "Grilles d'analyse", "Question 2", "Documents, données, témoins directs, ou seulement des affirmations ? La preuve est-elle montrable et vérifiable ?", "grille,preuves", "Confirmé", true, 95.0),
        s(15, "Grille : recoupement", "Grilles d'analyse", "Question 3", "Au moins deux sources indépendantes disent-elles la même chose ? Attention : dix copies d'une même dépêche ne font qu'une source.", "grille,recoupement", "Confirmé", true, 95.0),
        s(16, "Grille : date et contexte", "Grilles d'analyse", "Question 4", "Quand, où, dans quelles circonstances ? Une info vraie hier peut être fausse présentée aujourd'hui.", "grille,date", "Confirmé", false, 90.0),
        s(17, "Grille : fait ou opinion ?", "Grilles d'analyse", "Question 5", "« Il pleut » est un fait, « ce temps est scandaleux » une opinion. Les deux peuvent cohabiter dans un article : sépare-les.", "grille,opinion", "Confirmé", false, 90.0),
        s(18, "Grille : ce qui manque", "Grilles d'analyse", "Question 6", "Qui n'a pas la parole ? Quel chiffre n'est pas donné ? L'absence d'un élément est aussi une information.", "grille,angle mort", "Confirmé", false, 85.0),
        s(19, "Agence de presse (dépêches)", "Sources à suivre", "Source primaire", "Les dépêches d'agence sont la matière première de beaucoup d'articles : les comparer montre ce que chaque média ajoute ou retire.", "agence,dépêche", "Confirmé", true, 85.0),
        s(20, "Journal télévisé du soir", "Sources à suivre", "TV", "Note les sujets d'ouverture et leur ordre : c'est un choix éditorial, pas un classement naturel.", "tv,jt", "Opinion", false, 60.0),
        s(21, "Presse quotidienne nationale", "Sources à suivre", "Journaux", "Compare le traitement du même événement par deux journaux d'orientations différentes, le même jour.", "presse,comparaison", "Confirmé", false, 75.0),
        s(22, "Radio d'information en continu", "Sources à suivre", "Radio", "Utile pour les faits rapides, risquée pour les rumeurs en direct : attendre la confirmation.", "radio,direct", "À vérifier", false, 65.0),
        s(23, "Réseaux sociaux", "Sources à suivre", "Fil d'actualité", "Vitesse maximale, fiabilité minimale : tout y est à recouper avant partage, surtout les images.", "réseaux,fil", "À vérifier", true, 35.0),
        s(24, "Sites de vérification (fact-checking)", "Sources à suivre", "Vérificateurs", "Des rédactions spécialisées démontent les rumeurs avec preuves à l'appui : bon réflexe avant de transférer.", "fact-check,vérification", "Confirmé", true, 85.0),
        s(25, "Publications scientifiques", "Science", "Revues à comité de lecture", "Une étude relue par des pairs vaut plus qu'un communiqué. Regarde la taille de l'échantillon et les conflits d'intérêts déclarés.", "étude,preuves", "Confirmé", false, 90.0),
        s(26, "Sondage d'opinion", "Politique", "Instituts de sondage", "Qui a commandé, combien de personnes, quelle question exacte, quelle marge d'erreur ? Sans ça, le pourcentage ne veut rien dire.", "sondage,marge", "À vérifier", false, 55.0),
        s(27, "Communiqué officiel", "Politique", "Institution", "Source primaire utile, mais intéressée : croiser avec des observateurs indépendants.", "officiel,communiqué", "À vérifier", false, 70.0),
        s(28, "Publicité déguisée en article", "Économie", "Contenu sponsorisé", "Mention « sponsorisé » en petit, ton élogieux, aucun point négatif : c'est une pub, pas un test.", "pub,sponsorisé", "Confirmé", false, 85.0),
        s(29, "Météo : prévision ou certitude ?", "Environnement", "Bulletins météo", "Une probabilité de pluie de 70 % n'est pas une promesse. Distinguer prévision, alerte et constat.", "météo,probabilité", "Confirmé", false, 80.0),
        s(30, "Record sportif « historique »", "Sport", "Commentaires", "Historique par rapport à quoi ? Vérifie l'ancien record et les conditions de comparaison.", "sport,record", "À vérifier", false, 60.0),
        s(31, "Sortie de film : critique ou promo ?", "Culture", "Critiques", "Critique indépendante, interview promotionnelle et bande-annonce ne disent pas la même chose.", "cinéma,critique", "Opinion", false, 65.0),
        s(32, "Nouvelle technologie « révolutionnaire »", "Technologie", "Annonces d'entreprises", "Démo contrôlée ou produit réel ? Date de sortie, prix, limites connues : les trois questions qui calment l'enthousiasme.", "tech,annonce", "À vérifier", false, 50.0),
        s(33, "Journal de veille du jour", "Actualité", "Ton rituel", "Chaque jour : les 3 sujets dominants, une affirmation vérifiée, une question en suspens. Note-les ici.", "veille,rituel", "À vérifier", true, 70.0),
        s(34, "Sujet suivi sur la durée", "Actualité", "Fil rouge", "Choisis un sujet et suis son traitement pendant un mois : comment le récit évolue-t-il ?", "suivi,durée", "À vérifier", true, 70.0),
        s(35, "Erreur corrigée par un média", "Grilles d'analyse", "Transparence", "Un média qui corrige publiquement ses erreurs est plus fiable qu'un média qui n'en reconnaît jamais.", "correction,confiance", "Confirmé", false, 88.0),
        s(36, "Mon biais préféré", "Grilles d'analyse", "Auto-analyse", "L'information que tu as envie de croire est celle qu'il faut vérifier le plus soigneusement.", "biais,soi-même", "Opinion", true, 95.0)
    ,
        s(101, "Effet de halo", "Techniques de désinformation", "Biais", "Une personne sympathique ou célèbre rend son affirmation plus crédible sans preuve supplémentaire.", "biais,célébrité", "Opinion", false, 40.0),
        s(102, "Appel à l'émotion", "Techniques de désinformation", "Émotion", "Peur, colère ou indignation d'abord, faits ensuite : l'émotion forte est un signal de prudence.", "émotion,manipulation", "À vérifier", true, 35.0),
        s(103, "Faux dilemme", "Techniques de désinformation", "Logique", "« Soit tu es avec nous, soit contre nous » : les options intermédiaires ont disparu du récit.", "logique,choix", "Opinion", false, 45.0),
        s(104, "Sélection des exemples (cherry-picking)", "Techniques de désinformation", "Chiffres", "Ne montrer que les cas qui arrangent la thèse, taire tous les autres.", "chiffres,sélection", "À vérifier", true, 30.0),
        s(105, "Astroturfing : faux mouvement citoyen", "Techniques de désinformation", "Réseaux", "Des comptes coordonnés simulent un élan populaire spontané qui n'existe pas.", "réseaux,faux comptes", "À vérifier", false, 25.0),
        s(106, "Deepfake : indices à chercher", "Techniques de désinformation", "Vidéo", "Lèvres désynchronisées, mains bizarres, clignements rares, source introuvable : recouper avant tout partage.", "vidéo,ia", "À vérifier", true, 20.0),
        s(107, "Grille : titre contre article", "Grilles d'analyse", "Lecture", "Le titre promet-il plus que l'article ne démontre ? Les nuances sont souvent dans le texte, pas dans le titre.", "titre,lecture", "Confirmé", true, 85.0),
        s(108, "Grille : relatif ou absolu ?", "Grilles d'analyse", "Chiffres", "« +50 % » peut passer de 2 à 3 cas : toujours demander les nombres absolus et la période.", "chiffres,contexte", "Confirmé", true, 90.0),
        s(109, "Grille : corrélation n'est pas cause", "Grilles d'analyse", "Logique", "Deux courbes qui montent ensemble ne prouvent pas que l'une cause l'autre.", "logique,cause", "Confirmé", false, 92.0),
        s(110, "Grille : qui finance la source ?", "Grilles d'analyse", "Intérêts", "Publicité, abonnements, subventions, propriétaire : suivre l'argent éclaire les angles morts.", "financement,intérêts", "À vérifier", true, 65.0),
        s(111, "Vérifier une image par recherche inversée", "Grilles d'analyse", "Image", "Retrouver la première publication d'une photo révèle souvent un autre lieu, une autre date, un autre événement.", "image,vérification", "Confirmé", true, 88.0),
        s(112, "Source primaire contre commentaire", "Sources à suivre", "Hiérarchie", "Le document original, la donnée brute, le discours entier valent mieux que dix commentaires dessus.", "source,preuve", "Confirmé", false, 95.0),
        s(113, "Influenceur qui vend un produit", "Publicité & influence", "Placement", "Placement rémunéré déguisé en avis spontané : chercher la mention « partenariat » et les liens affiliés.", "influence,publicité", "À vérifier", true, 30.0),
        s(114, "Fait divers : la place du hasard", "Faits divers", "Proportion", "Un événement rare et spectaculaire ne dit rien de sa fréquence réelle dans la vie quotidienne.", "proportion,risque", "Opinion", false, 55.0),
        s(115, "Dépêche étrangère traduite", "International", "Traduction", "Une traduction peut durcir ou adoucir des propos : comparer avec la version originale quand c'est possible.", "international,traduction", "À vérifier", false, 50.0),
        s(116, "École : un classement de plus", "Éducation", "Classements", "Qui classe, avec quels critères, sur quelles données ? Un rang sans méthode ne vaut rien.", "éducation,classement", "À vérifier", false, 45.0),
        s(117, "Réseaux sociaux : l'algorithme choisit pour toi", "Réseaux sociaux", "Fil", "Ce que tu vois est trié pour te retenir, pas pour t'informer : varier volontairement les sources.", "algorithme,fil", "Opinion", true, 60.0),
        s(118, "Journal de bord des corrections", "Actualité", "Transparence", "Noter les erreurs reconnues par chaque média suivi : au bout d'un an, le portrait de fiabilité se dessine.", "corrections,suivi", "Confirmé", true, 80.0)
    )
}
