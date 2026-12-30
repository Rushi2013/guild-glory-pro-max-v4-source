package r;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class r {

    /* renamed from: a  reason: collision with root package name */
    public static final r.C0803t f6532a = null;

    static {
            r.t r0 = new r.t
            r.d r1 = r.AbstractC0794j.f6504c
            S.g r2 = S.b.f2845p
            r0.<init>(r1, r2)
            r.r.f6532a = r0
            return
    }

    public static final r.C0803t a(r.InterfaceC0792h r5, S.g r6, G.C0113p r7, int r8) {
            r.d r0 = r.AbstractC0794j.f6504c
            boolean r0 = D1.i.a(r5, r0)
            r1 = 0
            if (r0 == 0) goto L1d
            S.g r0 = S.b.f2845p
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L1d
            r5 = 345962472(0x149ef7e8, float:1.6051705E-26)
            r7.U(r5)
            r7.p(r1)
            r.t r5 = r.r.f6532a
            goto L66
        L1d:
            r0 = 346016319(0x149fca3f, float:1.6134669E-26)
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
            r.t r0 = new r.t
            r0.<init>(r5, r6)
            r7.e0(r0)
        L60:
            r5 = r0
            r.t r5 = (r.C0803t) r5
            r7.p(r1)
        L66:
            return r5
    }
}
