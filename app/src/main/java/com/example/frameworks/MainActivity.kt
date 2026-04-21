package com.example.frameworks

import android.os.Bundle
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat

data class MobileFramework(
    val name: String,
    val approachType: String,
    val mainLanguage: String,
    val purpose: String
)

class MainActivity : AppCompatActivity() {

    private val frameworks = listOf(
        MobileFramework(
            name = "Android (Native)",
            approachType = "Нативный",
            mainLanguage = "Kotlin",
            purpose = "Разработка Android-приложений с полным доступом к платформе"
        ),
        MobileFramework(
            name = "Flutter",
            approachType = "Кроссплатформенный",
            mainLanguage = "Dart",
            purpose = "Единая кодовая база для Android/iOS с собственным UI-движком"
        ),
        MobileFramework(
            name = "React Native",
            approachType = "Кроссплатформенный",
            mainLanguage = "JavaScript / TypeScript",
            purpose = "Мобильные приложения на базе React с доступом к нативным модулям"
        ),
        MobileFramework(
            name = "Kotlin Multiplatform",
            approachType = "Мультиплатформенный (shared logic)",
            mainLanguage = "Kotlin",
            purpose = "Общий бизнес-слой для Android/iOS при нативном UI"
        )
    )

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main)) { view, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())
            view.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom)
            insets
        }

        val frameworksText = findViewById<TextView>(R.id.frameworksText)
        frameworksText.text = frameworks.mapIndexed { index, item ->
            "${index + 1}. ${item.name}\n" +
                    "   Тип подхода: ${item.approachType}\n" +
                    "   Основной язык: ${item.mainLanguage}\n" +
                    "   Назначение: ${item.purpose}"
        }.joinToString(separator = "\n\n")
    }
}