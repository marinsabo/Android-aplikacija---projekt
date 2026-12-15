package hr.cimeri.app

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import hr.cimeri.app.ui.auth.AuthRoute
import hr.cimeri.app.ui.theme.CimeriTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            CimeriTheme {
                AuthRoute()
            }
        }
    }
}
