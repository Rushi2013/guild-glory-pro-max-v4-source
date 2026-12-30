package o0;
/* renamed from: o0.t  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0568t implements o0.InterfaceC0546W, o0.InterfaceC0531G {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ o0.C0570v f5290d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ o0.C0525A f5291e;

    public C0568t(o0.C0525A r1) {
            r0 = this;
            r0.<init>()
            r0.f5291e = r1
            o0.v r1 = r1.f5220k
            r0.f5290d = r1
            return
    }

    @Override // o0.InterfaceC0561m
    public final boolean A() {
            r1 = this;
            o0.v r0 = r1.f5290d
            boolean r0 = r0.A()
            return r0
    }

    @Override // L0.b
    public final long B(long r2) {
            r1 = this;
            o0.v r0 = r1.f5290d
            long r2 = r0.B(r2)
            return r2
    }

    @Override // L0.b
    public final long D(float r3) {
            r2 = this;
            o0.v r0 = r2.f5290d
            long r0 = r0.D(r3)
            return r0
    }

    @Override // L0.b
    public final long E(long r2) {
            r1 = this;
            o0.v r0 = r1.f5290d
            long r2 = r0.E(r2)
            return r2
    }

    @Override // L0.b
    public final float H(float r2) {
            r1 = this;
            o0.v r0 = r1.f5290d
            float r0 = r0.b()
            float r0 = r0 * r2
            return r0
    }

    @Override // L0.b
    public final float I(long r2) {
            r1 = this;
            o0.v r0 = r1.f5290d
            float r2 = r0.I(r2)
            return r2
    }

    @Override // L0.b
    public final long U(float r3) {
            r2 = this;
            o0.v r0 = r2.f5290d
            long r0 = r0.U(r3)
            return r0
    }

    @Override // o0.InterfaceC0531G
    public final o0.InterfaceC0530F V(int r2, int r3, java.util.Map r4, kotlin.jvm.functions.Function1 r5) {
            r1 = this;
            o0.v r0 = r1.f5290d
            o0.F r2 = r0.V(r2, r3, r4, r5)
            return r2
    }

    @Override // L0.b
    public final float b() {
            r1 = this;
            o0.v r0 = r1.f5290d
            float r0 = r0.f5299e
            return r0
    }

    @Override // L0.b
    public final float d0(int r2) {
            r1 = this;
            o0.v r0 = r1.f5290d
            float r2 = r0.d0(r2)
            return r2
    }

    @Override // L0.b
    public final float e0(long r2) {
            r1 = this;
            o0.v r0 = r1.f5290d
            float r2 = r0.e0(r2)
            return r2
    }

    @Override // L0.b
    public final float f0(float r2) {
            r1 = this;
            o0.v r0 = r1.f5290d
            float r0 = r0.b()
            float r2 = r2 / r0
            return r2
    }

    @Override // o0.InterfaceC0561m
    public final L0.k getLayoutDirection() {
            r1 = this;
            o0.v r0 = r1.f5290d
            L0.k r0 = r0.f5298d
            return r0
    }

    @Override // L0.b
    public final int k(float r2) {
            r1 = this;
            o0.v r0 = r1.f5290d
            int r2 = r0.k(r2)
            return r2
    }

    @Override // L0.b
    public final float q() {
            r1 = this;
            o0.v r0 = r1.f5290d
            float r0 = r0.f5300f
            return r0
    }

    @Override // o0.InterfaceC0531G
    public final o0.InterfaceC0530F s(int r2, int r3, java.util.Map r4, kotlin.jvm.functions.Function1 r5) {
            r1 = this;
            o0.v r0 = r1.f5290d
            o0.F r2 = r0.V(r2, r3, r4, r5)
            return r2
    }

    @Override // o0.InterfaceC0546W
    public final java.util.List u(java.lang.Object r5, kotlin.jvm.functions.Function2 r6) {
            r4 = this;
            o0.A r0 = r4.f5291e
            java.util.HashMap r1 = r0.f5219j
            java.lang.Object r1 = r1.get(r5)
            q0.D r1 = (q0.C0743D) r1
            if (r1 == 0) goto L11
            java.util.List r1 = r1.m()
            goto L12
        L11:
            r1 = 0
        L12:
            if (r1 == 0) goto L15
            return r1
        L15:
            I.d r1 = r0.f5225p
            int r2 = r1.f1755f
            int r3 = r0.f5217h
            if (r2 < r3) goto L7b
            if (r2 != r3) goto L23
            r1.b(r5)
            goto L29
        L23:
            java.lang.Object[] r1 = r1.f1753d
            r2 = r1[r3]
            r1[r3] = r5
        L29:
            int r1 = r0.f5217h
            r2 = 1
            int r1 = r1 + r2
            r0.f5217h = r1
            java.util.HashMap r1 = r0.f5222m
            boolean r3 = r1.containsKey(r5)
            if (r3 != 0) goto L51
            o0.T r6 = r0.g(r5, r6)
            java.util.LinkedHashMap r3 = r0.f5224o
            r3.put(r5, r6)
            q0.D r6 = r0.f5213d
            q0.K r0 = r6.f6121z
            int r0 = r0.f6181c
            r3 = 3
            if (r0 != r3) goto L4d
            r6.O(r2)
            goto L51
        L4d:
            r0 = 6
            q0.C0743D.P(r6, r2, r0)
        L51:
            java.lang.Object r5 = r1.get(r5)
            q0.D r5 = (q0.C0743D) r5
            if (r5 == 0) goto L78
            q0.K r5 = r5.f6121z
            q0.J r5 = r5.f6196r
            java.util.List r5 = r5.k0()
            r6 = r5
            I.a r6 = (I.a) r6
            I.d r0 = r6.f1747d
            int r0 = r0.f1755f
            r1 = 0
        L69:
            if (r1 >= r0) goto L7a
            java.lang.Object r3 = r6.get(r1)
            q0.J r3 = (q0.J) r3
            q0.K r3 = r3.f6160H
            r3.f6180b = r2
            int r1 = r1 + 1
            goto L69
        L78:
            s1.t r5 = s1.t.f7169d
        L7a:
            return r5
        L7b:
            java.lang.IllegalArgumentException r5 = new java.lang.IllegalArgumentException
            java.lang.String r6 = "Error: currentPostLookaheadIndex cannot be greater than the size of thepostLookaheadComposedSlotIds list."
            r5.<init>(r6)
            throw r5
    }
}
