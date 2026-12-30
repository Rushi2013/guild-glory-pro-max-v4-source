package w;
/* renamed from: w.B  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0931B extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f7360h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ k0.C0392C f7361i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ w.Z f7362j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ A.b0 f7363k;

    public C0931B(k0.C0392C r1, w.Z r2, A.b0 r3, v1.d r4) {
            r0 = this;
            r0.f7361i = r1
            r0.f7362j = r2
            r0.f7363k = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r5, v1.d r6) {
            r4 = this;
            w.B r0 = new w.B
            w.Z r1 = r4.f7362j
            A.b0 r2 = r4.f7363k
            k0.C r3 = r4.f7361i
            r0.<init>(r3, r1, r2, r6)
            r0.f7360h = r5
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r7) {
            r6 = this;
            Y.d.o0(r7)
            java.lang.Object r7 = r6.f7360h
            M1.w r7 = (M1.InterfaceC0156w) r7
            w.z r0 = new w.z
            k0.C r1 = r6.f7361i
            w.Z r2 = r6.f7362j
            r3 = 0
            r0.<init>(r1, r2, r3)
            r2 = 4
            r4 = 1
            M1.AbstractC0157x.p(r7, r3, r2, r0, r4)
            w.A r0 = new w.A
            A.b0 r5 = r6.f7363k
            r0.<init>(r1, r5, r3)
            M1.AbstractC0157x.p(r7, r3, r2, r0, r4)
            r1.m r7 = r1.C0871m.f7018a
            return r7
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            w.B r1 = (w.C0931B) r1
            r1.m r2 = r1.C0871m.f7018a
            r1.d(r2)
            return r2
    }
}
