package com.autoasistan.app

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Cloud
import androidx.compose.material.icons.filled.Directions
import androidx.compose.material.icons.filled.Movie
import androidx.compose.material.icons.filled.MusicNote
import androidx.compose.material.icons.filled.Settings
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
            modifier = Modifier
                .fillMaxSize()
                .padding(20.dp),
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
                        "PEUGEOT EDITION  •  0.1.0",
                        color = Muted,
                        fontSize = 11.sp
                    )
                }
                Icon(
                    imageVector = Icons.Default.Settings,
                    contentDescription = "Ayarlar",
                    tint = Accent,
                    modifier = Modifier.size(30.dp)
                )
            }

            Card(
                colors = CardDefaults.cardColors(containerColor = Panel),
                shape = RoundedCornerShape(22.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(Modifier.padding(18.dp)) {
                    Row(verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Directions, null, tint = Accent)
                        Spacer(Modifier.width(10.dp))
                        Text("NAVİGASYON", color = Accent, fontWeight = FontWeight.Bold)
                    }
                    Spacer(Modifier.height(8.dp))
                    Text("Yoluna Google Maps ile devam et", color = Color.White)
                    Spacer(Modifier.height(14.dp))
                    Button(
                        onClick = {
                            val navigation = Intent(
                                Intent.ACTION_VIEW,
                                Uri.parse("google.navigation:q=")
                            ).setPackage("com.google.android.apps.maps")
                            try {
                                context.startActivity(navigation)
                            } catch (_: Exception) {
                                context.startActivity(
                                    Intent(
                                        Intent.ACTION_VIEW,
                                        Uri.parse("https://maps.google.com")
                                    )
                                )
                            }
                        },
                        colors = ButtonDefaults.buttonColors(containerColor = Accent)
                    ) {
                        Text("Google Maps'i aç", color = Navy)
                    }
                }
            }

            Text("HIZLI ERİŞİM", color = Muted, fontWeight = FontWeight.Bold)
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                FeatureTile(
                    title = "Video",
                    subtitle = "Telefonda oynat",
                    icon = Icons.Default.Movie,
                    modifier = Modifier.weight(1f)
                ) {
                    val pickVideo = Intent(Intent.ACTION_OPEN_DOCUMENT).apply {
                        addCategory(Intent.CATEGORY_OPENABLE)
                        type = "video/*"
                    }
                    context.startActivity(pickVideo)
                }
                FeatureTile(
                    title = "Müzik",
                    subtitle = "Medya uygulamaları",
                    icon = Icons.Default.MusicNote,
                    modifier = Modifier.weight(1f)
                ) {
                    val intent = context.packageManager
                        .getLaunchIntentForPackage("com.google.android.apps.youtube.music")
                        ?: Intent(Intent.ACTION_VIEW, Uri.parse("https://music.youtube.com"))
                    context.startActivity(intent)
                }
            }
            FeatureTile(
                title = "Hava durumu",
                subtitle = "Web üzerinden hava durumu",
                icon = Icons.Default.Cloud,
                modifier = Modifier.fillMaxWidth()
            ) {
                context.startActivity(
                    Intent(Intent.ACTION_VIEW, Uri.parse("https://www.google.com/search?q=hava+durumu"))
                )
            }

            Spacer(Modifier.weight(1f))
            Text(
                "Not: Bu ilk sürüm telefon uygulamasıdır. Android Auto araç ekranı entegrasyonu sonraki geliştirme adımında eklenecek.",
                color = Muted,
                fontSize = 11.sp
            )
        }
    }
}

@Composable
private fun FeatureTile(
    title: String,
    subtitle: String,
    icon: ImageVector,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
) {
    Card(
        onClick = onClick,
        modifier = modifier,
        colors = CardDefaults.cardColors(containerColor = Panel),
        shape = RoundedCornerShape(20.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(8.dp)
        ) {
            Icon(icon, contentDescription = null, tint = Accent, modifier = Modifier.size(28.dp))
            Text(title, color = Color.White, fontWeight = FontWeight.Bold)
            Text(subtitle, color = Muted, fontSize = 11.sp)
        }
    }
}
