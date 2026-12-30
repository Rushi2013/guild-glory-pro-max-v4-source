package D;
/* renamed from: D.w  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0072w extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f877h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ q.C0735i f878i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ Q.s f879j;

    public C0072w(q.C0735i r1, Q.s r2, v1.d r3) {
            r0 = this;
            r0.f878i = r1
            r0.f879j = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            D.w r3 = new D.w
            q.i r0 = r2.f878i
            Q.s r1 = r2.f879j
            r3.<init>(r0, r1, r4)
            return r3
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r6) {
            r5 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r5.f877h
            r2 = 1
            if (r1 == 0) goto L17
            if (r1 != r2) goto Lf
            Y.d.o0(r6)
            r1.m r6 = r1.C0871m.f7018a
            return r6
        Lf:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L17:
            Y.d.o0(r6)
            q.i r6 = r5.f878i
            P1.v r6 = r6.f6082a
            D.v r1 = new D.v
            Q.s r3 = r5.f879j
            r4 = 0
            r1.<init>(r4, r3)
            r5.f877h = r2
            r6.getClass()
            P1.v.k(r6, r1, r5)
            return r0
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            D.w r1 = (D.C0072w) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
