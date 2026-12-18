package com.beceyy.prep

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.MenuBook
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.material.icons.rounded.Home
import androidx.compose.material.icons.rounded.Quiz
import androidx.compose.material.icons.rounded.Notifications
import androidx.compose.material.icons.rounded.CheckCircle
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.beceyy.prep.ui.components.AmbientBackground
import com.beceyy.prep.ui.components.FloatingGlassNav
import com.beceyy.prep.ui.components.GlassPanel
import com.beceyy.prep.ui.components.NavItem
import com.beceyy.prep.ui.theme.BeceyyPrepTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BeceyyPrepTheme {
                BeceyyPrepApp()
            }
        }
    }
}

private val navItems = listOf(
    NavItem("Home", Icons.Rounded.Home),
    NavItem("Past Qs", Icons.AutoMirrored.Rounded.MenuBook),
    NavItem("CBT", Icons.Rounded.Quiz),
    NavItem("Progress", Icons.Rounded.BarChart),
)

private data class Subject(val name: String, val questions: Int, val done: Float)

// NECO BECE (Nigeria) subjects. No questions are loaded yet, so counts start at 0.
private val subjects = listOf(
    "English Language", "Mathematics", "Basic Science", "Basic Technology",
    "Social Studies", "Civic Education", "Computer Studies (ICT)",
    "Agricultural Science", "Business Studies", "Home Economics",
    "Religious Studies", "French", "Yoruba", "Igbo", "Hausa",
    "Cultural and Creative Arts", "Physical and Health Education",
).map { Subject(it, 0, 0f) }

@Composable
fun BeceyyPrepApp() {
    var selected by remember { mutableIntStateOf(0) }

    Box(Modifier.fillMaxSize().background(MaterialTheme.colorScheme.background)) {
        AmbientBackground(
            base = MaterialTheme.colorScheme.background,
            glow = MaterialTheme.colorScheme.primary,
            modifier = Modifier.fillMaxSize(),
        )

        Box(Modifier.fillMaxSize().statusBarsPadding()) {
            when (selected) {
                0 -> HomeScreen()
                1 -> PlaceholderScreen("Past Questions", "Browse BECE past questions by subject and year.")
                2 -> PlaceholderScreen("CBT Practice", "Timed computer-based test practice.")
                else -> PlaceholderScreen("Progress", "Track scores and weak topics over time.")
            }
        }

        FloatingGlassNav(
            items = navItems,
            selected = selected,
            onSelect = { selected = it },
            modifier = Modifier.align(Alignment.BottomCenter).navigationBarsPadding(),
        )
    }
}

@Composable
private fun HomeScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize(),
        contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 12.dp, bottom = 120.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp),
    ) {
        item { Header() }
        item { HeroCard() }
        item {
            Text(
                "Your subjects",
                style = MaterialTheme.typography.titleLarge,
                modifier = Modifier.padding(top = 6.dp),
            )
        }
        items(subjects) { SubjectCard(it) }
    }
}

@Composable
private fun Header() {
    Row(
        modifier = Modifier.fillMaxWidth(),
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.SpaceBetween,
    ) {
        Column {
            Text("Good day", style = MaterialTheme.typography.bodyMedium, color = MaterialTheme.colorScheme.onSurfaceVariant)
            Text("Beceyy Prep", style = MaterialTheme.typography.headlineMedium)
        }
        GlassPanel(radius = 22) {
            Box(Modifier.padding(12.dp)) {
                Icon(
                    Icons.Rounded.Notifications,
                    contentDescription = "Notifications",
                    tint = MaterialTheme.colorScheme.primary,
                )
            }
        }
    }
}

@Composable
private fun HeroCard() {
    Box(
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(28.dp))
            .background(
                Brush.linearGradient(
                    colors = listOf(MaterialTheme.colorScheme.primary, MaterialTheme.colorScheme.tertiary),
                ),
            )
            .padding(22.dp),
    ) {
        Column {
            Text("Ready for BECE?", style = MaterialTheme.typography.headlineMedium, color = MaterialTheme.colorScheme.onPrimary)
            Spacer(Modifier.height(6.dp))
            Text(
                "Practise NECO BECE past questions, sit mock CBTs and watch your scores climb.",
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onPrimary,
            )
        }
    }
}

@Composable
private fun SubjectCard(subject: Subject) {
    GlassPanel(modifier = Modifier.fillMaxWidth(), radius = 24) {
        Column(Modifier.padding(18.dp)) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.SpaceBetween,
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Row(verticalAlignment = Alignment.CenterVertically) {
                    Icon(
                        Icons.Rounded.CheckCircle,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.primary,
                        modifier = Modifier.height(20.dp),
                    )
                    Spacer(Modifier.width(8.dp))
                    Text(subject.name, style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.SemiBold)
                }
                Text(
                    if (subject.questions == 0) "Coming soon" else "${subject.questions} Qs",
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
            Spacer(Modifier.height(12.dp))
            LinearProgressIndicator(
                progress = { subject.done },
                modifier = Modifier.fillMaxWidth().height(8.dp).clip(RoundedCornerShape(4.dp)),
            )
        }
    }
}

@Composable
private fun PlaceholderScreen(title: String, body: String) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
    ) {
        Text(title, style = MaterialTheme.typography.headlineMedium)
        Spacer(Modifier.height(8.dp))
        Text(body, style = MaterialTheme.typography.bodyLarge, color = MaterialTheme.colorScheme.onSurfaceVariant)
    }
}
