package com.lukeneedham.languagetransfer.ui.feature.lesson

import com.lukeneedham.languagetransfer.ui.theme.AppTheme
import androidx.compose.runtime.Composable
import androidx.compose.ui.tooling.preview.Preview
import com.lukeneedham.languagetransfer.domain.model.CourseLesson
import com.lukeneedham.languagetransfer.ui.feature.common.LessonScaffold
import com.lukeneedham.languagetransfer.ui.feature.lesson.component.LessonPageAboveButtonContent
import com.lukeneedham.languagetransfer.ui.feature.lesson.component.LessonPageBelowButtonContent
import com.lukeneedham.languagetransfer.ui.feature.lesson.component.LessonPageMainButton
import com.lukeneedham.languagetransfer.ui.feature.lesson.pausepointreport.PausepointReporter
import com.lukeneedham.languagetransfer.ui.util.color.ext.toComposeColors

@Composable
internal fun LessonPageContent(
    lesson: CourseLesson,
    uiState: LessonUiState,
    showDebugLessonControls: Boolean,
    onBack: () -> Unit,
    onMainButtonClick: () -> Unit,
    skipBackward: () -> Unit,
    togglePlaybackSpeed: () -> Unit,
    skipToEnd: () -> Unit,
    onSeek: (Float) -> Unit,
    jumpForward: () -> Unit,
    pausepointReporter: PausepointReporter,
) {
    LessonScaffold(
        lessonNumber = lesson.lessonNumber,
        colors = lesson.colorScheme.toComposeColors(),
        onBack = onBack,
        aboveButtonContent = {
            LessonPageAboveButtonContent(
                state = uiState,
            )
        },
        mainButton = {
            LessonPageMainButton(
                state = uiState,
                onClick = onMainButtonClick,
            )
        },
        belowButtonContent = {
            LessonPageBelowButtonContent(
                state = uiState,
                jumpBackward = skipBackward,
                togglePlaybackSpeed = togglePlaybackSpeed,
                skipToEnd = skipToEnd,
                jumpForward = jumpForward,
                onSeek = onSeek,
                pausepointReporter = pausepointReporter,
                showDebugLessonControls = showDebugLessonControls,
            )
        }
    )
}

@Preview
@Composable
private fun Preview() {
    AppTheme {
        LessonPageContent(
            lesson = MockDataLesson.lesson,
            uiState = MockDataLesson.state,
            onBack = {},
            onMainButtonClick = {},
            skipBackward = {},
            togglePlaybackSpeed = {},
            skipToEnd = {},
            jumpForward = {},
            onSeek = {},
            pausepointReporter = MockDataLesson.pausepointReporter,
            showDebugLessonControls = false,
        )
    }
}