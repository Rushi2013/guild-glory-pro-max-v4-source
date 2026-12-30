package p;
/* renamed from: p.t0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0671t0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5863h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5864i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ p.C0673u0 f5865j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ x1.i f5866k;

    public C0671t0(p.C0673u0 r1, kotlin.jvm.functions.Function2 r2, v1.d r3) {
            r0 = this;
            r0.f5865j = r1
            x1.i r2 = (x1.i) r2
            r0.f5866k = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            p.t0 r0 = new p.t0
            x1.i r1 = r3.f5866k
            p.u0 r2 = r3.f5865j
            r0.<init>(r2, r1, r5)
            r0.f5864i = r4
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r4) {
            r3 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r3.f5863h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r4)
            goto L2d
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L15:
            Y.d.o0(r4)
            java.lang.Object r4 = r3.f5864i
            p.U r4 = (p.U) r4
            p.u0 r1 = r3.f5865j
            r1.f5875h = r4
            r3.f5863h = r2
            x1.i r4 = r3.f5866k
            p.r0 r1 = r1.f5876i
            java.lang.Object r4 = r4.invoke(r1, r3)
            if (r4 != r0) goto L2d
            return r0
        L2d:
            r1.m r4 = r1.C0871m.f7018a
            return r4
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            p.U r1 = (p.U) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.t0 r1 = (p.C0671t0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
