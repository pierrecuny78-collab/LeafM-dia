package com.leafvibe.leafmedia

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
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
    }
}
