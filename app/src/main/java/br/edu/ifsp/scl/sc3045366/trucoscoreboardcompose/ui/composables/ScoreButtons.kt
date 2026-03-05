package br.edu.ifsp.scl.sc3045366.trucoscoreboardcompose.ui.composables

import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp

@Composable
fun ScoreButtons(onAddPoint: (Int) -> Unit) {
    Row {
        Button(onClick = { onAddPoint(1) }, modifier = Modifier.padding(4.dp)) {
            Text(text = "+1")
        }
        Button(onClick = { onAddPoint(3) }, modifier = Modifier.padding(4.dp)) {
            Text(text = "+3")
        }
    }
}