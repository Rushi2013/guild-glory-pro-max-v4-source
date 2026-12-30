package u;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class i extends S.p implements u.InterfaceC0917a, q0.InterfaceC0769v, q0.p0 {

    /* renamed from: s  reason: collision with root package name */
    public static final E0.a f7330s = null;

    /* renamed from: q  reason: collision with root package name */
    public p.C0653k f7331q;

    /* renamed from: r  reason: collision with root package name */
    public boolean f7332r;

    static {
            E0.a r0 = new E0.a
            r1 = 27
            r0.<init>(r1)
            u.i.f7330s = r0
            return
    }

    public static final Y.e w0(u.i r2, q0.Z r3, kotlin.jvm.functions.Function0 r4) {
            boolean r0 = r2.f2873p
            r1 = 0
            if (r0 != 0) goto L6
            goto L36
        L6:
            boolean r0 = r2.f7332r
            if (r0 != 0) goto Lb
            goto L36
        Lb:
            q0.Z r2 = q0.AbstractC0754f.s(r2)
            S.p r0 = r3.I0()
            boolean r0 = r0.f2873p
            if (r0 == 0) goto L18
            goto L19
        L18:
            r3 = r1
        L19:
            if (r3 != 0) goto L1c
            goto L36
        L1c:
            java.lang.Object r4 = r4.invoke()
            Y.e r4 = (Y.e) r4
            if (r4 != 0) goto L25
            goto L36
        L25:
            r0 = 0
            Y.e r2 = r2.W(r3, r0)
            float r3 = r2.f3097a
            float r2 = r2.f3098b
            long r2 = Y.d.z(r3, r2)
            Y.e r1 = r4.h(r2)
        L36:
            return r1
    }

    @Override // u.InterfaceC0917a
    public final java.lang.Object M(q0.Z r8, kotlin.jvm.functions.Function0 r9, x1.c r10) {
            r7 = this;
            n.o r4 = new n.o
            r4.<init>(r7, r8, r9)
            u.h r6 = new u.h
            r5 = 0
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            java.lang.Object r8 = M1.AbstractC0157x.d(r6, r10)
            w1.a r9 = w1.a.f7763d
            if (r8 != r9) goto L18
            return r8
        L18:
            r1.m r8 = r1.C0871m.f7018a
            return r8
    }

    @Override // S.p
    public final boolean l0() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // q0.p0
    public final java.lang.Object t() {
            r1 = this;
            E0.a r0 = u.i.f7330s
            return r0
    }

    @Override // q0.InterfaceC0769v
    public final void x(o0.InterfaceC0564p r1) {
            r0 = this;
            r1 = 1
            r0.f7332r = r1
            return
    }
}
