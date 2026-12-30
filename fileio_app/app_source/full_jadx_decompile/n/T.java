package n;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class T extends S.p implements q0.InterfaceC0764p, q0.InterfaceC0763o, q0.m0, q0.b0 {

    /* renamed from: A  reason: collision with root package name */
    public android.view.View f4968A;
    public L0.b B;

    /* renamed from: C  reason: collision with root package name */
    public n.d0 f4969C;

    /* renamed from: D  reason: collision with root package name */
    public final G.C0102j0 f4970D;

    /* renamed from: E  reason: collision with root package name */
    public G.F f4971E;

    /* renamed from: F  reason: collision with root package name */
    public long f4972F;

    /* renamed from: G  reason: collision with root package name */
    public L0.j f4973G;

    /* renamed from: H  reason: collision with root package name */
    public O1.b f4974H;

    /* renamed from: q  reason: collision with root package name */
    public A.h0 f4975q;

    /* renamed from: r  reason: collision with root package name */
    public kotlin.jvm.functions.Function1 f4976r;

    /* renamed from: s  reason: collision with root package name */
    public kotlin.jvm.functions.Function1 f4977s;

    /* renamed from: t  reason: collision with root package name */
    public float f4978t;

    /* renamed from: u  reason: collision with root package name */
    public boolean f4979u;

    /* renamed from: v  reason: collision with root package name */
    public long f4980v;

    /* renamed from: w  reason: collision with root package name */
    public float f4981w;

    /* renamed from: x  reason: collision with root package name */
    public float f4982x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f4983y;

    /* renamed from: z  reason: collision with root package name */
    public n.e0 f4984z;

    public T(A.h0 r1, kotlin.jvm.functions.Function1 r2, kotlin.jvm.functions.Function1 r3, float r4, boolean r5, long r6, float r8, float r9, boolean r10, n.e0 r11) {
            r0 = this;
            r0.<init>()
            r0.f4975q = r1
            r0.f4976r = r2
            r0.f4977s = r3
            r0.f4978t = r4
            r0.f4979u = r5
            r0.f4980v = r6
            r0.f4981w = r8
            r0.f4982x = r9
            r0.f4983y = r10
            r0.f4984z = r11
            G.W r1 = G.W.f1426f
            r2 = 0
            G.j0 r1 = G.C0089d.J(r2, r1)
            r0.f4970D = r1
            r1 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r0.f4972F = r1
            return
    }

    @Override // q0.m0
    public final void C(x0.i r4) {
            r3 = this;
            x0.s r0 = n.U.f4985a
            n.P r1 = new n.P
            r2 = 1
            r1.<init>(r3, r2)
            r4.c(r0, r1)
            return
    }

    @Override // q0.InterfaceC0764p
    public final void P(q0.Z r2) {
            r1 = this;
            G.j0 r0 = r1.f4970D
            r0.setValue(r2)
            return
    }

    @Override // q0.InterfaceC0763o
    public final void e(q0.C0745F r2) {
            r1 = this;
            r2.a()
            O1.b r2 = r1.f4974H
            if (r2 == 0) goto Lc
            r1.m r0 = r1.C0871m.f7018a
            r2.m(r0)
        Lc:
            return
    }

    @Override // q0.b0
    public final void g0() {
            r2 = this;
            n.P r0 = new n.P
            r1 = 2
            r0.<init>(r2, r1)
            q0.AbstractC0754f.q(r2, r0)
            return
    }

    @Override // S.p
    public final void o0() {
            r5 = this;
            r5.g0()
            r0 = 0
            r1 = 7
            O1.b r1 = O1.i.a(r0, r0, r1)
            r5.f4974H = r1
            M1.w r1 = r5.k0()
            n.S r2 = new n.S
            r3 = 0
            r2.<init>(r5, r3)
            r4 = 3
            M1.AbstractC0157x.p(r1, r3, r0, r2, r4)
            return
    }

    @Override // S.p
    public final void p0() {
            r1 = this;
            n.d0 r0 = r1.f4969C
            if (r0 == 0) goto L9
            n.f0 r0 = (n.f0) r0
            r0.b()
        L9:
            r0 = 0
            r1.f4969C = r0
            return
    }

    public final long w0() {
            r2 = this;
            G.F r0 = r2.f4971E
            if (r0 != 0) goto L10
            n.P r0 = new n.P
            r1 = 0
            r0.<init>(r2, r1)
            G.F r0 = G.C0089d.B(r0)
            r2.f4971E = r0
        L10:
            G.F r0 = r2.f4971E
            if (r0 == 0) goto L1d
            java.lang.Object r0 = r0.getValue()
            Y.c r0 = (Y.c) r0
            long r0 = r0.f3093a
            goto L22
        L1d:
            r0 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
        L22:
            return r0
    }

    public final void x0() {
            r11 = this;
            n.d0 r0 = r11.f4969C
            if (r0 == 0) goto L9
            n.f0 r0 = (n.f0) r0
            r0.b()
        L9:
            android.view.View r0 = r11.f4968A
            if (r0 != 0) goto L11
            android.view.View r0 = q0.AbstractC0754f.v(r11)
        L11:
            r2 = r0
            r11.f4968A = r2
            L0.b r0 = r11.B
            if (r0 != 0) goto L1e
            q0.D r0 = q0.AbstractC0754f.t(r11)
            L0.b r0 = r0.f6115t
        L1e:
            r9 = r0
            r11.B = r9
            n.e0 r1 = r11.f4984z
            boolean r3 = r11.f4979u
            long r4 = r11.f4980v
            float r6 = r11.f4981w
            float r7 = r11.f4982x
            boolean r8 = r11.f4983y
            float r10 = r11.f4978t
            n.d0 r0 = r1.a(r2, r3, r4, r6, r7, r8, r9, r10)
            r11.f4969C = r0
            r11.z0()
            return
    }

    public final void y0() {
            r12 = this;
            L0.b r0 = r12.B
            if (r0 != 0) goto Lc
            q0.D r0 = q0.AbstractC0754f.t(r12)
            L0.b r0 = r0.f6115t
            r12.B = r0
        Lc:
            A.h0 r1 = r12.f4975q
            java.lang.Object r1 = r1.invoke(r0)
            Y.c r1 = (Y.c) r1
            long r1 = r1.f3093a
            boolean r3 = Y.d.b0(r1)
            r4 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            if (r3 == 0) goto L71
            long r6 = r12.w0()
            boolean r3 = Y.d.b0(r6)
            if (r3 == 0) goto L71
            long r6 = r12.w0()
            long r1 = Y.c.h(r6, r1)
            r12.f4972F = r1
            kotlin.jvm.functions.Function1 r1 = r12.f4976r
            if (r1 == 0) goto L5a
            java.lang.Object r0 = r1.invoke(r0)
            Y.c r0 = (Y.c) r0
            long r0 = r0.f3093a
            Y.c r2 = new Y.c
            r2.<init>(r0)
            boolean r0 = Y.d.b0(r0)
            if (r0 == 0) goto L4d
            goto L4e
        L4d:
            r2 = 0
        L4e:
            if (r2 == 0) goto L5a
            long r0 = r12.w0()
            long r2 = r2.f3093a
            long r4 = Y.c.h(r0, r2)
        L5a:
            r9 = r4
            n.d0 r0 = r12.f4969C
            if (r0 != 0) goto L62
            r12.x0()
        L62:
            n.d0 r6 = r12.f4969C
            if (r6 == 0) goto L6d
            long r7 = r12.f4972F
            float r11 = r12.f4978t
            r6.a(r7, r9, r11)
        L6d:
            r12.z0()
            return
        L71:
            r12.f4972F = r4
            n.d0 r0 = r12.f4969C
            if (r0 == 0) goto L7c
            n.f0 r0 = (n.f0) r0
            r0.b()
        L7c:
            return
    }

    public final void z0() {
            r6 = this;
            n.d0 r0 = r6.f4969C
            if (r0 != 0) goto L5
            return
        L5:
            L0.b r1 = r6.B
            if (r1 != 0) goto La
            return
        La:
            n.f0 r0 = (n.f0) r0
            long r2 = r0.c()
            L0.j r4 = r6.f4973G
            if (r4 != 0) goto L15
            goto L1b
        L15:
            long r4 = r4.f1916a
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L3e
        L1b:
            kotlin.jvm.functions.Function1 r2 = r6.f4977s
            if (r2 == 0) goto L33
            long r3 = r0.c()
            long r3 = i0.c.I(r3)
            long r3 = r1.E(r3)
            L0.g r1 = new L0.g
            r1.<init>(r3)
            r2.invoke(r1)
        L33:
            long r0 = r0.c()
            L0.j r2 = new L0.j
            r2.<init>(r0)
            r6.f4973G = r2
        L3e:
            return
    }
}
