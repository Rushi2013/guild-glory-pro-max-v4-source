package q0;
/* renamed from: q0.s  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0766s extends q0.O {
    @Override // o0.InterfaceC0528D
    public final int N(int r4) {
            r3 = this;
            q0.Z r0 = r3.f6212o
            q0.D r0 = r0.f6264o
            y.s r0 = r0.r()
            o0.E r1 = r0.u()
            java.lang.Object r0 = r0.f7949e
            q0.D r0 = (q0.C0743D) r0
            G.t r2 = r0.f6120y
            java.lang.Object r2 = r2.f1559d
            q0.Z r2 = (q0.Z) r2
            java.util.List r0 = r0.l()
            int r4 = r1.a(r2, r0, r4)
            return r4
    }

    @Override // o0.InterfaceC0528D
    public final int Q(int r4) {
            r3 = this;
            q0.Z r0 = r3.f6212o
            q0.D r0 = r0.f6264o
            y.s r0 = r0.r()
            o0.E r1 = r0.u()
            java.lang.Object r0 = r0.f7949e
            q0.D r0 = (q0.C0743D) r0
            G.t r2 = r0.f6120y
            java.lang.Object r2 = r2.f1559d
            q0.Z r2 = (q0.Z) r2
            java.util.List r0 = r0.l()
            int r4 = r1.h(r2, r0, r4)
            return r4
    }

    @Override // o0.InterfaceC0528D
    public final int R(int r4) {
            r3 = this;
            q0.Z r0 = r3.f6212o
            q0.D r0 = r0.f6264o
            y.s r0 = r0.r()
            o0.E r1 = r0.u()
            java.lang.Object r0 = r0.f7949e
            q0.D r0 = (q0.C0743D) r0
            G.t r2 = r0.f6120y
            java.lang.Object r2 = r2.f1559d
            q0.Z r2 = (q0.Z) r2
            java.util.List r0 = r0.l()
            int r4 = r1.g(r2, r0, r4)
            return r4
    }

    @Override // o0.InterfaceC0528D
    public final o0.AbstractC0537M a(long r7) {
            r6 = this;
            r6.h0(r7)
            q0.Z r0 = r6.f6212o
            q0.D r1 = r0.f6264o
            I.d r1 = r1.v()
            int r2 = r1.f1755f
            if (r2 <= 0) goto L24
            java.lang.Object[] r1 = r1.f1753d
            r3 = 0
        L12:
            r4 = r1[r3]
            q0.D r4 = (q0.C0743D) r4
            q0.K r4 = r4.f6121z
            q0.I r4 = r4.f6197s
            D1.i.b(r4)
            r5 = 3
            r4.f6139l = r5
            int r3 = r3 + 1
            if (r3 < r2) goto L12
        L24:
            q0.D r0 = r0.f6264o
            o0.E r1 = r0.f6113r
            java.util.List r0 = r0.l()
            o0.F r7 = r1.c(r6, r0, r7)
            q0.O.w0(r6, r7)
            return r6
    }

    @Override // o0.InterfaceC0528D
    public final int c(int r4) {
            r3 = this;
            q0.Z r0 = r3.f6212o
            q0.D r0 = r0.f6264o
            y.s r0 = r0.r()
            o0.E r1 = r0.u()
            java.lang.Object r0 = r0.f7949e
            q0.D r0 = (q0.C0743D) r0
            G.t r2 = r0.f6120y
            java.lang.Object r2 = r2.f1559d
            q0.Z r2 = (q0.Z) r2
            java.util.List r0 = r0.l()
            int r4 = r1.f(r2, r0, r4)
            return r4
    }

    @Override // q0.N
    public final int k0(o0.C0560l r7) {
            r6 = this;
            q0.Z r0 = r6.f6212o
            q0.D r0 = r0.f6264o
            q0.K r0 = r0.f6121z
            q0.I r0 = r0.f6197s
            D1.i.b(r0)
            q0.K r1 = r0.f6153z
            int r2 = r1.f6181c
            r3 = 1
            r4 = 2
            q0.E r5 = r0.f6146s
            if (r2 != r4) goto L20
            r5.f6125d = r3
            boolean r2 = r5.f6123b
            if (r2 == 0) goto L22
            r1.f6186h = r3
            r1.f6187i = r3
            goto L22
        L20:
            r5.f6126e = r3
        L22:
            q0.t r1 = r0.O()
            q0.s r1 = r1.f6345N
            if (r1 != 0) goto L2b
            goto L2d
        L2b:
            r1.f6208k = r3
        L2d:
            r0.h()
            q0.t r0 = r0.O()
            q0.s r0 = r0.f6345N
            if (r0 != 0) goto L39
            goto L3c
        L39:
            r1 = 0
            r0.f6208k = r1
        L3c:
            java.util.HashMap r0 = r5.f6128g
            java.lang.Object r0 = r0.get(r7)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L4b
            int r0 = r0.intValue()
            goto L4d
        L4b:
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
        L4d:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            java.util.LinkedHashMap r2 = r6.f6217t
            r2.put(r7, r1)
            return r0
    }

    @Override // q0.O
    public final void x0() {
            r1 = this;
            q0.Z r0 = r1.f6212o
            q0.D r0 = r0.f6264o
            q0.K r0 = r0.f6121z
            q0.I r0 = r0.f6197s
            D1.i.b(r0)
            r0.o0()
            return
    }
}
