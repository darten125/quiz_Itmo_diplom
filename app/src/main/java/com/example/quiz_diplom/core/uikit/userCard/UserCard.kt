package com.example.quiz_diplom.core.uikit.userCard

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil.compose.rememberAsyncImagePainter
import com.example.quiz_diplom.R
import com.example.quiz_diplom.core.uikit.QuizdiplomTheme


@Composable
fun UserCard(
    userData: UserCardUiModel,
    modifier: Modifier = Modifier
        .fillMaxWidth()
        .height(170.dp)
) {
    Card(
        modifier = modifier,
        colors = CardDefaults.cardColors().copy(
            containerColor = Color.White
        ),
        elevation = CardDefaults.elevatedCardElevation(),
        shape = RoundedCornerShape(20.dp)
    ) {
        Row(
            modifier = Modifier
                .fillMaxSize()
                .padding(
                    start = 16.dp,
                    end = 16.dp,
                    ),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.SpaceBetween,
        ) {
            UserImage(userData.urlToImage)
            Spacer(modifier = Modifier.size(10.dp))
            UserCardTextBlock(
                name = userData.name,
                position = userData.position,
                department = userData.department,
            )
        }
    }
}

@Composable
private fun UserImage(
    urlToUserImage: String?,
    modifier: Modifier = Modifier
        .size(75.dp)
        .clip(CircleShape),
) {
    val painter = if (!urlToUserImage.isNullOrBlank()) {
        rememberAsyncImagePainter(model = urlToUserImage)
    } else {
        painterResource(R.drawable.user_photo_default)
    }

    Image(
        painter = painter,
        contentDescription = "UserPhoto",
        contentScale = ContentScale.Crop,
        modifier = modifier,
    )
}

@Composable
private fun UserCardTextBlock(
    name: String,
    position: String,
    department: String,
    modifier: Modifier = Modifier
        .fillMaxSize(),
) {
    Column(
        modifier = modifier,
        verticalArrangement = Arrangement.Center,
    ) {
        Text(
            text = name,
            style = MaterialTheme.typography.bodyLarge,
            fontWeight = FontWeight.Bold,
            color = MaterialTheme.colorScheme.onSecondary,
        )
        Spacer(modifier = Modifier.size(10.dp))
        Text(
            text = position,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onBackground,
        )
        Spacer(modifier = Modifier.size(5.dp))
        Text(
            text = department,
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onBackground  ,
        )
    }
}

@Preview(showBackground = true)
@Composable
private fun UserCardPreview() {
    val userData = UserCardUiModel(
        userId = 1,
        name = "Береснев Артем Дмитриевич",
        position = "Профессор кафедры информационных технологий",
        department = "Факультет вычислительной математики и кибернетики",
        urlToImage = null,
    )

    QuizdiplomTheme {
        Box(modifier = Modifier.padding(32.dp)) {
            UserCard(
                userData = userData,
            )
        }
    }
}
