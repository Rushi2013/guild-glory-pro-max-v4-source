package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class H0 {

    /* renamed from: a  reason: collision with root package name */
    public static final G.T0 f6601a = null;

    static {
            r0.S r0 = r0.S.f6687H
            G.T0 r1 = new G.T0
            r1.<init>(r0)
            r0.H0.f6601a = r1
            return
    }

    public static final void a(y.u r4, y.C0980e r5, x1.c r6) {
            boolean r0 = r6 instanceof r0.F0
            if (r0 == 0) goto L13
            r0 = r6
            r0.F0 r0 = (r0.F0) r0
            int r1 = r0.f6591h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6591h = r1
            goto L18
        L13:
            r0.F0 r0 = new r0.F0
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f6590g
            int r1 = r0.f6591h
            r2 = 1
            if (r1 == 0) goto L32
            if (r1 == r2) goto L29
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L29:
            Y.d.o0(r6)
            M1.o r4 = new M1.o
            r4.<init>()
            throw r4
        L32:
            Y.d.o0(r6)
            r6 = r4
            S.p r6 = (S.p) r6
            S.p r6 = r6.f2861d
            boolean r6 = r6.f2873p
            if (r6 == 0) goto L61
            q0.f0 r6 = q0.AbstractC0754f.u(r4)
            q0.D r4 = q0.AbstractC0754f.t(r4)
            G.w r4 = r4.f6118w
            O.r r4 = (O.r) r4
            r4.getClass()
            G.T0 r1 = r0.H0.f6601a
            java.lang.Object r4 = G.C0089d.K(r4, r1)
            if (r4 != 0) goto L5b
            r0.f6591h = r2
            b(r6, r5, r0)
            return
        L5b:
            java.lang.ClassCastException r4 = new java.lang.ClassCastException
            r4.<init>()
            throw r4
        L61:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "establishTextInputSession called from an unattached node"
            r4.<init>(r5)
            throw r4
    }

    public static final void b(q0.f0 r4, y.C0980e r5, x1.c r6) {
            boolean r0 = r6 instanceof r0.G0
            if (r0 == 0) goto L13
            r0 = r6
            r0.G0 r0 = (r0.G0) r0
            int r1 = r0.f6595h
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6595h = r1
            goto L18
        L13:
            r0.G0 r0 = new r0.G0
            r0.<init>(r6)
        L18:
            java.lang.Object r6 = r0.f6594g
            int r1 = r0.f6595h
            r2 = 1
            if (r1 == 0) goto L3e
            if (r1 == r2) goto L35
            r4 = 2
            if (r1 == r4) goto L2c
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r5 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r5)
            throw r4
        L2c:
            Y.d.o0(r6)
            M1.o r4 = new M1.o
            r4.<init>()
            throw r4
        L35:
            Y.d.o0(r6)
            M1.o r4 = new M1.o
            r4.<init>()
            throw r4
        L3e:
            Y.d.o0(r6)
            r0.f6595h = r2
            r0.w r4 = (r0.C0851w) r4
            r4.I(r5, r0)
            return
    }
}
