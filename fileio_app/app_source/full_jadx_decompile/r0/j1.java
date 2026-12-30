package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j1 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f6803h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ P1.E f6804i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ r0.C0 f6805j;

    public j1(P1.E r1, r0.C0 r2, v1.d r3) {
            r0 = this;
            r0.f6804i = r1
            r0.f6805j = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            r0.j1 r3 = new r0.j1
            P1.E r0 = r2.f6804i
            r0.C0 r1 = r2.f6805j
            r3.<init>(r0, r1, r4)
            return r3
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r5) {
            r4 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r4.f6803h
            r2 = 1
            if (r1 == 0) goto L15
            if (r1 == r2) goto L11
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L11:
            Y.d.o0(r5)
            goto L2b
        L15:
            Y.d.o0(r5)
            D.v r5 = new D.v
            r0.C0 r1 = r4.f6805j
            r3 = 1
            r5.<init>(r3, r1)
            r4.f6803h = r2
            P1.E r1 = r4.f6804i
            java.lang.Object r5 = r1.i(r5, r4)
            if (r5 != r0) goto L2b
            return r0
        L2b:
            M1.o r5 = new M1.o
            r5.<init>()
            throw r5
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            r0.j1 r1 = (r0.j1) r1
            r1.m r2 = r1.C0871m.f7018a
            r1.d(r2)
            w1.a r1 = w1.a.f7763d
            return r1
    }
}
