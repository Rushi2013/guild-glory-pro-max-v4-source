package r;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class I extends S.p implements q0.InterfaceC0770w {

    /* renamed from: q  reason: collision with root package name */
    public r.H f6447q;

    @Override // q0.InterfaceC0770w
    public final o0.InterfaceC0530F h(o0.InterfaceC0531G r6, o0.InterfaceC0528D r7, long r8) {
            r5 = this;
            r.H r0 = r5.f6447q
            L0.k r1 = r6.getLayoutDirection()
            float r0 = r0.b(r1)
            r1 = 0
            float r1 = (float) r1
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 < 0) goto L92
            r.H r0 = r5.f6447q
            float r0 = r0.d()
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 < 0) goto L92
            r.H r0 = r5.f6447q
            L0.k r2 = r6.getLayoutDirection()
            float r0 = r0.c(r2)
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 < 0) goto L92
            r.H r0 = r5.f6447q
            float r0 = r0.a()
            int r0 = java.lang.Float.compare(r0, r1)
            if (r0 < 0) goto L92
            r.H r0 = r5.f6447q
            L0.k r1 = r6.getLayoutDirection()
            float r0 = r0.b(r1)
            int r0 = r6.k(r0)
            r.H r1 = r5.f6447q
            L0.k r2 = r6.getLayoutDirection()
            float r1 = r1.c(r2)
            int r1 = r6.k(r1)
            int r1 = r1 + r0
            r.H r0 = r5.f6447q
            float r0 = r0.d()
            int r0 = r6.k(r0)
            r.H r2 = r5.f6447q
            float r2 = r2.a()
            int r2 = r6.k(r2)
            int r2 = r2 + r0
            int r0 = -r1
            int r3 = -r2
            long r3 = F1.a.U(r0, r3, r8)
            o0.M r7 = r7.a(r3)
            int r0 = r7.f5239d
            int r0 = r0 + r1
            int r0 = F1.a.y(r8, r0)
            int r1 = r7.f5240e
            int r1 = r1 + r2
            int r8 = F1.a.x(r8, r1)
            P.h r9 = new P.h
            r1 = 10
            r9.<init>(r7, r6, r5, r1)
            s1.u r7 = s1.u.f7170d
            o0.F r6 = r6.s(r0, r8, r7, r9)
            return r6
        L92:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Padding must be non-negative"
            r6.<init>(r7)
            throw r6
    }
}
