package br.edu.ifsp.scl.sc3045366.trucoscoreboardcompose

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import br.edu.ifsp.scl.sc3045366.trucoscoreboardcompose.ui.composables.ScoreButtons
import br.edu.ifsp.scl.sc3045366.trucoscoreboardcompose.ui.theme.TrucoScoreBoardComposeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            TrucoScoreBoardComposeTheme {
                Surface(modifier = Modifier.fillMaxSize()) {
                    TrucoPanel()
                }
            }
        }
    }
}

@Composable
fun TrucoPanel() {
    val context = LocalContext.current
    var scoreA by remember { mutableIntStateOf(0) }
    var scoreB by remember { mutableIntStateOf(0) }
    var gameStatus by remember { mutableStateOf("") }

    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "Truco Score Board",
            fontSize = 36.sp,
            fontWeight = FontWeight.ExtraBold,
            color = MaterialTheme.colorScheme.primary
        )

        Spacer(modifier = Modifier.height(100.dp))

        if (gameStatus.isNotEmpty()) {Text(
            text = gameStatus,
            fontSize = 22.sp,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.secondary
        )
            Spacer(modifier = Modifier.height(24.dp))
        }

        TeamScoreView(
            name = stringResource(R.string.team_a),
            score = scoreA,
            onScoreChange = { points ->
                if (scoreA < 12 && scoreB < 12) {
                    scoreA += points
                    if (scoreA == 11) {
                        gameStatus = context.getString(R.string.hand_of_11, "Team A")
                    } else if (scoreA >= 12) {
                        gameStatus = context.getString(R.string.winner, "Team A")
                    }
                }
            }
        )

        HorizontalDivider(
            modifier = Modifier.padding(vertical = 24.dp).fillMaxWidth(0.8f),
            thickness = 2.dp,
            color = MaterialTheme.colorScheme.outlineVariant
        )

        TeamScoreView(
            name = stringResource(R.string.team_b),
            score = scoreB,
            onScoreChange = { points ->
                if (scoreA < 12 && scoreB < 12) {
                    scoreB += points
                    if (scoreB == 11) {
                        gameStatus = context.getString(R.string.hand_of_11, "Team B")
                    } else if (scoreB >= 12) {
                        gameStatus = context.getString(R.string.winner, "Team B")
                    }
                }
            }
        )

        Spacer(modifier = Modifier.height(100.dp))

        Button(onClick = {
            scoreA = 0
            scoreB = 0
            gameStatus = ""
        }) {
            Text(text = stringResource(R.string.reset))
        }
    }
}

@Composable
fun TeamScoreView(name: String, score: Int, onScoreChange: (Int) -> Unit) {
    Column(horizontalAlignment = Alignment.CenterHorizontally) {
        Text(text = name, fontSize = 20.sp)
        Text(text = score.toString(), fontSize = 50.sp, fontWeight = FontWeight.Black)
        ScoreButtons(onAddPoint = onScoreChange)
    }
}