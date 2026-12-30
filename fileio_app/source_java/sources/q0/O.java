package q0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class O extends q0.N implements o0.InterfaceC0528D {

    /* renamed from: o  reason: collision with root package name */
    public final q0.Z f6212o;

    /* renamed from: p  reason: collision with root package name */
    public long f6213p;

    /* renamed from: q  reason: collision with root package name */
    public java.util.LinkedHashMap f6214q;

    /* renamed from: r  reason: collision with root package name */
    public final o0.C0527C f6215r;

    /* renamed from: s  reason: collision with root package name */
    public o0.InterfaceC0530F f6216s;

    /* renamed from: t  reason: collision with root package name */
    public final java.util.LinkedHashMap f6217t;

    public O(q0.Z r3) {
            r2 = this;
            r2.<init>()
            r2.f6212o = r3
            r0 = 0
            r2.f6213p = r0
            o0.C r3 = new o0.C
            r3.<init>(r2)
            r2.f6215r = r3
            java.util.LinkedHashMap r3 = new java.util.LinkedHashMap
            r3.<init>()
            r2.f6217t = r3
            return
    }

    public static final void w0(q0.O r2, o0.InterfaceC0530F r3) {
            if (r3 == 0) goto L14
            int r0 = r3.f()
            int r1 = r3.h()
            long r0 = i0.c.c(r0, r1)
            r2.g0(r0)
            r1.m r0 = r1.C0871m.f7018a
            goto L15
        L14:
            r0 = 0
        L15:
            if (r0 != 0) goto L1c
            r0 = 0
            r2.g0(r0)
        L1c:
            o0.F r0 = r2.f6216s
            boolean r0 = D1.i.a(r0, r3)
            if (r0 != 0) goto L6b
            if (r3 == 0) goto L6b
            java.util.LinkedHashMap r0 = r2.f6214q
            if (r0 == 0) goto L30
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L3a
        L30:
            java.util.Map r0 = r3.i()
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L6b
        L3a:
            java.util.Map r0 = r3.i()
            java.util.LinkedHashMap r1 = r2.f6214q
            boolean r0 = D1.i.a(r0, r1)
            if (r0 != 0) goto L6b
            q0.Z r0 = r2.f6212o
            q0.D r0 = r0.f6264o
            q0.K r0 = r0.f6121z
            q0.I r0 = r0.f6197s
            D1.i.b(r0)
            q0.E r0 = r0.f6146s
            r0.f()
            java.util.LinkedHashMap r0 = r2.f6214q
            if (r0 != 0) goto L61
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r2.f6214q = r0
        L61:
            r0.clear()
            java.util.Map r1 = r3.i()
            r0.putAll(r1)
        L6b:
            r2.f6216s = r3
            return
    }

    @Override // q0.N, o0.InterfaceC0561m
    public final boolean A() {
            r1 = this;
            r0 = 1
            return r0
    }

    @Override // L0.b
    public final float b() {
            r1 = this;
            q0.Z r0 = r1.f6212o
            float r0 = r0.b()
            return r0
    }

    @Override // o0.AbstractC0537M
    public final void c0(long r1, float r3, kotlin.jvm.functions.Function1 r4) {
            r0 = this;
            r0.y0(r1)
            boolean r1 = r0.f6207j
            if (r1 == 0) goto L8
            return
        L8:
            r0.x0()
            return
    }

    @Override // o0.InterfaceC0561m
    public final L0.k getLayoutDirection() {
            r1 = this;
            q0.Z r0 = r1.f6212o
            q0.D r0 = r0.f6264o
            L0.k r0 = r0.f6116u
            return r0
    }

    @Override // q0.N
    public final q0.N n0() {
            r1 = this;
            q0.Z r0 = r1.f6212o
            q0.Z r0 = r0.f6265p
            if (r0 == 0) goto Lb
            q0.O r0 = r0.G0()
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
    }

    @Override // q0.N
    public final o0.InterfaceC0564p o0() {
            r1 = this;
            o0.C r0 = r1.f6215r
            return r0
    }

    @Override // q0.N
    public final boolean p0() {
            r1 = this;
            o0.F r0 = r1.f6216s
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    @Override // L0.b
    public final float q() {
            r1 = this;
            q0.Z r0 = r1.f6212o
            float r0 = r0.q()
            return r0
    }

    @Override // q0.N
    public final q0.C0743D q0() {
            r1 = this;
            q0.Z r0 = r1.f6212o
            q0.D r0 = r0.f6264o
            return r0
    }

    @Override // q0.N
    public final o0.InterfaceC0530F r0() {
            r2 = this;
            o0.F r0 = r2.f6216s
            if (r0 == 0) goto L5
            return r0
        L5:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "LookaheadDelegate has not been measured yet when measureResult is requested."
            r0.<init>(r1)
            throw r0
    }

    @Override // q0.N
    public final q0.N s0() {
            r1 = this;
            q0.Z r0 = r1.f6212o
            q0.Z r0 = r0.f6266q
            if (r0 == 0) goto Lb
            q0.O r0 = r0.G0()
            goto Lc
        Lb:
            r0 = 0
        Lc:
            return r0
    }

    @Override // o0.AbstractC0537M, o0.InterfaceC0528D
    public final java.lang.Object t() {
            r1 = this;
            q0.Z r0 = r1.f6212o
            java.lang.Object r0 = r0.t()
            return r0
    }

    @Override // q0.N
    public final long t0() {
            r2 = this;
            long r0 = r2.f6213p
            return r0
    }

    @Override // q0.N
    public final void v0() {
            r4 = this;
            long r0 = r4.f6213p
            r2 = 0
            r3 = 0
            r4.c0(r0, r2, r3)
            return
    }

    public void x0() {
            r1 = this;
            o0.F r0 = r1.r0()
            r0.j()
            return
    }

    public final void y0(long r3) {
            r2 = this;
            long r0 = r2.f6213p
            boolean r0 = L0.h.a(r0, r3)
            if (r0 != 0) goto L1a
            r2.f6213p = r3
            q0.Z r3 = r2.f6212o
            q0.D r4 = r3.f6264o
            q0.K r4 = r4.f6121z
            q0.I r4 = r4.f6197s
            if (r4 == 0) goto L17
            r4.m0()
        L17:
            q0.N.u0(r3)
        L1a:
            boolean r3 = r2.f6208k
            if (r3 != 0) goto L2a
            o0.F r3 = r2.r0()
            q0.j0 r4 = new q0.j0
            r4.<init>(r3, r2)
            r2.l0(r4)
        L2a:
            return
    }

    public final long z0(q0.O r6, boolean r7) {
            r5 = this;
            r0 = 0
            r2 = r5
        L3:
            boolean r3 = r2.equals(r6)
            if (r3 != 0) goto L24
            boolean r3 = r2.f6206i
            if (r3 == 0) goto Lf
            if (r7 != 0) goto L15
        Lf:
            long r3 = r2.f6213p
            long r0 = L0.h.c(r0, r3)
        L15:
            q0.Z r2 = r2.f6212o
            q0.Z r2 = r2.f6266q
            D1.i.b(r2)
            q0.O r2 = r2.G0()
            D1.i.b(r2)
            goto L3
        L24:
            return r0
    }
}
