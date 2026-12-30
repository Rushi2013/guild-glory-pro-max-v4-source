package k0;
/* renamed from: k0.C  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0392C extends S.p implements L0.b, q0.k0 {

    /* renamed from: q  reason: collision with root package name */
    public java.lang.Object f4410q;

    /* renamed from: r  reason: collision with root package name */
    public java.lang.Object f4411r;

    /* renamed from: s  reason: collision with root package name */
    public java.lang.Object[] f4412s;

    /* renamed from: t  reason: collision with root package name */
    public kotlin.jvm.functions.Function2 f4413t;

    /* renamed from: u  reason: collision with root package name */
    public M1.k0 f4414u;

    /* renamed from: v  reason: collision with root package name */
    public k0.C0401i f4415v;

    /* renamed from: w  reason: collision with root package name */
    public final I.d f4416w;

    /* renamed from: x  reason: collision with root package name */
    public final I.d f4417x;

    /* renamed from: y  reason: collision with root package name */
    public k0.C0401i f4418y;

    /* renamed from: z  reason: collision with root package name */
    public long f4419z;

    public C0392C(java.lang.Object r1, java.lang.Object r2, java.lang.Object[] r3, kotlin.jvm.functions.Function2 r4) {
            r0 = this;
            r0.<init>()
            r0.f4410q = r1
            r0.f4411r = r2
            r0.f4412s = r3
            r0.f4413t = r4
            k0.i r1 = k0.w.f4487a
            r0.f4415v = r1
            I.d r1 = new I.d
            r2 = 16
            k0.A[] r3 = new k0.C0390A[r2]
            r1.<init>(r3)
            r0.f4416w = r1
            I.d r1 = new I.d
            k0.A[] r2 = new k0.C0390A[r2]
            r1.<init>(r2)
            r0.f4417x = r1
            r1 = 0
            r0.f4419z = r1
            return
    }

    @Override // q0.k0
    public final void G() {
            r0 = this;
            r0.y0()
            return
    }

    @Override // q0.k0
    public final void N() {
            r24 = this;
            r0 = r24
            k0.i r1 = r0.f4418y
            if (r1 != 0) goto L7
            return
        L7:
            java.lang.Object r1 = r1.f4443a
            int r2 = r1.size()
            r3 = 0
            r4 = r3
        Lf:
            if (r4 >= r2) goto L70
            java.lang.Object r5 = r1.get(r4)
            k0.s r5 = (k0.s) r5
            boolean r5 = r5.f4462d
            if (r5 == 0) goto L6d
            java.util.ArrayList r2 = new java.util.ArrayList
            int r4 = r1.size()
            r2.<init>(r4)
            int r4 = r1.size()
        L28:
            if (r3 >= r4) goto L53
            java.lang.Object r5 = r1.get(r3)
            k0.s r5 = (k0.s) r5
            long r7 = r5.f4459a
            k0.s r6 = new k0.s
            boolean r9 = r5.f4462d
            r19 = r9
            r20 = r9
            r21 = 1
            long r9 = r5.f4460b
            r15 = r9
            long r13 = r5.f4461c
            r11 = r13
            r17 = r13
            r13 = 0
            float r14 = r5.f4463e
            r22 = 0
            r5 = r6
            r6.<init>(r7, r9, r11, r13, r14, r15, r17, r19, r20, r21, r22)
            r2.add(r5)
            int r3 = r3 + 1
            goto L28
        L53:
            k0.i r1 = new k0.i
            r3 = 0
            r1.<init>(r2, r3)
            r0.f4415v = r1
            k0.j r2 = k0.EnumC0402j.f4446d
            r0.x0(r1, r2)
            k0.j r2 = k0.EnumC0402j.f4447e
            r0.x0(r1, r2)
            k0.j r2 = k0.EnumC0402j.f4448f
            r0.x0(r1, r2)
            r0.f4418y = r3
            return
        L6d:
            int r4 = r4 + 1
            goto Lf
        L70:
            return
    }

    @Override // q0.k0
    public final void W(k0.C0401i r4, k0.EnumC0402j r5, long r6) {
            r3 = this;
            r3.f4419z = r6
            k0.j r6 = k0.EnumC0402j.f4446d
            if (r5 != r6) goto L8
            r3.f4415v = r4
        L8:
            M1.k0 r6 = r3.f4414u
            r7 = 0
            if (r6 != 0) goto L1e
            M1.w r6 = r3.k0()
            k0.B r0 = new k0.B
            r0.<init>(r3, r7)
            r1 = 4
            r2 = 1
            M1.k0 r6 = M1.AbstractC0157x.p(r6, r7, r1, r0, r2)
            r3.f4414u = r6
        L1e:
            r3.x0(r4, r5)
            java.lang.Object r5 = r4.f4443a
            int r6 = r5.size()
            r0 = 0
        L28:
            if (r0 >= r6) goto L3a
            java.lang.Object r1 = r5.get(r0)
            k0.s r1 = (k0.s) r1
            boolean r1 = k0.q.c(r1)
            if (r1 != 0) goto L37
            goto L3b
        L37:
            int r0 = r0 + 1
            goto L28
        L3a:
            r4 = r7
        L3b:
            r3.f4418y = r4
            return
    }

    @Override // L0.b
    public final float b() {
            r1 = this;
            q0.D r0 = q0.AbstractC0754f.t(r1)
            L0.b r0 = r0.f6115t
            float r0 = r0.b()
            return r0
    }

    @Override // q0.k0
    public final void m() {
            r0 = this;
            r0.y0()
            return
    }

    @Override // S.p
    public final void p0() {
            r0 = this;
            r0.y0()
            return
    }

    @Override // L0.b
    public final float q() {
            r1 = this;
            q0.D r0 = q0.AbstractC0754f.t(r1)
            L0.b r0 = r0.f6115t
            float r0 = r0.q()
            return r0
    }

    public final java.lang.Object w0(kotlin.jvm.functions.Function2 r5, v1.d r6) {
            r4 = this;
            M1.f r0 = new M1.f
            v1.d r6 = Y.h.w(r6)
            r1 = 1
            r0.<init>(r1, r6)
            r0.q()
            k0.A r6 = new k0.A
            r6.<init>(r4, r0)
            I.d r1 = r4.f4416w
            monitor-enter(r1)
            I.d r2 = r4.f4416w     // Catch: java.lang.Throwable -> L3e
            r2.b(r6)     // Catch: java.lang.Throwable -> L3e
            v1.k r2 = new v1.k     // Catch: java.lang.Throwable -> L3e
            v1.d r5 = Y.h.l(r5, r6, r6)     // Catch: java.lang.Throwable -> L3e
            v1.d r5 = Y.h.w(r5)     // Catch: java.lang.Throwable -> L3e
            w1.a r3 = w1.a.f7763d     // Catch: java.lang.Throwable -> L3e
            r2.<init>(r5, r3)     // Catch: java.lang.Throwable -> L3e
            r1.m r5 = r1.C0871m.f7018a     // Catch: java.lang.Throwable -> L3e
            r2.r(r5)     // Catch: java.lang.Throwable -> L3e
            monitor-exit(r1)
            A.h0 r5 = new A.h0
            r1 = 15
            r5.<init>(r1, r6)
            r0.t(r5)
            java.lang.Object r5 = r0.p()
            return r5
        L3e:
            r5 = move-exception
            monitor-exit(r1)
            throw r5
    }

    public final void x0(k0.C0401i r7, k0.EnumC0402j r8) {
            r6 = this;
            I.d r0 = r6.f4416w
            monitor-enter(r0)
            I.d r1 = r6.f4417x     // Catch: java.lang.Throwable -> L66
            I.d r2 = r6.f4416w     // Catch: java.lang.Throwable -> L66
            int r3 = r1.f1755f     // Catch: java.lang.Throwable -> L66
            r1.c(r3, r2)     // Catch: java.lang.Throwable -> L66
            monitor-exit(r0)
            int r0 = r8.ordinal()     // Catch: java.lang.Throwable -> L3a
            r1 = 0
            if (r0 == 0) goto L3c
            r2 = 1
            if (r0 == r2) goto L1b
            r2 = 2
            if (r0 == r2) goto L3c
            goto L5a
        L1b:
            I.d r0 = r6.f4417x     // Catch: java.lang.Throwable -> L3a
            int r3 = r0.f1755f     // Catch: java.lang.Throwable -> L3a
            if (r3 <= 0) goto L5a
            int r3 = r3 - r2
            java.lang.Object[] r0 = r0.f1753d     // Catch: java.lang.Throwable -> L3a
        L24:
            r2 = r0[r3]     // Catch: java.lang.Throwable -> L3a
            k0.A r2 = (k0.C0390A) r2     // Catch: java.lang.Throwable -> L3a
            k0.j r4 = r2.f4406g     // Catch: java.lang.Throwable -> L3a
            if (r8 != r4) goto L35
            M1.f r4 = r2.f4405f     // Catch: java.lang.Throwable -> L3a
            if (r4 == 0) goto L35
            r2.f4405f = r1     // Catch: java.lang.Throwable -> L3a
            r4.r(r7)     // Catch: java.lang.Throwable -> L3a
        L35:
            int r3 = r3 + (-1)
            if (r3 >= 0) goto L24
            goto L5a
        L3a:
            r7 = move-exception
            goto L60
        L3c:
            I.d r0 = r6.f4417x     // Catch: java.lang.Throwable -> L3a
            int r2 = r0.f1755f     // Catch: java.lang.Throwable -> L3a
            if (r2 <= 0) goto L5a
            java.lang.Object[] r0 = r0.f1753d     // Catch: java.lang.Throwable -> L3a
            r3 = 0
        L45:
            r4 = r0[r3]     // Catch: java.lang.Throwable -> L3a
            k0.A r4 = (k0.C0390A) r4     // Catch: java.lang.Throwable -> L3a
            k0.j r5 = r4.f4406g     // Catch: java.lang.Throwable -> L3a
            if (r8 != r5) goto L56
            M1.f r5 = r4.f4405f     // Catch: java.lang.Throwable -> L3a
            if (r5 == 0) goto L56
            r4.f4405f = r1     // Catch: java.lang.Throwable -> L3a
            r5.r(r7)     // Catch: java.lang.Throwable -> L3a
        L56:
            int r3 = r3 + 1
            if (r3 < r2) goto L45
        L5a:
            I.d r7 = r6.f4417x
            r7.g()
            return
        L60:
            I.d r8 = r6.f4417x
            r8.g()
            throw r7
        L66:
            r7 = move-exception
            monitor-exit(r0)
            throw r7
    }

    public final void y0() {
            r4 = this;
            M1.k0 r0 = r4.f4414u
            if (r0 == 0) goto L12
            G.V r1 = new G.V
            java.lang.String r2 = "Pointer input was reset"
            r3 = 3
            r1.<init>(r2, r3)
            r0.F(r1)
            r0 = 0
            r4.f4414u = r0
        L12:
            return
    }
}
