package androidx.compose.ui.text.android;
/* compiled from: BoringLayoutFactory.android.kt */
@kotlin.Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\bÀ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JZ\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\u0011\u001a\u00020\u00102\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00132\b\b\u0002\u0010\u0014\u001a\u00020\nJ\u000e\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0016\u001a\u00020\u0004J \u0010\u0017\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0019¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/text/android/BoringLayoutFactory;", "", "()V", "create", "Landroid/text/BoringLayout;", "text", "", "paint", "Landroid/text/TextPaint;", "width", "", "metrics", "Landroid/text/BoringLayout$Metrics;", "alignment", "Landroid/text/Layout$Alignment;", "includePadding", "", "useFallbackLineSpacing", "ellipsize", "Landroid/text/TextUtils$TruncateAt;", "ellipsizedWidth", "isFallbackLineSpacingEnabled", "layout", "measure", "textDir", "Landroid/text/TextDirectionHeuristic;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BoringLayoutFactory {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.android.BoringLayoutFactory INSTANCE = null;

    static {
            androidx.compose.ui.text.android.BoringLayoutFactory r0 = new androidx.compose.ui.text.android.BoringLayoutFactory
            r0.<init>()
            androidx.compose.ui.text.android.BoringLayoutFactory.INSTANCE = r0
            return
    }

    private BoringLayoutFactory() {
            r0 = this;
            r0.<init>()
            return
    }

    public static /* synthetic */ android.text.BoringLayout create$default(androidx.compose.ui.text.android.BoringLayoutFactory r12, java.lang.CharSequence r13, android.text.TextPaint r14, int r15, android.text.BoringLayout.Metrics r16, android.text.Layout.Alignment r17, boolean r18, boolean r19, android.text.TextUtils.TruncateAt r20, int r21, int r22, java.lang.Object r23) {
            r0 = r22
            r1 = r0 & 16
            if (r1 == 0) goto La
            android.text.Layout$Alignment r1 = android.text.Layout.Alignment.ALIGN_NORMAL
            r7 = r1
            goto Lc
        La:
            r7 = r17
        Lc:
            r1 = r0 & 32
            if (r1 == 0) goto L13
            r1 = 0
            r8 = r1
            goto L15
        L13:
            r8 = r18
        L15:
            r1 = r0 & 64
            if (r1 == 0) goto L1c
            r1 = 1
            r9 = r1
            goto L1e
        L1c:
            r9 = r19
        L1e:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L25
            r1 = 0
            r10 = r1
            goto L27
        L25:
            r10 = r20
        L27:
            r0 = r0 & 256(0x100, float:3.59E-43)
            if (r0 == 0) goto L2d
            r11 = r15
            goto L2f
        L2d:
            r11 = r21
        L2f:
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            android.text.BoringLayout r0 = r2.create(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            return r0
    }

    public final android.text.BoringLayout create(java.lang.CharSequence r12, android.text.TextPaint r13, int r14, android.text.BoringLayout.Metrics r15, android.text.Layout.Alignment r16, boolean r17, boolean r18, android.text.TextUtils.TruncateAt r19, int r20) {
            r11 = this;
            if (r14 < 0) goto L40
            if (r20 < 0) goto L34
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto L20
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            r0 = r12
            r1 = r13
            r2 = r14
            r3 = r16
            r6 = r15
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            android.text.BoringLayout r0 = androidx.compose.ui.text.android.BoringLayoutFactory33.create(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10)
            goto L33
        L20:
            r4 = 1065353216(0x3f800000, float:1.0)
            r5 = 0
            r0 = r12
            r1 = r13
            r2 = r14
            r3 = r16
            r6 = r15
            r7 = r17
            r8 = r19
            r9 = r20
            android.text.BoringLayout r0 = androidx.compose.ui.text.android.BoringLayoutFactoryDefault.create(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9)
        L33:
            return r0
        L34:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "negative ellipsized width"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        L40:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "negative width"
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public final boolean isFallbackLineSpacingEnabled(android.text.BoringLayout r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto Lb
            boolean r3 = androidx.compose.ui.text.android.BoringLayoutFactory33.isFallbackLineSpacingEnabled(r3)
            return r3
        Lb:
            r3 = 0
            return r3
    }

    public final android.text.BoringLayout.Metrics measure(java.lang.CharSequence r3, android.text.TextPaint r4, android.text.TextDirectionHeuristic r5) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 33
            if (r0 < r1) goto Lb
            android.text.BoringLayout$Metrics r3 = androidx.compose.ui.text.android.BoringLayoutFactory33.isBoring(r3, r4, r5)
            goto Lf
        Lb:
            android.text.BoringLayout$Metrics r3 = androidx.compose.ui.text.android.BoringLayoutFactoryDefault.isBoring(r3, r4, r5)
        Lf:
            return r3
    }
}
