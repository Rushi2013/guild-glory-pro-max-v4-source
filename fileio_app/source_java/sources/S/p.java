package S;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class p implements q0.InterfaceC0760l {

    /* renamed from: d  reason: collision with root package name */
    public S.p f2861d;

    /* renamed from: e  reason: collision with root package name */
    public R1.d f2862e;

    /* renamed from: f  reason: collision with root package name */
    public int f2863f;

    /* renamed from: g  reason: collision with root package name */
    public int f2864g;

    /* renamed from: h  reason: collision with root package name */
    public S.p f2865h;

    /* renamed from: i  reason: collision with root package name */
    public S.p f2866i;

    /* renamed from: j  reason: collision with root package name */
    public q0.c0 f2867j;

    /* renamed from: k  reason: collision with root package name */
    public q0.Z f2868k;

    /* renamed from: l  reason: collision with root package name */
    public boolean f2869l;

    /* renamed from: m  reason: collision with root package name */
    public boolean f2870m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f2871n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f2872o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f2873p;

    public p() {
            r1 = this;
            r1.<init>()
            r1.f2861d = r1
            r0 = -1
            r1.f2864g = r0
            return
    }

    public final M1.InterfaceC0156w k0() {
            r3 = this;
            R1.d r0 = r3.f2862e
            if (r0 != 0) goto L2f
            q0.f0 r0 = q0.AbstractC0754f.u(r3)
            r0.w r0 = (r0.C0851w) r0
            v1.i r0 = r0.getCoroutineContext()
            q0.f0 r1 = q0.AbstractC0754f.u(r3)
            r0.w r1 = (r0.C0851w) r1
            v1.i r1 = r1.getCoroutineContext()
            M1.t r2 = M1.C0153t.f2034e
            v1.g r1 = r1.j(r2)
            M1.U r1 = (M1.U) r1
            M1.X r2 = new M1.X
            r2.<init>(r1)
            v1.i r0 = r0.o(r2)
            R1.d r0 = M1.AbstractC0157x.a(r0)
            r3.f2862e = r0
        L2f:
            return r0
    }

    public boolean l0() {
            r1 = this;
            boolean r0 = r1 instanceof n.C0479A
            r0 = r0 ^ 1
            return r0
    }

    public void m0() {
            r2 = this;
            boolean r0 = r2.f2873p
            r1 = 0
            if (r0 != 0) goto L15
            q0.Z r0 = r2.f2868k
            if (r0 == 0) goto Lf
            r0 = 1
            r2.f2873p = r0
            r2.f2871n = r0
            return
        Lf:
            java.lang.String r0 = "attach invoked on a node without a coordinator"
            Y.h.I(r0)
            throw r1
        L15:
            java.lang.String r0 = "node attached multiple times"
            Y.h.I(r0)
            throw r1
    }

    public void n0() {
            r5 = this;
            boolean r0 = r5.f2873p
            r1 = 0
            if (r0 == 0) goto L2e
            boolean r0 = r5.f2871n
            if (r0 != 0) goto L28
            boolean r0 = r5.f2872o
            if (r0 != 0) goto L22
            r0 = 0
            r5.f2873p = r0
            R1.d r0 = r5.f2862e
            if (r0 == 0) goto L21
            G.V r2 = new G.V
            java.lang.String r3 = "The Modifier.Node was detached"
            r4 = 2
            r2.<init>(r3, r4)
            M1.AbstractC0157x.b(r0, r2)
            r5.f2862e = r1
        L21:
            return
        L22:
            java.lang.String r0 = "Must run runDetachLifecycle() before markAsDetached()"
            Y.h.I(r0)
            throw r1
        L28:
            java.lang.String r0 = "Must run runAttachLifecycle() before markAsDetached()"
            Y.h.I(r0)
            throw r1
        L2e:
            java.lang.String r0 = "Cannot detach a node that is not attached"
            Y.h.I(r0)
            throw r1
    }

    public void o0() {
            r0 = this;
            return
    }

    public void p0() {
            r0 = this;
            return
    }

    public void q0() {
            r0 = this;
            return
    }

    public void r0() {
            r1 = this;
            boolean r0 = r1.f2873p
            if (r0 == 0) goto L8
            r1.q0()
            return
        L8:
            java.lang.String r0 = "reset() called on an unattached node"
            Y.h.I(r0)
            r0 = 0
            throw r0
    }

    public void s0() {
            r2 = this;
            boolean r0 = r2.f2873p
            r1 = 0
            if (r0 == 0) goto L19
            boolean r0 = r2.f2871n
            if (r0 == 0) goto L13
            r0 = 0
            r2.f2871n = r0
            r2.o0()
            r0 = 1
            r2.f2872o = r0
            return
        L13:
            java.lang.String r0 = "Must run runAttachLifecycle() only once after markAsAttached()"
            Y.h.I(r0)
            throw r1
        L19:
            java.lang.String r0 = "Must run markAsAttached() prior to runAttachLifecycle"
            Y.h.I(r0)
            throw r1
    }

    public void t0() {
            r2 = this;
            boolean r0 = r2.f2873p
            r1 = 0
            if (r0 == 0) goto L20
            q0.Z r0 = r2.f2868k
            if (r0 == 0) goto L1a
            boolean r0 = r2.f2872o
            if (r0 == 0) goto L14
            r0 = 0
            r2.f2872o = r0
            r2.p0()
            return
        L14:
            java.lang.String r0 = "Must run runDetachLifecycle() once after runAttachLifecycle() and before markAsDetached()"
            Y.h.I(r0)
            throw r1
        L1a:
            java.lang.String r0 = "detach invoked on a node without a coordinator"
            Y.h.I(r0)
            throw r1
        L20:
            java.lang.String r0 = "node detached multiple times"
            Y.h.I(r0)
            throw r1
    }

    public void u0(S.p r1) {
            r0 = this;
            r0.f2861d = r1
            return
    }

    public void v0(q0.Z r1) {
            r0 = this;
            r0.f2868k = r1
            return
    }
}
