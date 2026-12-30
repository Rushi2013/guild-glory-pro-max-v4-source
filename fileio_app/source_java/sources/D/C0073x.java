package D;
/* renamed from: D.x  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0073x extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f880h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ m.C0454d f881i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ float f882j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ boolean f883k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ q.InterfaceC0734h f884l;

    public C0073x(m.C0454d r1, float r2, boolean r3, D.k0 r4, q.InterfaceC0734h r5, v1.d r6) {
            r0 = this;
            r0.f881i = r1
            r0.f882j = r2
            r0.f883k = r3
            r0.f884l = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r8, v1.d r9) {
            r7 = this;
            D.x r8 = new D.x
            r4 = 0
            q.h r5 = r7.f884l
            m.d r1 = r7.f881i
            float r2 = r7.f882j
            boolean r3 = r7.f883k
            r0 = r8
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r8
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r14) {
            r13 = this;
            r0 = 0
            w1.a r1 = w1.a.f7763d
            int r2 = r13.f880h
            r1.m r3 = r1.C0871m.f7018a
            r4 = 2
            r5 = 1
            if (r2 == 0) goto L1d
            if (r2 == r5) goto L18
            if (r2 != r4) goto L10
            goto L18
        L10:
            java.lang.IllegalStateException r14 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r14.<init>(r0)
            throw r14
        L18:
            Y.d.o0(r14)
            goto Ld7
        L1d:
            Y.d.o0(r14)
            m.d r14 = r13.f881i
            G.j0 r2 = r14.f4783e
            java.lang.Object r2 = r2.getValue()
            L0.e r2 = (L0.e) r2
            float r2 = r2.f1907d
            float r6 = r13.f882j
            boolean r2 = L0.e.a(r2, r6)
            if (r2 != 0) goto Ld7
            boolean r2 = r13.f883k
            if (r2 != 0) goto L46
            L0.e r0 = new L0.e
            r0.<init>(r6)
            r13.f880h = r5
            java.lang.Object r14 = r14.e(r0, r13)
            if (r14 != r1) goto Ld7
            return r1
        L46:
            G.j0 r14 = r14.f4783e
            java.lang.Object r14 = r14.getValue()
            L0.e r14 = (L0.e) r14
            float r14 = r14.f1907d
            boolean r2 = L0.e.a(r14, r0)
            r5 = 0
            if (r2 == 0) goto L5f
            q.k r14 = new q.k
            r7 = 0
            r14.<init>(r7)
            goto L78
        L5f:
            boolean r2 = L0.e.a(r14, r0)
            if (r2 == 0) goto L6b
            q.f r14 = new q.f
            r14.<init>()
            goto L78
        L6b:
            boolean r14 = L0.e.a(r14, r0)
            if (r14 == 0) goto L77
            q.d r14 = new q.d
            r14.<init>()
            goto L78
        L77:
            r14 = r5
        L78:
            r13.f880h = r4
            m.m0 r0 = E.e.f965a
            q.h r0 = r13.f884l
            if (r0 == 0) goto L99
            boolean r14 = r0 instanceof q.C0737k
            m.m0 r2 = E.e.f965a
            if (r14 == 0) goto L88
        L86:
            r5 = r2
            goto L97
        L88:
            boolean r14 = r0 instanceof q.C0728b
            if (r14 == 0) goto L8d
            goto L86
        L8d:
            boolean r14 = r0 instanceof q.C0732f
            if (r14 == 0) goto L92
            goto L86
        L92:
            boolean r14 = r0 instanceof q.C0730d
            if (r14 == 0) goto L97
            goto L86
        L97:
            r9 = r5
            goto Lb3
        L99:
            if (r14 == 0) goto L97
            boolean r0 = r14 instanceof q.C0737k
            m.m0 r2 = E.e.f966b
            if (r0 == 0) goto La2
        La1:
            goto L86
        La2:
            boolean r0 = r14 instanceof q.C0728b
            if (r0 == 0) goto La7
            goto La1
        La7:
            boolean r0 = r14 instanceof q.C0732f
            if (r0 == 0) goto Lae
            m.m0 r5 = E.e.f967c
            goto L97
        Lae:
            boolean r14 = r14 instanceof q.C0730d
            if (r14 == 0) goto L97
            goto La1
        Lb3:
            m.d r7 = r13.f881i
            if (r9 == 0) goto Lc9
            L0.e r8 = new L0.e
            r8.<init>(r6)
            r10 = 0
            r12 = 12
            r11 = r13
            java.lang.Object r14 = m.C0454d.c(r7, r8, r9, r10, r11, r12)
            if (r14 != r1) goto Lc7
            goto Ld4
        Lc7:
            r14 = r3
            goto Ld4
        Lc9:
            L0.e r14 = new L0.e
            r14.<init>(r6)
            java.lang.Object r14 = r7.e(r14, r13)
            if (r14 != r1) goto Lc7
        Ld4:
            if (r14 != r1) goto Ld7
            return r1
        Ld7:
            return r3
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            D.x r1 = (D.C0073x) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
