package V;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class f extends S.p implements q0.p0, q0.InterfaceC0760l {

    /* renamed from: q  reason: collision with root package name */
    public V.f f3004q;

    public final void A0(A.Z r2) {
            r1 = this;
            V.f r0 = r1.f3004q
            if (r0 == 0) goto L7
            r0.A0(r2)
        L7:
            return
    }

    @Override // S.p
    public final void p0() {
            r1 = this;
            r0 = 0
            r1.f3004q = r0
            return
    }

    @Override // q0.p0
    public final java.lang.Object t() {
            r1 = this;
            V.c r0 = V.c.f3001a
            return r0
    }

    public final boolean w0(A.Z r2) {
            r1 = this;
            V.f r0 = r1.f3004q
            if (r0 != 0) goto L6
            r2 = 0
            goto La
        L6:
            boolean r2 = r0.w0(r2)
        La:
            return r2
    }

    public final void x0(A.Z r2) {
            r1 = this;
            V.f r0 = r1.f3004q
            if (r0 == 0) goto L7
            r0.x0(r2)
        L7:
            return
    }

    public final void y0(A.Z r2) {
            r1 = this;
            V.f r0 = r1.f3004q
            if (r0 == 0) goto L7
            r0.y0(r2)
        L7:
            r2 = 0
            r1.f3004q = r2
            return
    }

    public final void z0(A.Z r5) {
            r4 = this;
            V.f r0 = r4.f3004q
            if (r0 == 0) goto L1d
            java.lang.Object r1 = r5.f81e
            android.view.DragEvent r1 = (android.view.DragEvent) r1
            float r2 = r1.getX()
            float r1 = r1.getY()
            long r1 = Y.d.z(r2, r1)
            boolean r1 = a.AbstractC0220a.h(r0, r1)
            r2 = 1
            if (r1 != r2) goto L1d
            r1 = r0
            goto L39
        L1d:
            S.p r1 = r4.f2861d
            boolean r1 = r1.f2873p
            if (r1 != 0) goto L25
            r1 = 0
            goto L37
        L25:
            D1.t r1 = new D1.t
            r1.<init>()
            P.h r2 = new P.h
            r3 = 2
            r2.<init>(r1, r4, r5, r3)
            q0.AbstractC0754f.x(r4, r2)
            java.lang.Object r1 = r1.f943d
            q0.p0 r1 = (q0.p0) r1
        L37:
            V.f r1 = (V.f) r1
        L39:
            if (r1 == 0) goto L44
            if (r0 != 0) goto L44
            r1.x0(r5)
            r1.z0(r5)
            goto L65
        L44:
            if (r1 != 0) goto L4c
            if (r0 == 0) goto L4c
            r0.y0(r5)
            goto L65
        L4c:
            boolean r2 = D1.i.a(r1, r0)
            if (r2 != 0) goto L60
            if (r1 == 0) goto L5a
            r1.x0(r5)
            r1.z0(r5)
        L5a:
            if (r0 == 0) goto L65
            r0.y0(r5)
            goto L65
        L60:
            if (r1 == 0) goto L65
            r1.z0(r5)
        L65:
            r4.f3004q = r1
            return
    }
}
