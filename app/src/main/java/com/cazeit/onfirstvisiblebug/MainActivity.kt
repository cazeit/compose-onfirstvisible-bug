package com.cazeit.onfirstvisiblebug

import android.os.Bundle
import android.util.Log
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.onFirstVisible
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Scaffold { innerPadding ->
                Surface(
                    modifier = Modifier
                        .fillMaxSize(),
                ) {
                    Column(
                        modifier = Modifier
                            .verticalScroll(rememberScrollState())
                            .padding(innerPadding),
                        verticalArrangement = Arrangement.spacedBy(24.dp),
                    ) {
                        Text("Hello World!", style = MaterialTheme.typography.displayLarge)
                        Column {
                            repeat(20) {
                                LongRow(it)
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LongRow(index: Int) {
    Column {
        Text(
            "Row $index",
            modifier = Modifier
                .padding(horizontal = 8.dp)
                .padding(bottom = 8.dp),
        )
        Row(
            modifier = Modifier
                .horizontalScroll(rememberScrollState()),
            horizontalArrangement = Arrangement.spacedBy(16.dp),
        ) {
            Spacer(Modifier.width(0.dp))
            repeat(4) {
                Box(
                    modifier = Modifier
                        .width(164.dp)
                        .background(Color.Red)
                        .padding(horizontal = 24.dp, vertical = 48.dp)
                        .onFirstVisible {
                            Log.d("BoxDebug", "Box $index:$it first visible")
                        },
                    contentAlignment = Alignment.Center,
                ) {
                    Text("Hello World!")
                }
            }
            Spacer(Modifier.width(0.dp))
        }
    }
}
