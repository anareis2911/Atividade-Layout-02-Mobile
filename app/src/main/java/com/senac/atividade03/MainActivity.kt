package com.senac.atividade03

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.senac.atividade03.ui.theme.Atividade03Theme
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.width
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Atividade03Theme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    ModernArtUI()
                }
            }
        }
    }
}

@Composable
fun ModernArtUI() {
    Row(
        modifier = Modifier
            .fillMaxSize()
            .padding(8.dp)
    ) {

        // COLUNA ESQUERDA
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
        ) {

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(Color(0xFF6C7BB0))
            )

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(Color(0xFFD84C93))
            )
        }

        Spacer(modifier = Modifier.width(8.dp))

        // COLUNA DIREITA
        Column(
            modifier = Modifier
                .weight(1f)
                .fillMaxHeight()
        ) {

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(Color(0xFFC62828))
            )

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(Color(0xFFD9D9D9))
            )

            Box(
                modifier = Modifier
                    .weight(1f)
                    .fillMaxWidth()
                    .background(Color(0xFF2E3F8F))
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    Atividade03Theme {
        ModernArtUI()
    }
}