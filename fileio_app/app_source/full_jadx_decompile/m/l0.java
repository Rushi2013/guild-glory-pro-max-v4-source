package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class l0 {

    /* renamed from: a  reason: collision with root package name */
    public static final /* synthetic */ int f4851a = 0;

    static {
            m.i0 r0 = m.i0.f4837e
            Y.h.y(r0)
            return
    }

    public static final m.a0 a(m.h0 r6, y.s r7, java.lang.String r8, G.C0113p r9, int r10, int r11) {
            r11 = r11 & 2
            if (r11 == 0) goto L6
            java.lang.String r8 = "DeferredAnimation"
        L6:
            r11 = r10 & 14
            r11 = r11 ^ 6
            r0 = 1
            r1 = 0
            r2 = 4
            if (r11 <= r2) goto L15
            boolean r3 = r9.f(r6)
            if (r3 != 0) goto L19
        L15:
            r3 = r10 & 6
            if (r3 != r2) goto L1b
        L19:
            r3 = r0
            goto L1c
        L1b:
            r3 = r1
        L1c:
            java.lang.Object r4 = r9.K()
            G.W r5 = G.C0105l.f1474a
            if (r3 != 0) goto L26
            if (r4 != r5) goto L2e
        L26:
            m.a0 r4 = new m.a0
            r4.<init>(r6, r7, r8)
            r9.e0(r4)
        L2e:
            m.a0 r4 = (m.a0) r4
            if (r11 <= r2) goto L38
            boolean r7 = r9.f(r6)
            if (r7 != 0) goto L3e
        L38:
            r7 = r10 & 6
            if (r7 != r2) goto L3d
            goto L3e
        L3d:
            r0 = r1
        L3e:
            boolean r7 = r9.h(r4)
            r7 = r7 | r0
            java.lang.Object r8 = r9.K()
            if (r7 != 0) goto L4b
            if (r8 != r5) goto L55
        L4b:
            A.y r8 = new A.y
            r7 = 17
            r8.<init>(r6, r7, r4)
            r9.e0(r8)
        L55:
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            G.C0089d.d(r4, r8, r9)
            boolean r6 = r6.g()
            if (r6 == 0) goto L99
            G.j0 r6 = r4.f4765b
            java.lang.Object r6 = r6.getValue()
            m.Z r6 = (m.Z) r6
            if (r6 == 0) goto L99
            D1.j r7 = r6.f4757f
            m.h0 r8 = r4.f4766c
            m.b0 r9 = r8.f()
            java.lang.Object r9 = r9.b()
            java.lang.Object r7 = r7.invoke(r9)
            D1.j r9 = r6.f4757f
            m.b0 r10 = r8.f()
            java.lang.Object r10 = r10.c()
            java.lang.Object r9 = r9.invoke(r10)
            D1.j r10 = r6.f4756e
            m.b0 r8 = r8.f()
            java.lang.Object r8 = r10.invoke(r8)
            m.y r8 = (m.InterfaceC0474y) r8
            m.d0 r6 = r6.f4755d
            r6.f(r7, r9, r8)
        L99:
            return r4
    }

    public static final m.d0 b(m.h0 r4, java.lang.Float r5, java.lang.Float r6, m.m0 r7, G.C0113p r8) {
            y.s r0 = m.n0.f4862a
            boolean r1 = r8.f(r4)
            java.lang.Object r2 = r8.K()
            G.W r3 = G.C0105l.f1474a
            if (r1 != 0) goto L10
            if (r2 != r3) goto L23
        L10:
            m.d0 r2 = new m.d0
            m.X r1 = m.X.f4731l
            java.lang.Object r1 = r1.invoke(r6)
            m.o r1 = (m.AbstractC0465o) r1
            r1.d()
            r2.<init>(r4, r5, r1, r0)
            r8.e0(r2)
        L23:
            m.d0 r2 = (m.d0) r2
            boolean r0 = r4.g()
            if (r0 == 0) goto L2f
            r2.f(r5, r6, r7)
            goto L32
        L2f:
            r2.g(r6, r7)
        L32:
            boolean r5 = r8.f(r4)
            boolean r6 = r8.f(r2)
            r5 = r5 | r6
            java.lang.Object r6 = r8.K()
            if (r5 != 0) goto L43
            if (r6 != r3) goto L4d
        L43:
            A.y r6 = new A.y
            r5 = 18
            r6.<init>(r4, r5, r2)
            r8.e0(r6)
        L4d:
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            G.C0089d.d(r2, r6, r8)
            return r2
    }
}
