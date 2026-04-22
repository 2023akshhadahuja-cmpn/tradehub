package com.example.tradehub.ui.screens

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp

@Composable
fun Setting(
    modifier: Modifier = Modifier,
    currentEmail: String = "",
    onChangeEmail: (String) -> Unit = {},
    onChangePassword: (oldPassword: String, newPassword: String) -> Unit = { _, _ -> },
    onBack: () -> Unit = {}
) {
    var newEmail by remember(currentEmail) { mutableStateOf(currentEmail) }
    var oldPassword by remember { mutableStateOf("") }
    var newPassword by remember { mutableStateOf("") }

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        Text(text = "Settings", style = MaterialTheme.typography.headlineSmall)

        OutlinedTextField(
            value = newEmail,
            onValueChange = { newEmail = it },
            label = { Text("Email") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(onClick = { onChangeEmail(newEmail.trim()) }, modifier = Modifier.fillMaxWidth()) {
            Text("Update Email")
        }

        OutlinedTextField(
            value = oldPassword,
            onValueChange = { oldPassword = it },
            label = { Text("Current Password") },
            modifier = Modifier.fillMaxWidth()
        )
        OutlinedTextField(
            value = newPassword,
            onValueChange = { newPassword = it },
            label = { Text("New Password") },
            modifier = Modifier.fillMaxWidth()
        )
        Button(
            onClick = {
                if (oldPassword.isBlank() || newPassword.isBlank()) return@Button
                onChangePassword(oldPassword, newPassword)
                oldPassword = ""
                newPassword = ""
            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Change Password")
        }

        Button(onClick = onBack, modifier = Modifier.fillMaxWidth()) {
            Text("Back")
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun SettingPreview() {
    Setting()
}
