package androidx.compose.ui.text.font;
/* compiled from: PlatformTypefaces.android.kt */
@kotlin.Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J$\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0007J\u0014\u0010\r\u001a\u00020\u000e*\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0003R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/text/font/TypefaceCompatApi26;", "", "()V", "threadLocalPaint", "Ljava/lang/ThreadLocal;", "Landroid/graphics/Paint;", "setFontVariationSettings", "Landroid/graphics/Typeface;", "typeface", "variationSettings", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "context", "Landroid/content/Context;", "toAndroidString", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class TypefaceCompatApi26 {
    public static final androidx.compose.ui.text.font.TypefaceCompatApi26 INSTANCE = null;
    private static java.lang.ThreadLocal<android.graphics.Paint> threadLocalPaint;

    static {
            androidx.compose.ui.text.font.TypefaceCompatApi26 r0 = new androidx.compose.ui.text.font.TypefaceCompatApi26
            r0.<init>()
            androidx.compose.ui.text.font.TypefaceCompatApi26.INSTANCE = r0
            java.lang.ThreadLocal r0 = new java.lang.ThreadLocal
            r0.<init>()
            androidx.compose.ui.text.font.TypefaceCompatApi26.threadLocalPaint = r0
            return
    }

    private TypefaceCompatApi26() {
            r0 = this;
            r0.<init>()
            return
    }

    private final java.lang.String toAndroidString(androidx.compose.ui.text.font.FontVariation.Settings r10, android.content.Context r11) {
            r9 = this;
            androidx.compose.ui.unit.Density r11 = androidx.compose.ui.unit.AndroidDensity_androidKt.Density(r11)
            java.util.List r0 = r10.getSettings()
            androidx.compose.ui.text.font.TypefaceCompatApi26$toAndroidString$1 r10 = new androidx.compose.ui.text.font.TypefaceCompatApi26$toAndroidString$1
            r10.<init>(r11)
            r6 = r10
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            r7 = 31
            r8 = 0
            r1 = 0
            r2 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            java.lang.String r10 = androidx.compose.ui.util.ListUtilsKt.fastJoinToString$default(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r10
    }

    public final android.graphics.Typeface setFontVariationSettings(android.graphics.Typeface r3, androidx.compose.ui.text.font.FontVariation.Settings r4, android.content.Context r5) {
            r2 = this;
            if (r3 != 0) goto L4
            r3 = 0
            return r3
        L4:
            java.util.List r0 = r4.getSettings()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto Lf
            return r3
        Lf:
            java.lang.ThreadLocal<android.graphics.Paint> r0 = androidx.compose.ui.text.font.TypefaceCompatApi26.threadLocalPaint
            java.lang.Object r0 = r0.get()
            android.graphics.Paint r0 = (android.graphics.Paint) r0
            if (r0 != 0) goto L23
            android.graphics.Paint r0 = new android.graphics.Paint
            r0.<init>()
            java.lang.ThreadLocal<android.graphics.Paint> r1 = androidx.compose.ui.text.font.TypefaceCompatApi26.threadLocalPaint
            r1.set(r0)
        L23:
            r0.setTypeface(r3)
            java.lang.String r3 = r2.toAndroidString(r4, r5)
            r0.setFontVariationSettings(r3)
            android.graphics.Typeface r3 = r0.getTypeface()
            return r3
    }
}
