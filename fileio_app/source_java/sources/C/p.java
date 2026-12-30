package C;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class p {

    /* renamed from: a  reason: collision with root package name */
    public Y.c f388a;

    /* renamed from: b  reason: collision with root package name */
    public final float f389b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f390c;

    /* renamed from: d  reason: collision with root package name */
    public java.lang.Float f391d;

    /* renamed from: e  reason: collision with root package name */
    public Y.c f392e;

    /* renamed from: f  reason: collision with root package name */
    public final m.C0454d f393f;

    /* renamed from: g  reason: collision with root package name */
    public final m.C0454d f394g;

    /* renamed from: h  reason: collision with root package name */
    public final m.C0454d f395h;

    /* renamed from: i  reason: collision with root package name */
    public final M1.C0145k f396i;

    /* renamed from: j  reason: collision with root package name */
    public final G.C0102j0 f397j;

    /* renamed from: k  reason: collision with root package name */
    public final G.C0102j0 f398k;

    public p(Y.c r1, float r2, boolean r3) {
            r0 = this;
            r0.<init>()
            r0.f388a = r1
            r0.f389b = r2
            r0.f390c = r3
            m.d r1 = m.AbstractC0455e.a()
            r0.f393f = r1
            m.d r1 = m.AbstractC0455e.a()
            r0.f394g = r1
            m.d r1 = m.AbstractC0455e.a()
            r0.f395h = r1
            M1.k r1 = new M1.k
            r2 = 1
            r1.<init>(r2)
            r2 = 0
            r1.T(r2)
            r0.f396i = r1
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            G.W r2 = G.W.f1429i
            G.j0 r3 = G.C0089d.J(r1, r2)
            r0.f397j = r3
            G.j0 r1 = G.C0089d.J(r1, r2)
            r0.f398k = r1
            return
    }

    public final java.lang.Object a(x1.c r11) {
            r10 = this;
            boolean r0 = r11 instanceof C.i
            if (r0 == 0) goto L13
            r0 = r11
            C.i r0 = (C.i) r0
            int r1 = r0.f375j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f375j = r1
            goto L18
        L13:
            C.i r0 = new C.i
            r0.<init>(r10, r11)
        L18:
            java.lang.Object r11 = r0.f373h
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f375j
            r1.m r3 = r1.C0871m.f7018a
            r4 = 3
            r5 = 2
            r6 = 0
            r7 = 1
            if (r2 == 0) goto L46
            if (r2 == r7) goto L40
            if (r2 == r5) goto L39
            if (r2 != r4) goto L31
            Y.d.o0(r11)
            goto Lc5
        L31:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L39:
            C.p r2 = r0.f372g
            Y.d.o0(r11)
            goto Lae
        L40:
            C.p r2 = r0.f372g
            Y.d.o0(r11)
            goto L5e
        L46:
            Y.d.o0(r11)
            r0.f372g = r10
            r0.f375j = r7
            C.m r11 = new C.m
            r11.<init>(r10, r6)
            java.lang.Object r11 = M1.AbstractC0157x.d(r11, r0)
            if (r11 != r1) goto L59
            goto L5a
        L59:
            r11 = r3
        L5a:
            if (r11 != r1) goto L5d
            return r1
        L5d:
            r2 = r10
        L5e:
            G.j0 r11 = r2.f397j
            java.lang.Boolean r8 = java.lang.Boolean.TRUE
            r11.setValue(r8)
            r0.f372g = r2
            r0.f375j = r5
        L69:
            M1.k r11 = r2.f396i
            java.lang.Object r5 = r11.Q()
            boolean r8 = r5 instanceof M1.P
            if (r8 != 0) goto L81
            boolean r11 = r5 instanceof M1.C0147m
            if (r11 != 0) goto L7c
            java.lang.Object r11 = M1.AbstractC0157x.u(r5)
            goto Lab
        L7c:
            M1.m r5 = (M1.C0147m) r5
            java.lang.Throwable r11 = r5.f2019a
            throw r11
        L81:
            int r5 = r11.b0(r5)
            if (r5 < 0) goto L69
            M1.Z r5 = new M1.Z
            v1.d r8 = Y.h.w(r0)
            r5.<init>(r8, r11)
            r5.q()
            M1.T r8 = new M1.T
            r9 = 1
            r8.<init>(r9, r5)
            r9 = 0
            M1.E r11 = r11.c(r9, r7, r8)
            M1.F r7 = new M1.F
            r8 = 0
            r7.<init>(r8, r11)
            r5.t(r7)
            java.lang.Object r11 = r5.p()
        Lab:
            if (r11 != r1) goto Lae
            return r1
        Lae:
            r0.f372g = r6
            r0.f375j = r4
            r2.getClass()
            C.o r11 = new C.o
            r11.<init>(r2, r6)
            java.lang.Object r11 = M1.AbstractC0157x.d(r11, r0)
            if (r11 != r1) goto Lc1
            goto Lc2
        Lc1:
            r11 = r3
        Lc2:
            if (r11 != r1) goto Lc5
            return r1
        Lc5:
            return r3
    }
}
