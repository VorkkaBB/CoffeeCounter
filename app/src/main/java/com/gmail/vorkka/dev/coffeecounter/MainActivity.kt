package com.gmail.vorkka.dev.coffeecounter

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp


val CoffeeCream = Color(0xFFF3ECE0)
val CoffeeDarkBrown = Color(0xFF49351E)
val BlackBackground = Color(0xFF000000)

@Composable
fun CustomCoffeeTheme(
    content: @Composable () -> Unit
) {
    val darkColorScheme = darkColorScheme(
        primary = CoffeeCream,
        onPrimary = CoffeeDarkBrown,
        background = BlackBackground,
        surface = BlackBackground,
        onSurface = CoffeeCream
    )

    MaterialTheme(
        colorScheme = darkColorScheme,
        typography = Typography(),
        content = content
    )
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            CustomCoffeeTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    CoffeeScreen()
                }
            }
        }
    }
}

@Composable
fun CoffeeScreen() {
    var cupCount by remember { mutableStateOf(0) }

    CoffeeCounter(
        count = cupCount,
        onIncrement = { cupCount++ },
        onReset = { cupCount = 0 }
    )
}

@Composable
fun CoffeeCounter(
    count: Int,
    onIncrement: () -> Unit,
    onReset: () -> Unit,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {

        Box(
            modifier = Modifier
                .size(200.dp)
                .shadow(elevation = 12.dp, shape = RoundedCornerShape(16.dp))
                .clip(RoundedCornerShape(16.dp))
                .background(Color.White)
                .border(2.dp, Color(0xFFD7CCC8), RoundedCornerShape(16.dp))
        ) {
            Image(
                painter = painterResource(id = R.drawable.coffee_image),
                contentDescription = stringResource(id = R.string.coffee_image_description),
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize()
            )
        }

        Spacer(modifier = Modifier.height(24.dp))

        Text(
            text = stringResource(id = R.string.coffee_count_text, count),
            fontSize = 24.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSurface
        )

        Spacer(modifier = Modifier.height(16.dp))

        if (count >= 10) {
            Text(
                text = stringResource(id = R.string.too_much_caffeine_warning),
                color = Color.Red,
                fontSize = 18.sp,
                fontWeight = FontWeight.Medium
            )
            Spacer(modifier = Modifier.height(16.dp))
        }

        Row(
            horizontalArrangement = Arrangement.spacedBy(16.dp)
        ) {
            Button(onClick = onIncrement) {
                Text(
                    text = stringResource(id = R.string.add_cup_button),
                    color = MaterialTheme.colorScheme.onPrimary
                )
            }

            OutlinedButton(onClick = onReset) {
                Text(
                    text = stringResource(id = R.string.reset_button),
                    color = MaterialTheme.colorScheme.primary
                )
            }
        }
    }
}

@Preview(showBackground = true, name = "Estado Inicial (Negro)")
@Composable
fun CoffeeScreenPreview() {
    CustomCoffeeTheme {
        CoffeeScreen()
    }
}

@Preview(showBackground = true, name = "Con Advertencia (12 Tazas)")
@Composable
fun CoffeeCounterWarningPreview() {
    CustomCoffeeTheme {
        CoffeeCounter(
            count = 12,
            onIncrement = {},
            onReset = {}
        )
    }
}