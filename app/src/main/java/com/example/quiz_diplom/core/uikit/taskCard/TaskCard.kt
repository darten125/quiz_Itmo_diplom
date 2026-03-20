package com.example.quiz_diplom.core.uikit.taskCard

import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.quiz_diplom.R
import com.example.quiz_diplom.core.uikit.QuizdiplomTheme



@Composable
fun TaskCard(
    taskData: TaskCardUiModel,
    onClick: () -> Unit,
    modifier: Modifier = Modifier
        .fillMaxWidth(),
) {
    Card (
        modifier = modifier,
        colors = CardDefaults.cardColors().copy(
            containerColor = Color.White
        ),
        elevation = CardDefaults.elevatedCardElevation(),
        shape = RoundedCornerShape( 20.dp),
    ) {
        Column(
            modifier = Modifier.padding(
                start = 16.dp,
                end = 16.dp,
                top = 24.dp,
                bottom = 24.dp
            )
        ) {
            Row {
                TaskIcon(
                    actionType = taskData.actionType,
                    modifier = Modifier
                        .size(20.dp))
                Spacer(modifier = Modifier.size(8.dp))
                Text(
                    text = taskData.title,
                    style = MaterialTheme.typography.bodyLarge,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onSecondary,
                )
            }
            Spacer(modifier = Modifier.size(10.dp))
            Text(
                text = taskData.subtitle,
                style = MaterialTheme.typography.bodySmall,
                color = MaterialTheme.colorScheme.onBackground,
            )
            Spacer(modifier = Modifier.size(8.dp))
            DeadlineText(
                taskData.deadlineText,
                taskData.isDeadlineSoon,
            )
            Spacer(modifier = Modifier.size(12.dp))
            Button(
                onClick = onClick,
                colors = ButtonDefaults.buttonColors(
                    containerColor = MaterialTheme.colorScheme.primary
                ),
                shape = RoundedCornerShape(15.dp),
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp),
            ) {
                Text(
                    text = "Начать", // TODO: Перенести в строковые ресурсы
                    style = MaterialTheme.typography.bodyMedium,
                    fontWeight = FontWeight.Bold,
                    color = MaterialTheme.colorScheme.onPrimary,
                )
            }
        }
    }
}

@Composable
private fun DeadlineText(
    deadlineText: String,
    isDeadlineSoon: Boolean,
) {
    val color =
        if (isDeadlineSoon) {
            MaterialTheme.colorScheme.surface
        }
        else {
            MaterialTheme.colorScheme.onBackground
        }
    Text(
        text = deadlineText,
        style = MaterialTheme.typography.bodySmall,
        color = color,
    )
}

@Composable
private fun TaskIcon(
    actionType: TaskCardActionType,
    modifier: Modifier = Modifier,
) {
    val painter = when (actionType) {
        TaskCardActionType.EVALUATE_COLLEAGUE -> painterResource(R.drawable.ic_evaluate_colleague)
        TaskCardActionType.SELF_ASSESSMENT -> painterResource(R.drawable.ic_self_assesstment)
    }
    Image(
        painter = painter,
        contentDescription = "TaskIcon",
        modifier = modifier
    )
}

@Preview(showBackground = true)
@Composable
private fun TaskIconPreview() {
    QuizdiplomTheme {
        Box(modifier = Modifier.padding(10.dp)) {
            TaskIcon(TaskCardActionType.EVALUATE_COLLEAGUE)
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TaskCardEvaluateColleaguePreview() {
    val taskData = TaskCardUiModel(
        id = 1,
        title = "Оценить коллег",
        subtitle = "Незавершенных: 3",
        deadlineText = "Дедлайн: 24.03.2026",
        isDeadlineSoon = false,
        actionType = TaskCardActionType.EVALUATE_COLLEAGUE,
    )
    QuizdiplomTheme {
        Box(modifier = Modifier.padding(10.dp)) {
            TaskCard(
                taskData = taskData,
                onClick = {}
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
private fun TaskCardSelfAssesstmentPreview() {
    val taskData = TaskCardUiModel(
        id = 2,
        title = "Пройти самооценку",
        subtitle = "Вопросов осталось: 5",
        deadlineText = "Дедлайн: 24.03.2026",
        isDeadlineSoon = true,
        actionType = TaskCardActionType.SELF_ASSESSMENT,
    )
    QuizdiplomTheme {
        Box(modifier = Modifier.padding(10.dp)) {
            TaskCard(
                taskData = taskData,
                onClick = {}
            )
        }
    }
}