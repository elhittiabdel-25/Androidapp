package app.usulcards.ui

import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardActions
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Search
import androidx.compose.material3.Icon
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.focus.FocusRequester
import androidx.compose.ui.focus.focusRequester
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalFocusManager
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import app.usulcards.data.Card
import app.usulcards.data.ContentRepo
import app.usulcards.data.ProgressStore
import app.usulcards.data.SearchIndex
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.delay
import kotlinx.coroutines.withContext

private const val MAX_RESULTS = 60

/** Search over every card, on the phone: [query] is kept by the caller so a card can be opened and come back from. */
@Composable
internal fun SearchScreen(
    repo: ContentRepo, progress: ProgressStore,
    query: String, onQuery: (String) -> Unit,
    onBack: () -> Unit, onOpen: (String) -> Unit,
) {
    val pal = LocalPalette.current
    val focus = remember { FocusRequester() }
    val focusManager = LocalFocusManager.current
    var index by remember { mutableStateOf<SearchIndex?>(null) }
    var results by remember { mutableStateOf<List<Card>?>(null) }     // null: nothing searched yet
    LaunchedEffect(Unit) {
        if (query.isEmpty()) focus.requestFocus()
        index = withContext(Dispatchers.Default) { SearchIndex(repo.cards) }
    }
    LaunchedEffect(query, index) {
        val ix = index ?: return@LaunchedEffect
        if (query.trim().length < 2) { results = null; return@LaunchedEffect }
        delay(160)      // wait for the typing to pause
        results = withContext(Dispatchers.Default) { ix.find(query) }
    }
    Column(Modifier.fillMaxSize().imePadding()) {
        Row(
            Modifier.fillMaxWidth().padding(start = 8.dp, end = 16.dp, top = 8.dp, bottom = 8.dp),
            verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(4.dp),
        ) {
            Box(
                Modifier.size(48.dp).clip(CircleShape).clickable(onClick = onBack).semantics { contentDescription = "رجوع" },
                contentAlignment = Alignment.Center,
            ) { Text("→", fontSize = 22.sp, color = pal.ink) }
            OutlinedTextField(
                value = query, onValueChange = { onQuery(it.take(80)) },
                modifier = Modifier.weight(1f).focusRequester(focus),
                singleLine = true,
                shape = RoundedCornerShape(14.dp),
                placeholder = { Text("ابحث في البطاقات", color = pal.muted, fontFamily = Fonts.ui, fontSize = 15.sp) },
                textStyle = TextStyle(color = pal.ink, fontSize = 16.sp, fontFamily = Fonts.ui),
                keyboardOptions = KeyboardOptions(imeAction = ImeAction.Search),
                keyboardActions = KeyboardActions(onSearch = { focusManager.clearFocus() }),
                colors = OutlinedTextFieldDefaults.colors(focusedBorderColor = pal.accent, unfocusedBorderColor = pal.line, cursorColor = pal.accent),
            )
        }
        val found = results
        if (found == null || found.isEmpty()) {
            Text(
                if (found == null) "اكتب كلمة أو أكثر، بالتشكيل أو بدونه: التوكل، صلاة السفر، عمر بن الخطاب…"
                else "لم نجد بطاقة فيها هذه الكلمات. جرّب كلمة واحدة أو صيغة أخرى.",
                fontFamily = Fonts.ui, fontSize = 14.sp, lineHeight = 24.sp, color = pal.muted, textAlign = TextAlign.Center,
                modifier = Modifier.fillMaxWidth().padding(horizontal = 32.dp, vertical = 28.dp),
            )
        } else LazyColumn(Modifier.fillMaxSize().padding(horizontal = 16.dp), verticalArrangement = Arrangement.spacedBy(10.dp)) {
            item {
                Text(
                    if (found.size > MAX_RESULTS) "أول $MAX_RESULTS نتيجة من ${found.size}" else "عدد النتائج: ${found.size}",
                    fontFamily = Fonts.ui, fontSize = 13.sp, color = pal.muted,
                )
            }
            items(found.take(MAX_RESULTS), key = { it.id }) { c ->
                Column(
                    Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(pal.surface)
                        .border(1.dp, if (c.id in progress.learned) pal.ok else pal.line, RoundedCornerShape(14.dp))
                        .clickable { focusManager.clearFocus(); onOpen(c.id) }.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Pill(listOfNotNull(repo.sectionTitleOf(c.path), c.path).joinToString(" · "), Color.Transparent, pal.muted, border = pal.line)
                    Text(c.title, fontFamily = Fonts.kufi, fontWeight = FontWeight.Medium, fontSize = 17.sp, lineHeight = 27.sp, color = pal.ink)
                    Text(
                        index?.snippet(c, query) ?: "", fontFamily = Fonts.naskh, fontSize = 15.sp, lineHeight = 27.sp, color = pal.muted,
                        maxLines = 2, overflow = TextOverflow.Ellipsis,
                    )
                }
            }
            item { Box(Modifier.size(16.dp)) }
        }
    }
}

/** The way into search, on the home screen. */
@Composable
internal fun SearchEntry(onClick: () -> Unit) {
    val pal = LocalPalette.current
    Row(
        Modifier.fillMaxWidth().clip(RoundedCornerShape(14.dp)).background(pal.surface).border(1.dp, pal.line, RoundedCornerShape(14.dp))
            .clickable(onClick = onClick).padding(horizontal = 14.dp, vertical = 13.dp),
        verticalAlignment = Alignment.CenterVertically, horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Icon(Icons.Filled.Search, contentDescription = null, tint = pal.muted, modifier = Modifier.size(20.dp))
        Text("ابحث في البطاقات", fontFamily = Fonts.ui, fontSize = 15.sp, color = pal.muted)
    }
}
