package p;
/* renamed from: p.F  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0623F extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5597h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5598i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ p.C0656l0 f5599j;

    public C0623F(p.C0656l0 r1, v1.d r2) {
            r0 = this;
            r0.f5599j = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            p.F r0 = new p.F
            p.l0 r1 = r2.f5599j
            r0.<init>(r1, r4)
            r0.f5598i = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r13) {
            r12 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r12.f5597h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r13)
            goto L53
        Ld:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L15:
            Y.d.o0(r13)
            java.lang.Object r13 = r12.f5598i
            r5 = r13
            k0.C r5 = (k0.C0392C) r5
            l0.c r13 = new l0.c
            r13.<init>()
            A.J r6 = new A.J
            p.l0 r4 = r12.f5599j
            r1 = 4
            r6.<init>(r4, r1, r13)
            A.y r7 = new A.y
            r1 = 22
            r7.<init>(r13, r1, r4)
            p.E r8 = new p.E
            r1 = 0
            r8.<init>(r4, r1)
            p.E r9 = new p.E
            r1 = 1
            r9.<init>(r4, r1)
            D.c r10 = new D.c
            r1 = 4
            r10.<init>(r13, r1, r4)
            p.D r13 = new p.D
            r11 = 0
            r3 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            r12.f5597h = r2
            java.lang.Object r13 = M1.AbstractC0157x.d(r13, r12)
            if (r13 != r0) goto L53
            return r0
        L53:
            r1.m r13 = r1.C0871m.f7018a
            return r13
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            k0.C r1 = (k0.C0392C) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.F r1 = (p.C0623F) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
