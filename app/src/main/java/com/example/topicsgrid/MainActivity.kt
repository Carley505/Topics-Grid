package com.example.topicsgrid

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.material3.Card
import androidx.compose.material3.CardColors
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.topicsgrid.model.Topic
import com.example.topicsgrid.ui.theme.TopicsGridTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            TopicsGridTheme {
                Surface(
                    modifier = Modifier
                        .fillMaxSize()
                        .statusBarsPadding()
                ) {
//                    TopicsCard(
//                        Topic(
//                            imageResourceId = R.drawable.architecture,
//                            topicResourceId = R.string.architecture,
//                            subscribersNumberResourceId = R.string.architecture_sub
//                        )
//                    )
                    TopicsGridApp()
                }
            }
        }
    }
}

@Composable
fun TopicsGridApp() {
    Column() {
        ExampleCard()
    }
}

@Composable
fun TopicsCard(topic: Topic, modifier: Modifier = Modifier) {
    Card(modifier = modifier) {
        Row(modifier = Modifier.background(Color.LightGray).padding(16.dp)) {
            Image(
                painter = painterResource(topic.imageResourceId),
                contentDescription = stringResource(topic.topicResourceId),
                modifier = Modifier.size(80.dp),
                contentScale = ContentScale.Crop
            )
            Column(
                verticalArrangement = Arrangement.Center
            ) {
                Text(
                    text = stringResource(topic.topicResourceId)
                )
                Row() {
                    Icon(
                        painter = painterResource(topic.iconResourceId),
                        contentDescription = stringResource(topic.topicResourceId)
                    )
                    Text(
                        text = stringResource(topic.subscribersNumberResourceId),
                        fontSize = 16.sp,
                    )
                }
            }
        }
    }
}

@Composable
fun ExampleCard() {
    Card(
        colors = CardDefaults.cardColors(
            containerColor = MaterialTheme.colorScheme.surfaceVariant
        ),
        modifier = Modifier.size(width = 240.dp, height = 100.dp)
    ) {
        Text(
            text = "Hello there"
        )
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun AppPreview() {
    TopicsGridTheme() {
//        TopicsCard(
//            Topic(
//                imageResourceId = R.drawable.architecture,
//                topicResourceId = R.string.architecture,
//                subscribersNumberResourceId = R.string.architecture_sub
//            )
//        )
        TopicsGridApp()
    }
}