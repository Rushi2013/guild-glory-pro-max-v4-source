package androidx.compose.foundation.text.handwriting;
/* compiled from: HandwritingHandler.android.kt */
@kotlin.Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0001¨\u0006\u0002"}, d2 = {"handwritingHandler", "Landroidx/compose/ui/Modifier;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class HandwritingHandler_androidKt {
    public static final androidx.compose.ui.Modifier handwritingHandler(androidx.compose.ui.Modifier r1) {
            boolean r0 = androidx.compose.foundation.text.handwriting.StylusHandwriting_androidKt.isStylusHandwritingSupported()
            if (r0 == 0) goto L11
            androidx.compose.foundation.text.handwriting.HandwritingHandlerElement r0 = new androidx.compose.foundation.text.handwriting.HandwritingHandlerElement
            r0.<init>()
            androidx.compose.ui.Modifier r0 = (androidx.compose.ui.Modifier) r0
            androidx.compose.ui.Modifier r1 = r1.then(r0)
        L11:
            return r1
    }
}
