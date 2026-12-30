package A;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class L extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f38h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ m.C0454d f39i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ long f40j;

    public L(m.C0454d r1, long r2, v1.d r4) {
            r0 = this;
            r0.f39i = r1
            r0.f40j = r2
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            A.L r4 = new A.L
            m.d r0 = r3.f39i
            long r1 = r3.f40j
            r4.<init>(r0, r1, r5)
            return r4
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r8) {
            r7 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r7.f38h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r8)
            goto L31
        Ld:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L15:
            Y.d.o0(r8)
            Y.c r8 = new Y.c
            long r3 = r7.f40j
            r8.<init>(r3)
            m.Q r3 = A.O.f51d
            r7.f38h = r2
            r4 = 0
            r6 = 12
            m.d r1 = r7.f39i
            r2 = r8
            r5 = r7
            java.lang.Object r8 = m.C0454d.c(r1, r2, r3, r4, r5, r6)
            if (r8 != r0) goto L31
            return r0
        L31:
            r1.m r8 = r1.C0871m.f7018a
            return r8
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            A.L r1 = (A.L) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
