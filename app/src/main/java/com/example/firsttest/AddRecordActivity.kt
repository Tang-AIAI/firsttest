package com.example.firsttest

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class AddRecordActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            Column(modifier = Modifier.padding(16.dp)) {
                Text("Add Medical Record", fontSize = 24.sp)
                Spacer(modifier = Modifier.height(16.dp))
                TextField(value = "", onValueChange = {}, label = { Text("Hospital Name") })
                Spacer(modifier = Modifier.height(8.dp))
                TextField(value = "", onValueChange = {}, label = { Text("Cost") })
                Spacer(modifier = Modifier.height(16.dp))
                Button(onClick = { /* 先不用实现保存 */ }) {
                    Text("Save")
                }
            }
        }
    }
}
