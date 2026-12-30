package A0;
/* renamed from: A0.f  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0034f {
    public static final android.text.BoringLayout a(java.lang.CharSequence r12, android.text.TextPaint r13, int r14, android.text.Layout.Alignment r15, float r16, float r17, android.text.BoringLayout.Metrics r18, boolean r19, android.text.TextUtils.TruncateAt r20, int r21) {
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

    public static final android.text.BoringLayout.Metrics b(java.lang.CharSequence r2, android.text.TextPaint r3, android.text.TextDirectionHeuristic r4) {
            int r0 = r2.length()
            r1 = 0
            boolean r4 = r4.isRtl(r2, r1, r0)
            r0 = 0
            if (r4 != 0) goto L11
            android.text.BoringLayout$Metrics r2 = android.text.BoringLayout.isBoring(r2, r3, r0)
            return r2
        L11:
            return r0
    }
}
