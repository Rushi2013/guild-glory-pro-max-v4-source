package D;
/* renamed from: D.d0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0053d0 extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ long f657e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ b0.g f658f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ m.D f659g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ m.D f660h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ m.D f661i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ m.D f662j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ float f663k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ long f664l;

    public C0053d0(long r1, b0.g r3, m.D r4, m.D r5, m.D r6, m.D r7, float r8, long r9) {
            r0 = this;
            r0.f657e = r1
            r0.f658f = r3
            r0.f659g = r4
            r0.f660h = r5
            r0.f661i = r6
            r0.f662j = r7
            r0.f663k = r8
            r0.f664l = r9
            r1 = 1
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r8) {
            r7 = this;
            b0.d r8 = (b0.InterfaceC0275d) r8
            b0.g r6 = r7.f658f
            r1 = 0
            r2 = 1135869952(0x43b40000, float:360.0)
            long r3 = r7.f657e
            r0 = r8
            r5 = r6
            D.i0.d(r0, r1, r2, r3, r5)
            m.D r0 = r7.f659g
            G.j0 r0 = r0.f4653g
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r1 = 1129840640(0x43580000, float:216.0)
            float r0 = r0 * r1
            r1 = 1135869952(0x43b40000, float:360.0)
            float r0 = r0 % r1
            m.D r1 = r7.f660h
            G.j0 r1 = r1.f4653g
            java.lang.Object r1 = r1.getValue()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            m.D r2 = r7.f661i
            G.j0 r3 = r2.f4653g
            java.lang.Object r3 = r3.getValue()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            float r1 = r1 - r3
            float r1 = java.lang.Math.abs(r1)
            r3 = -1028390912(0xffffffffc2b40000, float:-90.0)
            float r0 = r0 + r3
            m.D r3 = r7.f662j
            G.j0 r3 = r3.f4653g
            java.lang.Object r3 = r3.getValue()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            float r3 = r3 + r0
            G.j0 r0 = r2.f4653g
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r0 = r0 + r3
            r2 = 0
            int r3 = r6.f3761d
            boolean r2 = Z.J.p(r3, r2)
            if (r2 == 0) goto L6d
            r2 = 0
            goto L7c
        L6d:
            r2 = 2
            float r2 = (float) r2
            float r3 = D.i0.f713e
            float r3 = r3 / r2
            float r2 = r7.f663k
            float r2 = r2 / r3
            r3 = 1113927393(0x42652ee1, float:57.29578)
            float r2 = r2 * r3
            r3 = 1073741824(0x40000000, float:2.0)
            float r2 = r2 / r3
        L7c:
            float r2 = r2 + r0
            r0 = 1036831949(0x3dcccccd, float:0.1)
            float r3 = java.lang.Math.max(r1, r0)
            long r4 = r7.f664l
            r0 = r8
            r1 = r2
            r2 = r3
            r3 = r4
            r5 = r6
            D.i0.d(r0, r1, r2, r3, r5)
            r1.m r8 = r1.C0871m.f7018a
            return r8
    }
}
