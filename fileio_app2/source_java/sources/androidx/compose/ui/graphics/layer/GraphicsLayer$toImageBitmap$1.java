package androidx.compose.ui.graphics.layer;
/* compiled from: AndroidGraphicsLayer.android.kt */
@kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
@kotlin.coroutines.jvm.internal.DebugMetadata(c = "androidx.compose.ui.graphics.layer.GraphicsLayer", f = "AndroidGraphicsLayer.android.kt", i = {}, l = {848}, m = "toImageBitmap", n = {}, s = {})
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class GraphicsLayer$toImageBitmap$1 extends kotlin.coroutines.jvm.internal.ContinuationImpl {
    int label;
    /* synthetic */ java.lang.Object result;
    final /* synthetic */ androidx.compose.ui.graphics.layer.GraphicsLayer this$0;

    GraphicsLayer$toImageBitmap$1(androidx.compose.ui.graphics.layer.GraphicsLayer r1, kotlin.coroutines.Continuation<? super androidx.compose.ui.graphics.layer.GraphicsLayer$toImageBitmap$1> r2) {
            r0 = this;
            r0.this$0 = r1
            r0.<init>(r2)
            return
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final java.lang.Object invokeSuspend(java.lang.Object r2) {
            r1 = this;
            r1.result = r2
            int r2 = r1.label
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r2 = r2 | r0
            r1.label = r2
            androidx.compose.ui.graphics.layer.GraphicsLayer r2 = r1.this$0
            r0 = r1
            kotlin.coroutines.Continuation r0 = (kotlin.coroutines.Continuation) r0
            java.lang.Object r2 = r2.toImageBitmap(r0)
            return r2
    }
}
