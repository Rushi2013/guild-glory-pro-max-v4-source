package u;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class h extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f7325h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ u.i f7326i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ q0.Z f7327j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ D1.j f7328k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ n.C0495o f7329l;

    public h(u.i r1, q0.Z r2, kotlin.jvm.functions.Function0 r3, n.C0495o r4, v1.d r5) {
            r0 = this;
            r0.f7326i = r1
            r0.f7327j = r2
            D1.j r3 = (D1.j) r3
            r0.f7328k = r3
            r0.f7329l = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r8, v1.d r9) {
            r7 = this;
            u.h r6 = new u.h
            D1.j r3 = r7.f7328k
            n.o r4 = r7.f7329l
            q0.Z r2 = r7.f7327j
            u.i r1 = r7.f7326i
            r0 = r6
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r6.f7325h = r8
            return r6
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r7) {
            r6 = this;
            Y.d.o0(r7)
            java.lang.Object r7 = r6.f7325h
            M1.w r7 = (M1.InterfaceC0156w) r7
            u.f r0 = new u.f
            q0.Z r1 = r6.f7327j
            D1.j r2 = r6.f7328k
            u.i r3 = r6.f7326i
            r4 = 0
            r0.<init>(r3, r1, r2, r4)
            r1 = 0
            r2 = 3
            M1.AbstractC0157x.p(r7, r4, r1, r0, r2)
            u.g r0 = new u.g
            n.o r5 = r6.f7329l
            r0.<init>(r3, r5, r4)
            M1.k0 r7 = M1.AbstractC0157x.p(r7, r4, r1, r0, r2)
            return r7
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            u.h r1 = (u.h) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
