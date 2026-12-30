package j;
/* renamed from: j.A  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0372A extends x1.h implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public K1.e f4222f;

    /* renamed from: g  reason: collision with root package name */
    public j.C f4223g;

    /* renamed from: h  reason: collision with root package name */
    public long[] f4224h;

    /* renamed from: i  reason: collision with root package name */
    public int f4225i;

    /* renamed from: j  reason: collision with root package name */
    public int f4226j;

    /* renamed from: k  reason: collision with root package name */
    public int f4227k;

    /* renamed from: l  reason: collision with root package name */
    public int f4228l;

    /* renamed from: m  reason: collision with root package name */
    public long f4229m;

    /* renamed from: n  reason: collision with root package name */
    public int f4230n;

    /* renamed from: o  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f4231o;

    /* renamed from: p  reason: collision with root package name */
    public final /* synthetic */ j.C f4232p;

    /* renamed from: q  reason: collision with root package name */
    public final /* synthetic */ K1.e f4233q;

    public C0372A(j.C r1, K1.e r2, v1.d r3) {
            r0 = this;
            r0.f4232p = r1
            r0.f4233q = r2
            r0.<init>(r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r4, v1.d r5) {
            r3 = this;
            j.A r0 = new j.A
            j.C r1 = r3.f4232p
            K1.e r2 = r3.f4233q
            r0.<init>(r1, r2, r5)
            r0.f4231o = r4
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r22) {
            r21 = this;
            r0 = r21
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f4230n
            r3 = 1
            r4 = 0
            r5 = 8
            if (r2 == 0) goto L2f
            if (r2 != r3) goto L27
            int r2 = r0.f4228l
            int r6 = r0.f4227k
            long r7 = r0.f4229m
            int r9 = r0.f4226j
            int r10 = r0.f4225i
            long[] r11 = r0.f4224h
            j.C r12 = r0.f4223g
            K1.e r13 = r0.f4222f
            java.lang.Object r14 = r0.f4231o
            K1.g r14 = (K1.g) r14
            Y.d.o0(r22)
            goto L91
        L27:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2f:
            Y.d.o0(r22)
            java.lang.Object r2 = r0.f4231o
            K1.g r2 = (K1.g) r2
            j.C r6 = r0.f4232p
            long[] r7 = r6.f4236a
            int r8 = r7.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto La1
            K1.e r9 = r0.f4233q
            r10 = r4
        L42:
            r11 = r7[r10]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto L9c
            int r13 = r10 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            int r13 = 8 - r13
            r14 = r2
            r2 = r4
            r19 = r11
            r12 = r6
            r11 = r7
            r6 = r13
            r13 = r9
            r9 = r10
            r10 = r8
            r7 = r19
        L65:
            if (r2 >= r6) goto L94
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r7
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L91
            int r4 = r9 << 3
            int r4 = r4 + r2
            r13.f1856f = r4
            java.lang.Object[] r5 = r12.f4237b
            r4 = r5[r4]
            r0.f4231o = r14
            r0.f4222f = r13
            r0.f4223g = r12
            r0.f4224h = r11
            r0.f4225i = r10
            r0.f4226j = r9
            r0.f4229m = r7
            r0.f4227k = r6
            r0.f4228l = r2
            r0.f4230n = r3
            r14.b(r4, r0)
            return r1
        L91:
            long r7 = r7 >> r5
            int r2 = r2 + r3
            goto L65
        L94:
            if (r6 != r5) goto La1
            r8 = r10
            r7 = r11
            r6 = r12
            r2 = r14
            r10 = r9
            r9 = r13
        L9c:
            if (r10 == r8) goto La1
            int r10 = r10 + 1
            goto L42
        La1:
            r1.m r1 = r1.C0871m.f7018a
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            K1.g r1 = (K1.g) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            j.A r1 = (j.C0372A) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
