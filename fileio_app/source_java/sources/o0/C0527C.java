package o0;
/* renamed from: o0.C  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0527C implements o0.InterfaceC0564p {

    /* renamed from: d  reason: collision with root package name */
    public final q0.O f5231d;

    public C0527C(q0.O r1) {
            r0 = this;
            r0.<init>()
            r0.f5231d = r1
            return
    }

    @Override // o0.InterfaceC0564p
    public final long L() {
            r2 = this;
            q0.O r0 = r2.f5231d
            int r1 = r0.f5239d
            int r0 = r0.f5240e
            long r0 = i0.c.c(r1, r0)
            return r0
    }

    @Override // o0.InterfaceC0564p
    public final long M(long r4) {
            r3 = this;
            q0.O r0 = r3.f5231d
            q0.Z r0 = r0.f6212o
            long r1 = r3.a()
            long r4 = Y.c.h(r4, r1)
            long r4 = r0.M(r4)
            return r4
    }

    @Override // o0.InterfaceC0564p
    public final Y.e W(o0.InterfaceC0564p r2, boolean r3) {
            r1 = this;
            q0.O r0 = r1.f5231d
            q0.Z r0 = r0.f6212o
            Y.e r2 = r0.W(r2, r3)
            return r2
    }

    public final long a() {
            r7 = this;
            q0.O r0 = r7.f5231d
            q0.O r1 = o0.AbstractC0542S.h(r0)
            o0.C r2 = r1.f6215r
            r3 = 0
            long r5 = r7.b(r2, r3)
            q0.Z r1 = r1.f6212o
            q0.Z r0 = r0.f6212o
            long r0 = r0.Q0(r1, r3)
            long r0 = Y.c.g(r5, r0)
            return r0
    }

    public final long b(o0.InterfaceC0564p r11, long r12) {
            r10 = this;
            boolean r0 = r11 instanceof o0.C0527C
            q0.O r1 = r10.f5231d
            if (r0 == 0) goto L8b
            o0.C r11 = (o0.C0527C) r11
            q0.O r11 = r11.f5231d
            q0.Z r0 = r11.f6212o
            r0.R0()
            q0.Z r0 = r1.f6212o
            q0.Z r2 = r11.f6212o
            q0.Z r0 = r0.E0(r2)
            q0.O r0 = r0.G0()
            r2 = 0
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r5 = 32
            if (r0 == 0) goto L45
            long r6 = r11.z0(r0, r2)
            long r11 = a.AbstractC0220a.K(r12)
            long r11 = L0.h.c(r6, r11)
            long r0 = r1.z0(r0, r2)
            long r11 = L0.h.b(r11, r0)
            long r0 = r11 >> r5
            int r13 = (int) r0
            float r13 = (float) r13
            long r11 = r11 & r3
            int r11 = (int) r11
            float r11 = (float) r11
            long r11 = Y.d.z(r13, r11)
            goto L8a
        L45:
            q0.O r0 = o0.AbstractC0542S.h(r11)
            long r6 = r11.z0(r0, r2)
            long r8 = r0.f6213p
            long r6 = L0.h.c(r6, r8)
            long r11 = a.AbstractC0220a.K(r12)
            long r11 = L0.h.c(r6, r11)
            q0.O r13 = o0.AbstractC0542S.h(r1)
            long r1 = r1.z0(r13, r2)
            long r6 = r13.f6213p
            long r1 = L0.h.c(r1, r6)
            long r11 = L0.h.b(r11, r1)
            long r1 = r11 >> r5
            int r1 = (int) r1
            float r1 = (float) r1
            long r11 = r11 & r3
            int r11 = (int) r11
            float r11 = (float) r11
            long r11 = Y.d.z(r1, r11)
            q0.Z r13 = r13.f6212o
            q0.Z r13 = r13.f6266q
            D1.i.b(r13)
            q0.Z r0 = r0.f6212o
            q0.Z r0 = r0.f6266q
            D1.i.b(r0)
            long r11 = r13.Q0(r0, r11)
        L8a:
            return r11
        L8b:
            q0.O r0 = o0.AbstractC0542S.h(r1)
            o0.C r1 = r0.f6215r
            long r12 = r10.b(r1, r12)
            q0.Z r0 = r0.f6212o
            r0.getClass()
            r1 = 0
            long r0 = r0.Q0(r11, r1)
            long r11 = Y.c.h(r12, r0)
            return r11
    }

    @Override // o0.InterfaceC0564p
    public final long d(long r3) {
            r2 = this;
            q0.O r0 = r2.f5231d
            q0.Z r0 = r0.f6212o
            long r3 = r0.d(r3)
            long r0 = r2.a()
            long r3 = Y.c.h(r3, r0)
            return r3
    }

    @Override // o0.InterfaceC0564p
    public final void e(o0.InterfaceC0564p r2, float[] r3) {
            r1 = this;
            q0.O r0 = r1.f5231d
            q0.Z r0 = r0.f6212o
            r0.e(r2, r3)
            return
    }

    @Override // o0.InterfaceC0564p
    public final long m(long r4) {
            r3 = this;
            q0.O r0 = r3.f5231d
            q0.Z r0 = r0.f6212o
            long r1 = r3.a()
            long r4 = Y.c.h(r4, r1)
            long r4 = r0.m(r4)
            return r4
    }

    @Override // o0.InterfaceC0564p
    public final long n(long r3) {
            r2 = this;
            q0.O r0 = r2.f5231d
            q0.Z r0 = r0.f6212o
            long r3 = r0.n(r3)
            long r0 = r2.a()
            long r3 = Y.c.h(r3, r0)
            return r3
    }

    @Override // o0.InterfaceC0564p
    public final boolean r() {
            r1 = this;
            q0.O r0 = r1.f5231d
            q0.Z r0 = r0.f6212o
            S.p r0 = r0.I0()
            boolean r0 = r0.f2873p
            return r0
    }

    @Override // o0.InterfaceC0564p
    public final void w(float[] r2) {
            r1 = this;
            q0.O r0 = r1.f5231d
            q0.Z r0 = r0.f6212o
            r0.w(r2)
            return
    }

    @Override // o0.InterfaceC0564p
    public final o0.InterfaceC0564p x() {
            r2 = this;
            boolean r0 = r2.r()
            r1 = 0
            if (r0 == 0) goto L20
            q0.O r0 = r2.f5231d
            q0.Z r0 = r0.f6212o
            q0.D r0 = r0.f6264o
            G.t r0 = r0.f6120y
            java.lang.Object r0 = r0.f1559d
            q0.Z r0 = (q0.Z) r0
            q0.Z r0 = r0.f6266q
            if (r0 == 0) goto L1f
            q0.O r0 = r0.G0()
            if (r0 == 0) goto L1f
            o0.C r1 = r0.f6215r
        L1f:
            return r1
        L20:
            java.lang.String r0 = "LayoutCoordinate operations are only valid when isAttached is true"
            Y.h.I(r0)
            throw r1
    }

    @Override // o0.InterfaceC0564p
    public final long z(o0.InterfaceC0564p r1, long r2) {
            r0 = this;
            long r1 = r0.b(r1, r2)
            return r1
    }
}
