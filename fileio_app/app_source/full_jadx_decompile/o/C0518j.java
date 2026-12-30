package o;
/* renamed from: o.j  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0518j {

    /* renamed from: a  reason: collision with root package name */
    public final Q.s f5193a;

    public C0518j() {
            r1 = this;
            r1.<init>()
            Q.s r0 = new Q.s
            r0.<init>()
            r1.f5193a = r0
            return
    }

    public static void b(o.C0518j r7, w.C0948j r8, boolean r9, kotlin.jvm.functions.Function0 r10) {
            S.n r3 = S.n.f2860a
            r7.getClass()
            o.i r6 = new o.i
            r4 = 0
            r0 = r6
            r1 = r8
            r2 = r9
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            O.o r8 = new O.o
            r9 = 262103052(0xf9f600c, float:1.5715606E-29)
            r10 = 1
            r8.<init>(r9, r6, r10)
            Q.s r7 = r7.f5193a
            r7.add(r8)
            return
    }

    public final void a(o.C0511c r7, G.C0113p r8, int r9) {
            r6 = this;
            r0 = 1320309496(0x4eb252f8, float:1.495891E9)
            r8.W(r0)
            r0 = r9 & 6
            if (r0 != 0) goto L15
            boolean r0 = r8.f(r7)
            if (r0 == 0) goto L12
            r0 = 4
            goto L13
        L12:
            r0 = 2
        L13:
            r0 = r0 | r9
            goto L16
        L15:
            r0 = r9
        L16:
            r1 = r9 & 48
            if (r1 != 0) goto L26
            boolean r1 = r8.f(r6)
            if (r1 == 0) goto L23
            r1 = 32
            goto L25
        L23:
            r1 = 16
        L25:
            r0 = r0 | r1
        L26:
            r1 = r0 & 19
            r2 = 18
            if (r1 != r2) goto L37
            boolean r1 = r8.B()
            if (r1 != 0) goto L33
            goto L37
        L33:
            r8.P()
            goto L52
        L37:
            Q.s r1 = r6.f5193a
            int r2 = r1.size()
            r3 = 0
        L3e:
            if (r3 >= r2) goto L52
            java.lang.Object r4 = r1.get(r3)
            kotlin.jvm.functions.Function3 r4 = (kotlin.jvm.functions.Function3) r4
            r5 = r0 & 14
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r4.invoke(r7, r8, r5)
            int r3 = r3 + 1
            goto L3e
        L52:
            G.s0 r8 = r8.t()
            if (r8 == 0) goto L60
            D.A0 r0 = new D.A0
            r1 = 6
            r0.<init>(r9, r1, r6, r7)
            r8.f1552d = r0
        L60:
            return
    }
}
