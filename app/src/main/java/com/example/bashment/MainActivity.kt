package com.example.bashment

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import android.media.Image
import androidx.compose.foundation.Image
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.compose.ui.Alignment
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import com.example.bashment.ui.theme.BashmentTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BashmentTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BirthdayImage ()
                    BirthdayText(
                        modifier = Modifier
                            .padding(paddingValues = innerPadding)
                            .fillMaxSize(),
                        message = "Happy Birthday Ngala!",
                        from = "from Zuri"
                        )
                }
            }
        }
    }
}

@Composable
fun BirthdayImage (modifier: Modifier = Modifier) {
    val image = painterResource(R.drawable.birthdayparty)
    Image(
        painter = image,
        contentDescription = stringResource(R.string.birthday_image),
        modifier = Modifier.fillMaxSize(),
        contentScale = ContentScale.Crop,
        alpha = 0.5f
    )
}

@Composable
fun BirthdayText(message: String, from: String, modifier: Modifier = Modifier) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = message,
            fontSize = 100.sp,
            lineHeight = 116.sp,
            textAlign = TextAlign.Center
        )
        Text(
            text = from,
            fontSize = 36.sp,
            modifier = Modifier
                .padding(all = 16.dp)
                .align(Alignment.End)
        )
    }

}

@Preview(showBackground = true)
@Composable
fun BirthdayPreview() {
    BashmentTheme {
        BirthdayImage()
        BirthdayText(
            message = stringResource(R.string.happy_birthday_ngala),
            from = stringResource(R.string.from_zuri)
        )
    }
}