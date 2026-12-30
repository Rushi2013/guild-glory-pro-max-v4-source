package O;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class t {

    /* renamed from: a  reason: collision with root package name */
    public static final O.s f2273a = null;

    static {
            O.s r0 = new O.s
            r1 = 0
            long[] r2 = new long[r1]
            java.lang.Object[] r3 = new java.lang.Object[r1]
            r0.<init>(r1, r2, r3)
            O.t.f2273a = r0
            return
    }

    public static final int a(int r0, int r1) {
            int r1 = r1 % 10
            int r1 = r1 * 3
            int r1 = r1 + 1
            int r0 = r0 << r1
            return r0
    }

    public static final O.o b(int r4, r1.InterfaceC0861c r5, G.C0113p r6) {
            java.lang.Object r0 = r6.K()
            G.W r1 = G.C0105l.f1474a
            r2 = 1
            if (r0 != r1) goto L11
            O.o r0 = new O.o
            r0.<init>(r4, r5, r2)
            r6.e0(r0)
        L11:
            O.o r0 = (O.o) r0
            java.lang.Object r4 = r0.f2259f
            boolean r4 = D1.i.a(r4, r5)
            if (r4 != 0) goto L55
            java.lang.Object r4 = r0.f2259f
            r6 = 0
            if (r4 != 0) goto L21
            goto L22
        L21:
            r2 = r6
        L22:
            r0.f2259f = r5
            if (r2 != 0) goto L55
            boolean r4 = r0.f2258e
            if (r4 == 0) goto L55
            G.s0 r4 = r0.f2260g
            r5 = 0
            if (r4 == 0) goto L38
            G.u r1 = r4.f1550b
            if (r1 == 0) goto L36
            r1.p(r4, r5)
        L36:
            r0.f2260g = r5
        L38:
            java.util.ArrayList r4 = r0.f2261h
            if (r4 == 0) goto L55
            int r1 = r4.size()
        L40:
            if (r6 >= r1) goto L52
            java.lang.Object r2 = r4.get(r6)
            G.s0 r2 = (G.C0119s0) r2
            G.u r3 = r2.f1550b
            if (r3 == 0) goto L4f
            r3.p(r2, r5)
        L4f:
            int r6 = r6 + 1
            goto L40
        L52:
            r4.clear()
        L55:
            return r0
    }

    public static final boolean c(G.C0119s0 r1, G.C0119s0 r2) {
            if (r1 == 0) goto L1f
            boolean r0 = r1 instanceof G.C0119s0
            if (r0 == 0) goto L1d
            boolean r0 = r1.b()
            if (r0 == 0) goto L1f
            boolean r0 = r1.equals(r2)
            if (r0 != 0) goto L1f
            G.c r1 = r1.f1551c
            G.c r2 = r2.f1551c
            boolean r1 = D1.i.a(r1, r2)
            if (r1 == 0) goto L1d
            goto L1f
        L1d:
            r1 = 0
            goto L20
        L1f:
            r1 = 1
        L20:
            return r1
    }
}
