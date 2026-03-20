package com.example.quiz_diplom.core.uikit.taskCard

data class TaskCardUiModel(
    val id: Long,
    val title: String,
    val subtitle: String,
    val deadlineText: String,
    val isDeadlineSoon: Boolean,
    val actionType: TaskCardActionType,
)

enum class TaskCardActionType {
    EVALUATE_COLLEAGUE,
    SELF_ASSESSMENT,
}