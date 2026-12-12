package com.leafvibe.leafmedia
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import org.json.JSONArray
import org.json.JSONObject
class MainActivity:ComponentActivity(){override fun onCreate(savedInstanceState:Bundle?){super.onCreate(savedInstanceState);setContent{MediaScreen()}}}
@OptIn(ExperimentalMaterial3Api::class)
@Composable fun MediaScreen(){
 val ctx=androidx.compose.ui.platform.LocalContext.current;val prefs=remember{ctx.getSharedPreferences("leafmedia",0)}
 var title by remember{mutableStateOf("")};var source by remember{mutableStateOf("")};var claim by remember{mutableStateOf("")};var notes by remember{mutableStateOf("")};var category by remember{mutableStateOf("Actualité")};var state by remember{mutableStateOf("À vérifier")};var msg by remember{mutableStateOf("")}
 fun load():List<String>{return try{val a=JSONArray(prefs.getString("records","[]"));(0 until a.length()).map{a.getString(it)}}catch(e:Exception){emptyList()}}
 var records by remember{mutableStateOf(load())}
 MaterialTheme(colorScheme=lightColorScheme(primary=Color(0xFF28734A),secondary=Color(0xFF9A704B))){Scaffold(topBar={CenterAlignedTopAppBar(title={Text("LeafMédia")})}){p->Column(Modifier.fillMaxSize().padding(p).padding(16.dp),verticalArrangement=Arrangement.spacedBy(8.dp)){
 Text("Veille et analyse des médias",style=MaterialTheme.typography.titleLarge);Text("Classe les informations, conserve les sources et distingue ce qui est confirmé de ce qui reste à vérifier.")
 Row(horizontalArrangement=Arrangement.spacedBy(4.dp)){listOf("Actualité","Science","Culture","Technologie","Économie","Autre").forEach{FilterChip(selected=category==it,onClick={category=it},label={Text(it)})}}
 OutlinedTextField(title,{title=it},label={Text("Titre / sujet")},modifier=Modifier.fillMaxWidth());OutlinedTextField(source,{source=it},label={Text("Média ou source")},modifier=Modifier.fillMaxWidth());OutlinedTextField(claim,{claim=it},label={Text("Information à examiner")},modifier=Modifier.fillMaxWidth(),minLines=2)
 Row(horizontalArrangement=Arrangement.spacedBy(4.dp)){listOf("À vérifier","Confirmé","Contredit","Opinion").forEach{FilterChip(selected=state==it,onClick={state=it},label={Text(it)})}}
 OutlinedTextField(notes,{notes=it},label={Text("Notes / éléments de preuve")},modifier=Modifier.fillMaxWidth(),minLines=2)
 Button(onClick={if(title.isBlank()||claim.isBlank())msg="Ajoute un titre et l’information à examiner." else{val o=JSONObject().put("title",title).put("source",source).put("claim",claim).put("category",category).put("state",state).put("notes",notes);records=(listOf(o.toString())+records).take(100);prefs.edit().putString("records",JSONArray(records).toString()).apply();title="";source="";claim="";notes="";msg="Analyse enregistrée sur cet appareil."}},modifier=Modifier.fillMaxWidth()){Text("Enregistrer l’analyse")};if(msg.isNotEmpty())Text(msg)
 Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween){Text("Carnet de veille",style=MaterialTheme.typography.titleMedium);TextButton(onClick={records=emptyList();prefs.edit().remove("records").apply()}){Text("Effacer")}}
 LazyColumn(verticalArrangement=Arrangement.spacedBy(7.dp)){items(records){raw->val o=JSONObject(raw);ElevatedCard(Modifier.fillMaxWidth()){Column(Modifier.padding(10.dp),verticalArrangement=Arrangement.spacedBy(3.dp)){Text(o.optString("title"),style=MaterialTheme.typography.titleMedium);Text(o.optString("category")+" • "+o.optString("state"));Text("Source : "+o.optString("source"));Text(o.optString("claim"));if(o.optString("notes").isNotBlank())Text("Notes : "+o.optString("notes"))}}}}
 }}}}