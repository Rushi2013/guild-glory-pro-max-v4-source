package m;
/* renamed from: m.t  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0469t implements m.InterfaceC0456f {

    /* renamed from: a  reason: collision with root package name */
    public final c1.t f4904a;

    /* renamed from: b  reason: collision with root package name */
    public final y.s f4905b;

    /* renamed from: c  reason: collision with root package name */
    public final java.lang.Object f4906c;

    /* renamed from: d  reason: collision with root package name */
    public final m.AbstractC0465o f4907d;

    /* renamed from: e  reason: collision with root package name */
    public final m.AbstractC0465o f4908e;

    /* renamed from: f  reason: collision with root package name */
    public final m.AbstractC0465o f4909f;

    /* renamed from: g  reason: collision with root package name */
    public final java.lang.Object f4910g;

    /* renamed from: h  reason: collision with root package name */
    public final long f4911h;

    public C0469t(m.C0470u r20, y.s r21, java.lang.Object r22, m.AbstractC0465o r23) {
            r19 = this;
            r0 = r19
            r1 = r21
            r2 = r22
            r3 = r23
            c1.t r4 = new c1.t
            r5 = r20
            A.Z r5 = r5.f4925a
            r4.<init>(r5)
            r19.<init>()
            r0.f4904a = r4
            r0.f4905b = r1
            r0.f4906c = r2
            java.lang.Object r5 = r1.f7949e
            kotlin.jvm.functions.Function1 r5 = (kotlin.jvm.functions.Function1) r5
            java.lang.Object r2 = r5.invoke(r2)
            m.o r2 = (m.AbstractC0465o) r2
            r0.f4907d = r2
            m.o r5 = m.AbstractC0455e.f(r23)
            r0.f4908e = r5
            java.lang.Object r5 = r4.f3947g
            m.o r5 = (m.AbstractC0465o) r5
            if (r5 != 0) goto L38
            m.o r5 = r2.c()
            r4.f3947g = r5
        L38:
            java.lang.Object r5 = r4.f3947g
            m.o r5 = (m.AbstractC0465o) r5
            java.lang.String r7 = "targetVector"
            if (r5 == 0) goto L136
            int r5 = r5.b()
            r9 = 0
        L45:
            r10 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            if (r9 >= r5) goto L92
            java.lang.Object r12 = r4.f3947g
            m.o r12 = (m.AbstractC0465o) r12
            if (r12 == 0) goto L8b
            float r13 = r2.a(r9)
            float r14 = r3.a(r9)
            java.lang.Object r15 = r4.f3944d
            A.Z r15 = (A.Z) r15
            java.lang.Object r15 = r15.f81e
            l.H r15 = (l.C0422H) r15
            double r16 = r15.b(r14)
            float r8 = l.AbstractC0423I.f4545a
            r18 = r7
            double r6 = (double) r8
            double r10 = r6 - r10
            float r8 = r15.f4543a
            float r15 = r15.f4544b
            float r8 = r8 * r15
            r15 = r2
            double r2 = (double) r8
            double r6 = r6 / r10
            double r6 = r6 * r16
            double r6 = java.lang.Math.exp(r6)
            double r6 = r6 * r2
            float r2 = (float) r6
            float r3 = java.lang.Math.signum(r14)
            float r3 = r3 * r2
            float r3 = r3 + r13
            r12.e(r3, r9)
            int r9 = r9 + 1
            r3 = r23
            r2 = r15
            r7 = r18
            goto L45
        L8b:
            r18 = r7
            D1.i.h(r18)
            r1 = 0
            throw r1
        L92:
            r18 = r7
            java.lang.Object r2 = r4.f3947g
            m.o r2 = (m.AbstractC0465o) r2
            if (r2 == 0) goto L131
            java.lang.Object r1 = r1.f7950f
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Object r1 = r1.invoke(r2)
            r0.f4910g = r1
            c1.t r1 = r0.f4904a
            m.o r2 = r0.f4907d
            java.lang.Object r3 = r1.f3946f
            m.o r3 = (m.AbstractC0465o) r3
            if (r3 != 0) goto Lb4
            m.o r3 = r2.c()
            r1.f3946f = r3
        Lb4:
            java.lang.Object r3 = r1.f3946f
            m.o r3 = (m.AbstractC0465o) r3
            if (r3 == 0) goto L12a
            int r3 = r3.b()
            r4 = 0
            r6 = 0
        Lc1:
            if (r6 >= r3) goto Lf3
            r2.getClass()
            r7 = r23
            float r8 = r7.a(r6)
            java.lang.Object r9 = r1.f3944d
            A.Z r9 = (A.Z) r9
            java.lang.Object r9 = r9.f81e
            l.H r9 = (l.C0422H) r9
            double r8 = r9.b(r8)
            float r12 = l.AbstractC0423I.f4545a
            double r12 = (double) r12
            double r12 = r12 - r10
            double r8 = r8 / r12
            double r8 = java.lang.Math.exp(r8)
            r12 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r8 = r8 * r12
            long r8 = (long) r8
            r12 = 1000000(0xf4240, double:4.940656E-318)
            long r8 = r8 * r12
            long r4 = java.lang.Math.max(r4, r8)
            int r6 = r6 + 1
            goto Lc1
        Lf3:
            r7 = r23
            r0.f4911h = r4
            c1.t r1 = r0.f4904a
            m.o r2 = r0.f4907d
            m.o r1 = r1.c(r4, r2, r7)
            m.o r1 = m.AbstractC0455e.f(r1)
            r0.f4909f = r1
            int r1 = r1.b()
            r8 = 0
        L10a:
            if (r8 >= r1) goto L129
            m.o r2 = r0.f4909f
            float r3 = r2.a(r8)
            c1.t r4 = r0.f4904a
            r4.getClass()
            c1.t r4 = r0.f4904a
            r4.getClass()
            r4 = 0
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            float r3 = a.AbstractC0220a.t(r3, r5, r4)
            r2.e(r3, r8)
            int r8 = r8 + 1
            goto L10a
        L129:
            return
        L12a:
            java.lang.String r1 = "velocityVector"
            D1.i.h(r1)
            r1 = 0
            throw r1
        L131:
            r1 = 0
            D1.i.h(r18)
            throw r1
        L136:
            r18 = r7
            r1 = 0
            D1.i.h(r18)
            throw r1
    }

    @Override // m.InterfaceC0456f
    public final boolean a() {
            r1 = this;
            r0 = 0
            return r0
    }

    @Override // m.InterfaceC0456f
    public final java.lang.Object b(long r18) {
            r17 = this;
            r0 = r17
            boolean r1 = r17.f(r18)
            if (r1 != 0) goto L97
            y.s r1 = r0.f4905b
            java.lang.Object r1 = r1.f7950f
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            c1.t r2 = r0.f4904a
            java.lang.Object r3 = r2.f3945e
            m.o r3 = (m.AbstractC0465o) r3
            m.o r4 = r0.f4907d
            if (r3 != 0) goto L1e
            m.o r3 = r4.c()
            r2.f3945e = r3
        L1e:
            java.lang.Object r3 = r2.f3945e
            m.o r3 = (m.AbstractC0465o) r3
            java.lang.String r6 = "valueVector"
            if (r3 == 0) goto L90
            int r3 = r3.b()
            r7 = 0
        L2b:
            if (r7 >= r3) goto L7e
            java.lang.Object r8 = r2.f3945e
            m.o r8 = (m.AbstractC0465o) r8
            if (r8 == 0) goto L77
            float r9 = r4.a(r7)
            m.o r10 = r0.f4908e
            float r10 = r10.a(r7)
            java.lang.Object r11 = r2.f3944d
            A.Z r11 = (A.Z) r11
            r12 = 1000000(0xf4240, double:4.940656E-318)
            long r12 = r18 / r12
            java.lang.Object r11 = r11.f81e
            l.H r11 = (l.C0422H) r11
            l.G r10 = r11.a(r10)
            r14 = 0
            r16 = r6
            long r5 = r10.f4542c
            int r14 = (r5 > r14 ? 1 : (r5 == r14 ? 0 : -1))
            if (r14 <= 0) goto L5c
            float r12 = (float) r12
            float r5 = (float) r5
            float r12 = r12 / r5
            goto L5e
        L5c:
            r12 = 1065353216(0x3f800000, float:1.0)
        L5e:
            float r5 = r10.f4540a
            float r5 = java.lang.Math.signum(r5)
            float r6 = r10.f4541b
            float r5 = r5 * r6
            l.a r6 = l.AbstractC0428b.a(r12)
            float r6 = r6.f4552a
            float r5 = r5 * r6
            float r5 = r5 + r9
            r8.e(r5, r7)
            int r7 = r7 + 1
            r6 = r16
            goto L2b
        L77:
            r16 = r6
            D1.i.h(r16)
            r3 = 0
            throw r3
        L7e:
            r16 = r6
            r3 = 0
            java.lang.Object r2 = r2.f3945e
            m.o r2 = (m.AbstractC0465o) r2
            if (r2 == 0) goto L8c
            java.lang.Object r1 = r1.invoke(r2)
            return r1
        L8c:
            D1.i.h(r16)
            throw r3
        L90:
            r16 = r6
            r3 = 0
            D1.i.h(r16)
            throw r3
        L97:
            java.lang.Object r1 = r0.f4910g
            return r1
    }

    @Override // m.InterfaceC0456f
    public final long c() {
            r2 = this;
            long r0 = r2.f4911h
            return r0
    }

    @Override // m.InterfaceC0456f
    public final y.s d() {
            r1 = this;
            y.s r0 = r1.f4905b
            return r0
    }

    @Override // m.InterfaceC0456f
    public final java.lang.Object e() {
            r1 = this;
            java.lang.Object r0 = r1.f4910g
            return r0
    }

    @Override // m.InterfaceC0456f
    public final m.AbstractC0465o g(long r4) {
            r3 = this;
            boolean r0 = r3.f(r4)
            if (r0 != 0) goto L11
            m.o r0 = r3.f4907d
            m.o r1 = r3.f4908e
            c1.t r2 = r3.f4904a
            m.o r4 = r2.c(r4, r0, r1)
            return r4
        L11:
            m.o r4 = r3.f4909f
            return r4
    }
}
