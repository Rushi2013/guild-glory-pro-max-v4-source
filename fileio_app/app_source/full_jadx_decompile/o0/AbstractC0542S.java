package o0;
/* renamed from: o0.S  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0542S {

    /* renamed from: a  reason: collision with root package name */
    public static final o0.C0532H f5252a = null;

    static {
            o0.H r0 = new o0.H
            r1 = 3
            r0.<init>(r1)
            o0.AbstractC0542S.f5252a = r0
            return
    }

    public static final long a(float r4, float r5) {
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r0 = (long) r4
            int r4 = java.lang.Float.floatToRawIntBits(r5)
            long r4 = (long) r4
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            int r0 = o0.AbstractC0541Q.f5251b
            return r4
    }

    public static final void b(S.q r3, kotlin.jvm.functions.Function2 r4, G.C0113p r5, int r6) {
            r0 = -1298353104(0xffffffffb29cb430, float:-1.824273E-8)
            r5.W(r0)
            r0 = r6 | 6
            r1 = r6 & 48
            if (r1 != 0) goto L18
            boolean r1 = r5.h(r4)
            if (r1 == 0) goto L15
            r1 = 32
            goto L17
        L15:
            r1 = 16
        L17:
            r0 = r0 | r1
        L18:
            r1 = r0 & 19
            r2 = 18
            if (r1 != r2) goto L29
            boolean r1 = r5.B()
            if (r1 != 0) goto L25
            goto L29
        L25:
            r5.P()
            goto L46
        L29:
            S.n r3 = S.n.f2860a
            java.lang.Object r1 = r5.K()
            G.W r2 = G.C0105l.f1474a
            if (r1 != r2) goto L3d
            o0.V r1 = new o0.V
            o0.H r2 = o0.C0532H.f5232e
            r1.<init>(r2)
            r5.e0(r1)
        L3d:
            o0.V r1 = (o0.C0545V) r1
            int r0 = r0 << 3
            r0 = r0 & 1008(0x3f0, float:1.413E-42)
            c(r1, r3, r4, r5, r0)
        L46:
            G.s0 r5 = r5.t()
            if (r5 == 0) goto L54
            D.A0 r0 = new D.A0
            r1 = 7
            r0.<init>(r6, r1, r3, r4)
            r5.f1552d = r0
        L54:
            return
    }

    public static final void c(o0.C0545V r7, S.q r8, kotlin.jvm.functions.Function2 r9, G.C0113p r10, int r11) {
            r0 = -511989831(0xffffffffe17ba7b9, float:-2.9013865E20)
            r10.W(r0)
            r0 = r11 & 6
            if (r0 != 0) goto L15
            boolean r0 = r10.h(r7)
            if (r0 == 0) goto L12
            r0 = 4
            goto L13
        L12:
            r0 = 2
        L13:
            r0 = r0 | r11
            goto L16
        L15:
            r0 = r11
        L16:
            r1 = r11 & 48
            if (r1 != 0) goto L26
            boolean r1 = r10.f(r8)
            if (r1 == 0) goto L23
            r1 = 32
            goto L25
        L23:
            r1 = 16
        L25:
            r0 = r0 | r1
        L26:
            r1 = r11 & 384(0x180, float:5.38E-43)
            if (r1 != 0) goto L36
            boolean r1 = r10.h(r9)
            if (r1 == 0) goto L33
            r1 = 256(0x100, float:3.59E-43)
            goto L35
        L33:
            r1 = 128(0x80, float:1.8E-43)
        L35:
            r0 = r0 | r1
        L36:
            r0 = r0 & 147(0x93, float:2.06E-43)
            r1 = 146(0x92, float:2.05E-43)
            if (r0 != r1) goto L48
            boolean r0 = r10.B()
            if (r0 != 0) goto L43
            goto L48
        L43:
            r10.P()
            goto Ld6
        L48:
            int r0 = r10.f1510P
            G.n r1 = G.C0089d.L(r10)
            S.q r2 = S.a.d(r10, r8)
            G.n0 r3 = r10.m()
            q0.n r4 = q0.C0762n.f6328g
            r10.Y()
            boolean r5 = r10.f1509O
            if (r5 == 0) goto L63
            r10.l(r4)
            goto L66
        L63:
            r10.h0()
        L66:
            o0.U r4 = r7.f5257c
            G.C0089d.Q(r10, r7, r4)
            o0.U r4 = r7.f5258d
            G.C0089d.Q(r10, r1, r4)
            o0.U r1 = r7.f5259e
            G.C0089d.Q(r10, r9, r1)
            q0.i r1 = q0.InterfaceC0758j.f6322c
            r1.getClass()
            q0.h r1 = q0.C0757i.f6319d
            G.C0089d.Q(r10, r3, r1)
            q0.h r1 = q0.C0757i.f6318c
            G.C0089d.Q(r10, r2, r1)
            q0.h r1 = q0.C0757i.f6321f
            boolean r2 = r10.f1509O
            if (r2 != 0) goto L98
            java.lang.Object r2 = r10.K()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            boolean r2 = D1.i.a(r2, r3)
            if (r2 != 0) goto L9b
        L98:
            A.AbstractC0016m.k(r0, r10, r0, r1)
        L9b:
            r0 = 1
            r10.p(r0)
            boolean r0 = r10.B()
            r1 = 0
            if (r0 != 0) goto Lcd
            r0 = -26580342(0xfffffffffe6a6a8a, float:-7.7898133E37)
            r10.U(r0)
            boolean r0 = r10.h(r7)
            java.lang.Object r2 = r10.K()
            if (r0 != 0) goto Lba
            G.W r0 = G.C0105l.f1474a
            if (r2 != r0) goto Lc4
        Lba:
            A.K r2 = new A.K
            r0 = 20
            r2.<init>(r0, r7)
            r10.e0(r2)
        Lc4:
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            G.C0089d.g(r2, r10)
            r10.p(r1)
            goto Ld6
        Lcd:
            r0 = -26502501(0xfffffffffe6b9a9b, float:-7.8292834E37)
            r10.U(r0)
            r10.p(r1)
        Ld6:
            G.s0 r10 = r10.t()
            if (r10 == 0) goto Le9
            A.a r6 = new A.a
            r5 = 6
            r0 = r6
            r1 = r7
            r2 = r8
            r3 = r9
            r4 = r11
            r0.<init>(r1, r2, r3, r4, r5)
            r10.f1552d = r6
        Le9:
            return
    }

    public static final Y.e d(o0.InterfaceC0564p r6) {
            o0.p r0 = r6.x()
            if (r0 == 0) goto Lc
            r1 = 1
            Y.e r6 = r0.W(r6, r1)
            goto L28
        Lc:
            Y.e r0 = new Y.e
            long r1 = r6.L()
            r3 = 32
            long r1 = r1 >> r3
            int r1 = (int) r1
            float r1 = (float) r1
            long r2 = r6.L()
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r6 = (int) r2
            float r6 = (float) r6
            r2 = 0
            r0.<init>(r2, r2, r1, r6)
            r6 = r0
        L28:
            return r6
    }

    public static final Y.e e(o0.InterfaceC0564p r12) {
            o0.p r0 = g(r12)
            long r1 = r0.L()
            r3 = 32
            long r1 = r1 >> r3
            int r1 = (int) r1
            float r1 = (float) r1
            long r2 = r0.L()
            r4 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r2 & r4
            int r2 = (int) r2
            float r2 = (float) r2
            o0.p r3 = g(r12)
            r4 = 1
            Y.e r12 = r3.W(r12, r4)
            float r3 = r12.f3097a
            r4 = 0
            int r5 = (r3 > r4 ? 1 : (r3 == r4 ? 0 : -1))
            if (r5 >= 0) goto L2a
            r3 = r4
        L2a:
            int r5 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r5 <= 0) goto L2f
            r3 = r1
        L2f:
            float r5 = r12.f3098b
            int r6 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            if (r6 >= 0) goto L36
            r5 = r4
        L36:
            int r6 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r6 <= 0) goto L3b
            r5 = r2
        L3b:
            float r6 = r12.f3099c
            int r7 = (r6 > r4 ? 1 : (r6 == r4 ? 0 : -1))
            if (r7 >= 0) goto L42
            r6 = r4
        L42:
            int r7 = (r6 > r1 ? 1 : (r6 == r1 ? 0 : -1))
            if (r7 <= 0) goto L47
            goto L48
        L47:
            r1 = r6
        L48:
            float r12 = r12.f3100d
            int r6 = (r12 > r4 ? 1 : (r12 == r4 ? 0 : -1))
            if (r6 >= 0) goto L4f
            goto L50
        L4f:
            r4 = r12
        L50:
            int r12 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r12 <= 0) goto L55
            goto L56
        L55:
            r2 = r4
        L56:
            int r12 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r12 != 0) goto L5b
            goto L5f
        L5b:
            int r12 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r12 != 0) goto L62
        L5f:
            Y.e r12 = Y.e.f3096e
            return r12
        L62:
            long r6 = Y.d.z(r3, r5)
            long r6 = r0.m(r6)
            long r4 = Y.d.z(r1, r5)
            long r4 = r0.m(r4)
            long r8 = Y.d.z(r1, r2)
            long r8 = r0.m(r8)
            long r1 = Y.d.z(r3, r2)
            long r0 = r0.m(r1)
            float r12 = Y.c.d(r6)
            float r2 = Y.c.d(r4)
            float r3 = Y.c.d(r0)
            float r10 = Y.c.d(r8)
            float r11 = java.lang.Math.min(r3, r10)
            float r11 = java.lang.Math.min(r2, r11)
            float r11 = java.lang.Math.min(r12, r11)
            float r3 = java.lang.Math.max(r3, r10)
            float r2 = java.lang.Math.max(r2, r3)
            float r12 = java.lang.Math.max(r12, r2)
            float r2 = Y.c.e(r6)
            float r3 = Y.c.e(r4)
            float r0 = Y.c.e(r0)
            float r1 = Y.c.e(r8)
            float r4 = java.lang.Math.min(r0, r1)
            float r4 = java.lang.Math.min(r3, r4)
            float r4 = java.lang.Math.min(r2, r4)
            float r0 = java.lang.Math.max(r0, r1)
            float r0 = java.lang.Math.max(r3, r0)
            float r0 = java.lang.Math.max(r2, r0)
            Y.e r1 = new Y.e
            r1.<init>(r11, r4, r12, r0)
            return r1
    }

    public static final boolean f(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    public static final o0.InterfaceC0564p g(o0.InterfaceC0564p r2) {
            o0.p r0 = r2.x()
        L4:
            r1 = r0
            r0 = r2
            r2 = r1
            if (r2 == 0) goto Le
            o0.p r0 = r2.x()
            goto L4
        Le:
            boolean r2 = r0 instanceof q0.Z
            if (r2 == 0) goto L16
            r2 = r0
            q0.Z r2 = (q0.Z) r2
            goto L17
        L16:
            r2 = 0
        L17:
            if (r2 != 0) goto L1a
            return r0
        L1a:
            q0.Z r0 = r2.f6266q
        L1c:
            r1 = r0
            r0 = r2
            r2 = r1
            if (r2 == 0) goto L24
            q0.Z r0 = r2.f6266q
            goto L1c
        L24:
            return r0
    }

    public static final q0.O h(q0.O r2) {
            q0.Z r2 = r2.f6212o
            q0.D r2 = r2.f6264o
        L4:
            q0.D r0 = r2.s()
            r1 = 0
            if (r0 == 0) goto Le
            q0.D r0 = r0.f6101f
            goto Lf
        Le:
            r0 = r1
        Lf:
            if (r0 == 0) goto L29
            q0.D r0 = r2.s()
            if (r0 == 0) goto L19
            q0.D r1 = r0.f6101f
        L19:
            D1.i.b(r1)
            q0.D r2 = r2.s()
            D1.i.b(r2)
            q0.D r2 = r2.f6101f
            D1.i.b(r2)
            goto L4
        L29:
            G.t r2 = r2.f6120y
            java.lang.Object r2 = r2.f1559d
            q0.Z r2 = (q0.Z) r2
            q0.O r2 = r2.G0()
            D1.i.b(r2)
            return r2
    }

    public static final long i(long r6, long r8) {
            float r0 = Y.i.d(r6)
            long r1 = o0.AbstractC0541Q.f5250a
            int r1 = (r8 > r1 ? 1 : (r8 == r1 ? 0 : -1))
            r2 = 0
            java.lang.String r3 = "ScaleFactor is unspecified"
            if (r1 == 0) goto L33
            r4 = 32
            long r4 = r8 >> r4
            int r4 = (int) r4
            float r4 = java.lang.Float.intBitsToFloat(r4)
            float r4 = r4 * r0
            float r6 = Y.i.b(r6)
            if (r1 == 0) goto L2f
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r8 & r0
            int r7 = (int) r7
            float r7 = java.lang.Float.intBitsToFloat(r7)
            float r7 = r7 * r6
            long r6 = Y.d.E(r4, r7)
            return r6
        L2f:
            Y.h.I(r3)
            throw r2
        L33:
            Y.h.I(r3)
            throw r2
    }
}
