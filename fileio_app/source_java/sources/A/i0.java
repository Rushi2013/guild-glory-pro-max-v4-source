package A;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class i0 extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f157e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ L0.b f158f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ G.InterfaceC0088c0 f159g;

    public /* synthetic */ i0(L0.b r1, G.InterfaceC0088c0 r2, int r3) {
            r0 = this;
            r0.f157e = r3
            r0.f158f = r1
            r0.f159g = r2
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r14) {
            r13 = this;
            int r0 = r13.f157e
            switch(r0) {
                case 0: goto L4f;
                default: goto L5;
            }
        L5:
            kotlin.jvm.functions.Function0 r14 = (kotlin.jvm.functions.Function0) r14
            S.n r0 = S.n.f2860a
            A.h0 r2 = new A.h0
            r1 = 0
            r2.<init>(r1, r14)
            A.i0 r4 = new A.i0
            L0.b r14 = r13.f158f
            G.c0 r1 = r13.f159g
            r3 = 0
            r4.<init>(r14, r1, r3)
            boolean r14 = n.U.a()
            if (r14 == 0) goto L47
            int r14 = android.os.Build.VERSION.SDK_INT
            r1 = 28
            if (r14 != r1) goto L29
            n.g0 r14 = n.g0.f5035a
        L27:
            r12 = r14
            goto L2c
        L29:
            n.i0 r14 = n.i0.f5040a
            goto L27
        L2c:
            boolean r14 = n.U.a()
            if (r14 == 0) goto L46
            androidx.compose.foundation.MagnifierElement r0 = new androidx.compose.foundation.MagnifierElement
            r7 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r9 = 2143289344(0x7fc00000, float:NaN)
            r3 = 0
            r5 = 2143289344(0x7fc00000, float:NaN)
            r6 = 1
            r10 = 2143289344(0x7fc00000, float:NaN)
            r11 = 1
            r1 = r0
            r1.<init>(r2, r3, r4, r5, r6, r7, r9, r10, r11, r12)
        L46:
            return r0
        L47:
            java.lang.UnsupportedOperationException r14 = new java.lang.UnsupportedOperationException
            java.lang.String r0 = "Magnifier is only supported on API level 28 and higher."
            r14.<init>(r0)
            throw r14
        L4f:
            L0.g r14 = (L0.g) r14
            long r0 = r14.f1909a
            r14 = 32
            long r2 = r0 >> r14
            int r14 = (int) r2
            float r14 = java.lang.Float.intBitsToFloat(r14)
            L0.b r2 = r13.f158f
            int r14 = r2.k(r14)
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r3
            int r0 = (int) r0
            float r0 = java.lang.Float.intBitsToFloat(r0)
            int r0 = r2.k(r0)
            long r0 = i0.c.c(r14, r0)
            L0.j r14 = new L0.j
            r14.<init>(r0)
            G.c0 r0 = r13.f159g
            r0.setValue(r14)
            r1.m r14 = r1.C0871m.f7018a
            return r14
    }
}
