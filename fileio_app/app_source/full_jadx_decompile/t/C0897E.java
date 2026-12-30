package t;
/* renamed from: t.E  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0897E extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f7194h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ t.C0898F f7195i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ int f7196j;

    public C0897E(t.C0898F r1, int r2, v1.d r3) {
            r0 = this;
            r0.f7195i = r1
            r0.f7196j = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            t.E r3 = new t.E
            t.F r0 = r2.f7195i
            int r1 = r2.f7196j
            r3.<init>(r0, r1, r4)
            return r3
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r7) {
            r6 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r6.f7194h
            r1.m r2 = r1.C0871m.f7018a
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            Y.d.o0(r7)
            goto L44
        Lf:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r0)
            throw r7
        L17:
            Y.d.o0(r7)
            t.F r7 = r6.f7195i
            s.d r7 = r7.f7198r
            r6.f7194h = r3
            r7.getClass()
            y.s r1 = s.u.f7129w
            s.u r7 = r7.f7038a
            r7.getClass()
            s.r r1 = new s.r
            r3 = 0
            int r4 = r6.f7196j
            r5 = 0
            r1.<init>(r7, r4, r3, r5)
            n.V r3 = n.V.f4986d
            java.lang.Object r7 = r7.b(r3, r1, r6)
            if (r7 != r0) goto L3c
            goto L3d
        L3c:
            r7 = r2
        L3d:
            if (r7 != r0) goto L40
            goto L41
        L40:
            r7 = r2
        L41:
            if (r7 != r0) goto L44
            return r0
        L44:
            return r2
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            t.E r1 = (t.C0897E) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
