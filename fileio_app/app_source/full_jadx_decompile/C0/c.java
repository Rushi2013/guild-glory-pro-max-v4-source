package C0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class c implements android.text.style.LeadingMarginSpan {
    @Override // android.text.style.LeadingMarginSpan
    public final void drawLeadingMargin(android.graphics.Canvas r1, android.graphics.Paint r2, int r3, int r4, int r5, int r6, int r7, java.lang.CharSequence r8, int r9, int r10, boolean r11, android.text.Layout r12) {
            r0 = this;
            if (r12 == 0) goto L2d
            if (r2 == 0) goto L2d
            int r3 = r12.getLineForOffset(r9)
            int r4 = r12.getLineCount()
            int r4 = r4 + (-1)
            if (r3 != r4) goto L2d
            A0.G r4 = A0.I.f258a
            int r4 = r12.getEllipsisCount(r3)
            if (r4 <= 0) goto L2d
            float r4 = F1.a.K(r12, r3, r2)
            float r2 = F1.a.L(r12, r3, r2)
            float r2 = r2 + r4
            r3 = 0
            int r4 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r4 != 0) goto L27
            goto L2d
        L27:
            D1.i.b(r1)
            r1.translate(r2, r3)
        L2d:
            return
    }

    @Override // android.text.style.LeadingMarginSpan
    public final int getLeadingMargin(boolean r1) {
            r0 = this;
            r1 = 0
            return r1
    }
}
