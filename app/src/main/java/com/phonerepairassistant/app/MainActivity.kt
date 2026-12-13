package com.phonerepairassistant.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Build
import androidx.compose.material.icons.filled.Language
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Security
import androidx.compose.material.icons.filled.Smartphone
import androidx.compose.material.icons.filled.SupportAgent
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent { PhoneRepairApp() }
    }
}

private enum class Lang { HA, EN }

@Composable
fun PhoneRepairApp() {
    var lang by remember { mutableStateOf(Lang.HA) }
    var screen by remember { mutableStateOf("home") }
    val ha = lang == Lang.HA
    val context = LocalContext.current

    MaterialTheme(colorScheme = lightColorScheme()) {
        Scaffold(
            topBar = {
                TopAppBarCompat(
                    title = if (ha) "Phone Repair Assistant" else "Phone Repair Assistant",
                    langLabel = if (ha) "EN" else "HA",
                    onLanguage = { lang = if (ha) Lang.EN else Lang.HA }
                )
            }
        ) { padding ->
            Column(
                modifier = Modifier.padding(padding).fillMaxSize()
                    .verticalScroll(rememberScrollState()).padding(16.dp),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                if (screen == "home") {
                    Text(
                        if (ha) "Barka da zuwa!" else "Welcome!",
                        style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        if (ha) "Kayan taimakon gyaran waya cikin aminci." else
                            "Safe tools and guidance for phone repair."
                    )
                    FeatureCard(
                        icon = { Icon(Icons.Default.Lock, null) },
                        title = if (ha) "PIN da makullin allo" else "PIN & screen lock",
                        body = if (ha) "Matakai masu kiyaye bayanai idan an manta PIN." else
                            "Data-preserving steps when a screen PIN is forgotten.",
                        onClick = { screen = "pin" }
                    )
                    FeatureCard(
                        icon = { Icon(Icons.Default.Security, null) },
                        title = if (ha) "Dawo da Google Account" else "Google Account recovery",
                        body = if (ha) "Jagorar dawo da asusu ta hanyar hukuma." else
                            "Official account recovery guidance.",
                        onClick = { screen = "google" }
                    )
                    FeatureCard(
                        icon = { Icon(Icons.Default.Smartphone, null) },
                        title = if (ha) "Binciken waya" else "Phone diagnostics",
                        body = if (ha) "Jerin abubuwan da za a duba kafin gyara." else
                            "A checklist to inspect before repair.",
                        onClick = { screen = "diagnostics" }
                    )
                    FeatureCard(
                        icon = { Icon(Icons.Default.SupportAgent, null) },
                        title = if (ha) "Taimakon ƙwararru" else "Professional help",
                        body = if (ha) "Yaushe za a kai waya cibiyar gyara." else
                            "When to consult an authorized repair center.",
                        onClick = { screen = "support" }
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        if (ha) "Muhimmi: Wannan app ba ya fasa PIN ko kewaye kariyar Google. Wasu hanyoyin na iya goge bayanai." else
                            "Important: This app does not crack PINs or bypass Google security. Some recovery methods may erase data.",
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.error
                    )
                } else {
                    OutlinedButton(onClick = { screen = "home" }) {
                        Text(if (ha) "← Komawa gida" else "← Back home")
                    }
                    when (screen) {
                        "pin" -> PinGuide(ha)
                        "google" -> GoogleGuide(ha, onOpen = {
                            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://accounts.google.com/signin/recovery")))
                        })
                        "diagnostics" -> DiagnosticsGuide(ha)
                        "support" -> SupportGuide(ha, onOpen = {
                            context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse("https://www.carlcare.com/")))
                        })
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun TopAppBarCompat(title: String, langLabel: String, onLanguage: () -> Unit) {
    TopAppBar(
        title = { Text(title, fontWeight = FontWeight.Bold) },
        actions = {
            TextButton(onClick = onLanguage) {
                Icon(Icons.Default.Language, contentDescription = null)
                Spacer(Modifier.width(4.dp))
                Text(langLabel)
            }
        }
    )
}

@Composable
private fun FeatureCard(
    icon: @Composable () -> Unit,
    title: String,
    body: String,
    onClick: () -> Unit
) {
    Card(onClick = onClick, modifier = Modifier.fillMaxWidth()) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            icon()
            Spacer(Modifier.width(12.dp))
            Column(Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                Spacer(Modifier.height(4.dp))
                Text(body, style = MaterialTheme.typography.bodyMedium)
            }
        }
    }
}

@Composable
private fun GuideCard(title: String, body: String) {
    Card(modifier = Modifier.fillMaxWidth()) {
        Column(Modifier.padding(16.dp)) {
            Text(title, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
            Spacer(Modifier.height(6.dp))
            Text(body)
        }
    }
}

@Composable
private fun PinGuide(ha: Boolean) {
    Text(if (ha) "Manta PIN? Fara da waɗannan matakai" else "Forgot PIN? Start with these steps",
        style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
    GuideCard(
        if (ha) "1. Kare bayanai" else "1. Protect data",
        if (ha) "Kada ka yi Factory Reset, flashing, ko bootloader unlock idan kana son kiyaye hotuna da fayiloli." else
            "Do not factory reset, flash firmware, or unlock the bootloader if you need to preserve photos and files."
    )
    GuideCard(
        if (ha) "2. Dakatar da gwajin PIN da yawa" else "2. Avoid repeated guesses",
        if (ha) "Gwada kawai PIN ɗin da mai waya ya tuna da tabbaci. Gwaje-gwaje da yawa na iya ƙara lokacin kullewa." else
            "Only try a PIN the owner confidently remembers. Repeated guesses can increase lockout time."
    )
    GuideCard(
        if (ha) "3. Bincika madadin bayanai" else "3. Check backups",
        if (ha) "Daga wata na'ura, bincika Google Photos ko sauran wuraren ajiyar bayanai da mai waya ya riga ya saita." else
            "From another device, check Google Photos or other backups the owner previously configured."
    )
    GuideCard(
        if (ha) "4. Tuntuɓi cibiyar gyara" else "4. Contact authorized support",
        if (ha) "Ba a da hanyar hukuma ta gama-gari da ke cire PIN a kowace waya ba tare da buɗe ta ba. Ka nemi cibiyar gyara ta tabbatar da tasirin aikin ga bayanai kafin ta fara." else
            "There is no universal official method to remove every phone PIN without unlocking it. Ask a repair center to confirm data impact before proceeding."
    )
}

@Composable
private fun GoogleGuide(ha: Boolean, onOpen: () -> Unit) {
    Text(if (ha) "Dawo da Google Account" else "Recover a Google Account",
        style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
    GuideCard(
        if (ha) "Yi amfani da hanyar hukuma" else "Use the official recovery page",
        if (ha) "Shigar da adireshin Gmail da aka sani, sannan bi umarnin Google. Kada ka ba kowa kalmar sirri ko lambar tabbatarwa." else
            "Enter the Gmail address you know and follow Google's prompts. Never share passwords or verification codes."
    )
    Button(onClick = onOpen, modifier = Modifier.fillMaxWidth()) {
        Text(if (ha) "Buɗe Google Account Recovery" else "Open Google Account Recovery")
    }
    GuideCard(
        if (ha) "Idan wayar ta nuna FRP" else "If the phone shows FRP",
        if (ha) "Bayan factory reset, wasu wayoyi na buƙatar Google Account da aka yi amfani da shi a baya. Mai asusun ya dawo da asusunsa; kada a yi ƙoƙarin kewaye kariyar." else
            "After a factory reset, some phones require a Google Account previously used on the device. The account owner should recover it; do not bypass the protection."
    )
}

@Composable
private fun DiagnosticsGuide(ha: Boolean) {
    Text(if (ha) "Jerin binciken waya" else "Phone inspection checklist",
        style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
    val items = if (ha) listOf(
        "Duba fashewar allo ko matsalar taɓawa",
        "Duba cajin waya da kebul",
        "Bincika ko wayar tana yin zafi fiye da kima",
        "Duba sararin ajiya idan za a iya shiga",
        "Tambayi mai waya izini kafin kowane gyara"
    ) else listOf(
        "Inspect screen cracks and touch response",
        "Check charging port and cable",
        "Look for unusual overheating",
        "Check storage if the phone can be accessed",
        "Get owner permission before any repair"
    )
    items.forEachIndexed { index, item ->
        var checked by remember { mutableStateOf(false) }
        Card {
            Row(Modifier.fillMaxWidth().padding(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Checkbox(checked = checked, onCheckedChange = { checked = it })
                Spacer(Modifier.width(8.dp))
                Text("${index + 1}. $item")
            }
        }
    }
}

@Composable
private fun SupportGuide(ha: Boolean, onOpen: () -> Unit) {
    Text(if (ha) "Taimakon ƙwararru" else "Professional support",
        style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
    GuideCard(
        if (ha) "Kafin kai waya" else "Before taking the phone in",
        if (ha) "Faɗa musu cewa bayanai su ne fifiko. Ka nemi su bayyana ko aikin zai goge bayanai kuma kada su fara sai ka amince." else
            "Tell them preserving data is the priority. Ask whether the procedure will erase data and do not authorize it until you agree."
    )
    Button(onClick = onOpen, modifier = Modifier.fillMaxWidth()) {
        Text(if (ha) "Buɗe shafin Carlcare" else "Open Carlcare website")
    }
}
