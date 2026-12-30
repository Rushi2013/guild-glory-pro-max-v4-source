package C;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class y extends S.p implements q0.InterfaceC0759k, q0.InterfaceC0763o, q0.InterfaceC0769v {

    /* renamed from: q  reason: collision with root package name */
    public final q.C0735i f420q;

    /* renamed from: r  reason: collision with root package name */
    public final boolean f421r;

    /* renamed from: s  reason: collision with root package name */
    public final float f422s;

    /* renamed from: t  reason: collision with root package name */
    public final A.Z f423t;

    /* renamed from: u  reason: collision with root package name */
    public final D.J f424u;

    /* renamed from: v  reason: collision with root package name */
    public C.F f425v;

    /* renamed from: w  reason: collision with root package name */
    public float f426w;

    /* renamed from: x  reason: collision with root package name */
    public long f427x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f428y;

    /* renamed from: z  reason: collision with root package name */
    public final j.x f429z;

    public y(q.C0735i r1, boolean r2, float r3, A.Z r4, D.J r5) {
            r0 = this;
            r0.<init>()
            r0.f420q = r1
            r0.f421r = r2
            r0.f422s = r3
            r0.f423t = r4
            r0.f424u = r5
            r1 = 0
            r0.f427x = r1
            j.x r1 = new j.x
            r1.<init>()
            r0.f429z = r1
            return
    }

    @Override // q0.InterfaceC0763o
    public final void e(q0.C0745F r5) {
            r4 = this;
            r5.a()
            C.F r0 = r4.f425v
            if (r0 == 0) goto L12
            float r1 = r4.f426w
            A.Z r2 = r4.f423t
            long r2 = r2.u()
            r0.a(r5, r1, r2)
        L12:
            r4.x0(r5)
            return
    }

    @Override // S.p
    public final boolean l0() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // S.p
    public final void o0() {
            r5 = this;
            M1.w r0 = r5.k0()
            C.x r1 = new C.x
            r2 = 0
            r1.<init>(r5, r2)
            r3 = 3
            r4 = 0
            M1.AbstractC0157x.p(r0, r2, r4, r1, r3)
            return
    }

    public abstract void w0(q.C0737k r1, long r2, float r4);

    public abstract void x0(q0.C0745F r1);

    public final void y0(q.InterfaceC0739m r4) {
            r3 = this;
            boolean r0 = r4 instanceof q.C0737k
            if (r0 == 0) goto Le
            q.k r4 = (q.C0737k) r4
            long r0 = r3.f427x
            float r2 = r3.f426w
            r3.w0(r4, r0, r2)
            goto L25
        Le:
            boolean r0 = r4 instanceof q.C0738l
            if (r0 == 0) goto L1a
            q.l r4 = (q.C0738l) r4
            q.k r4 = r4.f6085a
            r3.z0(r4)
            goto L25
        L1a:
            boolean r0 = r4 instanceof q.C0736j
            if (r0 == 0) goto L25
            q.j r4 = (q.C0736j) r4
            q.k r4 = r4.f6083a
            r3.z0(r4)
        L25:
            return
    }

    @Override // q0.InterfaceC0769v
    public final void z(long r5) {
            r4 = this;
            r0 = 1
            r4.f428y = r0
            q0.D r0 = q0.AbstractC0754f.t(r4)
            L0.b r0 = r0.f6115t
            long r5 = i0.c.I(r5)
            r4.f427x = r5
            float r5 = r4.f422s
            boolean r6 = java.lang.Float.isNaN(r5)
            if (r6 == 0) goto L20
            boolean r5 = r4.f421r
            long r1 = r4.f427x
            float r5 = C.q.a(r0, r5, r1)
            goto L24
        L20:
            float r5 = r0.H(r5)
        L24:
            r4.f426w = r5
            j.x r5 = r4.f429z
            java.lang.Object[] r6 = r5.f4329a
            int r0 = r5.f4330b
            r1 = 0
            r2 = r1
        L2e:
            if (r2 >= r0) goto L3a
            r3 = r6[r2]
            q.m r3 = (q.InterfaceC0739m) r3
            r4.y0(r3)
            int r2 = r2 + 1
            goto L2e
        L3a:
            java.lang.Object[] r6 = r5.f4329a
            int r0 = r5.f4330b
            s1.k.x0(r6, r1, r0)
            r5.f4330b = r1
            return
    }

    public abstract void z0(q.C0737k r1);
}
