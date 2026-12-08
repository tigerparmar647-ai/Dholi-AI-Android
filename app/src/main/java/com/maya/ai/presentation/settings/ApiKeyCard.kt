package com.maya.ai.presentation.settings

import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.unit.dp
import com.maya.ai.data.datastore.PreferencesManager
import kotlinx.coroutines.launch

@Composable
fun ApiKeyCard() {
    val context = LocalContext.current
    val prefs = remember { PreferencesManager(context) }
    val scope = rememberCoroutineScope()
    var key by remember { mutableStateOf("") }
    var saved by remember { mutableStateOf(false) }
    val current by prefs.openAIApiKey.collectAsState(initial = null)

    Card(modifier = Modifier.fillMaxWidth()) {
        Column(modifier = Modifier.padding(16.dp)) {
            Text("OpenAI API Key", style = MaterialTheme.typography.titleMedium)
            Text(
                if (current.isNullOrBlank()) "Abhi key set nahi hai" else "Key set hai",
                style = MaterialTheme.typography.bodySmall
            )
            Spacer(Modifier.height(8.dp))
            OutlinedTextField(
                value = key,
                onValueChange = { key = it; saved = false },
                label = { Text("sk-...") },
                singleLine = true,
                visualTransformation = PasswordVisualTransformation(),
                modifier = Modifier.fillMaxWidth()
            )
            Spacer(Modifier.height(8.dp))
            Button(
                onClick = {
                    scope.launch { prefs.setOpenAIApiKey(key.trim()); saved = true }
                },
                enabled = key.isNotBlank(),
                modifier = Modifier.fillMaxWidth()
            ) { Text(if (saved) "Saved ✓" else "Save Key") }
        }
    }
}
