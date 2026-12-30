package p;
/* renamed from: p.g0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0646g0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5760h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ p.C0656l0 f5761i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ long f5762j;

    public C0646g0(p.C0656l0 r1, long r2, v1.d r4) {
            r0 = this;
            r0.f5761i = r1
            r0.f5762j = r2
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            p.g0 r4 = new p.g0
            p.l0 r0 = r3.f5761i
            long r1 = r3.f5762j
            r4.<init>(r0, r1, r5)
            return r4
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r8) {
            r7 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r7.f5760h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r8)
            goto L2f
        Ld:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L15:
            Y.d.o0(r8)
            p.l0 r8 = r7.f5761i
            p.u0 r8 = r8.f5808F
            n.V r1 = n.V.f4987e
            p.f0 r3 = new p.f0
            long r4 = r7.f5762j
            r6 = 0
            r3.<init>(r4, r6)
            r7.f5760h = r2
            java.lang.Object r8 = r8.e(r1, r3, r7)
            if (r8 != r0) goto L2f
            return r0
        L2f:
            r1.m r8 = r1.C0871m.f7018a
            return r8
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.g0 r1 = (p.C0646g0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
