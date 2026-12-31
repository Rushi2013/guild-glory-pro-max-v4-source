package androidx.compose.ui.text.android;
/* compiled from: BoringLayoutFactory.android.kt */
@kotlin.Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Jf\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00162\b\b\u0002\u0010\u0017\u001a\u00020\nH\u0007J\"\u0010\u0018\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0019\u001a\u00020\u001aH\u0007J\u0010\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u001c\u001a\u00020\u0004H\u0007¨\u0006\u001d"}, d2 = {"Landroidx/compose/ui/text/android/BoringLayoutFactory33;", "", "()V", "create", "Landroid/text/BoringLayout;", "text", "", "paint", "Landroid/text/TextPaint;", "width", "", "alignment", "Landroid/text/Layout$Alignment;", "lineSpacingMultiplier", "", "lineSpacingExtra", "metrics", "Landroid/text/BoringLayout$Metrics;", "includePadding", "", "useFallbackLineSpacing", "ellipsize", "Landroid/text/TextUtils$TruncateAt;", "ellipsizedWidth", "isBoring", "textDir", "Landroid/text/TextDirectionHeuristic;", "isFallbackLineSpacingEnabled", "layout", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class BoringLayoutFactory33 {
    public static final androidx.compose.ui.text.android.BoringLayoutFactory33 INSTANCE = null;

    static {
            androidx.compose.ui.text.android.BoringLayoutFactory33 r0 = new androidx.compose.ui.text.android.BoringLayoutFactory33
            r0.<init>()
            androidx.compose.ui.text.android.BoringLayoutFactory33.INSTANCE = r0
            return
    }

    private BoringLayoutFactory33() {
            r0 = this;
            r0.<init>()
            return
    }

    @kotlin.jvm.JvmStatic
    public static final android.text.BoringLayout create(java.lang.CharSequence r13, android.text.TextPaint r14, int r15, android.text.Layout.Alignment r16, float r17, float r18, android.text.BoringLayout.Metrics r19, boolean r20, boolean r21, android.text.TextUtils.TruncateAt r22, int r23) {
            android.text.BoringLayout r12 = new android.text.BoringLayout
            r0 = r12
            r1 = r13
            r2 = r14
            r3 = r15
            r4 = r16
            r5 = r17
            r6 = r18
            r7 = r19
            r8 = r20
            r9 = r22
            r10 = r23
            r11 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r12
    }

    public static /* synthetic */ android.text.BoringLayout create$default(java.lang.CharSequence r13, android.text.TextPaint r14, int r15, android.text.Layout.Alignment r16, float r17, float r18, android.text.BoringLayout.Metrics r19, boolean r20, boolean r21, android.text.TextUtils.TruncateAt r22, int r23, int r24, java.lang.Object r25) {
            r0 = r24
            r1 = r0 & 512(0x200, float:7.17E-43)
            if (r1 == 0) goto L9
            r1 = 0
            r11 = r1
            goto Lb
        L9:
            r11 = r22
        Lb:
            r0 = r0 & 1024(0x400, float:1.435E-42)
            if (r0 == 0) goto L11
            r12 = r15
            goto L13
        L11:
            r12 = r23
        L13:
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            android.text.BoringLayout r0 = create(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)
            return r0
    }

    @kotlin.jvm.JvmStatic
    public static final android.text.BoringLayout.Metrics isBoring(java.lang.CharSequence r2, android.text.TextPaint r3, android.text.TextDirectionHeuristic r4) {
            r0 = 1
            r1 = 0
            android.text.BoringLayout$Metrics r2 = android.text.BoringLayout.isBoring(r2, r3, r4, r0, r1)
            return r2
    }

    @kotlin.jvm.JvmStatic
    public static final boolean isFallbackLineSpacingEnabled(android.text.BoringLayout r0) {
            boolean r0 = r0.isFallbackLineSpacingEnabled()
            return r0
    }
}
