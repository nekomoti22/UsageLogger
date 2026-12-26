package com.nekomoti.usagelogger

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import com.nekomoti.usagelogger.ui.theme.UsageLoggerTheme
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            UsageLoggerTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    UsageAccessStatus(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun UsageAccessStatus(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val isAllowed = hasUsageAccess(context)

    Text(
        text = if (isAllowed) "使用状況へのアクセス: 許可済み" else "使用状況へのアクセス: 未許可",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
fun UsageAccessStatusTextPreview() {
    UsageLoggerTheme {
    }
}