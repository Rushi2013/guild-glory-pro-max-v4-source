package n;
/* renamed from: n.k  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0491k extends x1.h implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public int f5047f;

    /* renamed from: g  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5048g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ n.C0493m f5049h;

    public C0491k(n.C0493m r1, v1.d r2) {
            r0 = this;
            r0.f5049h = r1
            r0.<init>(r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            n.k r0 = new n.k
            n.m r1 = r2.f5049h
            r0.<init>(r1, r4)
            r0.f5048g = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r13) {
            r12 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r12.f5047f
            r2 = 2
            r3 = 1
            n.m r4 = r12.f5049h
            if (r1 == 0) goto L26
            if (r1 == r3) goto L1e
            if (r1 != r2) goto L16
            java.lang.Object r1 = r12.f5048g
            k0.A r1 = (k0.C0390A) r1
            Y.d.o0(r13)
            goto L5a
        L16:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L1e:
            java.lang.Object r1 = r12.f5048g
            k0.A r1 = (k0.C0390A) r1
            Y.d.o0(r13)
            goto L39
        L26:
            Y.d.o0(r13)
            java.lang.Object r13 = r12.f5048g
            r1 = r13
            k0.A r1 = (k0.C0390A) r1
            r12.f5048g = r1
            r12.f5047f = r3
            java.lang.Object r13 = p.U0.c(r1, r12, r2)
            if (r13 != r0) goto L39
            return r0
        L39:
            k0.s r13 = (k0.s) r13
            long r5 = r13.f4459a
            k0.r r3 = new k0.r
            r3.<init>(r5)
            r4.f5064j = r3
            Y.c r3 = new Y.c
            long r5 = r13.f4461c
            r3.<init>(r5)
            r4.f5058d = r3
        L4d:
            r12.f5048g = r1
            r12.f5047f = r2
            k0.j r13 = k0.EnumC0402j.f4447e
            java.lang.Object r13 = r1.a(r13, r12)
            if (r13 != r0) goto L5a
            return r0
        L5a:
            k0.i r13 = (k0.C0401i) r13
            java.lang.Object r13 = r13.f4443a
            java.util.ArrayList r3 = new java.util.ArrayList
            int r5 = r13.size()
            r3.<init>(r5)
            int r5 = r13.size()
            r6 = 0
            r7 = r6
        L6d:
            if (r7 >= r5) goto L80
            java.lang.Object r8 = r13.get(r7)
            r9 = r8
            k0.s r9 = (k0.s) r9
            boolean r9 = r9.f4462d
            if (r9 == 0) goto L7d
            r3.add(r8)
        L7d:
            int r7 = r7 + 1
            goto L6d
        L80:
            int r13 = r3.size()
        L84:
            r5 = 0
            if (r6 >= r13) goto L9e
            java.lang.Object r7 = r3.get(r6)
            r8 = r7
            k0.s r8 = (k0.s) r8
            long r8 = r8.f4459a
            k0.r r10 = r4.f5064j
            if (r10 != 0) goto L95
            goto L9b
        L95:
            long r10 = r10.f4458a
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 == 0) goto L9f
        L9b:
            int r6 = r6 + 1
            goto L84
        L9e:
            r7 = r5
        L9f:
            k0.s r7 = (k0.s) r7
            if (r7 != 0) goto Laa
            java.lang.Object r13 = s1.l.Q(r3)
            r7 = r13
            k0.s r7 = (k0.s) r7
        Laa:
            if (r7 == 0) goto Lbe
            k0.r r13 = new k0.r
            long r8 = r7.f4459a
            r13.<init>(r8)
            r4.f5064j = r13
            Y.c r13 = new Y.c
            long r6 = r7.f4461c
            r13.<init>(r6)
            r4.f5058d = r13
        Lbe:
            boolean r13 = r3.isEmpty()
            if (r13 == 0) goto L4d
            r4.f5064j = r5
            r1.m r13 = r1.C0871m.f7018a
            return r13
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            k0.A r1 = (k0.C0390A) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            n.k r1 = (n.C0491k) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
