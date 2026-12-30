package p;
/* renamed from: p.j0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0652j0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5781h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ p.C0656l0 f5782i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ float f5783j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ float f5784k;

    public C0652j0(p.C0656l0 r1, float r2, float r3, v1.d r4) {
            r0 = this;
            r0.f5782i = r1
            r0.f5783j = r2
            r0.f5784k = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            p.j0 r4 = new p.j0
            float r0 = r3.f5783j
            float r1 = r3.f5784k
            p.l0 r2 = r3.f5782i
            r4.<init>(r2, r0, r1, r5)
            return r4
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r6) {
            r5 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r5.f5781h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r6)
            goto L2d
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L15:
            Y.d.o0(r6)
            p.l0 r6 = r5.f5782i
            p.u0 r6 = r6.f5808F
            float r1 = r5.f5783j
            float r3 = r5.f5784k
            long r3 = Y.d.z(r1, r3)
            r5.f5781h = r2
            java.lang.Object r6 = androidx.compose.foundation.gestures.a.a(r6, r3, r5)
            if (r6 != r0) goto L2d
            return r0
        L2d:
            r1.m r6 = r1.C0871m.f7018a
            return r6
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.j0 r1 = (p.C0652j0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
