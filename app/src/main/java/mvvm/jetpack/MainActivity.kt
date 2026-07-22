package mvvm.jetpack

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.Surface
import androidx.compose.ui.Modifier
import mvvm.jetpack.ui.QuotesApp
import mvvm.jetpack.ui.theme.MVVM_JetpackComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MVVM_JetpackComposeTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    QuotesApp()
                }
            }
        }
    }
}
