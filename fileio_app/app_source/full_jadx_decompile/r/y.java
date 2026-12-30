package r;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class y extends S.p implements q0.InterfaceC0770w {

    /* renamed from: q  reason: collision with root package name */
    public int f6546q;

    /* renamed from: r  reason: collision with root package name */
    public float f6547r;

    @Override // q0.InterfaceC0770w
    public final o0.InterfaceC0530F h(o0.InterfaceC0531G r5, o0.InterfaceC0528D r6, long r7) {
            r4 = this;
            boolean r0 = L0.a.d(r7)
            if (r0 == 0) goto L25
            int r0 = r4.f6546q
            r1 = 1
            if (r0 == r1) goto L25
            int r0 = L0.a.h(r7)
            float r0 = (float) r0
            float r1 = r4.f6547r
            float r0 = r0 * r1
            int r0 = java.lang.Math.round(r0)
            int r1 = L0.a.j(r7)
            int r2 = L0.a.h(r7)
            int r0 = a.AbstractC0220a.u(r0, r1, r2)
            r1 = r0
            goto L2d
        L25:
            int r0 = L0.a.j(r7)
            int r1 = L0.a.h(r7)
        L2d:
            boolean r2 = L0.a.c(r7)
            if (r2 == 0) goto L52
            int r2 = r4.f6546q
            r3 = 2
            if (r2 == r3) goto L52
            int r2 = L0.a.g(r7)
            float r2 = (float) r2
            float r3 = r4.f6547r
            float r2 = r2 * r3
            int r2 = java.lang.Math.round(r2)
            int r3 = L0.a.i(r7)
            int r7 = L0.a.g(r7)
            int r7 = a.AbstractC0220a.u(r2, r3, r7)
            r8 = r7
            goto L5c
        L52:
            int r2 = L0.a.i(r7)
            int r7 = L0.a.g(r7)
            r8 = r7
            r7 = r2
        L5c:
            long r7 = F1.a.a(r0, r1, r7, r8)
            o0.M r6 = r6.a(r7)
            int r7 = r6.f5239d
            int r8 = r6.f5240e
            O0.n r0 = new O0.n
            r1 = 5
            r0.<init>(r6, r1)
            s1.u r6 = s1.u.f7170d
            o0.F r5 = r5.s(r7, r8, r6, r0)
            return r5
    }
}
