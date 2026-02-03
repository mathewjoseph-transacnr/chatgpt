package com.example.dailybibleverse

import android.content.Intent
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import java.time.LocalDate

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            DailyBibleVerseApp()
        }
    }
}

@Composable
private fun DailyBibleVerseApp() {
    val verse = remember { VerseRepository.dailyVerse(LocalDate.now()) }
    Surface(color = MaterialTheme.colorScheme.background) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .padding(24.dp),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            Text(
                text = "Daily Verse",
                style = MaterialTheme.typography.headlineMedium,
                fontWeight = FontWeight.Bold
            )
            Spacer(modifier = Modifier.height(24.dp))
            Text(
                text = "\"${verse.text}\"",
                style = MaterialTheme.typography.titleLarge,
                textAlign = TextAlign.Center
            )
            Spacer(modifier = Modifier.height(16.dp))
            Text(
                text = verse.reference,
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.SemiBold
            )
            Spacer(modifier = Modifier.height(32.dp))
            ShareVerseButton(verse)
        }
    }
}

@Composable
private fun ShareVerseButton(verse: BibleVerse) {
    val context = LocalContext.current
    Button(onClick = {
        val shareIntent = Intent(Intent.ACTION_SEND).apply {
            type = "text/plain"
            putExtra(Intent.EXTRA_TEXT, "${verse.text} — ${verse.reference}")
        }
        context.startActivity(Intent.createChooser(shareIntent, context.getString(R.string.share)))
    }) {
        Text(text = context.getString(R.string.share))
    }
}

private data class BibleVerse(
    val text: String,
    val reference: String
)

private object VerseRepository {
    private val verses = listOf(
        BibleVerse(
            text = "For I know the plans I have for you, declares the Lord, plans for welfare and not for evil, to give you a future and a hope.",
            reference = "Jeremiah 29:11"
        ),
        BibleVerse(
            text = "The Lord is my shepherd; I shall not want.",
            reference = "Psalm 23:1"
        ),
        BibleVerse(
            text = "I can do all things through him who strengthens me.",
            reference = "Philippians 4:13"
        ),
        BibleVerse(
            text = "Be strong and courageous. Do not be frightened, and do not be dismayed, for the Lord your God is with you wherever you go.",
            reference = "Joshua 1:9"
        ),
        BibleVerse(
            text = "And we know that for those who love God all things work together for good.",
            reference = "Romans 8:28"
        ),
        BibleVerse(
            text = "Trust in the Lord with all your heart, and do not lean on your own understanding.",
            reference = "Proverbs 3:5"
        ),
        BibleVerse(
            text = "The steadfast love of the Lord never ceases; his mercies never come to an end.",
            reference = "Lamentations 3:22"
        )
    )

    fun dailyVerse(date: LocalDate): BibleVerse {
        val index = (date.dayOfYear - 1) % verses.size
        return verses[index]
    }
}
