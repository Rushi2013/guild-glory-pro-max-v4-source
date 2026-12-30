package k0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class y extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f4492h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ long f4493i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ k0.C0390A f4494j;

    public y(long r1, k0.C0390A r3, v1.d r4) {
            r0 = this;
            r0.f4493i = r1
            r0.f4494j = r3
            r1 = 2
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            k0.y r4 = new k0.y
            long r0 = r3.f4493i
            k0.A r2 = r3.f4494j
            r4.<init>(r0, r2, r5)
            return r4
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r11) {
            r10 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r10.f4492h
            r2 = 1
            long r4 = r10.f4493i
            r6 = 2
            r7 = 1
            if (r1 == 0) goto L20
            if (r1 == r7) goto L1c
            if (r1 != r6) goto L14
            Y.d.o0(r11)
            goto L37
        L14:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L1c:
            Y.d.o0(r11)
            goto L2e
        L20:
            Y.d.o0(r11)
            long r8 = r4 - r2
            r10.f4492h = r7
            java.lang.Object r11 = M1.AbstractC0157x.e(r8, r10)
            if (r11 != r0) goto L2e
            return r0
        L2e:
            r10.f4492h = r6
            java.lang.Object r11 = M1.AbstractC0157x.e(r2, r10)
            if (r11 != r0) goto L37
            return r0
        L37:
            k0.A r11 = r10.f4494j
            M1.f r11 = r11.f4405f
            if (r11 == 0) goto L49
            k0.k r0 = new k0.k
            r0.<init>(r4)
            r1.i r0 = Y.d.O(r0)
            r11.r(r0)
        L49:
            r1.m r11 = r1.C0871m.f7018a
            return r11
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            k0.y r1 = (k0.y) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
