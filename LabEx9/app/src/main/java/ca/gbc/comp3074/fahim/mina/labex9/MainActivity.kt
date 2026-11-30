package ca.gbc.comp3074.fahim.mina.labex9

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import ca.gbc.comp3074.fahim.mina.labex9.ui.theme.LabEx9Theme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {

        super.onCreate(savedInstanceState)

        setContent {
            LabEx9Theme {
                ContactApp()
            }
        }
    }
}