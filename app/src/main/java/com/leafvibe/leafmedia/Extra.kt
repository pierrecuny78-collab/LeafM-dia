package com.leafvibe.leafmedia

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/** Score de vérification : part des contrôles cochés, en %. */
fun verificationScore(checked: List<Boolean>): Int =
    if (checked.isEmpty()) 0 else checked.count { it } * 100 / checked.size

fun verdictFor(score: Int): String = when {
    score >= 100 -> "Vérification complète : tu peux partager en citant tes sources."
    score >= 60 -> "Bien avancé : encore un recoupement avant de partager."
    score >= 30 -> "Trop tôt : continue de vérifier, ne partage pas encore."
    else -> "Ne partage pas : presque rien n'est vérifié."
}

@Composable
fun ExtraPanel(items: List<LeafItem>, text: Color, muted: Color, accent: Color,
               update: (LeafItem) -> Unit, open: (LeafItem) -> Unit) {
    val checks = listOf(
        "Je sais qui publie (média, auteur, intérêt)",
        "J'ai la date et le contexte d'origine",
        "Au moins deux sources indépendantes concordent",
        "J'ai lu l'article entier, pas seulement le titre",
        "Images/vidéos vérifiées (origine, date, lieu)",
        "Je sépare les faits des opinions"
    )
    val state = remember { mutableStateListOf<Boolean>().apply { addAll(List(checks.size) { false }) } }
    val score = verificationScore(state)
    val byStatus = AppConfig.statuses.associateWith { s -> items.count { it.status == s } }
    val avgTrust = items.filter { it.value > 0 }.let {
        if (it.isEmpty()) 0 else (it.sumOf { i -> i.value } / it.size).toInt()
    }
    Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
        Text(AppConfig.statuses.joinToString(" · ") { "$it : ${byStatus[it]}" } +
            " · confiance moyenne $avgTrust %", color = text, fontSize = 12.sp)
        Text("Avant de partager une information, coche ce que tu as vraiment vérifié :",
            color = muted, fontSize = 12.sp)
        checks.forEachIndexed { idx, label ->
            Row(verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = state[idx], onCheckedChange = { state[idx] = it },
                    colors = CheckboxDefaults.colors(checkedColor = accent))
                Text(label, color = text, fontSize = 13.sp)
            }
        }
        LinearProgressIndicator(progress = { score / 100f }, color = accent,
            modifier = Modifier.fillMaxWidth())
        Text("Vérification : $score % — ${verdictFor(score)}",
            color = if (score >= 60) accent else Color(0xFFF59E0B), fontSize = 12.sp)
        OutlinedButton(onClick = { for (i in state.indices) state[i] = false }) {
            Text("Recommencer la vérification")
        }
        ExtraMore(items, text, muted, accent, update, open)
    }
}

/** Signaux de prudence dans un titre : sensationnel, cris, promesses. */
fun headlineSignals(title: String): List<String> {
    val signals = mutableListOf<String>()
    val t = title.trim()
    if (t.isEmpty()) return signals
    val letters = t.filter { it.isLetter() }
    if (letters.isNotEmpty() && letters.count { it.isUpperCase() } * 2 > letters.length)
        signals.add("Titre en majuscules : on crie pour attirer l'œil")
    if (t.contains("!")) signals.add("Point d'exclamation : émotion avant information")
    if (t.contains("?")) signals.add("Question dans le titre : souvent, la réponse est non")
    val hot = listOf("incroyable", "choquant", "scandale", "miracle", "secret", "révélation",
        "vous ne croirez", "enfin la vérité", "on vous cache", "urgent", "historique",
        "révolutionnaire", "jamais vu", "détruit", "humilie", "explose")
    val low = normalize(t)
    hot.filter { low.contains(normalize(it)) }
        .forEach { signals.add("Mot sensationnel : « $it »") }
    if (Regex("\\d+\\s*%").containsMatchIn(t))
        signals.add("Pourcentage dans le titre : demander les nombres absolus et la période")
    if (t.split(" ").size <= 4) signals.add("Titre très court : le contexte manque forcément")
    return signals
}

fun prudenceLevel(signals: Int): String = when {
    signals == 0 -> "Titre sobre : vérifier quand même la source et la date."
    signals <= 2 -> "Quelques signaux : lire l'article entier avant de partager."
    else -> "Titre très sensationnel : prudence maximale, recouper avant tout."
}

@Composable
fun ExtraMore(items: List<LeafItem>, text: Color, muted: Color, accent: Color,
              update: (LeafItem) -> Unit, open: (LeafItem) -> Unit) {
    var headline by remember { mutableStateOf("") }
    val signals = headlineSignals(headline)
    HorizontalDivider()
    Text("Analyseur de titre — colle un titre, repère les signaux de prudence :",
        color = text, fontSize = 13.sp, fontWeight = FontWeight.Bold)
    OutlinedTextField(headline, { headline = it }, Modifier.fillMaxWidth(), singleLine = true,
        placeholder = { Text("INCROYABLE : le secret qu'on vous cache !") })
    if (headline.isNotBlank()) {
        signals.forEach { Text("• $it", color = Color(0xFFF59E0B), fontSize = 12.sp) }
        Text(prudenceLevel(signals.size), color = if (signals.size <= 2) accent else Color(0xFFE5484D),
            fontSize = 12.sp, fontWeight = FontWeight.Bold)
    }
    val queue = items.filter { it.status == "À vérifier" }
        .sortedBy { if (it.value > 0) it.value else 50.0 }.take(5)
    if (queue.isNotEmpty()) {
        HorizontalDivider()
        Text("File à vérifier, confiance la plus faible d'abord :",
            color = text, fontSize = 12.sp, fontWeight = FontWeight.Bold)
        queue.forEach { item ->
            TextButton(onClick = { open(item) }) {
                Text("${item.title}" + if (item.value > 0) " · confiance ${item.value.toInt()} %" else "",
                    fontSize = 13.sp)
            }
        }
    }
}
