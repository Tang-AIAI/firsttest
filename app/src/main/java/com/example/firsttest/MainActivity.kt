package com.example.firsttest

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import android.widget.Toast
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

                // 原有按钮：跳转到 AddRecordActivity
                Button(onClick = {
                    val intent = Intent(this@MainActivity, AddRecordActivity::class.java)
                    startActivity(intent)
                }) {
                    Text("Add Record")
                }

                Spacer(modifier = Modifier.height(16.dp))

                // 新增按钮：打开微信
                Button(onClick = {
                    val intent = Intent(Intent.ACTION_VIEW, Uri.parse("weixin://"))
                    intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
                    try {
                        startActivity(intent)
                    } catch (e: Exception) {
                        Toast.makeText(this@MainActivity, "微信未安装", Toast.LENGTH_SHORT).show()
                    }
                    /*val intent = packageManager.getLaunchIntentForPackage("com.tencent.mm")
                    if (intent != null) {
                        startActivity(intent)
                    } else {
                        val intentIntl = packageManager.getLaunchIntentForPackage("com.tencent.wechat")
                        if (intentIntl != null) {
                            startActivity(intentIntl)
                        } else {
                            Toast.makeText(this@MainActivity, "微信未安装", Toast.LENGTH_SHORT).show()
                        }
                    }*/
                }) {
                    Text("Open WeChat")
                }
            }
        }
    }

    fun openWeChat() {
        try {
            // 先尝试普通版
            val intent = Intent()
            intent.setClassName("com.tencent.mm", "com.tencent.mm.ui.LauncherUI")
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK
            startActivity(intent)
        } catch (e: Exception) {
            try {
                // 如果普通版失败，尝试国际版
                val intentIntl = Intent()
                intentIntl.setClassName("com.tencent.wechat", "com.tencent.mm.ui.LauncherUI")
                intentIntl.flags = Intent.FLAG_ACTIVITY_NEW_TASK
                startActivity(intentIntl)
            } catch (e2: Exception) {
                Toast.makeText(this, "微信未安装或无法启动", Toast.LENGTH_SHORT).show()
            }
        }
    }
}
