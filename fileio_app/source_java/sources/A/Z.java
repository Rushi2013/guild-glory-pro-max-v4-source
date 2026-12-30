package A;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class Z implements P1.InterfaceC0170e, c1.h, j1.InterfaceC0388d, m.InterfaceC0466p, m.q0 {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f80d;

    /* renamed from: e  reason: collision with root package name */
    public java.lang.Object f81e;

    public Z(float r3, float r4) {
            r2 = this;
            r0 = 26
            r2.f80d = r0
            r2.<init>()
            m.A r0 = new m.A
            r1 = 1008981770(0x3c23d70a, float:0.01)
            r0.<init>(r3, r4, r1)
            r2.f81e = r0
            return
    }

    public Z(float r2, float r3, m.AbstractC0465o r4) {
            r1 = this;
            r0 = 28
            r1.f80d = r0
            if (r4 == 0) goto Lc
            G.R0 r0 = new G.R0
            r0.<init>(r2, r3, r4)
            goto L11
        Lc:
            A.Z r0 = new A.Z
            r0.<init>(r2, r3)
        L11:
            r1.<init>()
            c1.t r2 = new c1.t
            r2.<init>(r0)
            r1.f81e = r2
            return
    }

    public Z(int r4) {
            r3 = this;
            r0 = 10
            r1 = 0
            r3.f80d = r4
            switch(r4) {
                case 5: goto L52;
                case 8: goto L47;
                case 9: goto L3a;
                case 22: goto L2c;
                case 23: goto L21;
                default: goto L8;
            }
        L8:
            r3.<init>()
            int r4 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r4 < r0) goto L18
            E0.a r4 = new E0.a
            r0 = 2
            r4.<init>(r0)
            goto L1e
        L18:
            E0.a r4 = new E0.a
            r0 = 3
            r4.<init>(r0)
        L1e:
            r3.f81e = r4
            return
        L21:
            r3.<init>()
            j.m r4 = new j.m
            r4.<init>(r0)
            r3.f81e = r4
            return
        L2c:
            r3.<init>()
            java.util.LinkedHashMap r4 = new java.util.LinkedHashMap
            r0 = 1
            r2 = 1061158912(0x3f400000, float:0.75)
            r4.<init>(r1, r2, r0)
            r3.f81e = r4
            return
        L3a:
            r3.<init>()
            long[] r4 = j.F.f4243a
            j.z r4 = new j.z
            r4.<init>()
            r3.f81e = r4
            return
        L47:
            android.util.SparseArray r4 = new android.util.SparseArray
            r4.<init>(r0)
            r3.<init>()
            r3.f81e = r4
            return
        L52:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            r3.<init>()
            r3.f81e = r4
            return
    }

    public /* synthetic */ Z(int r1, java.lang.Object r2) {
            r0 = this;
            r0.f80d = r1
            r0.f81e = r2
            r0.<init>()
            return
    }

    public /* synthetic */ Z(int r1, boolean r2) {
            r0 = this;
            r0.f80d = r1
            r0.<init>()
            return
    }

    public Z(L0.b r3) {
            r2 = this;
            r0 = 24
            r2.f80d = r0
            r2.<init>()
            l.H r0 = new l.H
            float r1 = l.AbstractC0425K.f4548a
            r0.<init>(r1, r3)
            r2.f81e = r0
            return
    }

    public Z(android.content.Context r2) {
            r1 = this;
            r0 = 20
            r1.f80d = r0
            r1.<init>()
            android.content.Context r2 = r2.getApplicationContext()
            r1.f81e = r2
            return
    }

    public Z(android.view.View r3) {
            r2 = this;
            r0 = 14
            r2.f80d = r0
            r2.<init>()
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 30
            if (r0 < r1) goto L19
            Y0.m r0 = new Y0.m
            r1 = 13
            r0.<init>(r1, r3)
            r0.f3172f = r3
            r2.f81e = r0
            goto L22
        L19:
            A.Z r0 = new A.Z
            r1 = 13
            r0.<init>(r1, r3)
            r2.f81e = r0
        L22:
            return
    }

    public Z(androidx.lifecycle.T r2, androidx.lifecycle.Q r3, g1.AbstractC0353b r4) {
            r1 = this;
            r0 = 18
            r1.f80d = r0
            java.lang.String r0 = "store"
            D1.i.e(r2, r0)
            java.lang.String r0 = "defaultCreationExtras"
            D1.i.e(r4, r0)
            F0.n r0 = new F0.n
            r0.<init>(r2, r3, r4)
            r1.<init>()
            r1.f81e = r0
            return
    }

    public Z(kotlin.jvm.functions.Function2 r2) {
            r1 = this;
            r0 = 10
            r1.f80d = r0
            r1.<init>()
            x1.i r2 = (x1.i) r2
            r1.f81e = r2
            return
    }

    public Z(int[] r23, float[] r24, float[][] r25) {
            r22 = this;
            r0 = r22
            r1 = r24
            r2 = 25
            r0.f80d = r2
            r22.<init>()
            int r2 = r1.length
            r3 = 1
            int r2 = r2 - r3
            m.q[][] r4 = new m.C0467q[r2]
            r5 = 0
            r7 = r3
            r8 = r7
            r6 = r5
        L14:
            if (r6 >= r2) goto L6e
            r9 = r23[r6]
            r10 = 2
            r11 = 3
            if (r9 == 0) goto L29
            if (r9 == r3) goto L32
            if (r9 == r10) goto L30
            if (r9 == r11) goto L2b
            r11 = 4
            if (r9 == r11) goto L29
            r11 = 5
            if (r9 == r11) goto L29
            goto L34
        L29:
            r8 = r11
            goto L34
        L2b:
            if (r7 != r3) goto L32
            goto L30
        L2e:
            r8 = r7
            goto L34
        L30:
            r7 = r10
            goto L2e
        L32:
            r7 = r3
            goto L2e
        L34:
            r9 = r25[r6]
            int r11 = r9.length
            int r11 = r11 / r10
            int r9 = r9.length
            int r9 = r9 % r10
            int r9 = r9 + r11
            m.q[] r10 = new m.C0467q[r9]
            r15 = r5
        L3e:
            if (r15 >= r9) goto L69
            int r11 = r15 * 2
            m.q r19 = new m.q
            r13 = r1[r6]
            int r12 = r6 + 1
            r14 = r1[r12]
            r16 = r25[r6]
            r17 = r16[r11]
            int r18 = r11 + 1
            r16 = r16[r18]
            r12 = r25[r12]
            r20 = r12[r11]
            r18 = r12[r18]
            r11 = r19
            r12 = r8
            r21 = r15
            r15 = r17
            r17 = r20
            r11.<init>(r12, r13, r14, r15, r16, r17, r18)
            r10[r21] = r19
            int r15 = r21 + 1
            goto L3e
        L69:
            r4[r6] = r10
            int r6 = r6 + 1
            goto L14
        L6e:
            r0.f81e = r4
            return
    }

    public void A() {
            r3 = this;
            java.lang.Object r0 = r3.f81e
            android.view.View r0 = (android.view.View) r0
            if (r0 != 0) goto L7
            return
        L7:
            boolean r1 = r0.isInEditMode()
            if (r1 != 0) goto L1d
            boolean r1 = r0.onCheckIsTextEditor()
            if (r1 == 0) goto L14
            goto L1d
        L14:
            android.view.View r1 = r0.getRootView()
            android.view.View r1 = r1.findFocus()
            goto L21
        L1d:
            r0.requestFocus()
            r1 = r0
        L21:
            if (r1 != 0) goto L2e
            android.view.View r0 = r0.getRootView()
            r1 = 16908290(0x1020002, float:2.3877235E-38)
            android.view.View r1 = r0.findViewById(r1)
        L2e:
            if (r1 == 0) goto L3f
            boolean r0 = r1.hasWindowFocus()
            if (r0 == 0) goto L3f
            C.t r0 = new C.t
            r2 = 3
            r0.<init>(r2, r1)
            r1.post(r0)
        L3f:
            return
    }

    public int B() {
            r12 = this;
            java.lang.Object r0 = r12.f81e
            java.util.List r0 = (java.util.List) r0
            int r1 = r0.size()
            r2 = 0
            r3 = 1
            if (r1 <= 0) goto Le
            r1 = r3
            goto Lf
        Le:
            r1 = r2
        Lf:
            if (r1 == 0) goto L95
            java.lang.Object r1 = r0.get(r2)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
        L1b:
            boolean r4 = r0.isEmpty()
            if (r4 != 0) goto L94
            java.lang.Object r4 = r0.get(r2)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
            if (r4 != r1) goto L94
            java.lang.Object r4 = s1.l.V(r0)
            r0.set(r2, r4)
            int r4 = r0.size()
            int r4 = r4 - r3
            r0.remove(r4)
            int r4 = r0.size()
            int r5 = r0.size()
            int r5 = r5 >>> r3
            r6 = r2
        L46:
            if (r6 >= r5) goto L1b
            java.lang.Object r7 = r0.get(r6)
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            int r8 = r6 + 1
            int r8 = r8 * 2
            int r9 = r8 + (-1)
            java.lang.Object r10 = r0.get(r9)
            java.lang.Number r10 = (java.lang.Number) r10
            int r10 = r10.intValue()
            if (r8 >= r4) goto L82
            java.lang.Object r11 = r0.get(r8)
            java.lang.Number r11 = (java.lang.Number) r11
            int r11 = r11.intValue()
            if (r11 <= r10) goto L82
            if (r11 <= r7) goto L1b
            java.lang.Integer r9 = java.lang.Integer.valueOf(r11)
            r0.set(r6, r9)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r7)
            r0.set(r8, r6)
            r6 = r8
            goto L46
        L82:
            if (r10 <= r7) goto L1b
            java.lang.Integer r8 = java.lang.Integer.valueOf(r10)
            r0.set(r6, r8)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r7)
            r0.set(r9, r6)
            r6 = r9
            goto L46
        L94:
            return r1
        L95:
            java.lang.String r0 = "Set is empty"
            G.C0089d.u(r0)
            r0 = 0
            throw r0
    }

    public void C(float r2, float r3) {
            r1 = this;
            java.lang.Object r0 = r1.f81e
            F0.n r0 = (F0.n) r0
            Z.p r0 = r0.h()
            r0.q(r2, r3)
            return
    }

    public void D(F0.y r9, long r10, boolean r12, A.C0021s r13) {
            r8 = this;
            r7 = 0
            java.lang.Object r0 = r8.f81e
            A.b0 r0 = (A.b0) r0
            r5 = 0
            r1 = r9
            r2 = r10
            r4 = r12
            r6 = r13
            long r9 = A.b0.a(r0, r1, r2, r4, r5, r6, r7)
            boolean r9 = z0.C1002F.b(r9)
            if (r9 == 0) goto L17
            w.G r9 = w.EnumC0936G.f7376f
            goto L19
        L17:
            w.G r9 = w.EnumC0936G.f7375e
        L19:
            java.lang.Object r10 = r8.f81e
            A.b0 r10 = (A.b0) r10
            r10.n(r9)
            return
    }

    @Override // m.q0, m.o0
    public boolean a() {
            r1 = this;
            java.lang.Object r0 = r1.f81e
            c1.t r0 = (c1.t) r0
            r0.getClass()
            r0 = 0
            return r0
    }

    @Override // m.o0
    public long b(m.AbstractC0465o r2, m.AbstractC0465o r3, m.AbstractC0465o r4) {
            r1 = this;
            java.lang.Object r0 = r1.f81e
            c1.t r0 = (c1.t) r0
            long r2 = r0.b(r2, r3, r4)
            return r2
    }

    @Override // j1.InterfaceC0388d
    public void c(int r4, java.io.Serializable r5) {
            r3 = this;
            switch(r4) {
                case 1: goto L21;
                case 2: goto L1e;
                case 3: goto L1b;
                case 4: goto L18;
                case 5: goto L15;
                case 6: goto L12;
                case 7: goto Lf;
                case 8: goto Lc;
                case 9: goto L3;
                case 10: goto L9;
                case 11: goto L6;
                default: goto L3;
            }
        L3:
            java.lang.String r0 = ""
            goto L23
        L6:
            java.lang.String r0 = "RESULT_DELETE_SKIP_FILE_SUCCESS"
            goto L23
        L9:
            java.lang.String r0 = "RESULT_INSTALL_SKIP_FILE_SUCCESS"
            goto L23
        Lc:
            java.lang.String r0 = "RESULT_PARSE_EXCEPTION"
            goto L23
        Lf:
            java.lang.String r0 = "RESULT_IO_EXCEPTION"
            goto L23
        L12:
            java.lang.String r0 = "RESULT_BASELINE_PROFILE_NOT_FOUND"
            goto L23
        L15:
            java.lang.String r0 = "RESULT_DESIRED_FORMAT_UNSUPPORTED"
            goto L23
        L18:
            java.lang.String r0 = "RESULT_NOT_WRITABLE"
            goto L23
        L1b:
            java.lang.String r0 = "RESULT_UNSUPPORTED_ART_VERSION"
            goto L23
        L1e:
            java.lang.String r0 = "RESULT_ALREADY_INSTALLED"
            goto L23
        L21:
            java.lang.String r0 = "RESULT_INSTALL_SUCCESS"
        L23:
            r1 = 6
            java.lang.String r2 = "ProfileInstaller"
            if (r4 == r1) goto L33
            r1 = 7
            if (r4 == r1) goto L33
            r1 = 8
            if (r4 == r1) goto L33
            android.util.Log.d(r2, r0)
            goto L38
        L33:
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            android.util.Log.e(r2, r0, r5)
        L38:
            java.lang.Object r5 = r3.f81e
            androidx.profileinstaller.ProfileInstallReceiver r5 = (androidx.profileinstaller.ProfileInstallReceiver) r5
            r5.setResultCode(r4)
            return
    }

    @Override // m.o0
    public m.AbstractC0465o d(long r8, m.AbstractC0465o r10, m.AbstractC0465o r11, m.AbstractC0465o r12) {
            r7 = this;
            java.lang.Object r0 = r7.f81e
            r1 = r0
            c1.t r1 = (c1.t) r1
            r2 = r8
            r4 = r10
            r5 = r11
            r6 = r12
            m.o r8 = r1.d(r2, r4, r5, r6)
            return r8
    }

    @Override // j1.InterfaceC0388d
    public void e() {
            r2 = this;
            java.lang.String r0 = "ProfileInstaller"
            java.lang.String r1 = "DIAGNOSTIC_PROFILE_IS_COMPRESSED"
            android.util.Log.d(r0, r1)
            return
    }

    @Override // m.o0
    public m.AbstractC0465o f(long r8, m.AbstractC0465o r10, m.AbstractC0465o r11, m.AbstractC0465o r12) {
            r7 = this;
            java.lang.Object r0 = r7.f81e
            r1 = r0
            c1.t r1 = (c1.t) r1
            r2 = r8
            r4 = r10
            r5 = r11
            r6 = r12
            m.o r8 = r1.f(r2, r4, r5, r6)
            return r8
    }

    @Override // c1.h
    public void g(Y.h r10) {
            r9 = this;
            c1.a r7 = new c1.a
            java.lang.String r0 = "EmojiCompatInitializer"
            r7.<init>(r0)
            java.util.concurrent.ThreadPoolExecutor r8 = new java.util.concurrent.ThreadPoolExecutor
            java.util.concurrent.TimeUnit r5 = java.util.concurrent.TimeUnit.SECONDS
            java.util.concurrent.LinkedBlockingDeque r6 = new java.util.concurrent.LinkedBlockingDeque
            r6.<init>()
            r3 = 15
            r1 = 0
            r2 = 1
            r0 = r8
            r0.<init>(r1, r2, r3, r5, r6, r7)
            r0 = 1
            r8.allowCoreThreadTimeOut(r0)
            c1.k r0 = new c1.k
            r0.<init>(r9, r10, r8)
            r8.execute(r0)
            return
    }

    @Override // m.InterfaceC0466p
    public m.InterfaceC0475z get(int r1) {
            r0 = this;
            int r1 = r0.f80d
            switch(r1) {
                case 26: goto La;
                default: goto L5;
            }
        L5:
            java.lang.Object r1 = r0.f81e
            m.z r1 = (m.InterfaceC0475z) r1
            return r1
        La:
            java.lang.Object r1 = r0.f81e
            m.A r1 = (m.C0449A) r1
            return r1
    }

    @Override // P1.InterfaceC0170e
    public java.lang.Object i(P1.InterfaceC0171f r7, v1.d r8) {
            r6 = this;
            boolean r0 = r8 instanceof P1.C0166a
            if (r0 == 0) goto L13
            r0 = r8
            P1.a r0 = (P1.C0166a) r0
            int r1 = r0.f2508j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2508j = r1
            goto L18
        L13:
            P1.a r0 = new P1.a
            r0.<init>(r6, r8)
        L18:
            java.lang.Object r8 = r0.f2506h
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f2508j
            r1.m r3 = r1.C0871m.f7018a
            r4 = 1
            if (r2 == 0) goto L35
            if (r2 != r4) goto L2d
            Q1.t r7 = r0.f2505g
            Y.d.o0(r8)     // Catch: java.lang.Throwable -> L2b
            goto L56
        L2b:
            r8 = move-exception
            goto L60
        L2d:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L35:
            Y.d.o0(r8)
            Q1.t r8 = new Q1.t
            v1.i r2 = r0.f7892e
            D1.i.b(r2)
            r8.<init>(r7, r2)
            r0.f2505g = r8     // Catch: java.lang.Throwable -> L5e
            r0.f2508j = r4     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r7 = r6.f81e     // Catch: java.lang.Throwable -> L5e
            x1.i r7 = (x1.i) r7     // Catch: java.lang.Throwable -> L5e
            java.lang.Object r7 = r7.invoke(r8, r0)     // Catch: java.lang.Throwable -> L5e
            if (r7 != r1) goto L51
            goto L52
        L51:
            r7 = r3
        L52:
            if (r7 != r1) goto L55
            return r1
        L55:
            r7 = r8
        L56:
            r7.e()
            return r3
        L5a:
            r5 = r8
            r8 = r7
            r7 = r5
            goto L60
        L5e:
            r7 = move-exception
            goto L5a
        L60:
            r7.e()
            throw r8
    }

    @Override // m.o0
    public m.AbstractC0465o k(m.AbstractC0465o r2, m.AbstractC0465o r3, m.AbstractC0465o r4) {
            r1 = this;
            java.lang.Object r0 = r1.f81e
            c1.t r0 = (c1.t) r0
            m.o r2 = r0.k(r2, r3, r4)
            return r2
    }

    public void m(int r5) {
            r4 = this;
            java.lang.Object r0 = r4.f81e
            java.util.List r0 = (java.util.List) r0
            boolean r1 = r0.isEmpty()
            if (r1 != 0) goto L2a
            r1 = 0
            java.lang.Object r1 = r0.get(r1)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            if (r1 == r5) goto L29
            int r1 = r0.size()
            int r1 = r1 + (-1)
            java.lang.Object r1 = r0.get(r1)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            if (r1 != r5) goto L2a
        L29:
            return
        L2a:
            int r1 = r0.size()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r5)
            r0.add(r2)
        L35:
            if (r1 <= 0) goto L52
            int r2 = r1 + 1
            int r2 = r2 >>> 1
            int r2 = r2 + (-1)
            java.lang.Object r3 = r0.get(r2)
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            if (r5 <= r3) goto L52
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            r0.set(r1, r3)
            r1 = r2
            goto L35
        L52:
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r0.set(r1, r5)
            return
    }

    public void n(java.lang.Object r6, java.lang.Object r7) {
            r5 = this;
            java.lang.Object r0 = r5.f81e
            j.z r0 = (j.z) r0
            int r1 = r0.d(r6)
            if (r1 >= 0) goto Lc
            r2 = 1
            goto Ld
        Lc:
            r2 = 0
        Ld:
            if (r2 == 0) goto L11
            r3 = 0
            goto L15
        L11:
            java.lang.Object[] r3 = r0.f4337c
            r3 = r3[r1]
        L15:
            if (r3 != 0) goto L18
            goto L33
        L18:
            boolean r4 = r3 instanceof j.C
            if (r4 == 0) goto L23
            r4 = r3
            j.C r4 = (j.C) r4
            r4.a(r7)
            goto L32
        L23:
            if (r3 == r7) goto L32
            j.C r4 = new j.C
            r4.<init>()
            r4.a(r3)
            r4.a(r7)
            r7 = r4
            goto L33
        L32:
            r7 = r3
        L33:
            if (r2 == 0) goto L3f
            int r1 = ~r1
            java.lang.Object[] r2 = r0.f4336b
            r2[r1] = r6
            java.lang.Object[] r6 = r0.f4337c
            r6[r1] = r7
            goto L43
        L3f:
            java.lang.Object[] r6 = r0.f4337c
            r6[r1] = r7
        L43:
            return
    }

    public void o(byte r2) {
            r1 = this;
            java.lang.Object r0 = r1.f81e
            android.os.Parcel r0 = (android.os.Parcel) r0
            r0.writeByte(r2)
            return
    }

    public void p(float r2) {
            r1 = this;
            java.lang.Object r0 = r1.f81e
            android.os.Parcel r0 = (android.os.Parcel) r0
            r0.writeFloat(r2)
            return
    }

    public void q(long r9) {
            r8 = this;
            long r0 = L0.m.b(r9)
            r2 = 0
            boolean r4 = L0.n.a(r0, r2)
            r5 = 0
            if (r4 == 0) goto Le
            goto L27
        Le:
            r6 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r4 = L0.n.a(r0, r6)
            if (r4 == 0) goto L1b
            r5 = 1
            goto L27
        L1b:
            r6 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r0 = L0.n.a(r0, r6)
            if (r0 == 0) goto L27
            r5 = 2
        L27:
            r8.o(r5)
            long r0 = L0.m.b(r9)
            boolean r0 = L0.n.a(r0, r2)
            if (r0 != 0) goto L3b
            float r9 = L0.m.c(r9)
            r8.p(r9)
        L3b:
            return
    }

    public G.S0 r() {
            r7 = this;
            c1.i r0 = c1.i.a()
            int r1 = r0.b()
            r2 = 1
            if (r1 != r2) goto L11
            H0.l r0 = new H0.l
            r0.<init>(r2)
            goto L58
        L11:
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
            G.W r3 = G.W.f1429i
            G.j0 r1 = G.C0089d.J(r1, r3)
            H0.h r3 = new H0.h
            r3.<init>(r1, r7)
            java.util.concurrent.locks.ReentrantReadWriteLock r4 = r0.f3911a
            java.util.concurrent.locks.Lock r4 = r4.writeLock()
            r4.lock()
            int r4 = r0.f3913c     // Catch: java.lang.Throwable -> L37
            if (r4 == r2) goto L39
            int r2 = r0.f3913c     // Catch: java.lang.Throwable -> L37
            r4 = 2
            if (r2 != r4) goto L31
            goto L39
        L31:
            j.g r2 = r0.f3912b     // Catch: java.lang.Throwable -> L37
            r2.add(r3)     // Catch: java.lang.Throwable -> L37
            goto L4e
        L37:
            r1 = move-exception
            goto L59
        L39:
            android.os.Handler r2 = r0.f3914d     // Catch: java.lang.Throwable -> L37
            c1.g r4 = new c1.g     // Catch: java.lang.Throwable -> L37
            int r5 = r0.f3913c     // Catch: java.lang.Throwable -> L37
            H0.h[] r3 = new H0.h[]{r3}     // Catch: java.lang.Throwable -> L37
            java.util.List r3 = java.util.Arrays.asList(r3)     // Catch: java.lang.Throwable -> L37
            r6 = 0
            r4.<init>(r3, r5, r6)     // Catch: java.lang.Throwable -> L37
            r2.post(r4)     // Catch: java.lang.Throwable -> L37
        L4e:
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r0.f3911a
            java.util.concurrent.locks.Lock r0 = r0.writeLock()
            r0.unlock()
            r0 = r1
        L58:
            return r0
        L59:
            java.util.concurrent.locks.ReentrantReadWriteLock r0 = r0.f3911a
            java.util.concurrent.locks.Lock r0 = r0.writeLock()
            r0.unlock()
            throw r1
    }

    public void s() {
            r3 = this;
            java.lang.Object r0 = r3.f81e
            android.view.View r0 = (android.view.View) r0
            if (r0 == 0) goto L1a
            android.content.Context r1 = r0.getContext()
            java.lang.String r2 = "input_method"
            java.lang.Object r1 = r1.getSystemService(r2)
            android.view.inputmethod.InputMethodManager r1 = (android.view.inputmethod.InputMethodManager) r1
            android.os.IBinder r0 = r0.getWindowToken()
            r2 = 0
            r1.hideSoftInputFromWindow(r0, r2)
        L1a:
            return
    }

    public void t(float r6, float r7, float r8, float r9) {
            r5 = this;
            java.lang.Object r0 = r5.f81e
            F0.n r0 = (F0.n) r0
            Z.p r1 = r0.h()
            long r2 = r0.p()
            float r2 = Y.i.d(r2)
            float r8 = r8 + r6
            float r2 = r2 - r8
            long r3 = r0.p()
            float r8 = Y.i.b(r3)
            float r9 = r9 + r7
            float r8 = r8 - r9
            long r8 = Y.d.E(r2, r8)
            float r2 = Y.i.d(r8)
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 < 0) goto L38
            float r2 = Y.i.b(r8)
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 < 0) goto L38
            r0.A(r8)
            r1.q(r6, r7)
            return
        L38:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.String r7 = "Width and height must be greater than or equal to zero"
            r6.<init>(r7)
            throw r6
    }

    public long u() {
            r6 = this;
            int r0 = r6.f80d
            switch(r0) {
                case 1: goto Lc;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r6.f81e
            D.m0 r0 = (D.m0) r0
            long r0 = r0.f764c
            return r0
        Lc:
            java.lang.Object r0 = r6.f81e
            D.K r0 = (D.K) r0
            A.Z r1 = r0.f578v
            java.lang.Object r1 = r1.f81e
            D.m0 r1 = (D.m0) r1
            long r1 = r1.f764c
            r3 = 16
            int r5 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r5 == 0) goto L1f
            goto L3a
        L1f:
            G.z r1 = D.l0.f753b
            java.lang.Object r1 = q0.AbstractC0754f.i(r0, r1)
            D.j0 r1 = (D.j0) r1
            if (r1 == 0) goto L30
            long r1 = r1.f730a
            int r3 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r3 == 0) goto L30
            goto L3a
        L30:
            G.z r1 = D.I.f572a
            java.lang.Object r0 = q0.AbstractC0754f.i(r0, r1)
            Z.t r0 = (Z.C0218t) r0
            long r1 = r0.f3290a
        L3a:
            return r1
    }

    public void v() {
            r0 = this;
            return
    }

    public y.s w(y.s r37, r0.C0851w r38) {
            r36 = this;
            r0 = r37
            j.m r1 = new j.m
            java.lang.Object r2 = r0.f7949e
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            int r3 = r2.size()
            r1.<init>(r3)
            int r3 = r2.size()
            r5 = 0
        L14:
            if (r5 >= r3) goto Lbe
            java.lang.Object r6 = r2.get(r5)
            k0.u r6 = (k0.u) r6
            long r7 = r6.f4475a
            r9 = r36
            java.lang.Object r10 = r9.f81e
            j.m r10 = (j.m) r10
            long[] r11 = r10.f4275e
            int r12 = r10.f4277g
            int r7 = k.AbstractC0389a.b(r11, r12, r7)
            java.lang.Object r8 = j.n.f4278a
            if (r7 < 0) goto L36
            java.lang.Object[] r11 = r10.f4276f
            r7 = r11[r7]
            if (r7 != r8) goto L37
        L36:
            r7 = 0
        L37:
            k0.t r7 = (k0.t) r7
            if (r7 != 0) goto L48
            long r11 = r6.f4476b
            long r13 = r6.f4478d
            r25 = r11
            r27 = r13
            r29 = 0
            r13 = r38
            goto L5a
        L48:
            long r11 = r7.f4473b
            r13 = r38
            long r11 = r13.F(r11)
            long r14 = r7.f4472a
            boolean r7 = r7.f4474c
            r29 = r7
            r27 = r11
            r25 = r14
        L5a:
            k0.s r7 = new k0.s
            java.util.ArrayList r11 = r6.f4483i
            r31 = r11
            long r11 = r6.f4484j
            r32 = r11
            long r11 = r6.f4485k
            r34 = r11
            long r11 = r6.f4475a
            r17 = r11
            long r14 = r6.f4476b
            r19 = r14
            long r14 = r6.f4478d
            r21 = r14
            boolean r14 = r6.f4479e
            r23 = r14
            float r14 = r6.f4480f
            r24 = r14
            int r14 = r6.f4481g
            r30 = r14
            r16 = r7
            r16.<init>(r17, r19, r21, r23, r24, r25, r27, r29, r30, r31, r32, r34)
            r1.b(r11, r7)
            long r11 = r6.f4475a
            boolean r7 = r6.f4479e
            if (r7 == 0) goto La3
            k0.t r8 = new k0.t
            long r14 = r6.f4476b
            r21 = r5
            long r4 = r6.f4477c
            r15 = r14
            r14 = r8
            r17 = r4
            r19 = r7
            r14.<init>(r15, r17, r19)
            r10.b(r11, r8)
            goto Lba
        La3:
            r21 = r5
            long[] r4 = r10.f4275e
            int r5 = r10.f4277g
            int r4 = k.AbstractC0389a.b(r4, r5, r11)
            if (r4 < 0) goto Lba
            java.lang.Object[] r5 = r10.f4276f
            r6 = r5[r4]
            if (r6 == r8) goto Lba
            r5[r4] = r8
            r4 = 1
            r10.f4274d = r4
        Lba:
            int r5 = r21 + 1
            goto L14
        Lbe:
            r9 = r36
            y.s r2 = new y.s
            r3 = 10
            r2.<init>(r1, r3, r0)
            return r2
    }

    public boolean x(java.lang.Object r5, java.lang.Object r6) {
            r4 = this;
            java.lang.Object r0 = r4.f81e
            j.z r0 = (j.z) r0
            java.lang.Object r1 = r0.e(r5)
            r2 = 0
            if (r1 != 0) goto Lc
            return r2
        Lc:
            boolean r3 = r1 instanceof j.C
            if (r3 == 0) goto L22
            j.C r1 = (j.C) r1
            boolean r6 = r1.j(r6)
            if (r6 == 0) goto L21
            boolean r1 = r1.g()
            if (r1 == 0) goto L21
            r0.g(r5)
        L21:
            return r6
        L22:
            boolean r6 = r1.equals(r6)
            if (r6 == 0) goto L2c
            r0.g(r5)
            r2 = 1
        L2c:
            return r2
    }

    public void y(java.lang.Object r15) {
            r14 = this;
            java.lang.Object r0 = r14.f81e
            j.z r0 = (j.z) r0
            long[] r1 = r0.f4335a
            int r2 = r1.length
            int r2 = r2 + (-2)
            if (r2 < 0) goto L65
            r3 = 0
            r4 = r3
        Ld:
            r5 = r1[r4]
            long r7 = ~r5
            r9 = 7
            long r7 = r7 << r9
            long r7 = r7 & r5
            r9 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r7 = r7 & r9
            int r7 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r7 == 0) goto L60
            int r7 = r4 - r2
            int r7 = ~r7
            int r7 = r7 >>> 31
            r8 = 8
            int r7 = 8 - r7
            r9 = r3
        L27:
            if (r9 >= r7) goto L5e
            r10 = 255(0xff, double:1.26E-321)
            long r10 = r10 & r5
            r12 = 128(0x80, double:6.3E-322)
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 >= 0) goto L5a
            int r10 = r4 << 3
            int r10 = r10 + r9
            java.lang.Object[] r11 = r0.f4336b
            r11 = r11[r10]
            java.lang.Object[] r11 = r0.f4337c
            r11 = r11[r10]
            boolean r12 = r11 instanceof j.C
            if (r12 == 0) goto L50
            java.lang.String r12 = "null cannot be cast to non-null type androidx.collection.MutableScatterSet<Scope of androidx.compose.runtime.collection.ScopeMap.removeScope$lambda$3>"
            D1.i.c(r11, r12)
            j.C r11 = (j.C) r11
            r11.j(r15)
            boolean r11 = r11.g()
            goto L55
        L50:
            if (r11 != r15) goto L54
            r11 = 1
            goto L55
        L54:
            r11 = r3
        L55:
            if (r11 == 0) goto L5a
            r0.h(r10)
        L5a:
            long r5 = r5 >> r8
            int r9 = r9 + 1
            goto L27
        L5e:
            if (r7 != r8) goto L65
        L60:
            if (r4 == r2) goto L65
            int r4 = r4 + 1
            goto Ld
        L65:
            return
    }

    public void z(float r4, float r5, long r6) {
            r3 = this;
            java.lang.Object r0 = r3.f81e
            F0.n r0 = (F0.n) r0
            Z.p r0 = r0.h()
            float r1 = Y.c.d(r6)
            float r2 = Y.c.e(r6)
            r0.q(r1, r2)
            r0.g(r4, r5)
            float r4 = Y.c.d(r6)
            float r4 = -r4
            float r5 = Y.c.e(r6)
            float r5 = -r5
            r0.q(r4, r5)
            return
    }
}
