

package com.catar.aurelia

import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.catar.aurelia.data.AureliaDatabase
import com.catar.aurelia.data.Memory
import kotlinx.coroutines.launch

private val AureliaDark = Color(0xFF0B0C12)
private val AureliaGold = Color(0xFFD6B477)
private val AureliaCard = Color(0xFF191923)
private val AureliaWhite = Color(0xFFF4EEE5)

@Composable
fun AureliaMemoryChatScreen(
    database: AureliaDatabase
) {
    val dao = database.memoryDao()
    val memories by dao.getAll().collectAsState(
        initial = emptyList()
    )

    val scope = rememberCoroutineScope()

    var message by remember { mutableStateOf("") }
    var title by remember { mutableStateOf("") }
    var content by remember { mutableStateOf("") }
    var category by remember { mutableStateOf("PREFERENCE") }
    var showMemoryForm by remember { mutableStateOf(false) }

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = AureliaDark
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(18.dp)
        ) {
            Text(
                text = "A U R E L I A",
                color = AureliaGold,
                fontSize = 25.sp
            )

            Text(
                text = "YOUR PERSONAL AI COMPANION",
                color = Color.LightGray,
                fontSize = 10.sp
            )

            Spacer(Modifier.height(20.dp))

            Text(
                text = "Ruang Percakapan",
                color = AureliaWhite,
                fontSize = 20.sp
            )

            Spacer(Modifier.height(10.dp))

            Card(
                modifier = Modifier
                    .fillMaxWidth()
                    .weight(1f),
                colors = CardDefaults.cardColors(
                    containerColor = AureliaCard
                ),
                shape = RoundedCornerShape(18.dp)
            ) {
                Column(
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(16.dp)
                ) {
                    Text(
                        text = "❤️ Halo, aku AURELIA.",
                        color = AureliaGold,
                        fontSize = 17.sp
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        text = "Aku siap menemanimu. Sistem AI akan kita hubungkan pada tahap berikutnya.",
                        color = AureliaWhite,
                        fontSize = 14.sp
                    )

                    Spacer(Modifier.height(14.dp))

                    HorizontalDivider(
                        color = Color.DarkGray
                    )

                    Spacer(Modifier.height(12.dp))

                    LazyColumn(
                        modifier = Modifier.weight(1f),
                        reverseLayout = true
                    ) {
                        items(memories) { memory ->
                            Column(
                                modifier = Modifier
                                    .fillMaxWidth()
                                    .padding(vertical = 5.dp)
                                    .background(
                                        Color(0xFF252532),
                                        RoundedCornerShape(12.dp)
                                    )
                                    .padding(12.dp)
                            ) {
                                Text(
                                    text = memory.title,
                                    color = AureliaGold,
                                    fontSize = 14.sp
                                )

                                Text(
                                    text = memory.content,
                                    color = AureliaWhite,
                                    fontSize = 13.sp
                                )

                                TextButton(
                                    onClick = {
                                        scope.launch {
                                            dao.delete(memory.id)
                                        }
                                    }
                                ) {
                                    Text(
                                        "Hapus memori",
                                        color = Color(0xFFFF9999)
                                    )
                                }
                            }
                        }
                    }
                }
            }

            Spacer(Modifier.height(12.dp))

            OutlinedTextField(
                value = message,
                onValueChange = { message = it },
                modifier = Modifier.fillMaxWidth(),
                placeholder = {
                    Text("Tulis pesan untuk AURELIA...")
                },
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = AureliaWhite,
                    unfocusedTextColor = AureliaWhite,
                    focusedBorderColor = AureliaGold,
                    unfocusedBorderColor = Color.Gray
                ),
                shape = RoundedCornerShape(14.dp)
            )

            Spacer(Modifier.height(8.dp))

            Button(
                onClick = {
                    if (message.isNotBlank()) {
                        title = "Pesan pengguna"
                        content = message.trim()
                        category = "CONVERSATION"
                        showMemoryForm = true
                    }
                },
                modifier = Modifier.fillMaxWidth(),
                colors = ButtonDefaults.buttonColors(
                    containerColor = AureliaGold,
                    contentColor = Color.Black
                )
            ) {
                Text("Simpan pesan sebagai memori")
            }

            OutlinedButton(
                onClick = {
                    showMemoryForm = true
                    title = ""
                    content = ""
                    category = "PREFERENCE"
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(
                    "Tambah memori pribadi",
                    color = AureliaGold
                )
            }
        }
    }

    if (showMemoryForm) {
        AlertDialog(
            onDismissRequest = {
                showMemoryForm = false
            },
            title = {
                Text("Simpan Memori AURELIA")
            },
            text = {
                Column {
                    OutlinedTextField(
                        value = title,
                        onValueChange = { title = it },
                        label = { Text("Judul") }
                    )

                    Spacer(Modifier.height(8.dp))

                    OutlinedTextField(
                        value = content,
                        onValueChange = { content = it },
                        label = { Text("Isi memori") }
                    )

                    Spacer(Modifier.height(8.dp))

                    Text(
                        "Kategori: $category",
                        color = AureliaGold
                    )
                }
            },
            confirmButton = {
                TextButton(
                    onClick = {
                        if (
                            title.isNotBlank() &&
                            content.isNotBlank()
                        ) {
                            scope.launch {
                                dao.save(
                                    Memory(
                                        category = category,
                                        title = title.trim(),
                                        content = content.trim()
                                    )
                                )
                            }
                            message = ""
                            showMemoryForm = false
                        }
                    }
                ) {
                    Text("Simpan")
                }
            },
            dismissButton = {
                TextButton(
                    onClick = {
                        showMemoryForm = false
                    }
                ) {
                    Text("Batal")
                }
            }
        )
    }
}
