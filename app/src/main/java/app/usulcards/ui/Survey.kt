package app.usulcards.ui

import android.content.ActivityNotFoundException
import android.content.Context
import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

/*
 * "What would you like to see next?" Asked after a learned card, from the 3rd day of use, at most twice
 * (the second time a week after the first), never again once sent (ProgressStore.surveyDue).
 * The app has no network access and collects no data: «إرسال» opens the Google Form in the browser with the
 * choices filled in, and the user sends it from there. The chip texts must match the form's options exactly.
 */
private const val SURVEY_FORM = "https://docs.google.com/forms/d/e/1FAIpQLSdNf2s8QxFIDCsKpVpVn7JJjbW1Edb-UJXBm71yT8hfW7yhYw/viewform"
private const val ENTRY_TOPICS = "entry.1218487174"
private const val ENTRY_OTHER = "entry.852300237"

internal val SURVEY_TOPICS = listOf(
    "قصص الأنبياء", "تفسير سور أخرى", "أسماء الله الحسنى", "سير العلماء والتابعين",
    "فقه المرأة", "تربية الأبناء والأسرة", "الموت والقبر والآخرة", "اختبارات ومراجعات أكثر",
)

private fun surveyUrl(topics: List<String>, other: String): Uri {
    val b = Uri.parse(SURVEY_FORM).buildUpon().appendQueryParameter("usp", "pp_url")
    topics.forEach { b.appendQueryParameter(ENTRY_TOPICS, it) }
    if (other.isNotBlank()) b.appendQueryParameter(ENTRY_OTHER, other.trim())
    return b.build()
}

private fun openSurvey(ctx: Context, uri: Uri): Boolean = try {
    ctx.startActivity(Intent(Intent.ACTION_VIEW, uri).addFlags(Intent.FLAG_ACTIVITY_NEW_TASK))
    true
} catch (e: ActivityNotFoundException) {
    false
}

@OptIn(ExperimentalMaterial3Api::class, ExperimentalLayoutApi::class)
@Composable
internal fun SurveySheet(onSent: () -> Unit, onDismiss: () -> Unit) {
    val pal = LocalPalette.current
    val ctx = LocalContext.current
    val picked = remember { mutableStateListOf<String>() }
    var other by remember { mutableStateOf("") }
    var hint by remember { mutableStateOf<String?>(null) }
    ModalBottomSheet(onDismissRequest = onDismiss, sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true), containerColor = pal.bg) {
        Column(Modifier.fillMaxWidth().verticalScroll(rememberScrollState()).imePadding().padding(horizontal = 16.dp).padding(bottom = 24.dp), verticalArrangement = Arrangement.spacedBy(12.dp)) {
            Text("ماذا تحب أن ترى بعد ذلك؟", color = pal.ink, fontSize = 18.sp, fontFamily = Fonts.ui)
            Text("اختر ما يهمك، يمكنك اختيار أكثر من واحد", color = pal.muted, fontSize = 14.sp, fontFamily = Fonts.ui)
            FlowRow(horizontalArrangement = Arrangement.spacedBy(8.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                SURVEY_TOPICS.forEach { t ->
                    val on = t in picked
                    Box(
                        Modifier.clip(RoundedCornerShape(50))
                            .background(if (on) pal.accentSoft else pal.surface)
                            .border(BorderStroke(1.dp, if (on) pal.accent else pal.line), RoundedCornerShape(50))
                            .clickable { if (on) picked.remove(t) else picked.add(t); hint = null }
                            .padding(horizontal = 14.dp, vertical = 8.dp),
                    ) { Text(t, color = if (on) pal.accent else pal.ink, fontSize = 14.sp, fontFamily = Fonts.ui) }
                }
            }
            OutlinedTextField(
                value = other,
                onValueChange = { other = it.take(200); hint = null },
                modifier = Modifier.fillMaxWidth(),
                singleLine = true,
                placeholder = { Text("كتاب أو موضوع آخر؟ (اختياري)", color = pal.muted, fontFamily = Fonts.ui) },
                textStyle = TextStyle(color = pal.ink, fontSize = 15.sp, fontFamily = Fonts.ui),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = pal.accent, unfocusedBorderColor = pal.line, cursorColor = pal.accent),
            )
            hint?.let { Text(it, color = pal.warn, fontSize = 13.sp, fontFamily = Fonts.ui) }
            Text("سيُفتح النموذج في المتصفح، اضغط فيه «إرسال». لا نجمع اسمك ولا بريدك.", color = pal.muted, fontSize = 12.sp, fontFamily = Fonts.ui)
            Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
                Box(
                    Modifier.weight(1f).clip(RoundedCornerShape(12.dp)).background(pal.accent)
                        .clickable {
                            if (picked.isEmpty() && other.isBlank()) {
                                hint = "اختر موضوعًا واحدًا على الأقل، أو اكتب اقتراحك"
                            } else if (openSurvey(ctx, surveyUrl(SURVEY_TOPICS.filter { it in picked }, other))) {
                                onSent()
                            } else {
                                hint = "لم نجد متصفحًا لفتح النموذج"
                            }
                        }
                        .padding(vertical = 12.dp),
                    contentAlignment = androidx.compose.ui.Alignment.Center,
                ) { Text("إرسال", color = pal.bg, fontSize = 16.sp, fontFamily = Fonts.ui) }
                Box(
                    Modifier.clip(RoundedCornerShape(12.dp)).border(BorderStroke(1.dp, pal.line), RoundedCornerShape(12.dp))
                        .clickable { onDismiss() }
                        .padding(horizontal = 20.dp, vertical = 12.dp),
                    contentAlignment = androidx.compose.ui.Alignment.Center,
                ) { Text("لاحقًا", color = pal.ink, fontSize = 16.sp, fontFamily = Fonts.ui) }
            }
        }
    }
}
