package f0;
/* renamed from: f0.g  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0328g extends f0.AbstractC0342u {

    /* renamed from: b  reason: collision with root package name */
    public Z.J f4088b;

    /* renamed from: c  reason: collision with root package name */
    public float f4089c;

    /* renamed from: d  reason: collision with root package name */
    public java.lang.Object f4090d;

    /* renamed from: e  reason: collision with root package name */
    public float f4091e;

    /* renamed from: f  reason: collision with root package name */
    public float f4092f;

    /* renamed from: g  reason: collision with root package name */
    public Z.J f4093g;

    /* renamed from: h  reason: collision with root package name */
    public int f4094h;

    /* renamed from: i  reason: collision with root package name */
    public int f4095i;

    /* renamed from: j  reason: collision with root package name */
    public float f4096j;

    /* renamed from: k  reason: collision with root package name */
    public float f4097k;

    /* renamed from: l  reason: collision with root package name */
    public float f4098l;

    /* renamed from: m  reason: collision with root package name */
    public float f4099m;

    /* renamed from: n  reason: collision with root package name */
    public boolean f4100n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f4101o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f4102p;

    /* renamed from: q  reason: collision with root package name */
    public b0.g f4103q;

    /* renamed from: r  reason: collision with root package name */
    public final Z.C0208i f4104r;

    /* renamed from: s  reason: collision with root package name */
    public Z.C0208i f4105s;

    /* renamed from: t  reason: collision with root package name */
    public final java.lang.Object f4106t;

    public C0328g() {
            r2 = this;
            r2.<init>()
            r0 = 1065353216(0x3f800000, float:1.0)
            r2.f4089c = r0
            int r1 = f0.AbstractC0346y.f4164a
            s1.t r1 = s1.t.f7169d
            r2.f4090d = r1
            r2.f4091e = r0
            r1 = 0
            r2.f4094h = r1
            r2.f4095i = r1
            r1 = 1082130432(0x40800000, float:4.0)
            r2.f4096j = r1
            r2.f4098l = r0
            r0 = 1
            r2.f4100n = r0
            r2.f4101o = r0
            Z.i r0 = Z.J.h()
            r2.f4104r = r0
            r2.f4105s = r0
            f0.f r0 = f0.C0327f.f4085f
            r1.d r0 = Y.h.y(r0)
            r2.f4106t = r0
            return
    }

    @Override // f0.AbstractC0342u
    public final void a(b0.InterfaceC0275d r14) {
            r13 = this;
            boolean r0 = r13.f4100n
            if (r0 == 0) goto Lf
            java.lang.Object r0 = r13.f4090d
            Z.i r1 = r13.f4104r
            Y.h.K(r0, r1)
            r13.e()
            goto L16
        Lf:
            boolean r0 = r13.f4102p
            if (r0 == 0) goto L16
            r13.e()
        L16:
            r0 = 0
            r13.f4100n = r0
            r13.f4102p = r0
            Z.J r3 = r13.f4088b
            if (r3 == 0) goto L2a
            Z.i r2 = r13.f4105s
            float r4 = r13.f4089c
            r6 = 56
            r5 = 0
            r1 = r14
            b0.InterfaceC0275d.o(r1, r2, r3, r4, r5, r6)
        L2a:
            Z.J r9 = r13.f4093g
            if (r9 == 0) goto L58
            b0.g r1 = r13.f4103q
            boolean r2 = r13.f4101o
            if (r2 != 0) goto L39
            if (r1 != 0) goto L37
            goto L39
        L37:
            r11 = r1
            goto L4e
        L39:
            b0.g r1 = new b0.g
            float r4 = r13.f4092f
            float r5 = r13.f4096j
            int r6 = r13.f4094h
            int r7 = r13.f4095i
            r8 = 16
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8)
            r13.f4103q = r1
            r13.f4101o = r0
            goto L37
        L4e:
            Z.i r8 = r13.f4105s
            float r10 = r13.f4091e
            r12 = 48
            r7 = r14
            b0.InterfaceC0275d.o(r7, r8, r9, r10, r11, r12)
        L58:
            return
    }

    public final void e() {
            r7 = this;
            float r0 = r7.f4097k
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            Z.i r2 = r7.f4104r
            r3 = 1065353216(0x3f800000, float:1.0)
            if (r0 != 0) goto L15
            float r0 = r7.f4098l
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 != 0) goto L15
            r7.f4105s = r2
            goto L94
        L15:
            Z.i r0 = r7.f4105s
            boolean r0 = D1.i.a(r0, r2)
            r4 = 0
            if (r0 == 0) goto L25
            Z.i r0 = Z.J.h()
            r7.f4105s = r0
            goto L40
        L25:
            Z.i r0 = r7.f4105s
            android.graphics.Path r0 = r0.f3271a
            android.graphics.Path$FillType r0 = r0.getFillType()
            android.graphics.Path$FillType r5 = android.graphics.Path.FillType.EVEN_ODD
            if (r0 != r5) goto L33
            r0 = 1
            goto L34
        L33:
            r0 = r4
        L34:
            Z.i r5 = r7.f4105s
            android.graphics.Path r5 = r5.f3271a
            r5.rewind()
            Z.i r5 = r7.f4105s
            r5.c(r0)
        L40:
            java.lang.Object r0 = r7.f4106t
            java.lang.Object r5 = r0.getValue()
            Z.j r5 = (Z.C0209j) r5
            if (r2 == 0) goto L50
            r5.getClass()
            android.graphics.Path r2 = r2.f3271a
            goto L51
        L50:
            r2 = 0
        L51:
            android.graphics.PathMeasure r5 = r5.f3274a
            r5.setPath(r2, r4)
            java.lang.Object r2 = r0.getValue()
            Z.j r2 = (Z.C0209j) r2
            android.graphics.PathMeasure r2 = r2.f3274a
            float r2 = r2.getLength()
            float r4 = r7.f4097k
            float r5 = r7.f4099m
            float r4 = r4 + r5
            float r4 = r4 % r3
            float r4 = r4 * r2
            float r6 = r7.f4098l
            float r6 = r6 + r5
            float r6 = r6 % r3
            float r6 = r6 * r2
            int r3 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r3 <= 0) goto L89
            java.lang.Object r3 = r0.getValue()
            Z.j r3 = (Z.C0209j) r3
            Z.i r5 = r7.f4105s
            r3.a(r4, r2, r5)
            java.lang.Object r0 = r0.getValue()
            Z.j r0 = (Z.C0209j) r0
            Z.i r2 = r7.f4105s
            r0.a(r1, r6, r2)
            goto L94
        L89:
            java.lang.Object r0 = r0.getValue()
            Z.j r0 = (Z.C0209j) r0
            Z.i r1 = r7.f4105s
            r0.a(r4, r6, r1)
        L94:
            return
    }

    public final java.lang.String toString() {
            r1 = this;
            Z.i r0 = r1.f4104r
            java.lang.String r0 = r0.toString()
            return r0
    }
}
