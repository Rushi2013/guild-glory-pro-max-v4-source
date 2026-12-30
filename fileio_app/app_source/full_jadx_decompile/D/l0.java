package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class l0 {

    /* renamed from: a  reason: collision with root package name */
    public static final G.T0 f752a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final G.C0130z f753b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final D.m0 f754c = null;

    /* renamed from: d  reason: collision with root package name */
    public static final D.m0 f755d = null;

    static {
            D.D r0 = D.D.f539m
            G.T0 r1 = new G.T0
            r1.<init>(r0)
            D.l0.f752a = r1
            D.D r0 = D.D.f538l
            G.W r1 = G.W.f1429i
            G.z r2 = new G.z
            r2.<init>(r1, r0)
            D.l0.f753b = r2
            D.m0 r0 = new D.m0
            long r1 = Z.C0218t.f3288g
            r3 = 1
            r4 = 2143289344(0x7fc00000, float:NaN)
            r0.<init>(r3, r4, r1)
            D.l0.f754c = r0
            D.m0 r0 = new D.m0
            r3 = 0
            r0.<init>(r3, r4, r1)
            D.l0.f755d = r0
            return
    }

    public static final n.J a(int r5, int r6, G.C0113p r7, boolean r8) {
            r0 = 1
            r6 = r6 & r0
            if (r6 == 0) goto L5
            r8 = r0
        L5:
            long r1 = Z.C0218t.f3288g
            r6 = -1280632857(0xffffffffb3ab17e7, float:-7.967156E-8)
            r7.U(r6)
            G.T0 r6 = D.l0.f752a
            java.lang.Object r6 = r7.k(r6)
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            r3 = 2143289344(0x7fc00000, float:NaN)
            r4 = 0
            if (r6 == 0) goto L56
            m.m0 r6 = C.w.f416a
            Z.t r6 = new Z.t
            r6.<init>(r1)
            G.c0 r6 = G.C0089d.M(r6, r7)
            r1 = r5 & 14
            r1 = r1 ^ 6
            r2 = 4
            if (r1 <= r2) goto L36
            boolean r1 = r7.g(r8)
            if (r1 != 0) goto L3c
        L36:
            r5 = r5 & 6
            if (r5 != r2) goto L3b
            goto L3c
        L3b:
            r0 = r4
        L3c:
            boolean r5 = r7.c(r3)
            r5 = r5 | r0
            java.lang.Object r0 = r7.K()
            if (r5 != 0) goto L4b
            G.W r5 = G.C0105l.f1474a
            if (r0 != r5) goto L53
        L4b:
            C.f r0 = new C.f
            r0.<init>(r8, r3, r6)
            r7.e0(r0)
        L53:
            C.f r0 = (C.C0043f) r0
            goto L71
        L56:
            boolean r5 = L0.e.a(r3, r3)
            if (r5 == 0) goto L6b
            boolean r5 = Z.C0218t.c(r1, r1)
            if (r5 == 0) goto L6b
            if (r8 == 0) goto L68
            D.m0 r5 = D.l0.f754c
        L66:
            r0 = r5
            goto L71
        L68:
            D.m0 r5 = D.l0.f755d
            goto L66
        L6b:
            D.m0 r5 = new D.m0
            r5.<init>(r8, r3, r1)
            goto L66
        L71:
            r7.p(r4)
            return r0
    }
}
