package n;
/* renamed from: n.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0484d extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public boolean f5020h;

    /* renamed from: i  reason: collision with root package name */
    public int f5021i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5022j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ p.Q f5023k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ long f5024l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ q.C0735i f5025m;

    /* renamed from: n  reason: collision with root package name */
    public final /* synthetic */ n.C0498s f5026n;

    public C0484d(p.Q r1, long r2, q.C0735i r4, n.C0498s r5, v1.d r6) {
            r0 = this;
            r0.f5023k = r1
            r0.f5024l = r2
            r0.f5025m = r4
            r0.f5026n = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r9, v1.d r10) {
            r8 = this;
            n.d r7 = new n.d
            q.i r4 = r8.f5025m
            n.s r5 = r8.f5026n
            p.Q r1 = r8.f5023k
            long r2 = r8.f5024l
            r0 = r7
            r6 = r10
            r0.<init>(r1, r2, r4, r5, r6)
            r7.f5022j = r9
            return r7
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r19) {
            r18 = this;
            r0 = r18
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f5021i
            r3 = 0
            r4 = 3
            n.s r5 = r0.f5026n
            r6 = 5
            r7 = 4
            r8 = 2
            r9 = 1
            q.i r10 = r0.f5025m
            if (r2 == 0) goto L43
            if (r2 == r9) goto L39
            if (r2 == r8) goto L33
            if (r2 == r4) goto L2a
            if (r2 == r7) goto L25
            if (r2 != r6) goto L1d
            goto L25
        L1d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L25:
            Y.d.o0(r19)
            goto Lcb
        L2a:
            java.lang.Object r2 = r0.f5022j
            q.l r2 = (q.C0738l) r2
            Y.d.o0(r19)
            goto La3
        L33:
            boolean r2 = r0.f5020h
            Y.d.o0(r19)
            goto L89
        L39:
            java.lang.Object r2 = r0.f5022j
            M1.U r2 = (M1.U) r2
            Y.d.o0(r19)
            r6 = r19
            goto L6f
        L43:
            Y.d.o0(r19)
            java.lang.Object r2 = r0.f5022j
            M1.w r2 = (M1.InterfaceC0156w) r2
            n.c r15 = new n.c
            n.s r12 = r0.f5026n
            long r13 = r0.f5024l
            q.i r11 = r0.f5025m
            r16 = 0
            r17 = r11
            r11 = r15
            r6 = r15
            r15 = r17
            r11.<init>(r12, r13, r15, r16)
            r11 = 0
            M1.k0 r2 = M1.AbstractC0157x.p(r2, r3, r11, r6, r4)
            r0.f5022j = r2
            r0.f5021i = r9
            p.Q r6 = r0.f5023k
            java.lang.Object r6 = r6.c(r0)
            if (r6 != r1) goto L6f
            return r1
        L6f:
            java.lang.Boolean r6 = (java.lang.Boolean) r6
            boolean r6 = r6.booleanValue()
            boolean r9 = r2.b()
            if (r9 == 0) goto Lae
            r0.f5022j = r3
            r0.f5020h = r6
            r0.f5021i = r8
            java.lang.Object r2 = M1.AbstractC0157x.c(r2, r0)
            if (r2 != r1) goto L88
            return r1
        L88:
            r2 = r6
        L89:
            if (r2 == 0) goto Lcb
            q.k r2 = new q.k
            long r8 = r0.f5024l
            r2.<init>(r8)
            q.l r6 = new q.l
            r6.<init>(r2)
            r0.f5022j = r6
            r0.f5021i = r4
            java.lang.Object r2 = r10.a(r2, r0)
            if (r2 != r1) goto La2
            return r1
        La2:
            r2 = r6
        La3:
            r0.f5022j = r3
            r0.f5021i = r7
            java.lang.Object r2 = r10.a(r2, r0)
            if (r2 != r1) goto Lcb
            return r1
        Lae:
            q.k r2 = r5.f5104C
            if (r2 == 0) goto Lcb
            if (r6 == 0) goto Lba
            q.l r4 = new q.l
            r4.<init>(r2)
            goto Lbf
        Lba:
            q.j r4 = new q.j
            r4.<init>(r2)
        Lbf:
            r0.f5022j = r3
            r2 = 5
            r0.f5021i = r2
            java.lang.Object r2 = r10.a(r4, r0)
            if (r2 != r1) goto Lcb
            return r1
        Lcb:
            r5.f5104C = r3
            r1.m r1 = r1.C0871m.f7018a
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            n.d r1 = (n.C0484d) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
