package p;
/* renamed from: p.n  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0659n extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5824h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5825i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ p.C0665q f5826j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function2 f5827k;

    public C0659n(p.C0665q r1, kotlin.jvm.functions.Function2 r2, v1.d r3) {
            r0 = this;
            r0.f5826j = r1
            r0.f5827k = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            p.n r0 = new p.n
            p.q r1 = r3.f5826j
            kotlin.jvm.functions.Function2 r2 = r3.f5827k
            r0.<init>(r1, r2, r5)
            r0.f5825i = r4
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r6) {
            r5 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r5.f5824h
            r2 = 1
            p.q r3 = r5.f5826j
            if (r1 == 0) goto L19
            if (r1 != r2) goto L11
            Y.d.o0(r6)     // Catch: java.lang.Throwable -> Lf
            goto L32
        Lf:
            r6 = move-exception
            goto L3c
        L11:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L19:
            Y.d.o0(r6)
            java.lang.Object r6 = r5.f5825i
            p.U r6 = (p.U) r6
            G.j0 r1 = r3.f5844d
            java.lang.Boolean r4 = java.lang.Boolean.TRUE
            r1.setValue(r4)
            kotlin.jvm.functions.Function2 r1 = r5.f5827k     // Catch: java.lang.Throwable -> Lf
            r5.f5824h = r2     // Catch: java.lang.Throwable -> Lf
            java.lang.Object r6 = r1.invoke(r6, r5)     // Catch: java.lang.Throwable -> Lf
            if (r6 != r0) goto L32
            return r0
        L32:
            G.j0 r6 = r3.f5844d
            java.lang.Boolean r0 = java.lang.Boolean.FALSE
            r6.setValue(r0)
            r1.m r6 = r1.C0871m.f7018a
            return r6
        L3c:
            G.j0 r0 = r3.f5844d
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            r0.setValue(r1)
            throw r6
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            p.U r1 = (p.U) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.n r1 = (p.C0659n) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
