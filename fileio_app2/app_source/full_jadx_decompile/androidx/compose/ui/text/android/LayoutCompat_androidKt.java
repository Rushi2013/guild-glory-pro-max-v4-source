package androidx.compose.ui.text.android;
/* compiled from: LayoutCompat.android.kt */
@kotlin.Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u001a\u001e\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\b\u0001\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¨\u0006\u0006"}, d2 = {"getLineForOffset", "", "Landroid/text/Layout;", "offset", "upstream", "", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class LayoutCompat_androidKt {
    public static final int getLineForOffset(android.text.Layout r2, int r3, boolean r4) {
            if (r3 > 0) goto L4
            r2 = 0
            return r2
        L4:
            java.lang.CharSequence r0 = r2.getText()
            int r0 = r0.length()
            if (r3 < r0) goto L15
            int r2 = r2.getLineCount()
            int r2 = r2 + (-1)
            return r2
        L15:
            int r0 = r2.getLineForOffset(r3)
            int r1 = r2.getLineStart(r0)
            int r2 = r2.getLineEnd(r0)
            if (r1 == r3) goto L26
            if (r2 == r3) goto L26
            return r0
        L26:
            if (r1 != r3) goto L2d
            if (r4 == 0) goto L32
            int r0 = r0 + (-1)
            goto L32
        L2d:
            if (r4 == 0) goto L30
            goto L32
        L30:
            int r0 = r0 + 1
        L32:
            return r0
    }
}
