package dev.rodrigo.levelupbunpo.ui.welcome

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import dev.rodrigo.levelupbunpo.R

@Composable
fun WelcomeScreen(
    modifier: Modifier = Modifier,
    onStartQuiz: () -> Unit,
    onShowAchievements: () -> Unit
) {
    Column(
        modifier = modifier.fillMaxSize(),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = stringResource(R.string.welcome_message_welcome_screen),
            style = MaterialTheme.typography.headlineMedium
        )
        Spacer(modifier = Modifier.height(32.dp))
        MenuButton(
            text = stringResource(R.string.start_quiz_welcome_screen),
            onClick = onStartQuiz
        )
        Spacer(modifier = Modifier.height(16.dp))
        MenuButton(
            text = stringResource(R.string.view_achievements_welcome_screen,),
            onClick = onShowAchievements
        )
    }
}

@Composable
fun MenuButton(
    text: String,
    modifier: Modifier = Modifier,
    onClick: () -> Unit
){
    Button(
        onClick = onClick,
        modifier = modifier
            .height(56.dp)
            .width(256.dp),
        shape = MaterialTheme.shapes.large
    ) {
        Text(
            text = text,
            style = MaterialTheme.typography.titleLarge
        )
    }
}

@Preview(showBackground = true)
@Composable
fun WelcomeScreenPreview() {
    WelcomeScreen(
        onStartQuiz = {},
        onShowAchievements = {}
    )
}

@Preview(showBackground = true)
@Composable
fun MenuButtonPreview() {
    MenuButton(
        text = "Start Quiz",
        onClick = {}
    )
}