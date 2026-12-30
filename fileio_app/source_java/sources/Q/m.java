package Q;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class m extends x1.h implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public int[] f2634f;

    /* renamed from: g  reason: collision with root package name */
    public int f2635g;

    /* renamed from: h  reason: collision with root package name */
    public int f2636h;

    /* renamed from: i  reason: collision with root package name */
    public int f2637i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f2638j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ Q.n f2639k;

    public m(Q.n r1, v1.d r2) {
            r0 = this;
            r0.f2639k = r1
            r0.<init>(r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            Q.m r0 = new Q.m
            Q.n r1 = r2.f2639k
            r0.<init>(r1, r4)
            r0.f2638j = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r19) {
            r18 = this;
            r0 = r18
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f2637i
            r3 = 64
            r4 = 0
            r5 = 1
            r7 = 3
            r8 = 2
            r10 = 0
            Q.n r12 = r0.f2639k
            r13 = 1
            if (r2 == 0) goto L49
            if (r2 == r13) goto L3a
            if (r2 == r8) goto L2f
            if (r2 != r7) goto L27
            int r2 = r0.f2635g
            java.lang.Object r8 = r0.f2638j
            K1.g r8 = (K1.g) r8
            Y.d.o0(r19)
            r9 = r2
            r2 = r7
            goto Lc9
        L27:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2f:
            int r2 = r0.f2635g
            java.lang.Object r14 = r0.f2638j
            K1.g r14 = (K1.g) r14
            Y.d.o0(r19)
            r7 = r8
            goto L98
        L3a:
            int r2 = r0.f2636h
            int r14 = r0.f2635g
            int[] r15 = r0.f2634f
            java.lang.Object r9 = r0.f2638j
            K1.g r9 = (K1.g) r9
            Y.d.o0(r19)
            int r14 = r14 + r13
            goto L57
        L49:
            Y.d.o0(r19)
            java.lang.Object r2 = r0.f2638j
            r9 = r2
            K1.g r9 = (K1.g) r9
            int[] r15 = r12.f2644g
            if (r15 == 0) goto L6e
            int r2 = r15.length
            r14 = 0
        L57:
            if (r14 >= r2) goto L6e
            r3 = r15[r14]
            java.lang.Integer r4 = new java.lang.Integer
            r4.<init>(r3)
            r0.f2638j = r9
            r0.f2634f = r15
            r0.f2635g = r14
            r0.f2636h = r2
            r0.f2637i = r13
            r9.b(r4, r0)
            return r1
        L6e:
            long r14 = r12.f2642e
            int r2 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r2 == 0) goto L9d
            r14 = r9
            r2 = 0
        L76:
            if (r2 >= r3) goto L9c
            long r7 = r12.f2642e
            long r16 = r5 << r2
            long r7 = r7 & r16
            int r7 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r7 == 0) goto L97
            int r3 = r12.f2643f
            int r3 = r3 + r2
            java.lang.Integer r5 = new java.lang.Integer
            r5.<init>(r3)
            r0.f2638j = r14
            r0.f2634f = r4
            r0.f2635g = r2
            r7 = 2
            r0.f2637i = r7
            r14.b(r5, r0)
            return r1
        L97:
            r7 = 2
        L98:
            int r2 = r2 + r13
            r8 = r7
            r7 = 3
            goto L76
        L9c:
            r9 = r14
        L9d:
            long r7 = r12.f2641d
            int r2 = (r7 > r10 ? 1 : (r7 == r10 ? 0 : -1))
            if (r2 == 0) goto Lcb
            r8 = r9
            r9 = 0
        La5:
            if (r9 >= r3) goto Lcb
            long r14 = r12.f2641d
            long r16 = r5 << r9
            long r14 = r14 & r16
            int r2 = (r14 > r10 ? 1 : (r14 == r10 ? 0 : -1))
            if (r2 == 0) goto Lc8
            int r2 = r9 + 64
            int r3 = r12.f2643f
            int r2 = r2 + r3
            java.lang.Integer r3 = new java.lang.Integer
            r3.<init>(r2)
            r0.f2638j = r8
            r0.f2634f = r4
            r0.f2635g = r9
            r2 = 3
            r0.f2637i = r2
            r8.b(r3, r0)
            return r1
        Lc8:
            r2 = 3
        Lc9:
            int r9 = r9 + r13
            goto La5
        Lcb:
            r1.m r1 = r1.C0871m.f7018a
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            K1.g r1 = (K1.g) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            Q.m r1 = (Q.m) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
