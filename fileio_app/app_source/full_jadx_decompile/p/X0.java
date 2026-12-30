package p;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class X0 extends D1.j implements kotlin.jvm.functions.Function1 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f5715e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ float f5716f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5717g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ java.lang.Object f5718h;

    public X0(float r2, A.Z r3, Z.C0211l r4) {
            r1 = this;
            r0 = 1
            r1.f5715e = r0
            r1.f5716f = r2
            r1.f5717g = r3
            r1.f5718h = r4
            r2 = 1
            r1.<init>(r2)
            return
    }

    public X0(p.Y0 r2, float r3, kotlin.jvm.functions.Function1 r4) {
            r1 = this;
            r0 = 0
            r1.f5715e = r0
            r1.f5717g = r2
            r1.f5716f = r3
            r1.f5718h = r4
            r2 = 1
            r1.<init>(r2)
            return
    }

    @Override // kotlin.jvm.functions.Function1
    public final java.lang.Object invoke(java.lang.Object r14) {
            r13 = this;
            int r0 = r13.f5715e
            switch(r0) {
                case 0: goto L6c;
                default: goto L5;
            }
        L5:
            q0.F r14 = (q0.C0745F) r14
            r14.a()
            float r0 = r13.f5716f
            java.lang.Object r1 = r13.f5717g
            A.Z r1 = (A.Z) r1
            java.lang.Object r2 = r13.f5718h
            Z.l r2 = (Z.C0211l) r2
            b0.b r3 = r14.f6130d
            F0.n r3 = r3.f3754e
            long r4 = r3.p()
            Z.p r6 = r3.h()
            r6.h()
            java.lang.Object r6 = r3.f1269b     // Catch: java.lang.Throwable -> L60
            A.Z r6 = (A.Z) r6     // Catch: java.lang.Throwable -> L60
            r7 = 0
            r6.C(r0, r7)     // Catch: java.lang.Throwable -> L60
            java.lang.Object r0 = r6.f81e     // Catch: java.lang.Throwable -> L60
            F0.n r0 = (F0.n) r0     // Catch: java.lang.Throwable -> L60
            Z.p r0 = r0.h()     // Catch: java.lang.Throwable -> L60
            r6 = 0
            float r8 = Y.c.d(r6)     // Catch: java.lang.Throwable -> L60
            float r9 = Y.c.e(r6)     // Catch: java.lang.Throwable -> L60
            r0.q(r8, r9)     // Catch: java.lang.Throwable -> L60
            r0.r()     // Catch: java.lang.Throwable -> L60
            float r8 = Y.c.d(r6)     // Catch: java.lang.Throwable -> L60
            float r8 = -r8
            float r6 = Y.c.e(r6)     // Catch: java.lang.Throwable -> L60
            float r6 = -r6
            r0.q(r8, r6)     // Catch: java.lang.Throwable -> L60
            b0.InterfaceC0275d.y(r14, r1, r2)     // Catch: java.lang.Throwable -> L60
            Z.p r14 = r3.h()
            r14.b()
            r3.A(r4)
            r1.m r14 = r1.C0871m.f7018a
            return r14
        L60:
            r14 = move-exception
            Z.p r0 = r3.h()
            r0.b()
            r3.A(r4)
            throw r14
        L6c:
            java.lang.Number r14 = (java.lang.Number) r14
            long r0 = r14.longValue()
            java.lang.Object r14 = r13.f5717g
            p.Y0 r14 = (p.Y0) r14
            long r2 = r14.f5721b
            r4 = -9223372036854775808
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 != 0) goto L80
            r14.f5721b = r0
        L80:
            m.k r2 = new m.k
            float r3 = r14.f5724e
            r2.<init>(r3)
            r4 = 0
            float r5 = r13.f5716f
            int r4 = (r5 > r4 ? 1 : (r5 == r4 ? 0 : -1))
            m.k r9 = p.Y0.f5719f
            if (r4 != 0) goto L9f
            m.k r4 = new m.k
            r4.<init>(r3)
            m.k r3 = r14.f5722c
            m.o0 r5 = r14.f5720a
            long r3 = r5.b(r4, r9, r3)
        L9d:
            r10 = r3
            goto Lb1
        L9f:
            long r3 = r14.f5721b
            long r3 = r0 - r3
            float r3 = (float) r3
            float r3 = r3 / r5
            double r3 = (double) r3
            boolean r5 = java.lang.Double.isNaN(r3)
            if (r5 != 0) goto Le4
            long r3 = java.lang.Math.round(r3)
            goto L9d
        Lb1:
            m.k r8 = r14.f5722c
            m.o0 r3 = r14.f5720a
            r4 = r10
            r6 = r2
            r7 = r9
            m.o r3 = r3.f(r4, r6, r7, r8)
            m.k r3 = (m.C0461k) r3
            float r12 = r3.f4846a
            m.k r8 = r14.f5722c
            m.o0 r3 = r14.f5720a
            r4 = r10
            r6 = r2
            r7 = r9
            m.o r2 = r3.d(r4, r6, r7, r8)
            m.k r2 = (m.C0461k) r2
            r14.f5722c = r2
            r14.f5721b = r0
            float r0 = r14.f5724e
            float r0 = r0 - r12
            r14.f5724e = r12
            java.lang.Float r14 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r13.f5718h
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            r0.invoke(r14)
            r1.m r14 = r1.C0871m.f7018a
            return r14
        Le4:
            java.lang.IllegalArgumentException r14 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Cannot round NaN value."
            r14.<init>(r0)
            throw r14
    }
}
