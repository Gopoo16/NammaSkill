package com.example.nammaskill

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import com.example.nammaskill.ui.screens.NammaSkillApp
import com.example.nammaskill.ui.theme.NammaSkillTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            NammaSkillTheme {
                NammaSkillApp()
            }
        }
    }
}
