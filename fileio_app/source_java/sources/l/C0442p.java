package l;
/* renamed from: l.p  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0442p extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f4592h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f4593i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ m.h0 f4594j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ G.InterfaceC0088c0 f4595k;

    public C0442p(m.h0 r1, G.InterfaceC0088c0 r2, v1.d r3) {
            r0 = this;
            r0.f4594j = r1
            r0.f4595k = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            l.p r0 = new l.p
            m.h0 r1 = r3.f4594j
            G.c0 r2 = r3.f4595k
            r0.<init>(r1, r2, r5)
            r0.f4593i = r4
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r8) {
            r7 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r7.f4592h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r8)
            goto L40
        Ld:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L15:
            Y.d.o0(r8)
            java.lang.Object r8 = r7.f4593i
            G.o0 r8 = (G.C0112o0) r8
            l.o r1 = new l.o
            m.h0 r3 = r7.f4594j
            r4 = 0
            r1.<init>(r3, r4)
            G.P0 r4 = new G.P0
            r5 = 0
            r4.<init>(r1, r5)
            A.Z r1 = new A.Z
            r1.<init>(r4)
            P1.c r4 = new P1.c
            G.c0 r5 = r7.f4595k
            r6 = 3
            r4.<init>(r8, r3, r5, r6)
            r7.f4592h = r2
            java.lang.Object r8 = r1.i(r4, r7)
            if (r8 != r0) goto L40
            return r0
        L40:
            r1.m r8 = r1.C0871m.f7018a
            return r8
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            G.o0 r1 = (G.C0112o0) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            l.p r1 = (l.C0442p) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
