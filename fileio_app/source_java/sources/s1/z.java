package s1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class z extends x1.h implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public java.lang.Object f7179f;

    /* renamed from: g  reason: collision with root package name */
    public java.util.Iterator f7180g;

    /* renamed from: h  reason: collision with root package name */
    public int f7181h;

    /* renamed from: i  reason: collision with root package name */
    public int f7182i;

    /* renamed from: j  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f7183j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ java.util.Iterator f7184k;

    public z(java.util.Iterator r1, v1.d r2) {
            r0 = this;
            r0.f7184k = r1
            r0.<init>(r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            s1.z r0 = new s1.z
            java.util.Iterator r1 = r2.f7184k
            r0.<init>(r1, r4)
            r0.f7183j = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r14) {
            r13 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r13.f7182i
            r2 = 1
            r3 = 5
            r4 = 2
            r5 = 0
            if (r1 == 0) goto Leb
            if (r1 == r2) goto Ld3
            if (r1 == r4) goto L16
            r4 = 4
            r6 = 3
            if (r1 == r6) goto L33
            if (r1 == r4) goto L23
            if (r1 != r3) goto L1b
        L16:
            Y.d.o0(r14)
            goto L134
        L1b:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L23:
            java.lang.Object r1 = r13.f7179f
            s1.y r1 = (s1.y) r1
            java.lang.Object r2 = r13.f7183j
            K1.g r2 = (K1.g) r2
            Y.d.o0(r14)
            r1.b()
            goto Lac
        L33:
            java.util.Iterator r1 = r13.f7180g
            java.lang.Object r7 = r13.f7179f
            s1.y r7 = (s1.y) r7
            java.lang.Object r8 = r13.f7183j
            K1.g r8 = (K1.g) r8
            Y.d.o0(r14)
            r7.b()
        L43:
            boolean r14 = r1.hasNext()
            if (r14 == 0) goto Laa
            java.lang.Object r14 = r1.next()
            int r9 = r7.a()
            int r10 = r7.f7176e
            if (r9 == r10) goto La2
            int r9 = r7.f7177f
            int r11 = r7.f7178g
            int r9 = r9 + r11
            int r9 = r9 % r10
            java.lang.Object[] r12 = r7.f7175d
            r12[r9] = r14
            int r11 = r11 + 1
            r7.f7178g = r11
            int r14 = r7.a()
            if (r14 != r10) goto L43
            int r14 = r7.f7178g
            if (r14 >= r3) goto L91
            int r14 = r10 >> 1
            int r10 = r10 + r14
            int r10 = r10 + r2
            if (r10 <= r3) goto L74
            r10 = r3
        L74:
            int r14 = r7.f7177f
            if (r14 != 0) goto L82
            java.lang.Object[] r14 = java.util.Arrays.copyOf(r12, r10)
            java.lang.String r9 = "copyOf(...)"
            D1.i.d(r14, r9)
            goto L88
        L82:
            java.lang.Object[] r14 = new java.lang.Object[r10]
            java.lang.Object[] r14 = r7.toArray(r14)
        L88:
            s1.y r9 = new s1.y
            int r7 = r7.f7178g
            r9.<init>(r7, r14)
            r7 = r9
            goto L43
        L91:
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>(r7)
            r13.f7183j = r8
            r13.f7179f = r7
            r13.f7180g = r1
            r13.f7182i = r6
            r8.b(r14, r13)
            return r0
        La2:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "ring buffer is full"
            r14.<init>(r0)
            throw r14
        Laa:
            r1 = r7
            r2 = r8
        Lac:
            int r14 = r1.f7178g
            if (r14 <= r3) goto Lc1
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>(r1)
            r13.f7183j = r2
            r13.f7179f = r1
            r13.f7180g = r5
            r13.f7182i = r4
            r2.b(r14, r13)
            return r0
        Lc1:
            boolean r14 = r1.isEmpty()
            if (r14 != 0) goto L134
            r13.f7183j = r5
            r13.f7179f = r5
            r13.f7180g = r5
            r13.f7182i = r3
            r2.b(r1, r13)
            return r0
        Ld3:
            int r1 = r13.f7181h
            java.util.Iterator r6 = r13.f7180g
            java.lang.Object r7 = r13.f7179f
            java.util.ArrayList r7 = (java.util.ArrayList) r7
            java.lang.Object r7 = r13.f7183j
            K1.g r7 = (K1.g) r7
            Y.d.o0(r14)
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>(r3)
        Le7:
            r8 = r7
            r7 = r6
            r6 = r1
            goto Lfc
        Leb:
            Y.d.o0(r14)
            java.lang.Object r14 = r13.f7183j
            r7 = r14
            K1.g r7 = (K1.g) r7
            java.util.Iterator r6 = r13.f7184k
            java.util.ArrayList r14 = new java.util.ArrayList
            r14.<init>(r3)
            r1 = 0
            goto Le7
        Lfc:
            boolean r9 = r7.hasNext()
            if (r9 == 0) goto L122
            java.lang.Object r9 = r7.next()
            if (r1 <= 0) goto L10b
            int r1 = r1 + (-1)
            goto Lfc
        L10b:
            r14.add(r9)
            int r9 = r14.size()
            if (r9 != r3) goto Lfc
            r13.f7183j = r8
            r13.f7179f = r14
            r13.f7180g = r7
            r13.f7181h = r6
            r13.f7182i = r2
            r8.b(r14, r13)
            return r0
        L122:
            boolean r1 = r14.isEmpty()
            if (r1 != 0) goto L134
            r13.f7183j = r5
            r13.f7179f = r5
            r13.f7180g = r5
            r13.f7182i = r4
            r8.b(r14, r13)
            return r0
        L134:
            r1.m r14 = r1.C0871m.f7018a
            return r14
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            K1.g r1 = (K1.g) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            s1.z r1 = (s1.z) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
