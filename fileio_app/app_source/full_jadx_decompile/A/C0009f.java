package A;
/* renamed from: A.f  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0009f extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ A.InterfaceC0018o f134e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ boolean f135f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ boolean f136g;

    public C0009f(A.InterfaceC0018o r1, boolean r2, boolean r3) {
            r0 = this;
            r0.f134e = r1
            r0.f135f = r2
            r0.f136g = r3
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r9) {
            r8 = this;
            x0.i r9 = (x0.i) r9
            A.o r0 = r8.f134e
            long r3 = r0.a()
            x0.s r0 = A.G.f26c
            A.F r7 = new A.F
            boolean r1 = r8.f135f
            if (r1 == 0) goto L14
            w.F r1 = w.EnumC0935F.f7371e
        L12:
            r2 = r1
            goto L17
        L14:
            w.F r1 = w.EnumC0935F.f7372f
            goto L12
        L17:
            boolean r1 = r8.f136g
            if (r1 == 0) goto L1e
            r1 = 1
        L1c:
            r5 = r1
            goto L20
        L1e:
            r1 = 3
            goto L1c
        L20:
            boolean r6 = Y.d.b0(r3)
            r1 = r7
            r1.<init>(r2, r3, r5, r6)
            r9.c(r0, r7)
            r1.m r9 = r1.C0871m.f7018a
            return r9
    }
}
