package tech.kaustubhdeshpande.ganesh.presentation.components

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import org.jetbrains.compose.resources.stringResource
import tech.kaustubhdeshpande.ganesh.designsystem.components.UserInput
import tech.kaustubhdeshpande.ganesh.designsystem.components.modals.AppDialog
import tech.kaustubhdeshpande.ganesh.designsystem.components.modals.DialogType
import tech.kaustubhdeshpande.ganesh.generated.resources.Res
import tech.kaustubhdeshpande.ganesh.generated.resources.ai_content_report_btn_dialog_confirm
import tech.kaustubhdeshpande.ganesh.generated.resources.ai_content_report_btn_dialog_dismiss
import tech.kaustubhdeshpande.ganesh.generated.resources.ai_content_report_dialog_input_label
import tech.kaustubhdeshpande.ganesh.generated.resources.ai_content_report_dialog_message
import tech.kaustubhdeshpande.ganesh.generated.resources.ai_content_report_dialog_title

@Composable
fun ReportDialog(
    onDismiss: () -> Unit,
    onSubmitReport: (String) -> Unit,
) {
    var reportText by rememberSaveable { mutableStateOf("") }

    AppDialog(
        title = stringResource(Res.string.ai_content_report_dialog_title),
        text = stringResource(Res.string.ai_content_report_dialog_message),
        type = DialogType.ERROR,
        content = {
            UserInput(
                label = stringResource(Res.string.ai_content_report_dialog_input_label),
                value = reportText,
                onValueChange = { reportText = it },
            )
        },
        image = {},
        btnConfirmText = stringResource(Res.string.ai_content_report_btn_dialog_confirm),
        btnDismissText = stringResource(Res.string.ai_content_report_btn_dialog_dismiss),
        onConfirm = { onSubmitReport(reportText) },
        onDismiss = onDismiss,
    )
}
