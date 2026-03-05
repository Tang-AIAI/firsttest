package com.example.firsttest

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Health AI Assistant", fontSize = 24.sp)
                Spacer(modifier = Modifier.height(20.dp))
                Button(onClick = {
                    val intent = Intent(this@MainActivity, AddRecordActivity::class.java)
                    startActivity(intent)
                }) {
                    Text("Add Record")
                }
            }
        }
    }
}
