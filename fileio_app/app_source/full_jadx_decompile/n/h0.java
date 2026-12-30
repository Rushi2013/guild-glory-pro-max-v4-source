package n;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class h0 extends n.f0 {
    @Override // n.f0, n.d0
    public final void a(long r2, long r4, float r6) {
            r1 = this;
            boolean r0 = java.lang.Float.isNaN(r6)
            if (r0 != 0) goto Lb
            android.widget.Magnifier r0 = r1.f5033a
            r0.setZoom(r6)
        Lb:
            boolean r6 = Y.d.b0(r4)
            if (r6 == 0) goto L27
            android.widget.Magnifier r6 = r1.f5033a
            float r0 = Y.c.d(r2)
            float r2 = Y.c.e(r2)
            float r3 = Y.c.d(r4)
            float r4 = Y.c.e(r4)
            r6.show(r0, r2, r3, r4)
            goto L34
        L27:
            android.widget.Magnifier r4 = r1.f5033a
            float r5 = Y.c.d(r2)
            float r2 = Y.c.e(r2)
            r4.show(r5, r2)
        L34:
            return
    }
}
