
package com.senks.scriptable

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Background = Color(0xFF101114)
private val Panel = Color(0xFF1B1D22)
private val Accent = Color(0xFF58A6FF)
private val Muted = Color(0xFF9297A1)

data class ScriptItem(
    val name: String,
    val code: String
)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            ScriptableApp()
        }
    }
}

@Composable
fun ScriptableApp() {
    var selectedTab by remember { mutableIntStateOf(0) }
    var showDialog by remember { mutableStateOf(false) }

    val scripts = remember {
        mutableStateListOf(
            ScriptItem(
                "Hello World",
                "console.log('Hello from Scriptable!');"
            ),
            ScriptItem(
                "My First Script",
                "const date = new Date();\nconsole.log(date);"
            )
        )
    }

    MaterialTheme(
        colorScheme = darkColorScheme(
            primary = Accent,
            background = Background,
            surface = Panel
        )
    ) {
        Scaffold(
            containerColor = Background,
            bottomBar = {
                NavigationBar(
                    containerColor = Panel
                ) {
                    val tabs = listOf(
                        "Scripts",
                        "Gallery",
                        "Settings"
                    )

                    val icons = listOf("⌘", "▦", "⚙")

                    tabs.forEachIndexed { index, title ->
                        NavigationBarItem(
                            selected = selectedTab == index,
                            onClick = {
                                selectedTab = index
                            },
                            icon = {
                                Text(
                                    icons[index],
                                    fontSize = 21.sp
                                )
                            },
                            label = {
                                Text(title)
                            }
                        )
                    }
                }
            },
            floatingActionButton = {
                if (selectedTab == 0) {
                    FloatingActionButton(
                        onClick = {
                            showDialog = true
                        },
                        containerColor = Accent,
                        contentColor = Color.Black
                    ) {
                        Text("+", fontSize = 28.sp)
                    }
                }
            }
        ) { padding ->

            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(padding)
                    .padding(horizontal = 20.dp)
            ) {
                Spacer(Modifier.height(24.dp))

                Text(
                    "SCRIPTABLE",
                    color = Muted,
                    fontSize = 12.sp,
                    fontWeight = FontWeight.Bold,
                    letterSpacing = 3.sp
                )

                Spacer(Modifier.height(8.dp))

                Text(
                    when (selectedTab) {
                        0 -> "My Scripts"
                        1 -> "Gallery"
                        else -> "Settings"
                    },
                    color = Color.White,
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold
                )

                Spacer(Modifier.height(22.dp))

                when (selectedTab) {
                    0 -> {
                        Text(
                            "${scripts.size} scripts",
                            color = Muted,
                            fontSize = 14.sp
                        )

                        Spacer(Modifier.height(14.dp))

                        LazyColumn(
                            verticalArrangement =
                                Arrangement.spacedBy(12.dp)
                        ) {
                            items(scripts) { script ->
                                ScriptCard(script)
                            }
                        }
                    }

                    1 -> {
                        EmptySection(
                            "Widget Gallery",
                            "Your widget collection will appear here."
                        )
                    }

                    2 -> {
                        EmptySection(
                            "Settings",
                            "Application settings will appear here."
                        )
                    }
                }
            }

            if (showDialog) {
                var name by remember {
                    mutableStateOf("")
                }

                AlertDialog(
                    onDismissRequest = {
                        showDialog = false
                    },
                    containerColor = Panel,
                    title = {
                        Text("New Script")
                    },
                    text = {
                        OutlinedTextField(
                            value = name,
                            onValueChange = { name = it },
                            label = {
                                Text("Script name")
                            },
                            singleLine = true
                        )
                    },
                    confirmButton = {
                        TextButton(
                            onClick = {
                                if (name.isNotBlank()) {
                                    scripts.add(
                                        ScriptItem(
                                            name.trim(),
                                            "console.log('Hello World');"
                                        )
                                    )
                                    showDialog = false
                                }
                            }
                        ) {
                            Text("Create")
                        }
                    },
                    dismissButton = {
                        TextButton(
                            onClick = {
                                showDialog = false
                            }
                        ) {
                            Text("Cancel")
                        }
                    }
                )
            }
        }
    }
}

@Composable
fun ScriptCard(script: ScriptItem) {
    Card(
        modifier = Modifier
            .fillMaxWidth()
            .clickable { },
        colors = CardDefaults.cardColors(
            containerColor = Panel
        ),
        shape = RoundedCornerShape(16.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(18.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Box(
                modifier = Modifier
                    .size(44.dp)
                    .background(
                        Color(0xFF263B55),
                        RoundedCornerShape(12.dp)
                    ),
                contentAlignment = Alignment.Center
            ) {
                Text(
                    "JS",
                    color = Accent,
                    fontWeight = FontWeight.Bold
                )
            }

            Spacer(Modifier.width(14.dp))

            Column {
                Text(
                    script.name,
                    color = Color.White,
                    fontWeight = FontWeight.SemiBold,
                    fontSize = 16.sp
                )

                Spacer(Modifier.height(4.dp))

                Text(
                    "JavaScript",
                    color = Muted,
                    fontSize = 12.sp
                )
            }

            Spacer(Modifier.weight(1f))

            Text(
                "›",
                color = Muted,
                fontSize = 26.sp
            )
        }
    }
}

@Composable
fun EmptySection(
    title: String,
    description: String
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .padding(top = 70.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            title,
            color = Color.White,
            fontSize = 20.sp,
            fontWeight = FontWeight.Bold
        )

        Spacer(Modifier.height(8.dp))

        Text(
            description,
            color = Muted,
            fontSize = 14.sp
        )
    }
}
