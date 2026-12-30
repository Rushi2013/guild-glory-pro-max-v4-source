package p;
/* renamed from: p.d0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0640d0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5745h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5746i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ p.C0627J f5747j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ p.C0673u0 f5748k;

    public C0640d0(p.C0627J r1, p.C0673u0 r2, v1.d r3) {
            r0 = this;
            r0.f5747j = r1
            r0.f5748k = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            p.d0 r0 = new p.d0
            p.J r1 = r3.f5747j
            p.u0 r2 = r3.f5748k
            r0.<init>(r1, r2, r5)
            r0.f5746i = r4
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r6) {
            r5 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r5.f5745h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r6)
            goto L30
        Ld:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L15:
            Y.d.o0(r6)
            java.lang.Object r6 = r5.f5746i
            p.r0 r6 = (p.C0667r0) r6
            A.y r1 = new A.y
            p.u0 r3 = r5.f5748k
            r4 = 23
            r1.<init>(r6, r4, r3)
            r5.f5745h = r2
            p.J r6 = r5.f5747j
            java.lang.Object r6 = r6.invoke(r1, r5)
            if (r6 != r0) goto L30
            return r0
        L30:
            r1.m r6 = r1.C0871m.f7018a
            return r6
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            p.r0 r1 = (p.C0667r0) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.d0 r1 = (p.C0640d0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
