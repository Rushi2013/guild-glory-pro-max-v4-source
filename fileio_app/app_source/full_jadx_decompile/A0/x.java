package A0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class x implements A0.D {
    @Override // A0.D
    public android.text.StaticLayout a(A0.E r6) {
            r5 = this;
            java.lang.CharSequence r0 = r6.f217a
            android.text.TextPaint r1 = r6.f220d
            int r2 = r6.f221e
            int r3 = r6.f218b
            int r4 = r6.f219c
            android.text.StaticLayout$Builder r0 = android.text.StaticLayout.Builder.obtain(r0, r3, r4, r1, r2)
            android.text.TextDirectionHeuristic r1 = r6.f222f
            r0.setTextDirection(r1)
            android.text.Layout$Alignment r1 = r6.f223g
            r0.setAlignment(r1)
            int r1 = r6.f224h
            r0.setMaxLines(r1)
            android.text.TextUtils$TruncateAt r1 = r6.f225i
            r0.setEllipsize(r1)
            int r1 = r6.f226j
            r0.setEllipsizedWidth(r1)
            float r1 = r6.f228l
            float r2 = r6.f227k
            r0.setLineSpacing(r1, r2)
            boolean r1 = r6.f230n
            r0.setIncludePad(r1)
            int r1 = r6.f232p
            r0.setBreakStrategy(r1)
            int r1 = r6.f235s
            r0.setHyphenationFrequency(r1)
            int[] r1 = r6.f236t
            int[] r2 = r6.f237u
            r0.setIndents(r1, r2)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 26
            if (r1 < r2) goto L4f
            int r2 = r6.f229m
            A0.y.a(r0, r2)
        L4f:
            r2 = 28
            if (r1 < r2) goto L58
            boolean r2 = r6.f231o
            A0.A.a(r0, r2)
        L58:
            r2 = 33
            if (r1 < r2) goto L63
            int r1 = r6.f233q
            int r6 = r6.f234r
            A0.B.b(r0, r1, r6)
        L63:
            android.text.StaticLayout r6 = r0.build()
            return r6
    }
}
