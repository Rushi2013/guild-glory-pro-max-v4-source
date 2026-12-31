package androidx.compose.ui.text.font;
/* compiled from: AndroidFontLoader.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a\u001a\u0010\u0005\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0082@¢\u0006\u0002\u0010\u0006¨\u0006\u0007"}, d2 = {"load", "Landroid/graphics/Typeface;", "Landroidx/compose/ui/text/font/ResourceFont;", "context", "Landroid/content/Context;", "loadAsync", "(Landroidx/compose/ui/text/font/ResourceFont;Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidFontLoader_androidKt {
    public static final /* synthetic */ android.graphics.Typeface access$load(androidx.compose.ui.text.font.ResourceFont r0, android.content.Context r1) {
            android.graphics.Typeface r0 = load(r0, r1)
            return r0
    }

    public static final /* synthetic */ java.lang.Object access$loadAsync(androidx.compose.ui.text.font.ResourceFont r0, android.content.Context r1, kotlin.coroutines.Continuation r2) {
            java.lang.Object r0 = loadAsync(r0, r1, r2)
            return r0
    }

    private static final android.graphics.Typeface load(androidx.compose.ui.text.font.ResourceFont r0, android.content.Context r1) {
            int r0 = r0.getResId()
            android.graphics.Typeface r0 = androidx.core.content.res.ResourcesCompat.getFont(r1, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            return r0
    }

    private static final java.lang.Object loadAsync(androidx.compose.ui.text.font.ResourceFont r4, android.content.Context r5, kotlin.coroutines.Continuation<? super android.graphics.Typeface> r6) {
            kotlinx.coroutines.CancellableContinuationImpl r0 = new kotlinx.coroutines.CancellableContinuationImpl
            kotlin.coroutines.Continuation r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.intercepted(r6)
            r2 = 1
            r0.<init>(r1, r2)
            r0.initCancellability()
            r1 = r0
            kotlinx.coroutines.CancellableContinuation r1 = (kotlinx.coroutines.CancellableContinuation) r1
            int r2 = r4.getResId()
            androidx.compose.ui.text.font.AndroidFontLoader_androidKt$loadAsync$2$1 r3 = new androidx.compose.ui.text.font.AndroidFontLoader_androidKt$loadAsync$2$1
            r3.<init>(r1, r4)
            androidx.core.content.res.ResourcesCompat$FontCallback r3 = (androidx.core.content.res.ResourcesCompat.FontCallback) r3
            r4 = 0
            androidx.core.content.res.ResourcesCompat.getFont(r5, r2, r3, r4)
            java.lang.Object r4 = r0.getResult()
            java.lang.Object r5 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            if (r4 != r5) goto L2c
            kotlin.coroutines.jvm.internal.DebugProbesKt.probeCoroutineSuspended(r6)
        L2c:
            return r4
    }
}
