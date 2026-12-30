package A;
/* renamed from: A.u  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0023u extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ A.C0019p f194e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f195f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ int f196g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ A.V f197h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f198i;

    public C0023u(A.C0019p r1, int r2, int r3, A.V r4, r1.InterfaceC0862d r5) {
            r0 = this;
            r0.f194e = r1
            r0.f195f = r2
            r0.f196g = r3
            r0.f197h = r4
            r0.f198i = r5
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r15 = this;
            r0 = 1
            java.lang.Object r1 = r15.f198i
            java.lang.Object r1 = r1.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            A.V r2 = r15.f197h
            int r3 = r2.c()
            r4 = 0
            if (r3 != r0) goto L18
            r3 = r0
            goto L19
        L18:
            r3 = r4
        L19:
            A.p r5 = r15.f194e
            java.lang.Object r6 = r5.f179e
            z0.D r6 = (z0.C1000D) r6
            int r7 = r15.f195f
            long r8 = r6.k(r7)
            int r10 = z0.C1002F.f8106c
            r10 = 32
            long r10 = r8 >> r10
            int r10 = (int) r10
            int r11 = r6.e(r10)
            z0.m r12 = r6.f8096b
            int r12 = r12.f8158f
            if (r11 != r1) goto L37
            goto L44
        L37:
            if (r1 < r12) goto L40
            int r10 = r12 + (-1)
            int r10 = r6.h(r10)
            goto L44
        L40:
            int r10 = r6.h(r1)
        L44:
            r13 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r8 = r8 & r13
            int r8 = (int) r8
            int r9 = r6.e(r8)
            if (r9 != r1) goto L52
            goto L5e
        L52:
            if (r1 < r12) goto L5a
            int r12 = r12 - r0
            int r8 = r6.d(r12, r4)
            goto L5e
        L5a:
            int r8 = r6.d(r1, r4)
        L5e:
            int r0 = r15.f196g
            if (r10 != r0) goto L67
            A.q r0 = r5.a(r8)
            goto L7d
        L67:
            if (r8 != r0) goto L6e
            A.q r0 = r5.a(r10)
            goto L7d
        L6e:
            boolean r0 = r2.f64b
            r0 = r0 ^ r3
            if (r0 == 0) goto L76
            if (r7 > r8) goto L78
            goto L79
        L76:
            if (r7 < r10) goto L79
        L78:
            r10 = r8
        L79:
            A.q r0 = r5.a(r10)
        L7d:
            return r0
    }
}
