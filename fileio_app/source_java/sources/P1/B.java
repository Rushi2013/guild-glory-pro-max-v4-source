package P1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class B extends x1.i implements kotlin.jvm.functions.Function3 {

    /* renamed from: h  reason: collision with root package name */
    public int f2487h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ P1.InterfaceC0171f f2488i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ int f2489j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ P1.D f2490k;

    public B(P1.D r1, v1.d r2) {
            r0 = this;
            r0.f2490k = r1
            r1 = 3
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r11) {
            r10 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r10.f2487h
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            P1.D r7 = r10.f2490k
            if (r1 == 0) goto L36
            if (r1 == r6) goto L32
            if (r1 == r5) goto L2c
            if (r1 == r4) goto L26
            if (r1 == r3) goto L20
            if (r1 != r2) goto L18
            goto L32
        L18:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L20:
            P1.f r1 = r10.f2488i
            Y.d.o0(r11)
            goto L79
        L26:
            P1.f r1 = r10.f2488i
            Y.d.o0(r11)
            goto L6c
        L2c:
            P1.f r1 = r10.f2488i
            Y.d.o0(r11)
            goto L57
        L32:
            Y.d.o0(r11)
            goto L87
        L36:
            Y.d.o0(r11)
            P1.f r1 = r10.f2488i
            int r11 = r10.f2489j
            if (r11 <= 0) goto L4a
            P1.y r11 = P1.y.f2580d
            r10.f2487h = r6
            java.lang.Object r11 = r1.a(r11, r10)
            if (r11 != r0) goto L87
            return r0
        L4a:
            long r8 = r7.f2492a
            r10.f2488i = r1
            r10.f2487h = r5
            java.lang.Object r11 = M1.AbstractC0157x.e(r8, r10)
            if (r11 != r0) goto L57
            return r0
        L57:
            long r5 = r7.f2493b
            r8 = 0
            int r11 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r11 <= 0) goto L79
            P1.y r11 = P1.y.f2581e
            r10.f2488i = r1
            r10.f2487h = r4
            java.lang.Object r11 = r1.a(r11, r10)
            if (r11 != r0) goto L6c
            return r0
        L6c:
            long r4 = r7.f2493b
            r10.f2488i = r1
            r10.f2487h = r3
            java.lang.Object r11 = M1.AbstractC0157x.e(r4, r10)
            if (r11 != r0) goto L79
            return r0
        L79:
            P1.y r11 = P1.y.f2582f
            r3 = 0
            r10.f2488i = r3
            r10.f2487h = r2
            java.lang.Object r11 = r1.a(r11, r10)
            if (r11 != r0) goto L87
            return r0
        L87:
            r1.m r11 = r1.C0871m.f7018a
            return r11
    }

    @Override // kotlin.jvm.functions.Function3
    public final java.lang.Object invoke(java.lang.Object r3, java.lang.Object r4, java.lang.Object r5) {
            r2 = this;
            P1.f r3 = (P1.InterfaceC0171f) r3
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            v1.d r5 = (v1.d) r5
            P1.B r0 = new P1.B
            P1.D r1 = r2.f2490k
            r0.<init>(r1, r5)
            r0.f2488i = r3
            r0.f2489j = r4
            r1.m r3 = r1.C0871m.f7018a
            java.lang.Object r3 = r0.d(r3)
            return r3
    }
}
