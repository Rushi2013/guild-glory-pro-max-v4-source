package androidx.compose.ui.text.android;
/* compiled from: BoringLayoutFactory.android.kt */
@kotlin.Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\bÂ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J^\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\b\u0002\u0010\u0016\u001a\u00020\nH\u0007J\"\u0010\u0017\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0019H\u0007¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/text/android/BoringLayoutFactoryDefault;", "", "()V", "create", "Landroid/text/BoringLayout;", "text", "", "paint", "Landroid/text/TextPaint;", "width", "", "alignment", "Landroid/text/Layout$Alignment;", "lineSpacingMultiplier", "", "lineSpacingExtra", "metrics", "Landroid/text/BoringLayout$Metrics;", "includePadding", "", "ellipsize", "Landroid/text/TextUtils$TruncateAt;", "ellipsizedWidth", "isBoring", "textDir", "Landroid/text/TextDirectionHeuristic;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
final class BoringLayoutFactoryDefault {
    public static final androidx.compose.ui.text.android.BoringLayoutFactoryDefault INSTANCE = null;

    static {
            androidx.compose.ui.text.android.BoringLayoutFactoryDefault r0 = new androidx.compose.ui.text.android.BoringLayoutFactoryDefault
            r0.<init>()
            androidx.compose.ui.text.android.BoringLayoutFactoryDefault.INSTANCE = r0
            return
    }

    private BoringLayoutFactoryDefault() {
            r0 = this;
            r0.<init>()
            return
    }

    @kotlin.jvm.JvmStatic
    public static final android.text.BoringLayout create(java.lang.CharSequence r12, android.text.TextPaint r13, int r14, android.text.Layout.Alignment r15, float r16, float r17, android.text.BoringLayout.Metrics r18, boolean r19, android.text.TextUtils.TruncateAt r20, int r21) {
            android.text.BoringLayout r11 = new android.text.BoringLayout
            r0 = r11
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            return r11
    }

    public static /* synthetic */ android.text.BoringLayout create$default(java.lang.CharSequence r12, android.text.TextPaint r13, int r14, android.text.Layout.Alignment r15, float r16, float r17, android.text.BoringLayout.Metrics r18, boolean r19, android.text.TextUtils.TruncateAt r20, int r21, int r22, java.lang.Object r23) {
            r0 = r22
            r1 = r0 & 256(0x100, float:3.59E-43)
            if (r1 == 0) goto L9
            r1 = 0
            r10 = r1
            goto Lb
        L9:
            r10 = r20
        Lb:
            r0 = r0 & 512(0x200, float:7.17E-43)
            if (r0 == 0) goto L11
            r11 = r14
            goto L13
        L11:
            r11 = r21
        L13:
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r8 = r18
            r9 = r19
            android.text.BoringLayout r0 = create(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
    }

    @kotlin.jvm.JvmStatic
    public static final android.text.BoringLayout.Metrics isBoring(java.lang.CharSequence r2, android.text.TextPaint r3, android.text.TextDirectionHeuristic r4) {
            r0 = 0
            int r1 = r2.length()
            boolean r4 = r4.isRtl(r2, r0, r1)
            r0 = 0
            if (r4 != 0) goto L11
            android.text.BoringLayout$Metrics r2 = android.text.BoringLayout.isBoring(r2, r3, r0)
            return r2
        L11:
            return r0
    }
}
