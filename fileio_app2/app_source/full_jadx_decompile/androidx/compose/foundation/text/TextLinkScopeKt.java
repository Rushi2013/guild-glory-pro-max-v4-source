package androidx.compose.foundation.text;
/* compiled from: TextLinkScope.kt */
@kotlin.Metadata(d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u0001*\u0004\u0018\u00010\u0002H\u0002*\u0018\b\u0000\u0010\u0003\"\b\u0012\u0004\u0012\u00020\u00050\u00042\b\u0012\u0004\u0012\u00020\u00050\u0004¨\u0006\u0006"}, d2 = {"isNullOrEmpty", "", "Landroidx/compose/ui/text/TextLinkStyles;", "LinkRange", "Landroidx/compose/ui/text/AnnotatedString$Range;", "Landroidx/compose/ui/text/LinkAnnotation;", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextLinkScopeKt {
    public static final /* synthetic */ boolean access$isNullOrEmpty(androidx.compose.ui.text.TextLinkStyles r0) {
            boolean r0 = isNullOrEmpty(r0)
            return r0
    }

    private static final boolean isNullOrEmpty(androidx.compose.ui.text.TextLinkStyles r1) {
            if (r1 == 0) goto L1d
            androidx.compose.ui.text.SpanStyle r0 = r1.getStyle()
            if (r0 != 0) goto L1b
            androidx.compose.ui.text.SpanStyle r0 = r1.getFocusedStyle()
            if (r0 != 0) goto L1b
            androidx.compose.ui.text.SpanStyle r0 = r1.getHoveredStyle()
            if (r0 != 0) goto L1b
            androidx.compose.ui.text.SpanStyle r1 = r1.getPressedStyle()
            if (r1 != 0) goto L1b
            goto L1d
        L1b:
            r1 = 0
            goto L1e
        L1d:
            r1 = 1
        L1e:
            return r1
    }
}
