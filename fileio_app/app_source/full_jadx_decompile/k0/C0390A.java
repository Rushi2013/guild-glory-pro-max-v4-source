package k0;
/* renamed from: k0.A  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0390A implements L0.b, v1.d {

    /* renamed from: d  reason: collision with root package name */
    public final M1.C0140f f4403d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ k0.C0392C f4404e;

    /* renamed from: f  reason: collision with root package name */
    public M1.C0140f f4405f;

    /* renamed from: g  reason: collision with root package name */
    public k0.EnumC0402j f4406g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ k0.C0392C f4407h;

    public C0390A(k0.C0392C r1, M1.C0140f r2) {
            r0 = this;
            r0.<init>()
            r0.f4407h = r1
            r0.f4403d = r2
            r0.f4404e = r1
            k0.j r1 = k0.EnumC0402j.f4447e
            r0.f4406g = r1
            return
    }

    @Override // L0.b
    public final long B(long r2) {
            r1 = this;
            k0.C r0 = r1.f4404e
            long r2 = r0.B(r2)
            return r2
    }

    @Override // L0.b
    public final long D(float r3) {
            r2 = this;
            k0.C r0 = r2.f4404e
            long r0 = r0.D(r3)
            return r0
    }

    @Override // L0.b
    public final long E(long r2) {
            r1 = this;
            k0.C r0 = r1.f4404e
            long r2 = r0.E(r2)
            return r2
    }

    @Override // L0.b
    public final float H(float r2) {
            r1 = this;
            k0.C r0 = r1.f4404e
            float r0 = r0.b()
            float r0 = r0 * r2
            return r0
    }

    @Override // L0.b
    public final float I(long r2) {
            r1 = this;
            k0.C r0 = r1.f4404e
            float r2 = r0.I(r2)
            return r2
    }

    @Override // L0.b
    public final long U(float r3) {
            r2 = this;
            k0.C r0 = r2.f4404e
            long r0 = r0.U(r3)
            return r0
    }

    public final java.lang.Object a(k0.EnumC0402j r3, x1.a r4) {
            r2 = this;
            M1.f r0 = new M1.f
            v1.d r4 = Y.h.w(r4)
            r1 = 1
            r0.<init>(r1, r4)
            r0.q()
            r2.f4406g = r3
            r2.f4405f = r0
            java.lang.Object r3 = r0.p()
            return r3
    }

    @Override // L0.b
    public final float b() {
            r1 = this;
            k0.C r0 = r1.f4404e
            float r0 = r0.b()
            return r0
    }

    public final long c() {
            r9 = this;
            k0.C r0 = r9.f4407h
            r0.getClass()
            q0.D r1 = q0.AbstractC0754f.t(r0)
            r0.W0 r1 = r1.f6117v
            long r1 = r1.g()
            long r1 = r0.B(r1)
            long r3 = r0.f4419z
            float r0 = Y.i.d(r1)
            r5 = 32
            long r5 = r3 >> r5
            int r5 = (int) r5
            float r5 = (float) r5
            float r0 = r0 - r5
            r5 = 0
            float r0 = java.lang.Math.max(r5, r0)
            r6 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r6
            float r1 = Y.i.b(r1)
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r3 & r7
            int r2 = (int) r2
            float r2 = (float) r2
            float r1 = r1 - r2
            float r1 = java.lang.Math.max(r5, r1)
            float r1 = r1 / r6
            long r0 = Y.d.E(r0, r1)
            return r0
    }

    public final r0.W0 d() {
            r1 = this;
            k0.C r0 = r1.f4407h
            r0.getClass()
            q0.D r0 = q0.AbstractC0754f.t(r0)
            r0.W0 r0 = r0.f6117v
            return r0
    }

    @Override // L0.b
    public final float d0(int r2) {
            r1 = this;
            k0.C r0 = r1.f4404e
            float r2 = r0.d0(r2)
            return r2
    }

    public final java.lang.Object e(long r7, kotlin.jvm.functions.Function2 r9, x1.a r10) {
            r6 = this;
            boolean r0 = r10 instanceof k0.x
            if (r0 == 0) goto L13
            r0 = r10
            k0.x r0 = (k0.x) r0
            int r1 = r0.f4491j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4491j = r1
            goto L18
        L13:
            k0.x r0 = new k0.x
            r0.<init>(r6, r10)
        L18:
            java.lang.Object r10 = r0.f4489h
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f4491j
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            M1.k0 r7 = r0.f4488g
            Y.d.o0(r10)     // Catch: java.lang.Throwable -> L29
            goto L69
        L29:
            r8 = move-exception
            goto L6f
        L2b:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L33:
            Y.d.o0(r10)
            r4 = 0
            int r10 = (r7 > r4 ? 1 : (r7 == r4 ? 0 : -1))
            if (r10 > 0) goto L4c
            M1.f r10 = r6.f4405f
            if (r10 == 0) goto L4c
            k0.k r2 = new k0.k
            r2.<init>(r7)
            r1.i r2 = Y.d.O(r2)
            r10.r(r2)
        L4c:
            k0.C r10 = r6.f4407h
            M1.w r10 = r10.k0()
            k0.y r2 = new k0.y
            r4 = 0
            r2.<init>(r7, r6, r4)
            r7 = 3
            r8 = 0
            M1.k0 r7 = M1.AbstractC0157x.p(r10, r4, r8, r2, r7)
            r0.f4488g = r7     // Catch: java.lang.Throwable -> L29
            r0.f4491j = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r10 = r9.invoke(r6, r0)     // Catch: java.lang.Throwable -> L29
            if (r10 != r1) goto L69
            return r1
        L69:
            k0.b r8 = k0.C0394b.f4421d
            r7.a(r8)
            return r10
        L6f:
            k0.b r9 = k0.C0394b.f4421d
            r7.a(r9)
            throw r8
    }

    @Override // L0.b
    public final float e0(long r2) {
            r1 = this;
            k0.C r0 = r1.f4404e
            float r2 = r0.e0(r2)
            return r2
    }

    public final java.lang.Object f(long r5, p.C0679x0 r7, x1.a r8) {
            r4 = this;
            boolean r0 = r8 instanceof k0.z
            if (r0 == 0) goto L13
            r0 = r8
            k0.z r0 = (k0.z) r0
            int r1 = r0.f4497i
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f4497i = r1
            goto L18
        L13:
            k0.z r0 = new k0.z
            r0.<init>(r4, r8)
        L18:
            java.lang.Object r8 = r0.f4495g
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f4497i
            r3 = 1
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            Y.d.o0(r8)     // Catch: k0.C0403k -> L3b
            goto L3c
        L27:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L2f:
            Y.d.o0(r8)
            r0.f4497i = r3     // Catch: k0.C0403k -> L3b
            java.lang.Object r8 = r4.e(r5, r7, r0)     // Catch: k0.C0403k -> L3b
            if (r8 != r1) goto L3c
            return r1
        L3b:
            r8 = 0
        L3c:
            return r8
    }

    @Override // L0.b
    public final float f0(float r2) {
            r1 = this;
            k0.C r0 = r1.f4404e
            float r0 = r0.b()
            float r2 = r2 / r0
            return r2
    }

    @Override // L0.b
    public final int k(float r2) {
            r1 = this;
            k0.C r0 = r1.f4404e
            int r2 = r0.k(r2)
            return r2
    }

    @Override // v1.d
    public final v1.i l() {
            r1 = this;
            v1.j r0 = v1.j.f7354d
            return r0
    }

    @Override // L0.b
    public final float q() {
            r1 = this;
            k0.C r0 = r1.f4404e
            float r0 = r0.q()
            return r0
    }

    @Override // v1.d
    public final void r(java.lang.Object r3) {
            r2 = this;
            k0.C r0 = r2.f4407h
            I.d r1 = r0.f4416w
            monitor-enter(r1)
            I.d r0 = r0.f4416w     // Catch: java.lang.Throwable -> L11
            r0.m(r2)     // Catch: java.lang.Throwable -> L11
            monitor-exit(r1)
            M1.f r0 = r2.f4403d
            r0.r(r3)
            return
        L11:
            r3 = move-exception
            monitor-exit(r1)
            throw r3
    }
}
