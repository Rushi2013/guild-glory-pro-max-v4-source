package w;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class n0 {

    /* renamed from: f  reason: collision with root package name */
    public static final y.s f7603f = null;

    /* renamed from: a  reason: collision with root package name */
    public final G.C0094f0 f7604a;

    /* renamed from: b  reason: collision with root package name */
    public final G.C0094f0 f7605b;

    /* renamed from: c  reason: collision with root package name */
    public Y.e f7606c;

    /* renamed from: d  reason: collision with root package name */
    public long f7607d;

    /* renamed from: e  reason: collision with root package name */
    public final G.C0102j0 f7608e;

    static {
            w.m0 r0 = w.m0.f7596e
            w.e r1 = w.C0943e.f7514q
            D.z r2 = new D.z
            r2.<init>(r0)
            r0 = 1
            D1.w.d(r0, r1)
            y.s r0 = P.o.f2465a
            y.s r0 = new y.s
            r3 = 5
            r0.<init>(r2, r3, r1)
            w.n0.f7603f = r0
            return
    }

    public n0(p.EnumC0631N r3, float r4) {
            r2 = this;
            r2.<init>()
            G.f0 r4 = G.C0089d.H(r4)
            r2.f7604a = r4
            r4 = 0
            G.f0 r4 = G.C0089d.H(r4)
            r2.f7605b = r4
            Y.e r4 = Y.e.f3096e
            r2.f7606c = r4
            long r0 = z0.C1002F.f8105b
            r2.f7607d = r0
            G.W r4 = G.W.f1429i
            G.j0 r3 = G.C0089d.J(r3, r4)
            r2.f7608e = r3
            return
    }

    public final void a(p.EnumC0631N r8, Y.e r9, int r10, int r11) {
            r7 = this;
            int r11 = r11 - r10
            float r11 = (float) r11
            G.f0 r0 = r7.f7605b
            r0.h(r11)
            Y.e r0 = r7.f7606c
            float r1 = r0.f3097a
            float r2 = r9.f3097a
            int r1 = (r2 > r1 ? 1 : (r2 == r1 ? 0 : -1))
            G.f0 r3 = r7.f7604a
            r4 = 0
            float r5 = r9.f3098b
            if (r1 != 0) goto L1d
            float r0 = r0.f3098b
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 != 0) goto L1d
            goto L5b
        L1d:
            p.N r0 = p.EnumC0631N.f5646d
            if (r8 != r0) goto L23
            r8 = 1
            goto L24
        L23:
            r8 = 0
        L24:
            if (r8 == 0) goto L27
            r2 = r5
        L27:
            if (r8 == 0) goto L2c
            float r8 = r9.f3100d
            goto L2e
        L2c:
            float r8 = r9.f3099c
        L2e:
            float r0 = r3.g()
            float r10 = (float) r10
            float r1 = r0 + r10
            int r5 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            if (r5 <= 0) goto L3b
        L39:
            float r8 = r8 - r1
            goto L51
        L3b:
            int r5 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
            if (r5 >= 0) goto L46
            float r6 = r8 - r2
            int r6 = (r6 > r10 ? 1 : (r6 == r10 ? 0 : -1))
            if (r6 <= 0) goto L46
            goto L39
        L46:
            if (r5 >= 0) goto L50
            float r8 = r8 - r2
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 > 0) goto L50
            float r8 = r2 - r0
            goto L51
        L50:
            r8 = r4
        L51:
            float r10 = r3.g()
            float r10 = r10 + r8
            r3.h(r10)
            r7.f7606c = r9
        L5b:
            float r8 = r3.g()
            float r8 = a.AbstractC0220a.t(r8, r4, r11)
            r3.h(r8)
            return
    }
}
