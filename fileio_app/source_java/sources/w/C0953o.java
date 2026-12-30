package w;
/* renamed from: w.o  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0953o extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ A.b0 f7609e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ w.Q f7610f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ boolean f7611g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ boolean f7612h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function1 f7613i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ F0.y f7614j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ D.N f7615k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ L0.b f7616l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ int f7617m;

    public C0953o(A.b0 r1, w.Q r2, boolean r3, boolean r4, kotlin.jvm.functions.Function1 r5, F0.y r6, D.N r7, L0.b r8, int r9) {
            r0 = this;
            r0.f7609e = r1
            r0.f7610f = r2
            r0.f7611g = r3
            r0.f7612h = r4
            r0.f7613i = r5
            r0.f7614j = r6
            r0.f7615k = r7
            r0.f7616l = r8
            r0.f7617m = r9
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r9, java.lang.Object r10) {
            r8 = this;
            G.p r9 = (G.C0113p) r9
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            r10 = r10 & 3
            r0 = 2
            if (r10 != r0) goto L19
            boolean r10 = r9.B()
            if (r10 != 0) goto L14
            goto L19
        L14:
            r9.P()
            goto Lc2
        L19:
            w.n r10 = new w.n
            F0.y r3 = r8.f7614j
            D.N r4 = r8.f7615k
            w.Q r7 = r8.f7610f
            L0.b r5 = r8.f7616l
            int r6 = r8.f7617m
            kotlin.jvm.functions.Function1 r2 = r8.f7613i
            r0 = r10
            r1 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            S.n r0 = S.n.f2860a
            int r1 = r9.f1510P
            G.n0 r2 = r9.m()
            S.q r0 = S.a.d(r9, r0)
            q0.i r3 = q0.InterfaceC0758j.f6322c
            r3.getClass()
            q0.n r3 = q0.C0757i.f6317b
            r9.Y()
            boolean r4 = r9.f1509O
            if (r4 == 0) goto L4a
            r9.l(r3)
            goto L4d
        L4a:
            r9.h0()
        L4d:
            q0.h r3 = q0.C0757i.f6320e
            G.C0089d.Q(r9, r10, r3)
            q0.h r10 = q0.C0757i.f6319d
            G.C0089d.Q(r9, r2, r10)
            q0.h r10 = q0.C0757i.f6321f
            boolean r2 = r9.f1509O
            if (r2 != 0) goto L6b
            java.lang.Object r2 = r9.K()
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            boolean r2 = D1.i.a(r2, r3)
            if (r2 != 0) goto L6e
        L6b:
            A.AbstractC0016m.k(r1, r9, r1, r10)
        L6e:
            q0.h r10 = q0.C0757i.f6318c
            G.C0089d.Q(r9, r0, r10)
            r10 = 1
            r9.p(r10)
            w.G r0 = r7.a()
            w.G r1 = w.EnumC0936G.f7374d
            boolean r2 = r8.f7611g
            r3 = 0
            if (r0 == r1) goto L98
            o0.p r0 = r7.c()
            if (r0 == 0) goto L98
            o0.p r0 = r7.c()
            D1.i.b(r0)
            boolean r0 = r0.r()
            if (r0 == 0) goto L98
            if (r2 == 0) goto L98
            goto L99
        L98:
            r10 = r3
        L99:
            A.b0 r0 = r8.f7609e
            w.N.f(r0, r10, r9, r3)
            w.G r10 = r7.a()
            w.G r1 = w.EnumC0936G.f7376f
            if (r10 != r1) goto Lb9
            boolean r10 = r8.f7612h
            if (r10 != 0) goto Lb9
            if (r2 == 0) goto Lb9
            r10 = -2032274(0xffffffffffe0fd6e, float:NaN)
            r9.U(r10)
            w.N.e(r0, r9, r3)
            r9.p(r3)
            goto Lc2
        Lb9:
            r10 = -1955394(0xffffffffffe229be, float:NaN)
            r9.U(r10)
            r9.p(r3)
        Lc2:
            r1.m r9 = r1.C0871m.f7018a
            return r9
    }
}
