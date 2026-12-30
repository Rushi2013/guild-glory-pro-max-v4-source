package n;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C extends S.p {

    /* renamed from: q  reason: collision with root package name */
    public q.C0735i f4938q;

    /* renamed from: r  reason: collision with root package name */
    public q.C0730d f4939r;

    @Override // S.p
    public final boolean l0() {
            r1 = this;
            r0 = 0
            return r0
    }

    public final void w0(q.C0735i r5, q.InterfaceC0734h r6) {
            r4 = this;
            boolean r0 = r4.f2873p
            if (r0 == 0) goto L33
            M1.w r0 = r4.k0()
            R1.d r0 = (R1.d) r0
            M1.t r1 = M1.C0153t.f2034e
            v1.i r0 = r0.f2784d
            v1.g r0 = r0.j(r1)
            M1.U r0 = (M1.U) r0
            r1 = 0
            if (r0 == 0) goto L23
            A.y r2 = new A.y
            r3 = 19
            r2.<init>(r5, r3, r6)
            M1.E r0 = r0.p(r2)
            goto L24
        L23:
            r0 = r1
        L24:
            M1.w r2 = r4.k0()
            n.B r3 = new n.B
            r3.<init>(r5, r6, r0, r1)
            r5 = 3
            r6 = 0
            M1.AbstractC0157x.p(r2, r1, r6, r3, r5)
            goto L36
        L33:
            r5.b(r6)
        L36:
            return
    }
}
