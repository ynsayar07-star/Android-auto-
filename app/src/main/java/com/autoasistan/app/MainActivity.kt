
package com.autoasistan.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

private val Navy = Color(0xFF101B2A)
private val Panel = Color(0xFF1D2D42)
private val Accent = Color(0xFF55C7FF)
private val Muted = Color(0xFFB5C4D5)

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            MaterialTheme(
                colorScheme = darkColorScheme(
                    primary = Accent,
                    background = Navy,
                    surface = Panel
                )
            ) {
                AutoAsistanHome()
            }
        }
    }
}

@Composable
fun AutoAsistanHome() {
    val context = LocalContext.current

    Surface(
        modifier = Modifier.fillMaxSize(),
        color = Navy
    ) {
        Column(
            modifier = Modifier.padding(20.dp),
            verticalArrangement = Arrangement.spacedBy(18.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically
            ) {
                Column {
                    Text(
                        "AUTO ASİSTAN",
                        color = Color.White,
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Black
                    )
                    Text(
                        "PEUGEOT EDITION",
                        color = Muted,
                        fontSize = 11.sp
                    )
                }
                Icon(
                    Icons.Default.DirectionsCar,
                    contentDescription = null,
                    tint = Accent,
                    modifier = Modifier.size(36.dp)
                )
            }

            Card(
                colors = CardDefaults.cardColors(
                    containerColor = Panel
                ),
                shape = RoundedCornerShape(22.dp)
            ) {
                Column(Modifier.padding(18.dp)) {
                    Text(
                        "NAVİGASYON",
                        color = Accent,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(Modifier.height(8.dp))
                    Text(
                        "Google Maps ile yol tarifi",
                        color = Color.White
                    )
                    Spacer(Modifier.height(12.dp))
                    Button(onClick = {
                        val intent = Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse("google.navigation:q=")
                        ).setPackage(
                            "com.google.android.apps.maps"
                        )
                        try {
                            context.startActivity(intent)
                        } catch (_: Exception) {
                            context.startActivity(
                                Intent(
                                    Intent.ACTION_VIEW,
                                    Uri.parse("https://maps.google.com")
                                )
                            )
                        }
                    }) {
                        Text("Google Maps'i aç")
                    }
                }
            }

            Text(
                "HIZLI ERİŞİM",
                color = Muted,
                fontWeight = FontWeight.Bold
            )

            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                FeatureTile(
                    "Video", "Telefonda oynat",
                    Icons.Default.Movie,
                    Modifier.weight(1f)
                ) {
                    val intent = Intent(
                        Intent.ACTION_OPEN_DOCUMENT
                    ).apply {
                        addCategory(Intent.CATEGORY_OPENABLE)
                        type = "video/*"
                    }
                    context.startActivity(intent)
                }

                FeatureTile(
                    "Müzik", "Müzik uygulaması",
                    Icons.Default.MusicNote,
                    Modifier.weight(1f)
                ) {
                    val intent = context.packageManager
                        .getLaunchIntentForPackage(
                            "com.google.android.apps.youtube.music"
                        ) ?: Intent(
                            Intent.ACTION_VIEW,
                            Uri.parse("https://music.youtube.com")
                        )
                    context.startActivity(intent)
                }
            }

            FeatureTile(
                "Hava Durumu",
                "Güncel hava bilgisi",
                Icons.Default.Cloud,
                Modifier.fillMaxWidth()
            ) {
                context.startActivity(
                    Intent(
                        Intent.ACTION_VIEW,
                        Uri.parse("https://www.google.com/search?q=hava+durumu")
                    )
                )
            }

            Spacer(Modifier.weight(1f))

            Text(
                "AUTO ASİSTAN • PREMIUM",
                color = Muted,
                fontSize = 11.sp
            )
        }
    }
}

@Composable
fun FeatureTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = Panel
        ),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(
                icon,
                contentDescription = null,
                tint = Accent,
                modifier = Modifier.size(28.dp)
            )
            Text(
                title,
                color = Color.White,
                fontWeight = FontWeight.Bold
            )
            Text(
                subtitle,
                color = Muted,
                fontSize = 11.sp
            )
        }
    }
}

        }
    }
}

@Composable
fun FeatureTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = modifier,
        colors = CardDefaults.cardColors(
            containerColor = Panel
        ),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(icon, null, tint = Accent,
                modifier = Modifier.size(28.dp))
            Text(title, color = Color.White,
                fontWeight = FontWeight.Bold)
            Text(subtitle, color = Muted,
                fontSize = 11.sp)
        }
    }
}
