package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class V extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ boolean f606e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ m.L f607f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ G.InterfaceC0088c0 f608g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ m.d0 f609h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ m.d0 f610i;

    public V(boolean r1, m.L r2, G.InterfaceC0088c0 r3, m.d0 r4, m.d0 r5) {
            r0 = this;
            r0.f606e = r1
            r0.f607f = r2
            r0.f608g = r3
            r0.f609h = r4
            r0.f610i = r5
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r7) {
            r6 = this;
            Z.L r7 = (Z.L) r7
            m.L r0 = r6.f607f
            r1 = 1061997773(0x3f4ccccd, float:0.8)
            m.d0 r2 = r6.f609h
            r3 = 1065353216(0x3f800000, float:1.0)
            G.j0 r0 = r0.f4680c
            boolean r4 = r6.f606e
            if (r4 != 0) goto L1e
            G.j0 r5 = r2.f4796k
            java.lang.Object r5 = r5.getValue()
            java.lang.Number r5 = (java.lang.Number) r5
            float r5 = r5.floatValue()
            goto L2d
        L1e:
            java.lang.Object r5 = r0.getValue()
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            if (r5 == 0) goto L2c
            r5 = r3
            goto L2d
        L2c:
            r5 = r1
        L2d:
            r7.e(r5)
            if (r4 != 0) goto L3f
            G.j0 r1 = r2.f4796k
            java.lang.Object r1 = r1.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            goto L4c
        L3f:
            java.lang.Object r2 = r0.getValue()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 == 0) goto L4c
            r1 = r3
        L4c:
            r7.f(r1)
            if (r4 != 0) goto L60
            m.d0 r0 = r6.f610i
            G.j0 r0 = r0.f4796k
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r3 = r0.floatValue()
            goto L6e
        L60:
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L6d
            goto L6e
        L6d:
            r3 = 0
        L6e:
            r7.a(r3)
            G.c0 r0 = r6.f608g
            java.lang.Object r0 = r0.getValue()
            Z.T r0 = (Z.T) r0
            long r0 = r0.f3254a
            r7.m(r0)
            r1.m r7 = r1.C0871m.f7018a
            return r7
    }
}
