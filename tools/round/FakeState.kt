package androidx.compose.runtime

/** Compose's state holders as plain boxes (tools/round/test.sh). */
class Box<T>(var value: T)
fun <T> mutableStateOf(v: T) = Box(v)
fun mutableIntStateOf(v: Int) = Box(v)
fun mutableLongStateOf(v: Long) = Box(v)
fun mutableFloatStateOf(v: Float) = Box(v)
operator fun <T> Box<T>.getValue(o: Any?, p: kotlin.reflect.KProperty<*>): T = value
operator fun <T> Box<T>.setValue(o: Any?, p: kotlin.reflect.KProperty<*>, v: T) { value = v }
