package I;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class e extends x1.h implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public java.lang.Object[] f1756f;

    /* renamed from: g  reason: collision with root package name */
    public long[] f1757g;

    /* renamed from: h  reason: collision with root package name */
    public int f1758h;

    /* renamed from: i  reason: collision with root package name */
    public int f1759i;

    /* renamed from: j  reason: collision with root package name */
    public int f1760j;

    /* renamed from: k  reason: collision with root package name */
    public int f1761k;

    /* renamed from: l  reason: collision with root package name */
    public long f1762l;

    /* renamed from: m  reason: collision with root package name */
    public int f1763m;

    /* renamed from: n  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f1764n;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ I.f f1765o;

    public e(I.f r1, v1.d r2) {
            r0 = this;
            r0.f1765o = r1
            r0.<init>(r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            I.e r0 = new I.e
            I.f r1 = r2.f1765o
            r0.<init>(r1, r4)
            r0.f1764n = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r21) {
            r20 = this;
            r0 = r20
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f1763m
            r3 = 1
            r4 = 0
            r5 = 8
            if (r2 == 0) goto L2c
            if (r2 != r3) goto L24
            int r2 = r0.f1761k
            int r6 = r0.f1760j
            long r7 = r0.f1762l
            int r9 = r0.f1759i
            int r10 = r0.f1758h
            long[] r11 = r0.f1757g
            java.lang.Object[] r12 = r0.f1756f
            java.lang.Object r13 = r0.f1764n
            K1.g r13 = (K1.g) r13
            Y.d.o0(r21)
            goto L88
        L24:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2c:
            Y.d.o0(r21)
            java.lang.Object r2 = r0.f1764n
            K1.g r2 = (K1.g) r2
            I.f r6 = r0.f1765o
            j.C r6 = r6.f1766d
            java.lang.Object[] r7 = r6.f4237b
            long[] r6 = r6.f4236a
            int r8 = r6.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto L96
            r9 = r4
        L41:
            r10 = r6[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L91
            int r12 = r9 - r8
            int r12 = ~r12
            int r12 = r12 >>> 31
            int r12 = 8 - r12
            r13 = r2
            r2 = r4
            r18 = r10
            r11 = r6
            r10 = r8
            r6 = r12
            r12 = r7
            r7 = r18
        L62:
            if (r2 >= r6) goto L8b
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r7
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L88
            int r4 = r9 << 3
            int r4 = r4 + r2
            r4 = r12[r4]
            r0.f1764n = r13
            r0.f1756f = r12
            r0.f1757g = r11
            r0.f1758h = r10
            r0.f1759i = r9
            r0.f1762l = r7
            r0.f1760j = r6
            r0.f1761k = r2
            r0.f1763m = r3
            r13.b(r4, r0)
            return r1
        L88:
            long r7 = r7 >> r5
            int r2 = r2 + r3
            goto L62
        L8b:
            if (r6 != r5) goto L96
            r8 = r10
            r6 = r11
            r7 = r12
            r2 = r13
        L91:
            if (r9 == r8) goto L96
            int r9 = r9 + 1
            goto L41
        L96:
            r1.m r1 = r1.C0871m.f7018a
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            K1.g r1 = (K1.g) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            I.e r1 = (I.e) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
