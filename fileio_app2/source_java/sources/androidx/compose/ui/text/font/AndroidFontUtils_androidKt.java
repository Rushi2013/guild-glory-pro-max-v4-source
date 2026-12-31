package androidx.compose.ui.text.font;
/* compiled from: AndroidFontUtils.android.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\"\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\tH\u0000ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a\u0018\u0010\u0005\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\rH\u0000\"\u0018\u0010\u0000\u001a\u00020\u0001*\u00020\u00028@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000f"}, d2 = {"AndroidBold", "Landroidx/compose/ui/text/font/FontWeight;", "Landroidx/compose/ui/text/font/FontWeight$Companion;", "getAndroidBold", "(Landroidx/compose/ui/text/font/FontWeight$Companion;)Landroidx/compose/ui/text/font/FontWeight;", "getAndroidTypefaceStyle", "", "fontWeight", "fontStyle", "Landroidx/compose/ui/text/font/FontStyle;", "getAndroidTypefaceStyle-FO1MlWM", "(Landroidx/compose/ui/text/font/FontWeight;I)I", "isBold", "", "isItalic", "ui-text_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class AndroidFontUtils_androidKt {
    public static final androidx.compose.ui.text.font.FontWeight getAndroidBold(androidx.compose.ui.text.font.FontWeight.Companion r0) {
            androidx.compose.ui.text.font.FontWeight r0 = r0.getW600()
            return r0
    }

    public static final int getAndroidTypefaceStyle(boolean r0, boolean r1) {
            if (r1 == 0) goto L6
            if (r0 == 0) goto L6
            r0 = 3
            goto Lf
        L6:
            if (r0 == 0) goto La
            r0 = 1
            goto Lf
        La:
            if (r1 == 0) goto Le
            r0 = 2
            goto Lf
        Le:
            r0 = 0
        Lf:
            return r0
    }

    /* renamed from: getAndroidTypefaceStyle-FO1MlWM  reason: not valid java name */
    public static final int m5848getAndroidTypefaceStyleFO1MlWM(androidx.compose.ui.text.font.FontWeight r1, int r2) {
            androidx.compose.ui.text.font.FontWeight$Companion r0 = androidx.compose.ui.text.font.FontWeight.Companion
            androidx.compose.ui.text.font.FontWeight r0 = getAndroidBold(r0)
            int r1 = r1.compareTo2(r0)
            if (r1 < 0) goto Le
            r1 = 1
            goto Lf
        Le:
            r1 = 0
        Lf:
            androidx.compose.ui.text.font.FontStyle$Companion r0 = androidx.compose.ui.text.font.FontStyle.Companion
            int r0 = r0.m5900getItalic_LCdwA()
            boolean r2 = androidx.compose.ui.text.font.FontStyle.m5894equalsimpl0(r2, r0)
            int r1 = getAndroidTypefaceStyle(r1, r2)
            return r1
    }
}
