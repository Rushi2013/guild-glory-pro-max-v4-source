package A;
/* renamed from: A.h  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0011h extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function0 f148e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f149f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ A.Z f150g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ Z.C0211l f151h;

    public C0011h(kotlin.jvm.functions.Function0 r1, boolean r2, A.Z r3, Z.C0211l r4) {
            r0 = this;
            r0.f148e = r1
            r0.f149f = r2
            r0.f150g = r3
            r0.f151h = r4
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r11) {
            r10 = this;
            q0.F r11 = (q0.C0745F) r11
            r11.a()
            kotlin.jvm.functions.Function0 r0 = r10.f148e
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L14
            goto L57
        L14:
            boolean r0 = r10.f149f
            Z.l r1 = r10.f151h
            A.Z r2 = r10.f150g
            if (r0 == 0) goto L54
            b0.b r0 = r11.f6130d
            long r3 = r0.v()
            F0.n r0 = r0.f3754e
            long r5 = r0.p()
            Z.p r7 = r0.h()
            r7.h()
            java.lang.Object r7 = r0.f1269b     // Catch: java.lang.Throwable -> L48
            A.Z r7 = (A.Z) r7     // Catch: java.lang.Throwable -> L48
            r8 = -1082130432(0xffffffffbf800000, float:-1.0)
            r9 = 1065353216(0x3f800000, float:1.0)
            r7.z(r8, r9, r3)     // Catch: java.lang.Throwable -> L48
            b0.InterfaceC0275d.y(r11, r2, r1)     // Catch: java.lang.Throwable -> L48
            Z.p r11 = r0.h()
            r11.b()
            r0.A(r5)
            goto L57
        L48:
            r11 = move-exception
            Z.p r1 = r0.h()
            r1.b()
            r0.A(r5)
            throw r11
        L54:
            b0.InterfaceC0275d.y(r11, r2, r1)
        L57:
            r1.m r11 = r1.C0871m.f7018a
            return r11
    }
}
