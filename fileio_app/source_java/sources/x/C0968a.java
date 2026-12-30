package x;
/* renamed from: x.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0968a extends x1.h implements kotlin.jvm.functions.Function2 {

    /* renamed from: f  reason: collision with root package name */
    public k0.s f7773f;

    /* renamed from: g  reason: collision with root package name */
    public k0.EnumC0402j f7774g;

    /* renamed from: h  reason: collision with root package name */
    public int f7775h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f7776i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ x.C0970c f7777j;

    public C0968a(x.C0970c r1, v1.d r2) {
            r0 = this;
            r0.f7777j = r1
            r0.<init>(r2)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            x.a r0 = new x.a
            x.c r1 = r2.f7777j
            r0.<init>(r1, r4)
            r0.f7776i = r3
            return r0
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r19) {
            r18 = this;
            r0 = r18
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f7775h
            x.c r3 = r0.f7777j
            r1.m r4 = r1.C0871m.f7018a
            k0.j r5 = k0.EnumC0402j.f4446d
            r6 = 1
            r7 = 2
            r9 = 3
            if (r2 == 0) goto L47
            if (r2 == r6) goto L3d
            if (r2 == r7) goto L2e
            if (r2 != r9) goto L26
            k0.s r2 = r0.f7773f
            java.lang.Object r3 = r0.f7776i
            k0.A r3 = (k0.C0390A) r3
            Y.d.o0(r19)
            r6 = r19
            r8 = r9
            r7 = 0
            goto L159
        L26:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L2e:
            k0.j r2 = r0.f7774g
            k0.s r6 = r0.f7773f
            java.lang.Object r11 = r0.f7776i
            k0.A r11 = (k0.C0390A) r11
            Y.d.o0(r19)
            r8 = r19
            goto Lc9
        L3d:
            java.lang.Object r2 = r0.f7776i
            k0.A r2 = (k0.C0390A) r2
            Y.d.o0(r19)
            r11 = r19
            goto L59
        L47:
            Y.d.o0(r19)
            java.lang.Object r2 = r0.f7776i
            k0.A r2 = (k0.C0390A) r2
            r0.f7776i = r2
            r0.f7775h = r6
            java.lang.Object r11 = p.U0.b(r2, r6, r5, r0)
            if (r11 != r1) goto L59
            return r1
        L59:
            k0.s r11 = (k0.s) r11
            int r12 = r11.f4467i
            boolean r12 = k0.q.e(r12, r9)
            if (r12 != 0) goto L6e
            r12 = 4
            int r13 = r11.f4467i
            boolean r12 = k0.q.e(r13, r12)
            if (r12 == 0) goto L6d
            goto L6e
        L6d:
            return r4
        L6e:
            long r12 = r11.f4461c
            float r14 = Y.c.d(r12)
            r15 = 0
            int r14 = (r14 > r15 ? 1 : (r14 == r15 ? 0 : -1))
            if (r14 < 0) goto La8
            float r14 = Y.c.d(r12)
            k0.C r6 = r2.f4407h
            long r8 = r6.f4419z
            r6 = 32
            long r8 = r8 >> r6
            int r6 = (int) r8
            float r6 = (float) r6
            int r6 = (r14 > r6 ? 1 : (r14 == r6 ? 0 : -1))
            if (r6 >= 0) goto La8
            float r6 = Y.c.e(r12)
            int r6 = (r6 > r15 ? 1 : (r6 == r15 ? 0 : -1))
            if (r6 < 0) goto La8
            float r6 = Y.c.e(r12)
            k0.C r8 = r2.f4407h
            long r8 = r8.f4419z
            r12 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r8 = r8 & r12
            int r8 = (int) r8
            float r8 = (float) r8
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 >= 0) goto La8
            r6 = 1
            goto La9
        La8:
            r6 = 0
        La9:
            boolean r8 = r3.f7782t
            if (r8 != 0) goto Lb3
            if (r6 == 0) goto Lb0
            goto Lb3
        Lb0:
            k0.j r6 = k0.EnumC0402j.f4447e
            goto Lb4
        Lb3:
            r6 = r5
        Lb4:
            r17 = r11
            r11 = r2
            r2 = r6
            r6 = r17
        Lba:
            r0.f7776i = r11
            r0.f7773f = r6
            r0.f7774g = r2
            r0.f7775h = r7
            java.lang.Object r8 = r11.a(r2, r0)
            if (r8 != r1) goto Lc9
            return r1
        Lc9:
            k0.i r8 = (k0.C0401i) r8
            java.lang.Object r8 = r8.f4443a
            int r9 = r8.size()
            r12 = 0
        Ld2:
            if (r12 >= r9) goto Lfe
            java.lang.Object r13 = r8.get(r12)
            r14 = r13
            k0.s r14 = (k0.s) r14
            boolean r15 = r14.b()
            r16 = r8
            if (r15 != 0) goto Lf4
            long r7 = r6.f4459a
            r19 = r11
            long r10 = r14.f4459a
            boolean r7 = k0.r.a(r10, r7)
            if (r7 == 0) goto Lf6
            boolean r7 = r14.f4462d
            if (r7 == 0) goto Lf6
            goto L101
        Lf4:
            r19 = r11
        Lf6:
            int r12 = r12 + 1
            r11 = r19
            r8 = r16
            r7 = 2
            goto Ld2
        Lfe:
            r19 = r11
            r13 = 0
        L101:
            k0.s r13 = (k0.s) r13
            if (r13 != 0) goto L106
            goto L117
        L106:
            long r7 = r6.f4460b
            long r9 = r13.f4460b
            long r9 = r9 - r7
            r0.W0 r7 = r19.d()
            long r7 = r7.f()
            int r7 = (r9 > r7 ? 1 : (r9 == r7 ? 0 : -1))
            if (r7 < 0) goto L119
        L117:
            r13 = 0
            goto L131
        L119:
            long r7 = r13.f4461c
            long r9 = r6.f4461c
            long r7 = Y.c.g(r7, r9)
            float r7 = Y.c.c(r7)
            r0.W0 r8 = r19.d()
            float r8 = r8.b()
            int r7 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r7 <= 0) goto L190
        L131:
            if (r13 == 0) goto L18f
            kotlin.jvm.functions.Function0 r2 = r3.f7781s
            java.lang.Object r2 = r2.invoke()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != 0) goto L142
            goto L18f
        L142:
            r13.a()
            r3 = r19
            r2 = r6
        L148:
            r0.f7776i = r3
            r0.f7773f = r2
            r7 = 0
            r0.f7774g = r7
            r8 = 3
            r0.f7775h = r8
            java.lang.Object r6 = r3.a(r5, r0)
            if (r6 != r1) goto L159
            return r1
        L159:
            k0.i r6 = (k0.C0401i) r6
            java.lang.Object r6 = r6.f4443a
            int r9 = r6.size()
            r10 = 0
        L162:
            if (r10 >= r9) goto L185
            java.lang.Object r11 = r6.get(r10)
            r12 = r11
            k0.s r12 = (k0.s) r12
            boolean r13 = r12.b()
            if (r13 != 0) goto L180
            long r13 = r2.f4459a
            long r7 = r12.f4459a
            boolean r7 = k0.r.a(r7, r13)
            if (r7 == 0) goto L180
            boolean r7 = r12.f4462d
            if (r7 == 0) goto L180
            goto L186
        L180:
            int r10 = r10 + 1
            r7 = 0
            r8 = 3
            goto L162
        L185:
            r11 = 0
        L186:
            k0.s r11 = (k0.s) r11
            if (r11 != 0) goto L18b
            return r4
        L18b:
            r11.a()
            goto L148
        L18f:
            return r4
        L190:
            r11 = r19
            r7 = 2
            goto Lba
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            k0.A r1 = (k0.C0390A) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            x.a r1 = (x.C0968a) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
