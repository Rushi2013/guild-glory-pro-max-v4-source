package p;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class Q implements L0.b {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ L0.b f5663d;

    /* renamed from: e  reason: collision with root package name */
    public boolean f5664e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f5665f;

    /* renamed from: g  reason: collision with root package name */
    public final U1.d f5666g;

    public Q(L0.b r2) {
            r1 = this;
            r1.<init>()
            r1.f5663d = r2
            U1.d r2 = new U1.d
            r0 = 0
            r2.<init>(r0)
            r1.f5666g = r2
            return
    }

    @Override // L0.b
    public final long B(long r2) {
            r1 = this;
            L0.b r0 = r1.f5663d
            long r2 = r0.B(r2)
            return r2
    }

    @Override // L0.b
    public final long D(float r3) {
            r2 = this;
            L0.b r0 = r2.f5663d
            long r0 = r0.D(r3)
            return r0
    }

    @Override // L0.b
    public final long E(long r2) {
            r1 = this;
            L0.b r0 = r1.f5663d
            long r2 = r0.E(r2)
            return r2
    }

    @Override // L0.b
    public final float H(float r2) {
            r1 = this;
            L0.b r0 = r1.f5663d
            float r2 = r0.H(r2)
            return r2
    }

    @Override // L0.b
    public final float I(long r2) {
            r1 = this;
            L0.b r0 = r1.f5663d
            float r2 = r0.I(r2)
            return r2
    }

    @Override // L0.b
    public final long U(float r3) {
            r2 = this;
            L0.b r0 = r2.f5663d
            long r0 = r0.U(r3)
            return r0
    }

    public final java.lang.Object a(x1.c r5) {
            r4 = this;
            boolean r0 = r5 instanceof p.C0632O
            if (r0 == 0) goto L13
            r0 = r5
            p.O r0 = (p.C0632O) r0
            int r1 = r0.f5656j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5656j = r1
            goto L18
        L13:
            p.O r0 = new p.O
            r0.<init>(r4, r5)
        L18:
            java.lang.Object r5 = r0.f5654h
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f5656j
            r3 = 1
            if (r2 == 0) goto L31
            if (r2 != r3) goto L29
            p.Q r0 = r0.f5653g
            Y.d.o0(r5)
            goto L43
        L29:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L31:
            Y.d.o0(r5)
            r0.f5653g = r4
            r0.f5656j = r3
            r5 = 0
            U1.d r2 = r4.f5666g
            java.lang.Object r5 = r2.c(r5, r0)
            if (r5 != r1) goto L42
            return r1
        L42:
            r0 = r4
        L43:
            r5 = 0
            r0.f5664e = r5
            r0.f5665f = r5
            r1.m r5 = r1.C0871m.f7018a
            return r5
    }

    @Override // L0.b
    public final float b() {
            r1 = this;
            L0.b r0 = r1.f5663d
            float r0 = r0.b()
            return r0
    }

    public final java.lang.Object c(x1.c r6) {
            r5 = this;
            boolean r0 = r6 instanceof p.P
            if (r0 == 0) goto L13
            r0 = r6
            p.P r0 = (p.P) r0
            int r1 = r0.f5661j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5661j = r1
            goto L18
        L13:
            p.P r0 = new p.P
            r0.<init>(r5, r6)
        L18:
            java.lang.Object r6 = r0.f5659h
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f5661j
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L32
            if (r2 != r4) goto L2a
            p.Q r0 = r0.f5658g
            Y.d.o0(r6)
            goto L4b
        L2a:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L32:
            Y.d.o0(r6)
            boolean r6 = r5.f5664e
            if (r6 != 0) goto L51
            boolean r6 = r5.f5665f
            if (r6 != 0) goto L51
            r0.f5658g = r5
            r0.f5661j = r4
            U1.d r6 = r5.f5666g
            java.lang.Object r6 = r6.c(r3, r0)
            if (r6 != r1) goto L4a
            return r1
        L4a:
            r0 = r5
        L4b:
            U1.d r6 = r0.f5666g
            r6.d(r3)
            goto L52
        L51:
            r0 = r5
        L52:
            boolean r6 = r0.f5664e
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r6)
            return r6
    }

    @Override // L0.b
    public final float d0(int r2) {
            r1 = this;
            L0.b r0 = r1.f5663d
            float r2 = r0.d0(r2)
            return r2
    }

    @Override // L0.b
    public final float e0(long r2) {
            r1 = this;
            L0.b r0 = r1.f5663d
            float r2 = r0.e0(r2)
            return r2
    }

    @Override // L0.b
    public final float f0(float r2) {
            r1 = this;
            L0.b r0 = r1.f5663d
            float r2 = r0.f0(r2)
            return r2
    }

    @Override // L0.b
    public final int k(float r2) {
            r1 = this;
            L0.b r0 = r1.f5663d
            int r2 = r0.k(r2)
            return r2
    }

    @Override // L0.b
    public final float q() {
            r1 = this;
            L0.b r0 = r1.f5663d
            float r0 = r0.q()
            return r0
    }
}
