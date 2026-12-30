package p;
/* renamed from: p.k0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0654k0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5795h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ long f5796i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ p.C0656l0 f5797j;

    public C0654k0(p.C0656l0 r1, v1.d r2) {
            r0 = this;
            r0.f5797j = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            p.k0 r0 = new p.k0
            p.l0 r1 = r2.f5797j
            r0.<init>(r1, r4)
            Y.c r3 = (Y.c) r3
            long r3 = r3.f3093a
            r0.f5796i = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r6) {
            r5 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r5.f5795h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r6)
            goto L27
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L15:
            Y.d.o0(r6)
            long r3 = r5.f5796i
            p.l0 r6 = r5.f5797j
            p.u0 r6 = r6.f5808F
            r5.f5795h = r2
            java.lang.Object r6 = androidx.compose.foundation.gestures.a.a(r6, r3, r5)
            if (r6 != r0) goto L27
            return r0
        L27:
            return r6
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5) {
            r3 = this;
            Y.c r4 = (Y.c) r4
            long r0 = r4.f3093a
            v1.d r5 = (v1.d) r5
            p.k0 r4 = new p.k0
            p.l0 r2 = r3.f5797j
            r4.<init>(r2, r5)
            r4.f5796i = r0
            r1.m r5 = r1.C0871m.f7018a
            java.lang.Object r4 = r4.d(r5)
            return r4
    }
}
