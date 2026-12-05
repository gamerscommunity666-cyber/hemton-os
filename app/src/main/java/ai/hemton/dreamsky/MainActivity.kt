
package ai.hemton.dreamsky

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.blur
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DreamSkyScreen()
        }
    }
}

@Composable
fun DreamSkyScreen() {
    val skyTop = Color(0xFF8CCCF5)
    val skyBottom = Color(0xFFEAF8FF)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(
                Brush.verticalGradient(
                    colors = listOf(
                        skyTop,
                        Color(0xFFB9E3FA),
                        skyBottom
                    )
                )
            )
    ) {
        // Soft atmospheric glow
        Box(
            modifier = Modifier
                .size(230.dp)
                .offset(x = 170.dp, y = 90.dp)
                .blur(65.dp)
                .background(Color.White.copy(alpha = 0.55f), CircleShape)
        )

        Column(
            modifier = Modifier
                .fillMaxSize()
                .statusBarsPadding()
                .navigationBarsPadding()
                .padding(horizontal = 24.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "SATURDAY, DECEMBER 5",
                color = Color(0xFF315B78),
                fontSize = 12.sp,
                fontWeight = FontWeight.Medium,
                letterSpacing = 2.sp
            )

            Spacer(modifier = Modifier.height(10.dp))

            Text(
                text = "9:42",
                color = Color.White,
                fontSize = 76.sp,
                fontWeight = FontWeight.Light
            )

            Text(
                text = "A beautiful day begins.",
                color = Color(0xFF416B86),
                fontSize = 15.sp
            )

            Spacer(modifier = Modifier.height(34.dp))

            // Glass-style information widget
            GlassPanel(
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(modifier = Modifier.padding(20.dp)) {
                    Text(
                        text = "DREAM SKY",
                        color = Color(0xFF47718B),
                        fontSize = 11.sp,
                        letterSpacing = 2.sp,
                        fontWeight = FontWeight.Bold
                    )
                    Spacer(modifier = Modifier.height(8.dp))
                    Text(
                        text = "Your world,",
                        color = Color(0xFF234D69),
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Light
                    )
                    Text(
                        text = "beautifully connected.",
                        color = Color(0xFF234D69),
                        fontSize = 25.sp,
                        fontWeight = FontWeight.Medium
                    )
                }
            }

            Spacer(modifier = Modifier.weight(1f))

            // Floating Hemton AI orb placeholder
            Box(
                modifier = Modifier
                    .size(76.dp)
                    .shadow(18.dp, CircleShape)
                    .background(
                        Brush.linearGradient(
                            listOf(
                                Color.White.copy(alpha = 0.95f),
                                Color(0xFF8BD7F5),
                                Color(0xFFB9E9FF)
                            )
                        ),
                        CircleShape
                    ),
                contentAlignment = Alignment.Center
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .background(
                            Brush.radialGradient(
                                listOf(
                                    Color.White,
                                    Color(0xFF8CCFF2),
                                    Color(0xFF56A9DD)
                                )
                            ),
                            CircleShape
                        )
                )
            }

            Spacer(modifier = Modifier.height(24.dp))

            // Dock placeholder
            GlassPanel(
                modifier = Modifier.fillMaxWidth()
            ) {
                Row(
                    modifier = Modifier
                        .fillMaxWidth()
                        .padding(vertical = 17.dp, horizontal = 22.dp),
                    horizontalArrangement = Arrangement.SpaceEvenly,
                    verticalAlignment = Alignment.CenterVertically
                ) {
                    DockIcon("Phone", "P")
                    DockIcon("Messages", "M")
                    DockIcon("Browser", "B")
                    DockIcon("Apps", "A")
                }
            }
        }
    }
}

@Composable
fun GlassPanel(
    modifier: Modifier = Modifier,
    content: @Composable () -> Unit
) {
    Box(
        modifier = modifier
            .shadow(12.dp, RoundedCornerShape(28.dp))
            .background(
                Color.White.copy(alpha = 0.42f),
                RoundedCornerShape(28.dp)
            )
    ) {
        content()
    }
}

@Composable
fun DockIcon(label: String, symbol: String) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Box(
            modifier = Modifier
                .size(48.dp)
                .background(
                    Color.White.copy(alpha = 0.75f),
                    RoundedCornerShape(16.dp)
                ),
            contentAlignment = Alignment.Center
        ) {
            Text(
                text = symbol,
                color = Color(0xFF39749B),
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        }
        Spacer(modifier = Modifier.height(5.dp))
        Text(
            text = label,
            color = Color(0xFF315B78),
            fontSize = 10.sp
        )
    }
}
