package androidx.compose.ui.text.platform;
/* compiled from: Dispatcher.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0014\u0010\u0000\u001a\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"FontCacheManagementDispatcher", "Lkotlinx/coroutines/CoroutineDispatcher;", "getFontCacheManagementDispatcher", "()Lkotlinx/coroutines/CoroutineDispatcher;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class DispatcherKt {
    private static final kotlinx.coroutines.CoroutineDispatcher FontCacheManagementDispatcher = null;

    static {
            kotlinx.coroutines.MainCoroutineDispatcher r0 = kotlinx.coroutines.Dispatchers.getMain()
            kotlinx.coroutines.CoroutineDispatcher r0 = (kotlinx.coroutines.CoroutineDispatcher) r0
            androidx.compose.ui.text.platform.DispatcherKt.FontCacheManagementDispatcher = r0
            return
    }

    public static final kotlinx.coroutines.CoroutineDispatcher getFontCacheManagementDispatcher() {
            kotlinx.coroutines.CoroutineDispatcher r0 = androidx.compose.ui.text.platform.DispatcherKt.FontCacheManagementDispatcher
            return r0
    }
}
