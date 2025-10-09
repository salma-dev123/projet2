package com.solicode.livecoding.ui

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.solicode.livecoding.ui.Person
import kotlin.text.isNotBlank
import kotlin.text.isNotEmpty
import kotlin.text.trim

@Composable
fun PersonScreen() {
    val persons = remember { mutableStateListOf<Person>() }


    var input by rememberSaveable { mutableStateOf("") }

    Column(
        modifier = Modifier
            .padding(16.dp)
            .fillMaxSize()
    ) {
        OutlinedTextField(
            value = input,
            onValueChange = { input = it },
            label = { Text("Prénom") },
            singleLine = true,
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(Modifier.height(12.dp))


        Button(
            onClick = {
                val name = input.trim()
                if (name.isNotEmpty()) {
                    persons.add(Person(name))
                    input = ""
                }
            },
            enabled = input.isNotBlank()
        ) {
            Text("Ajouter")
        }


        Spacer(Modifier.height(16.dp))

        LazyColumn(modifier = Modifier.fillMaxSize()) {
            items(persons) { p ->
                Text(
                    text = "👤 ${p.name}",
                    style = MaterialTheme.typography.bodyLarge,
                    modifier = Modifier.padding(8.dp)
                )
            }
        }
    }
}
