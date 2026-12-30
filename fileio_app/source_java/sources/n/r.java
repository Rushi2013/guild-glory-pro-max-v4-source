package n;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class r extends x1.i implements kotlin.jvm.functions.Function3 {

    /* renamed from: h  reason: collision with root package name */
    public int f5098h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ p.Q f5099i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ long f5100j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ n.C0498s f5101k;

    public r(n.C0498s r1, v1.d r2) {
            r0 = this;
            r0.f5101k = r1
            r1 = 3
            r0.<init>(r1, r2)
            return
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r11) {
            r10 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r10.f5098h
            r1.m r2 = r1.C0871m.f7018a
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            Y.d.o0(r11)
            goto L3c
        Lf:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L17:
            Y.d.o0(r11)
            p.Q r4 = r10.f5099i
            long r5 = r10.f5100j
            n.s r8 = r10.f5101k
            boolean r11 = r8.f5115w
            if (r11 == 0) goto L3c
            r10.f5098h = r3
            q.i r7 = r8.f5111s
            if (r7 == 0) goto L38
            n.d r11 = new n.d
            r9 = 0
            r3 = r11
            r3.<init>(r4, r5, r7, r8, r9)
            java.lang.Object r11 = M1.AbstractC0157x.d(r11, r10)
            if (r11 != r0) goto L38
            goto L39
        L38:
            r11 = r2
        L39:
            if (r11 != r0) goto L3c
            return r0
        L3c:
            return r2
    }

    @Override // kotlin.jvm.functions.Function3
    public final java.lang.Object invoke(java.lang.Object r4, java.lang.Object r5, java.lang.Object r6) {
            r3 = this;
            p.Q r4 = (p.Q) r4
            Y.c r5 = (Y.c) r5
            long r0 = r5.f3093a
            v1.d r6 = (v1.d) r6
            n.r r5 = new n.r
            n.s r2 = r3.f5101k
            r5.<init>(r2, r6)
            r5.f5099i = r4
            r5.f5100j = r0
            r1.m r4 = r1.C0871m.f7018a
            java.lang.Object r4 = r5.d(r4)
            return r4
    }
}
