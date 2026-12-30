package f0;
/* renamed from: f0.B  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0321B extends f0.AbstractC0347z {

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.String f4015d;

    /* renamed from: e  reason: collision with root package name */
    public final java.util.ArrayList f4016e;

    /* renamed from: f  reason: collision with root package name */
    public final int f4017f;

    /* renamed from: g  reason: collision with root package name */
    public final Z.J f4018g;

    /* renamed from: h  reason: collision with root package name */
    public final float f4019h;

    /* renamed from: i  reason: collision with root package name */
    public final Z.J f4020i;

    /* renamed from: j  reason: collision with root package name */
    public final float f4021j;

    /* renamed from: k  reason: collision with root package name */
    public final float f4022k;

    /* renamed from: l  reason: collision with root package name */
    public final int f4023l;

    /* renamed from: m  reason: collision with root package name */
    public final int f4024m;

    /* renamed from: n  reason: collision with root package name */
    public final float f4025n;

    /* renamed from: o  reason: collision with root package name */
    public final float f4026o;

    /* renamed from: p  reason: collision with root package name */
    public final float f4027p;

    /* renamed from: q  reason: collision with root package name */
    public final float f4028q;

    public C0321B(java.lang.String r1, java.util.ArrayList r2, int r3, Z.J r4, float r5, Z.J r6, float r7, float r8, int r9, int r10, float r11, float r12, float r13, float r14) {
            r0 = this;
            r0.<init>()
            r0.f4015d = r1
            r0.f4016e = r2
            r0.f4017f = r3
            r0.f4018g = r4
            r0.f4019h = r5
            r0.f4020i = r6
            r0.f4021j = r7
            r0.f4022k = r8
            r0.f4023l = r9
            r0.f4024m = r10
            r0.f4025n = r11
            r0.f4026o = r12
            r0.f4027p = r13
            r0.f4028q = r14
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            r1 = 0
            if (r5 == 0) goto L94
            java.lang.Class r2 = r5.getClass()
            java.lang.Class<f0.B> r3 = f0.C0321B.class
            if (r3 == r2) goto L11
            goto L94
        L11:
            f0.B r5 = (f0.C0321B) r5
            java.lang.String r2 = r4.f4015d
            java.lang.String r3 = r5.f4015d
            boolean r2 = D1.i.a(r2, r3)
            if (r2 != 0) goto L1e
            return r1
        L1e:
            Z.J r2 = r4.f4018g
            Z.J r3 = r5.f4018g
            boolean r2 = D1.i.a(r2, r3)
            if (r2 != 0) goto L29
            return r1
        L29:
            float r2 = r4.f4019h
            float r3 = r5.f4019h
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L94
            Z.J r2 = r4.f4020i
            Z.J r3 = r5.f4020i
            boolean r2 = D1.i.a(r2, r3)
            if (r2 != 0) goto L3c
            return r1
        L3c:
            float r2 = r4.f4021j
            float r3 = r5.f4021j
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L94
            float r2 = r4.f4022k
            float r3 = r5.f4022k
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L94
            int r2 = r4.f4023l
            int r3 = r5.f4023l
            boolean r2 = Z.J.p(r2, r3)
            if (r2 != 0) goto L57
            return r1
        L57:
            int r2 = r4.f4024m
            int r3 = r5.f4024m
            boolean r2 = Z.J.q(r2, r3)
            if (r2 != 0) goto L62
            return r1
        L62:
            float r2 = r4.f4025n
            float r3 = r5.f4025n
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L94
            float r2 = r4.f4026o
            float r3 = r5.f4026o
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L94
            float r2 = r4.f4027p
            float r3 = r5.f4027p
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L94
            float r2 = r4.f4028q
            float r3 = r5.f4028q
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 != 0) goto L94
            int r2 = r4.f4017f
            int r3 = r5.f4017f
            if (r2 != r3) goto L94
            java.util.ArrayList r2 = r4.f4016e
            java.util.ArrayList r5 = r5.f4016e
            boolean r5 = D1.i.a(r2, r5)
            if (r5 != 0) goto L93
            return r1
        L93:
            return r0
        L94:
            return r1
    }

    public final int hashCode() {
            r4 = this;
            java.lang.String r0 = r4.f4015d
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            java.util.ArrayList r2 = r4.f4016e
            int r2 = r2.hashCode()
            int r2 = r2 + r0
            int r2 = r2 * r1
            r0 = 0
            Z.J r3 = r4.f4018g
            if (r3 == 0) goto L1b
            int r3 = r3.hashCode()
            goto L1c
        L1b:
            r3 = r0
        L1c:
            int r2 = r2 + r3
            int r2 = r2 * r1
            float r3 = r4.f4019h
            int r2 = A.AbstractC0016m.a(r3, r2, r1)
            Z.J r3 = r4.f4020i
            if (r3 == 0) goto L2c
            int r0 = r3.hashCode()
        L2c:
            int r2 = r2 + r0
            int r2 = r2 * r1
            float r0 = r4.f4021j
            int r0 = A.AbstractC0016m.a(r0, r2, r1)
            float r2 = r4.f4022k
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            int r2 = r4.f4023l
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            int r2 = r4.f4024m
            int r0 = m.AbstractC0457g.a(r2, r0, r1)
            float r2 = r4.f4025n
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r4.f4026o
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r4.f4027p
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r4.f4028q
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            int r1 = r4.f4017f
            int r1 = java.lang.Integer.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }
}
