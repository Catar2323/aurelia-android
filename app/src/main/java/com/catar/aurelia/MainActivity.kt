

package com.catar.aurelia

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import com.catar.aurelia.data.AureliaDatabase
import com.catar.aurelia.data.DatabaseProvider

class MainActivity : ComponentActivity() {

    private lateinit var database: AureliaDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        database = DatabaseProvider.getDatabase(applicationContext)

        setContent {
            MaterialTheme {
                Surface {
                    Text("AURELIA ❤️ Database Connected")
                }
            }
        }
    }
}
