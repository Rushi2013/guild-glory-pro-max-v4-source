package p;
/* renamed from: p.e0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0642e0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5752h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ p.C0656l0 f5753i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ long f5754j;

    public C0642e0(p.C0656l0 r1, long r2, v1.d r4) {
            r0 = this;
            r0.f5753i = r1
            r0.f5754j = r2
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            p.e0 r4 = new p.e0
            p.l0 r0 = r3.f5753i
            long r1 = r3.f5754j
            r4.<init>(r0, r1, r5)
            return r4
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r9) {
            r8 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r8.f5752h
            r1.m r2 = r1.C0871m.f7018a
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            Y.d.o0(r9)
            goto L68
        Lf:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L17:
            Y.d.o0(r9)
            p.l0 r9 = r8.f5753i
            p.u0 r9 = r9.f5808F
            r8.f5752h = r3
            p.N r1 = r9.f5871d
            p.N r4 = p.EnumC0631N.f5647e
            r5 = 0
            long r6 = r8.f5754j
            if (r1 != r4) goto L2e
            long r3 = L0.o.a(r6, r5, r5, r3)
            goto L33
        L2e:
            r1 = 2
            long r3 = L0.o.a(r6, r5, r5, r1)
        L33:
            p.s0 r1 = new p.s0
            r5 = 0
            r1.<init>(r9, r5)
            n.c0 r5 = r9.f5869b
            if (r5 == 0) goto L56
            p.m0 r6 = r9.f5868a
            boolean r6 = r6.a()
            if (r6 != 0) goto L4d
            p.m0 r9 = r9.f5868a
            boolean r9 = r9.d()
            if (r9 == 0) goto L56
        L4d:
            java.lang.Object r9 = r5.c(r3, r1, r8)
            if (r9 != r0) goto L54
            goto L65
        L54:
            r9 = r2
            goto L65
        L56:
            p.s0 r9 = new p.s0
            p.u0 r1 = r1.f5861k
            r9.<init>(r1, r8)
            r9.f5860j = r3
            java.lang.Object r9 = r9.d(r2)
            if (r9 != r0) goto L54
        L65:
            if (r9 != r0) goto L68
            return r0
        L68:
            return r2
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.e0 r1 = (p.C0642e0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
