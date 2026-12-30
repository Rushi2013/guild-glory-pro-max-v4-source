package w;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f7482h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ y.m f7483i;

    public a0(y.m r1, v1.d r2) {
            r0 = this;
            r0.f7483i = r1
            r1 = 2
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r2, v1.d r3) {
            r1 = this;
            w.a0 r2 = new w.a0
            y.m r0 = r1.f7483i
            r2.<init>(r0, r3)
            return r2
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r5) {
            r4 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r4.f7482h
            r1.m r2 = r1.C0871m.f7018a
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            Y.d.o0(r5)
            goto L32
        Lf:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L17:
            Y.d.o0(r5)
            r4.f7482h = r3
            y.m r5 = r4.f7483i
            r5.getClass()
            y.l r1 = new y.l
            r3 = 0
            r1.<init>(r5, r3)
            java.lang.Object r5 = M1.AbstractC0157x.d(r1, r4)
            if (r5 != r0) goto L2e
            goto L2f
        L2e:
            r5 = r2
        L2f:
            if (r5 != r0) goto L32
            return r0
        L32:
            return r2
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            w.a0 r1 = (w.a0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
