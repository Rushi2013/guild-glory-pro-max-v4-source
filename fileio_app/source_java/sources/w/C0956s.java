package w;
/* renamed from: w.s  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0956s extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f7676h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ u.C0919c f7677i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ F0.y f7678j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ w.Q f7679k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ w.p0 f7680l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ D.N f7681m;

    public C0956s(u.C0919c r1, F0.y r2, w.Q r3, w.p0 r4, D.N r5, v1.d r6) {
            r0 = this;
            r0.f7677i = r1
            r0.f7678j = r2
            r0.f7679k = r3
            r0.f7680l = r4
            r0.f7681m = r5
            r1 = 2
            r0.<init>(r1, r6)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r8, v1.d r9) {
            r7 = this;
            w.s r8 = new w.s
            w.p0 r4 = r7.f7680l
            D.N r5 = r7.f7681m
            u.c r1 = r7.f7677i
            F0.y r2 = r7.f7678j
            w.Q r3 = r7.f7679k
            r0 = r8
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return r8
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r8) {
            r7 = this;
            w1.a r0 = w1.a.f7763d
            int r1 = r7.f7676h
            r1.m r2 = r1.C0871m.f7018a
            r3 = 1
            if (r1 == 0) goto L17
            if (r1 != r3) goto Lf
            Y.d.o0(r8)
            goto L71
        Lf:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L17:
            Y.d.o0(r8)
            w.Q r8 = r7.f7679k
            w.Y r8 = r8.f7404a
            w.p0 r1 = r7.f7680l
            z0.D r1 = r1.f7642a
            r7.f7676h = r3
            F0.y r4 = r7.f7678j
            long r4 = r4.f1290b
            int r4 = z0.C1002F.d(r4)
            D.N r5 = r7.f7681m
            r5.a(r4)
            z0.C r5 = r1.f8095a
            z0.f r5 = r5.f8085a
            java.lang.String r5 = r5.f8132a
            int r5 = r5.length()
            if (r4 >= r5) goto L42
            Y.e r8 = r1.b(r4)
            goto L64
        L42:
            if (r4 == 0) goto L4a
            int r4 = r4 - r3
            Y.e r8 = r1.b(r4)
            goto L64
        L4a:
            L0.b r1 = r8.f7474g
            E0.e r3 = r8.f7475h
            z0.G r8 = r8.f7469b
            long r3 = w.c0.b(r8, r1, r3)
            Y.e r8 = new Y.e
            r5 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r5
            int r1 = (int) r3
            float r1 = (float) r1
            r3 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            r8.<init>(r3, r3, r4, r1)
        L64:
            u.c r1 = r7.f7677i
            java.lang.Object r8 = r1.a(r8, r7)
            if (r8 != r0) goto L6d
            goto L6e
        L6d:
            r8 = r2
        L6e:
            if (r8 != r0) goto L71
            return r0
        L71:
            return r2
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            w.s r1 = (w.C0956s) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
