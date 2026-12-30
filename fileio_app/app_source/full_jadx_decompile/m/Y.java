package m;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class Y implements m.InterfaceC0456f {

    /* renamed from: a  reason: collision with root package name */
    public final m.o0 f4746a;

    /* renamed from: b  reason: collision with root package name */
    public final y.s f4747b;

    /* renamed from: c  reason: collision with root package name */
    public final java.lang.Object f4748c;

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.Object f4749d;

    /* renamed from: e  reason: collision with root package name */
    public final m.AbstractC0465o f4750e;

    /* renamed from: f  reason: collision with root package name */
    public final m.AbstractC0465o f4751f;

    /* renamed from: g  reason: collision with root package name */
    public final m.AbstractC0465o f4752g;

    /* renamed from: h  reason: collision with root package name */
    public long f4753h;

    /* renamed from: i  reason: collision with root package name */
    public m.AbstractC0465o f4754i;

    public Y(m.InterfaceC0459i r1, y.s r2, java.lang.Object r3, java.lang.Object r4, m.AbstractC0465o r5) {
            r0 = this;
            m.o0 r1 = r1.a(r2)
            r0.<init>()
            r0.f4746a = r1
            r0.f4747b = r2
            r0.f4748c = r4
            r0.f4749d = r3
            java.lang.Object r1 = r2.f7949e
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Object r1 = r1.invoke(r3)
            m.o r1 = (m.AbstractC0465o) r1
            r0.f4750e = r1
            java.lang.Object r1 = r2.f7949e
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Object r2 = r1.invoke(r4)
            m.o r2 = (m.AbstractC0465o) r2
            r0.f4751f = r2
            if (r5 == 0) goto L2e
            m.o r1 = m.AbstractC0455e.f(r5)
            goto L38
        L2e:
            java.lang.Object r1 = r1.invoke(r3)
            m.o r1 = (m.AbstractC0465o) r1
            m.o r1 = r1.c()
        L38:
            r0.f4752g = r1
            r1 = -1
            r0.f4753h = r1
            return
    }

    @Override // m.InterfaceC0456f
    public final boolean a() {
            r1 = this;
            m.o0 r0 = r1.f4746a
            boolean r0 = r0.a()
            return r0
    }

    @Override // m.InterfaceC0456f
    public final java.lang.Object b(long r8) {
            r7 = this;
            boolean r0 = r7.f(r8)
            if (r0 != 0) goto L56
            m.o r5 = r7.f4751f
            m.o0 r1 = r7.f4746a
            m.o r4 = r7.f4750e
            m.o r6 = r7.f4752g
            r2 = r8
            m.o r0 = r1.f(r2, r4, r5, r6)
            int r1 = r0.b()
            r2 = 0
        L18:
            if (r2 >= r1) goto L4b
            float r3 = r0.a(r2)
            boolean r3 = java.lang.Float.isNaN(r3)
            if (r3 != 0) goto L27
            int r2 = r2 + 1
            goto L18
        L27:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "AnimationVector cannot contain a NaN. "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = ". Animation: "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = ", playTimeNanos: "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            r9.<init>(r8)
            throw r9
        L4b:
            y.s r8 = r7.f4747b
            java.lang.Object r8 = r8.f7950f
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            java.lang.Object r8 = r8.invoke(r0)
            goto L58
        L56:
            java.lang.Object r8 = r7.f4748c
        L58:
            return r8
    }

    @Override // m.InterfaceC0456f
    public final long c() {
            r4 = this;
            long r0 = r4.f4753h
            r2 = 0
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 >= 0) goto L16
            m.o r0 = r4.f4751f
            m.o0 r1 = r4.f4746a
            m.o r2 = r4.f4750e
            m.o r3 = r4.f4752g
            long r0 = r1.b(r2, r0, r3)
            r4.f4753h = r0
        L16:
            long r0 = r4.f4753h
            return r0
    }

    @Override // m.InterfaceC0456f
    public final y.s d() {
            r1 = this;
            y.s r0 = r1.f4747b
            return r0
    }

    @Override // m.InterfaceC0456f
    public final java.lang.Object e() {
            r1 = this;
            java.lang.Object r0 = r1.f4748c
            return r0
    }

    @Override // m.InterfaceC0456f
    public final m.AbstractC0465o g(long r8) {
            r7 = this;
            boolean r0 = r7.f(r8)
            if (r0 != 0) goto L14
            m.o r5 = r7.f4751f
            m.o0 r1 = r7.f4746a
            m.o r4 = r7.f4750e
            m.o r6 = r7.f4752g
            r2 = r8
            m.o r8 = r1.d(r2, r4, r5, r6)
            goto L26
        L14:
            m.o r8 = r7.f4754i
            if (r8 != 0) goto L26
            m.o r8 = r7.f4750e
            m.o r9 = r7.f4751f
            m.o r0 = r7.f4752g
            m.o0 r1 = r7.f4746a
            m.o r8 = r1.k(r8, r9, r0)
            r7.f4754i = r8
        L26:
            return r8
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TargetBasedAnimation: "
            r0.<init>(r1)
            java.lang.Object r1 = r5.f4749d
            r0.append(r1)
            java.lang.String r1 = " -> "
            r0.append(r1)
            java.lang.Object r1 = r5.f4748c
            r0.append(r1)
            java.lang.String r1 = ",initial velocity: "
            r0.append(r1)
            m.o r1 = r5.f4752g
            r0.append(r1)
            java.lang.String r1 = ", duration: "
            r0.append(r1)
            long r1 = r5.c()
            r3 = 1000000(0xf4240, double:4.940656E-318)
            long r1 = r1 / r3
            r0.append(r1)
            java.lang.String r1 = " ms,animationSpec: "
            r0.append(r1)
            m.o0 r1 = r5.f4746a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
