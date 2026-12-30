package n;
/* renamed from: n.B  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0480B extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f4934h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ q.C0735i f4935i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ q.InterfaceC0734h f4936j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ M1.E f4937k;

    public C0480B(q.C0735i r1, q.InterfaceC0734h r2, M1.E r3, v1.d r4) {
            r0 = this;
            r0.f4935i = r1
            r0.f4936j = r2
            r0.f4937k = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            n.B r4 = new n.B
            q.h r0 = r3.f4936j
            M1.E r1 = r3.f4937k
            q.i r2 = r3.f4935i
            r4.<init>(r2, r0, r1, r5)
            return r4
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r4) {
            r3 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r3.f4934h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 != r2) goto Ld
            Y.d.o0(r4)
            goto L25
        Ld:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L15:
            Y.d.o0(r4)
            r3.f4934h = r2
            q.h r4 = r3.f4936j
            q.i r1 = r3.f4935i
            java.lang.Object r4 = r1.a(r4, r3)
            if (r4 != r0) goto L25
            return r0
        L25:
            M1.E r4 = r3.f4937k
            if (r4 == 0) goto L2c
            r4.a()
        L2c:
            r1.m r4 = r1.C0871m.f7018a
            return r4
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            n.B r1 = (n.C0480B) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
