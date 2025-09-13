package com.example.hrblns

import android.content.Intent
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.hrblns.ui.theme.HrblnsTheme

class StartScreen : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.start)

        val buttonGoToEncyclopedia = findViewById<Button>(R.id.viewEncyclopediaButton)
        buttonGoToEncyclopedia.setOnClickListener {
            val intent = Intent(this, encyclopedia::class.java) // Assuming your encyclopedia activity is named EncyclopediaActivity
            startActivity(intent)
        }
    }
}
