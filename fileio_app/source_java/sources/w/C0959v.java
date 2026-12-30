package w;
/* renamed from: w.v  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0959v extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ w.Q f7698e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ X.p f7699f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ boolean f7700g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ boolean f7701h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ A.b0 f7702i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ D.N f7703j;

    public C0959v(w.Q r1, X.p r2, boolean r3, boolean r4, A.b0 r5, D.N r6) {
            r0 = this;
            r0.f7698e = r1
            r0.f7699f = r2
            r0.f7700g = r3
            r0.f7701h = r4
            r0.f7702i = r5
            r0.f7703j = r6
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r6) {
            r5 = this;
            Y.c r6 = (Y.c) r6
            long r0 = r6.f3093a
            w.Q r6 = r5.f7698e
            boolean r2 = r6.b()
            if (r2 != 0) goto L14
            X.i r2 = X.i.f3056i
            X.p r3 = r5.f7699f
            r3.a(r2)
            goto L21
        L14:
            boolean r2 = r5.f7700g
            if (r2 != 0) goto L21
            r0.S0 r2 = r6.f7406c
            if (r2 == 0) goto L21
            r0.n0 r2 = (r0.C0835n0) r2
            r2.b()
        L21:
            boolean r2 = r6.b()
            if (r2 == 0) goto L76
            boolean r2 = r5.f7701h
            if (r2 == 0) goto L76
            w.G r2 = r6.a()
            w.G r3 = w.EnumC0936G.f7375e
            if (r2 == r3) goto L6c
            w.p0 r2 = r6.d()
            if (r2 == 0) goto L76
            r3 = 1
            int r0 = r2.b(r0, r3)
            D.N r1 = r5.f7703j
            r1.b(r0)
            y.s r1 = r6.f7407d
            java.lang.Object r1 = r1.f7949e
            F0.y r1 = (F0.y) r1
            long r2 = Y.f.e(r0, r0)
            r0 = 5
            r4 = 0
            F0.y r0 = F0.y.a(r1, r4, r2, r0)
            w.r r1 = r6.f7423t
            r1.invoke(r0)
            w.Y r0 = r6.f7404a
            z0.f r0 = r0.f7468a
            java.lang.String r0 = r0.f8132a
            int r0 = r0.length()
            if (r0 <= 0) goto L76
            w.G r0 = w.EnumC0936G.f7376f
            G.j0 r6 = r6.f7414k
            r6.setValue(r0)
            goto L76
        L6c:
            Y.c r6 = new Y.c
            r6.<init>(r0)
            A.b0 r0 = r5.f7702i
            r0.e(r6)
        L76:
            r1.m r6 = r1.C0871m.f7018a
            return r6
    }
}
