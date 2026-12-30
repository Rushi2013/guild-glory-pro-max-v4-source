package w;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class h0 extends x1.i implements kotlin.jvm.functions.Function3 {

    /* renamed from: h  reason: collision with root package name */
    public int f7565h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ p.Q f7566i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ long f7567j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ R1.d f7568k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ G.InterfaceC0088c0 f7569l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ q.C0735i f7570m;

    public h0(R1.d r1, G.InterfaceC0088c0 r2, q.C0735i r3, v1.d r4) {
            r0 = this;
            r0.f7568k = r1
            r0.f7569l = r2
            r0.f7570m = r3
            r1 = 3
            r0.<init>(r1, r4)
            return
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r14) {
            r13 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r13.f7565h
            r2 = 0
            R1.d r3 = r13.f7568k
            r4 = 3
            r5 = 0
            r6 = 1
            if (r1 == 0) goto L1a
            if (r1 != r6) goto L12
            Y.d.o0(r14)
            goto L38
        L12:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L1a:
            Y.d.o0(r14)
            p.Q r14 = r13.f7566i
            long r9 = r13.f7567j
            w.f0 r1 = new w.f0
            r12 = 0
            G.c0 r8 = r13.f7569l
            q.i r11 = r13.f7570m
            r7 = r1
            r7.<init>(r8, r9, r11, r12)
            M1.AbstractC0157x.p(r3, r5, r2, r1, r4)
            r13.f7565h = r6
            java.lang.Object r14 = r14.c(r13)
            if (r14 != r0) goto L38
            return r0
        L38:
            java.lang.Boolean r14 = (java.lang.Boolean) r14
            boolean r14 = r14.booleanValue()
            w.g0 r0 = new w.g0
            q.i r1 = r13.f7570m
            G.c0 r6 = r13.f7569l
            r0.<init>(r6, r14, r1, r5)
            M1.AbstractC0157x.p(r3, r5, r2, r0, r4)
            r1.m r14 = r1.C0871m.f7018a
            return r14
    }

    @Override // kotlin.jvm.functions.Function3
    public final java.lang.Object invoke(java.lang.Object r6, java.lang.Object r7, java.lang.Object r8) {
            r5 = this;
            p.Q r6 = (p.Q) r6
            Y.c r7 = (Y.c) r7
            long r0 = r7.f3093a
            v1.d r8 = (v1.d) r8
            w.h0 r7 = new w.h0
            R1.d r2 = r5.f7568k
            G.c0 r3 = r5.f7569l
            q.i r4 = r5.f7570m
            r7.<init>(r2, r3, r4, r8)
            r7.f7566i = r6
            r7.f7567j = r0
            r1.m r6 = r1.C0871m.f7018a
            java.lang.Object r6 = r7.d(r6)
            return r6
    }
}
