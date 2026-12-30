package r;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class L {

    /* renamed from: a  reason: collision with root package name */
    public static final r.M f6451a = null;

    static {
            r.M r0 = new r.M
            r.b r1 = r.AbstractC0794j.f6502a
            S.h r2 = S.b.f2842m
            r0.<init>(r1, r2)
            r.L.f6451a = r0
            return
    }

    public static final r.M a(r.InterfaceC0790f r5, S.h r6, G.C0113p r7, int r8) {
            r.b r0 = r.AbstractC0794j.f6502a
            boolean r0 = D1.i.a(r5, r0)
            r1 = 0
            if (r0 == 0) goto L1d
            S.h r0 = S.b.f2842m
            boolean r0 = D1.i.a(r6, r0)
            if (r0 == 0) goto L1d
            r5 = -849081669(0xffffffffcd640abb, float:-2.3911928E8)
            r7.U(r5)
            r7.p(r1)
            r.M r5 = r.L.f6451a
            goto L66
        L1d:
            r0 = -849030798(0xffffffffcd64d172, float:-2.3993322E8)
            r7.U(r0)
            r0 = r8 & 14
            r0 = r0 ^ 6
            r2 = 1
            r3 = 4
            if (r0 <= r3) goto L31
            boolean r0 = r7.f(r5)
            if (r0 != 0) goto L35
        L31:
            r0 = r8 & 6
            if (r0 != r3) goto L37
        L35:
            r0 = r2
            goto L38
        L37:
            r0 = r1
        L38:
            r3 = r8 & 112(0x70, float:1.57E-43)
            r3 = r3 ^ 48
            r4 = 32
            if (r3 <= r4) goto L46
            boolean r3 = r7.f(r6)
            if (r3 != 0) goto L4c
        L46:
            r8 = r8 & 48
            if (r8 != r4) goto L4b
            goto L4c
        L4b:
            r2 = r1
        L4c:
            r8 = r0 | r2
            java.lang.Object r0 = r7.K()
            if (r8 != 0) goto L58
            G.W r8 = G.C0105l.f1474a
            if (r0 != r8) goto L60
        L58:
            r.M r0 = new r.M
            r0.<init>(r5, r6)
            r7.e0(r0)
        L60:
            r5 = r0
            r.M r5 = (r.M) r5
            r7.p(r1)
        L66:
            return r5
    }
}
