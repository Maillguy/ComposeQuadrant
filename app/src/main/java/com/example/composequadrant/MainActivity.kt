package com.example.composequadrant

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.gestures.snapping.SnapPosition
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Alignment.Horizontal
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.Font
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.composequadrant.ui.theme.ComposeQuadrantTheme
import org.intellij.lang.annotations.JdkConstants

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ComposeQuadrantTheme {
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background)
                {
                    ComposeQuadrantApp(
                        str0 = stringResource(R.string.str0),
                        str1 = stringResource(R.string.str1),
                        str2 = stringResource(R.string.str2),
                        str3 = stringResource(R.string.str3),
                        str4 = stringResource(R.string.str4),
                        str5 = stringResource(R.string.str5),
                        str6 = stringResource(R.string.str6),
                        str7 = stringResource(R.string.str7),
                        modifier = Modifier.padding(16.dp)
                    )
                }
            }
        }
    }
}

@Composable
fun ComposeQuadrantApp(str0: String, str1: String, str2: String, str3: String, str4: String, str5: String, str6: String, str7: String, modifier: Modifier = Modifier) {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(modifier = Modifier.weight(1f).align(Alignment.CenterHorizontally)) {
            Column(modifier = Modifier.fillMaxSize().weight(1f).background(color = Color(0xFFEADDFF)), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = str0,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = modifier
                )
                Text(
                    text = str1,
                    textAlign = TextAlign.Center,
                    modifier = modifier.align(Alignment.CenterHorizontally)
                )
            }
            Column(modifier = Modifier.fillMaxSize().weight(1f).background(color = Color(0xFFD0BCFF)), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = str2,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = modifier
                )
                Text(
                    text = str3,
                    textAlign = TextAlign.Center,
                    modifier = modifier
                )
            }

        }
        Row(modifier = Modifier.weight(1f).align(Alignment.CenterHorizontally)) {
            Column(modifier = Modifier.fillMaxSize().weight(1f).background(color = Color(0xFFB69DF8)), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = str4,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = modifier
                )
                Text(
                    text = str5,
                    textAlign = TextAlign.Center,
                    modifier = modifier
                )
            }
            Column(modifier = Modifier.fillMaxSize().weight(1f).background(color = Color(0xFFF6EDFF)), verticalArrangement = Arrangement.Center, horizontalAlignment = Alignment.CenterHorizontally) {
                Text(
                    text = str6,
                    fontWeight = FontWeight.Bold,
                    textAlign = TextAlign.Center,
                    modifier = modifier
                )
                Text(
                    text = str7,
                    textAlign = TextAlign.Center,
                    modifier = modifier
                )
            }

        }
    }
}

    @Preview(showBackground = true)
    @Composable
    fun ComposeQuadrantAppPreview() {
        ComposeQuadrantTheme {
            Surface(
                modifier = Modifier.fillMaxSize(),
                color = MaterialTheme.colorScheme.background
            )
            {
                ComposeQuadrantApp(
                    str0 = stringResource(R.string.str0),
                    str1 = stringResource(R.string.str1),
                    str2 = stringResource(R.string.str2),
                    str3 = stringResource(R.string.str3),
                    str4 = stringResource(R.string.str4),
                    str5 = stringResource(R.string.str5),
                    str6 = stringResource(R.string.str6),
                    str7 = stringResource(R.string.str7),
                    modifier = Modifier.padding(16.dp)
                )
            }
        }
    }
