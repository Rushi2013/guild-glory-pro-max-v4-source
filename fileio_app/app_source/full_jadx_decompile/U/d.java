package U;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class d implements androidx.lifecycle.InterfaceC0245e, android.view.View.OnAttachStateChangeListener {

    /* renamed from: d  reason: collision with root package name */
    public final r0.C0851w f2958d;

    /* renamed from: e  reason: collision with root package name */
    public final X.e f2959e;

    /* renamed from: f  reason: collision with root package name */
    public u0.d f2960f;

    /* renamed from: g  reason: collision with root package name */
    public final j.r f2961g;

    /* renamed from: h  reason: collision with root package name */
    public final j.s f2962h;

    /* renamed from: i  reason: collision with root package name */
    public final long f2963i;

    /* renamed from: j  reason: collision with root package name */
    public int f2964j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f2965k;

    /* renamed from: l  reason: collision with root package name */
    public final j.C0380g f2966l;

    /* renamed from: m  reason: collision with root package name */
    public final O1.b f2967m;

    /* renamed from: n  reason: collision with root package name */
    public final android.os.Handler f2968n;

    /* renamed from: o  reason: collision with root package name */
    public j.r f2969o;

    /* renamed from: p  reason: collision with root package name */
    public long f2970p;

    /* renamed from: q  reason: collision with root package name */
    public final j.r f2971q;

    /* renamed from: r  reason: collision with root package name */
    public r0.Q0 f2972r;

    /* renamed from: s  reason: collision with root package name */
    public boolean f2973s;

    /* renamed from: t  reason: collision with root package name */
    public final C.t f2974t;

    public d(r0.C0851w r3, X.e r4) {
            r2 = this;
            r2.<init>()
            r2.f2958d = r3
            r2.f2959e = r4
            j.r r4 = new j.r
            r4.<init>()
            r2.f2961g = r4
            j.s r4 = new j.s
            r4.<init>()
            r2.f2962h = r4
            r0 = 100
            r2.f2963i = r0
            r4 = 1
            r2.f2964j = r4
            r2.f2965k = r4
            j.g r0 = new j.g
            r1 = 0
            r0.<init>(r1)
            r2.f2966l = r0
            r0 = 6
            O1.b r4 = O1.i.a(r4, r1, r0)
            r2.f2967m = r4
            android.os.Handler r4 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r4.<init>(r0)
            r2.f2968n = r4
            j.r r4 = j.j.f4271a
            java.lang.String r0 = "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>"
            D1.i.c(r4, r0)
            r2.f2969o = r4
            j.r r1 = new j.r
            r1.<init>()
            r2.f2971q = r1
            r0.Q0 r1 = new r0.Q0
            x0.n r3 = r3.getSemanticsOwner()
            x0.m r3 = r3.a()
            D1.i.c(r4, r0)
            r1.<init>(r3, r4)
            r2.f2972r = r1
            C.t r3 = new C.t
            r4 = 2
            r3.<init>(r4, r2)
            r2.f2974t = r3
            return
    }

    @Override // androidx.lifecycle.InterfaceC0245e
    public final void c(androidx.lifecycle.InterfaceC0260u r1) {
            r0 = this;
            r0.w r1 = r0.f2958d
            x0.n r1 = r1.getSemanticsOwner()
            x0.m r1 = r1.a()
            r0.m(r1)
            r0.h()
            r1 = 0
            r0.f2960f = r1
            return
    }

    @Override // androidx.lifecycle.InterfaceC0245e
    public final void d(androidx.lifecycle.InterfaceC0260u r1) {
            r0 = this;
            X.e r1 = r0.f2959e
            java.lang.Object r1 = r1.invoke()
            u0.d r1 = (u0.d) r1
            r0.f2960f = r1
            r0.w r1 = r0.f2958d
            x0.n r1 = r1.getSemanticsOwner()
            x0.m r1 = r1.a()
            r0.l(r1)
            r0.h()
            return
    }

    public final java.lang.Object e(x1.c r9) {
            r8 = this;
            boolean r0 = r9 instanceof U.c
            if (r0 == 0) goto L13
            r0 = r9
            U.c r0 = (U.c) r0
            int r1 = r0.f2957k
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f2957k = r1
            goto L18
        L13:
            U.c r0 = new U.c
            r0.<init>(r8, r9)
        L18:
            java.lang.Object r9 = r0.f2955i
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f2957k
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L38
            if (r2 != r3) goto L30
            O1.a r2 = r0.f2954h
            U.d r5 = r0.f2953g
            Y.d.o0(r9)     // Catch: java.lang.Throwable -> L2e
            goto L4e
        L2e:
            r9 = move-exception
            goto L9c
        L30:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L38:
            O1.a r2 = r0.f2954h
            U.d r5 = r0.f2953g
            Y.d.o0(r9)     // Catch: java.lang.Throwable -> L2e
            goto L5b
        L40:
            Y.d.o0(r9)
            O1.b r9 = r8.f2967m     // Catch: java.lang.Throwable -> L9a
            r9.getClass()     // Catch: java.lang.Throwable -> L9a
            O1.a r2 = new O1.a     // Catch: java.lang.Throwable -> L9a
            r2.<init>(r9)     // Catch: java.lang.Throwable -> L9a
            r5 = r8
        L4e:
            r0.f2953g = r5     // Catch: java.lang.Throwable -> L2e
            r0.f2954h = r2     // Catch: java.lang.Throwable -> L2e
            r0.f2957k = r4     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r9 = r2.b(r0)     // Catch: java.lang.Throwable -> L2e
            if (r9 != r1) goto L5b
            return r1
        L5b:
            java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L2e
            boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L2e
            if (r9 == 0) goto L90
            r2.c()     // Catch: java.lang.Throwable -> L2e
            boolean r9 = r5.g()     // Catch: java.lang.Throwable -> L2e
            if (r9 == 0) goto L6f
            r5.h()     // Catch: java.lang.Throwable -> L2e
        L6f:
            boolean r9 = r5.f2973s     // Catch: java.lang.Throwable -> L2e
            if (r9 != 0) goto L7c
            r5.f2973s = r4     // Catch: java.lang.Throwable -> L2e
            android.os.Handler r9 = r5.f2968n     // Catch: java.lang.Throwable -> L2e
            C.t r6 = r5.f2974t     // Catch: java.lang.Throwable -> L2e
            r9.post(r6)     // Catch: java.lang.Throwable -> L2e
        L7c:
            j.g r9 = r5.f2966l     // Catch: java.lang.Throwable -> L2e
            r9.clear()     // Catch: java.lang.Throwable -> L2e
            long r6 = r5.f2963i     // Catch: java.lang.Throwable -> L2e
            r0.f2953g = r5     // Catch: java.lang.Throwable -> L2e
            r0.f2954h = r2     // Catch: java.lang.Throwable -> L2e
            r0.f2957k = r3     // Catch: java.lang.Throwable -> L2e
            java.lang.Object r9 = M1.AbstractC0157x.e(r6, r0)     // Catch: java.lang.Throwable -> L2e
            if (r9 != r1) goto L4e
            return r1
        L90:
            j.g r9 = r5.f2966l
            r9.clear()
            r1.m r9 = r1.C0871m.f7018a
            return r9
        L98:
            r5 = r8
            goto L9c
        L9a:
            r9 = move-exception
            goto L98
        L9c:
            j.g r0 = r5.f2966l
            r0.clear()
            throw r9
    }

    public final j.r f() {
            r2 = this;
            boolean r0 = r2.f2965k
            if (r0 == 0) goto L19
            r0 = 0
            r2.f2965k = r0
            r0.w r0 = r2.f2958d
            x0.n r0 = r0.getSemanticsOwner()
            j.r r0 = r0.Q.e(r0)
            r2.f2969o = r0
            long r0 = java.lang.System.currentTimeMillis()
            r2.f2970p = r0
        L19:
            j.r r0 = r2.f2969o
            return r0
    }

    public final boolean g() {
            r1 = this;
            u0.d r0 = r1.f2960f
            if (r0 == 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public final void h() {
            r25 = this;
            r0 = r25
            u0.d r1 = r0.f2960f
            if (r1 != 0) goto L7
            return
        L7:
            int r2 = android.os.Build.VERSION.SDK_INT
            r3 = 29
            if (r2 >= r3) goto Le
            return
        Le:
            j.r r2 = r0.f2961g
            int r4 = r2.f4299e
            java.lang.Object r5 = r1.f7334a
            java.lang.String r7 = "TREAT_AS_VIEW_TREE_APPEARED"
            java.lang.String r8 = "TREAT_AS_VIEW_TREE_APPEARING"
            r14 = 7
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r17 = 0
            android.view.View r1 = r1.f7335b
            if (r4 == 0) goto Lff
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.lang.Object[] r3 = r2.f4297c
            long[] r9 = r2.f4295a
            int r10 = r9.length
            int r10 = r10 + (-2)
            if (r10 < 0) goto L7f
            r11 = r17
        L34:
            r12 = r9[r11]
            r22 = r7
            long r6 = ~r12
            long r6 = r6 << r14
            long r6 = r6 & r12
            long r6 = r6 & r15
            int r6 = (r6 > r15 ? 1 : (r6 == r15 ? 0 : -1))
            if (r6 == 0) goto L73
            int r6 = r11 - r10
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r7 = r17
        L4b:
            if (r7 >= r6) goto L6f
            r20 = 255(0xff, double:1.26E-321)
            long r23 = r12 & r20
            r18 = 128(0x80, double:6.3E-322)
            int r23 = (r23 > r18 ? 1 : (r23 == r18 ? 0 : -1))
            if (r23 >= 0) goto L64
            int r23 = r11 << 3
            int r23 = r23 + r7
            r23 = r3[r23]
            r15 = r23
            u0.i r15 = (u0.i) r15
            r4.add(r15)
        L64:
            r15 = 8
            long r12 = r12 >> r15
            int r7 = r7 + 1
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L4b
        L6f:
            r15 = 8
            if (r6 != r15) goto L81
        L73:
            if (r11 == r10) goto L81
            int r11 = r11 + 1
            r7 = r22
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L34
        L7f:
            r22 = r7
        L81:
            java.util.ArrayList r3 = new java.util.ArrayList
            int r6 = r4.size()
            r3.<init>(r6)
            int r6 = r4.size()
            r7 = r17
        L90:
            if (r7 >= r6) goto La0
            java.lang.Object r9 = r4.get(r7)
            u0.i r9 = (u0.i) r9
            android.view.ViewStructure r9 = r9.f7336a
            r3.add(r9)
            int r7 = r7 + 1
            goto L90
        La0:
            int r4 = android.os.Build.VERSION.SDK_INT
            r6 = 34
            if (r4 < r6) goto Lb0
            android.view.contentcapture.ContentCaptureSession r4 = r0.J0.b(r5)
            u0.c.a(r4, r3)
        Lad:
            r7 = r22
            goto Lfc
        Lb0:
            r6 = 29
            if (r4 < r6) goto Lad
            android.view.contentcapture.ContentCaptureSession r4 = r0.J0.b(r5)
            android.view.ViewStructure r4 = u0.b.b(r4, r1)
            android.os.Bundle r6 = u0.AbstractC0921a.a(r4)
            r7 = 1
            r6.putBoolean(r8, r7)
            android.view.contentcapture.ContentCaptureSession r6 = r0.J0.b(r5)
            u0.b.d(r6, r4)
            r4 = r17
        Lcd:
            int r6 = r3.size()
            if (r4 >= r6) goto Le3
            android.view.contentcapture.ContentCaptureSession r6 = r0.J0.b(r5)
            java.lang.Object r7 = r3.get(r4)
            android.view.ViewStructure r7 = (android.view.ViewStructure) r7
            u0.b.d(r6, r7)
            int r4 = r4 + 1
            goto Lcd
        Le3:
            android.view.contentcapture.ContentCaptureSession r3 = r0.J0.b(r5)
            android.view.ViewStructure r3 = u0.b.b(r3, r1)
            android.os.Bundle r4 = u0.AbstractC0921a.a(r3)
            r7 = r22
            r6 = 1
            r4.putBoolean(r7, r6)
            android.view.contentcapture.ContentCaptureSession r4 = r0.J0.b(r5)
            u0.b.d(r4, r3)
        Lfc:
            r2.a()
        Lff:
            j.s r2 = r0.f2962h
            int r3 = r2.f4304d
            if (r3 == 0) goto L219
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int[] r4 = r2.f4302b
            long[] r6 = r2.f4301a
            int r9 = r6.length
            int r9 = r9 + (-2)
            if (r9 < 0) goto L16a
            r10 = r17
        L115:
            r11 = r6[r10]
            r13 = r6
            r22 = r7
            long r6 = ~r11
            long r6 = r6 << r14
            long r6 = r6 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r6 = r6 & r15
            int r6 = (r6 > r15 ? 1 : (r6 == r15 ? 0 : -1))
            if (r6 == 0) goto L15b
            int r6 = r10 - r9
            int r6 = ~r6
            int r6 = r6 >>> 31
            r7 = 8
            int r6 = 8 - r6
            r7 = r17
        L132:
            if (r7 >= r6) goto L152
            r20 = 255(0xff, double:1.26E-321)
            long r23 = r11 & r20
            r18 = 128(0x80, double:6.3E-322)
            int r23 = (r23 > r18 ? 1 : (r23 == r18 ? 0 : -1))
            if (r23 >= 0) goto L14b
            int r23 = r10 << 3
            int r23 = r23 + r7
            r23 = r4[r23]
            java.lang.Integer r14 = java.lang.Integer.valueOf(r23)
            r3.add(r14)
        L14b:
            r14 = 8
            long r11 = r11 >> r14
            int r7 = r7 + 1
            r14 = 7
            goto L132
        L152:
            r14 = 8
            r18 = 128(0x80, double:6.3E-322)
            r20 = 255(0xff, double:1.26E-321)
            if (r6 != r14) goto L16c
            goto L161
        L15b:
            r14 = 8
            r18 = 128(0x80, double:6.3E-322)
            r20 = 255(0xff, double:1.26E-321)
        L161:
            if (r10 == r9) goto L16c
            int r10 = r10 + 1
            r6 = r13
            r7 = r22
            r14 = 7
            goto L115
        L16a:
            r22 = r7
        L16c:
            java.util.ArrayList r4 = new java.util.ArrayList
            int r6 = r3.size()
            r4.<init>(r6)
            int r6 = r3.size()
            r7 = r17
        L17b:
            if (r7 >= r6) goto L192
            java.lang.Object r9 = r3.get(r7)
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            long r9 = (long) r9
            java.lang.Long r9 = java.lang.Long.valueOf(r9)
            r4.add(r9)
            int r7 = r7 + 1
            goto L17b
        L192:
            int r3 = r4.size()
            long[] r3 = new long[r3]
            java.util.Iterator r4 = r4.iterator()
        L19c:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto L1b3
            java.lang.Object r6 = r4.next()
            java.lang.Number r6 = (java.lang.Number) r6
            long r6 = r6.longValue()
            int r9 = r17 + 1
            r3[r17] = r6
            r17 = r9
            goto L19c
        L1b3:
            int r4 = android.os.Build.VERSION.SDK_INT
            r6 = 34
            if (r4 < r6) goto L1ce
            android.view.contentcapture.ContentCaptureSession r4 = r0.J0.b(r5)
            K.e r1 = Y.f.t(r1)
            java.util.Objects.requireNonNull(r1)
            java.lang.Object r1 = r1.f1792a
            android.view.autofill.AutofillId r1 = Z.v.d(r1)
            u0.b.f(r4, r1, r3)
            goto L216
        L1ce:
            r6 = 29
            if (r4 < r6) goto L216
            android.view.contentcapture.ContentCaptureSession r4 = r0.J0.b(r5)
            android.view.ViewStructure r4 = u0.b.b(r4, r1)
            android.os.Bundle r6 = u0.AbstractC0921a.a(r4)
            r7 = 1
            r6.putBoolean(r8, r7)
            android.view.contentcapture.ContentCaptureSession r6 = r0.J0.b(r5)
            u0.b.d(r6, r4)
            android.view.contentcapture.ContentCaptureSession r4 = r0.J0.b(r5)
            K.e r6 = Y.f.t(r1)
            java.util.Objects.requireNonNull(r6)
            java.lang.Object r6 = r6.f1792a
            android.view.autofill.AutofillId r6 = Z.v.d(r6)
            u0.b.f(r4, r6, r3)
            android.view.contentcapture.ContentCaptureSession r3 = r0.J0.b(r5)
            android.view.ViewStructure r1 = u0.b.b(r3, r1)
            android.os.Bundle r3 = u0.AbstractC0921a.a(r1)
            r6 = r22
            r4 = 1
            r3.putBoolean(r6, r4)
            android.view.contentcapture.ContentCaptureSession r3 = r0.J0.b(r5)
            u0.b.d(r3, r1)
        L216:
            r2.b()
        L219:
            return
    }

    public final void i(x0.m r20, r0.Q0 r21) {
            r19 = this;
            r0 = r19
            r1 = r20
            r2 = 1
            r3 = 4
            java.util.List r4 = x0.m.h(r1, r2, r3)
            int r5 = r4.size()
            r7 = 0
        Lf:
            if (r7 >= r5) goto L38
            java.lang.Object r8 = r4.get(r7)
            x0.m r8 = (x0.m) r8
            j.r r9 = r19.f()
            int r10 = r8.f7837g
            boolean r9 = r9.b(r10)
            if (r9 == 0) goto L33
            r9 = r21
            j.s r10 = r9.f6678b
            int r11 = r8.f7837g
            boolean r10 = r10.c(r11)
            if (r10 != 0) goto L35
            r0.l(r8)
            goto L35
        L33:
            r9 = r21
        L35:
            int r7 = r7 + 1
            goto Lf
        L38:
            j.r r4 = r0.f2971q
            int[] r5 = r4.f4296b
            long[] r7 = r4.f4295a
            int r8 = r7.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto L94
            r9 = 0
        L44:
            r10 = r7[r9]
            long r12 = ~r10
            r14 = 7
            long r12 = r12 << r14
            long r12 = r12 & r10
            r14 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r12 = r12 & r14
            int r12 = (r12 > r14 ? 1 : (r12 == r14 ? 0 : -1))
            if (r12 == 0) goto L8f
            int r12 = r9 - r8
            int r12 = ~r12
            int r12 = r12 >>> 31
            r13 = 8
            int r12 = 8 - r12
            r14 = 0
        L5e:
            if (r14 >= r12) goto L8d
            r15 = 255(0xff, double:1.26E-321)
            long r15 = r15 & r10
            r17 = 128(0x80, double:6.3E-322)
            int r15 = (r15 > r17 ? 1 : (r15 == r17 ? 0 : -1))
            if (r15 >= 0) goto L89
            int r15 = r9 << 3
            int r15 = r15 + r14
            r15 = r5[r15]
            j.r r6 = r19.f()
            boolean r6 = r6.b(r15)
            if (r6 != 0) goto L89
            j.r r6 = r0.f2961g
            boolean r17 = r6.c(r15)
            if (r17 == 0) goto L84
            r6.g(r15)
            goto L89
        L84:
            j.s r6 = r0.f2962h
            r6.a(r15)
        L89:
            long r10 = r10 >> r13
            int r14 = r14 + 1
            goto L5e
        L8d:
            if (r12 != r13) goto L94
        L8f:
            if (r9 == r8) goto L94
            int r9 = r9 + 1
            goto L44
        L94:
            java.util.List r1 = x0.m.h(r1, r2, r3)
            int r2 = r1.size()
            r6 = 0
        L9d:
            if (r6 >= r2) goto Lcf
            java.lang.Object r3 = r1.get(r6)
            x0.m r3 = (x0.m) r3
            j.r r5 = r19.f()
            int r7 = r3.f7837g
            boolean r5 = r5.b(r7)
            if (r5 == 0) goto Lcc
            int r5 = r3.f7837g
            boolean r7 = r4.b(r5)
            if (r7 == 0) goto Lcc
            java.lang.Object r5 = r4.e(r5)
            if (r5 == 0) goto Lc5
            r0.Q0 r5 = (r0.Q0) r5
            r0.i(r3, r5)
            goto Lcc
        Lc5:
            java.lang.String r1 = "node not present in pruned tree before this change"
            Y.h.J(r1)
            r1 = 0
            throw r1
        Lcc:
            int r6 = r6 + 1
            goto L9d
        Lcf:
            return
    }

    public final void j(java.lang.String r6, int r7) {
            r5 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 >= r1) goto L7
            return
        L7:
            u0.d r2 = r5.f2960f
            if (r2 != 0) goto Lc
            return
        Lc:
            long r3 = (long) r7
            android.view.autofill.AutofillId r7 = r2.a(r3)
            if (r7 == 0) goto L1f
            if (r0 < r1) goto L1e
            java.lang.Object r0 = r2.f7334a
            android.view.contentcapture.ContentCaptureSession r0 = r0.J0.b(r0)
            u0.b.e(r0, r7, r6)
        L1e:
            return
        L1f:
            java.lang.String r6 = "Invalid content capture ID"
            Y.h.J(r6)
            r6 = 0
            throw r6
    }

    public final void k(x0.m r21, r0.Q0 r22) {
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = r22
            j.s r3 = new j.s
            r3.<init>()
            r4 = 1
            r5 = 4
            java.util.List r6 = x0.m.h(r1, r4, r5)
            int r7 = r6.size()
            r9 = 0
        L16:
            O1.b r10 = r0.f2967m
            r1.m r11 = r1.C0871m.f7018a
            j.g r12 = r0.f2966l
            q0.D r13 = r1.f7833c
            if (r9 >= r7) goto L4c
            java.lang.Object r14 = r6.get(r9)
            x0.m r14 = (x0.m) r14
            j.r r15 = r20.f()
            int r8 = r14.f7837g
            boolean r8 = r15.b(r8)
            if (r8 == 0) goto L49
            j.s r8 = r2.f6678b
            int r14 = r14.f7837g
            boolean r8 = r8.c(r14)
            if (r8 != 0) goto L46
            boolean r1 = r12.add(r13)
            if (r1 == 0) goto L45
            r10.m(r11)
        L45:
            return
        L46:
            r3.a(r14)
        L49:
            int r9 = r9 + 1
            goto L16
        L4c:
            j.s r2 = r2.f6678b
            int[] r6 = r2.f4302b
            long[] r2 = r2.f4301a
            int r7 = r2.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto La0
            r8 = 0
        L58:
            r14 = r2[r8]
            long r4 = ~r14
            r16 = 7
            long r4 = r4 << r16
            long r4 = r4 & r14
            r16 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r4 = r4 & r16
            int r4 = (r4 > r16 ? 1 : (r4 == r16 ? 0 : -1))
            if (r4 == 0) goto La3
            int r4 = r8 - r7
            int r4 = ~r4
            int r4 = r4 >>> 31
            r5 = 8
            int r4 = 8 - r4
            r9 = 0
        L75:
            if (r9 >= r4) goto L9d
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r14 & r16
            r18 = 128(0x80, double:6.3E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto L99
            int r16 = r8 << 3
            int r16 = r16 + r9
            r5 = r6[r16]
            boolean r5 = r3.c(r5)
            if (r5 != 0) goto L97
            boolean r1 = r12.add(r13)
            if (r1 == 0) goto L96
            r10.m(r11)
        L96:
            return
        L97:
            r5 = 8
        L99:
            long r14 = r14 >> r5
            int r9 = r9 + 1
            goto L75
        L9d:
            if (r4 != r5) goto La0
            goto La3
        La0:
            r2 = 1
            r3 = 4
            goto Laa
        La3:
            if (r8 == r7) goto La0
            int r8 = r8 + 1
            r4 = 1
            r5 = 4
            goto L58
        Laa:
            java.util.List r1 = x0.m.h(r1, r2, r3)
            int r2 = r1.size()
            r8 = 0
        Lb3:
            if (r8 >= r2) goto Le1
            java.lang.Object r3 = r1.get(r8)
            x0.m r3 = (x0.m) r3
            j.r r4 = r20.f()
            int r5 = r3.f7837g
            boolean r4 = r4.b(r5)
            if (r4 == 0) goto Lde
            j.r r4 = r0.f2971q
            int r5 = r3.f7837g
            java.lang.Object r4 = r4.e(r5)
            if (r4 == 0) goto Ld7
            r0.Q0 r4 = (r0.Q0) r4
            r0.k(r3, r4)
            goto Lde
        Ld7:
            java.lang.String r1 = "node not present in pruned tree before this change"
            Y.h.J(r1)
            r1 = 0
            throw r1
        Lde:
            int r8 = r8 + 1
            goto Lb3
        Le1:
            return
    }

    public final void l(x0.m r21) {
            r20 = this;
            r0 = r20
            r1 = r21
            boolean r2 = r20.g()
            if (r2 != 0) goto Lb
            return
        Lb:
            x0.i r2 = r1.f7834d
            x0.s r3 = x0.p.f7881w
            java.util.LinkedHashMap r2 = r2.f7825d
            java.lang.Object r3 = r2.get(r3)
            r4 = 0
            if (r3 != 0) goto L19
            r3 = r4
        L19:
            java.lang.Boolean r3 = (java.lang.Boolean) r3
            int r5 = r0.f2964j
            r6 = 1
            if (r5 != r6) goto L44
            java.lang.Boolean r5 = java.lang.Boolean.TRUE
            boolean r5 = D1.i.a(r3, r5)
            if (r5 == 0) goto L44
            x0.s r3 = x0.h.f7809k
            java.lang.Object r2 = r2.get(r3)
            if (r2 != 0) goto L31
            r2 = r4
        L31:
            x0.a r2 = (x0.C0972a) r2
            if (r2 == 0) goto L6c
            r1.c r2 = r2.f7786b
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            if (r2 == 0) goto L6c
            java.lang.Boolean r3 = java.lang.Boolean.FALSE
            java.lang.Object r2 = r2.invoke(r3)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            goto L6c
        L44:
            int r5 = r0.f2964j
            r7 = 2
            if (r5 != r7) goto L6c
            java.lang.Boolean r5 = java.lang.Boolean.FALSE
            boolean r3 = D1.i.a(r3, r5)
            if (r3 == 0) goto L6c
            x0.s r3 = x0.h.f7809k
            java.lang.Object r2 = r2.get(r3)
            if (r2 != 0) goto L5a
            r2 = r4
        L5a:
            x0.a r2 = (x0.C0972a) r2
            if (r2 == 0) goto L6c
            r1.c r2 = r2.f7786b
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            if (r2 == 0) goto L6c
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            java.lang.Object r2 = r2.invoke(r3)
            java.lang.Boolean r2 = (java.lang.Boolean) r2
        L6c:
            u0.d r2 = r0.f2960f
            r3 = 8
            r5 = 0
            int r7 = r1.f7837g
            if (r2 != 0) goto L77
            goto L1a2
        L77:
            int r8 = android.os.Build.VERSION.SDK_INT
            r9 = 29
            if (r8 >= r9) goto L7f
            goto L1a2
        L7f:
            r0.w r10 = r0.f2958d
            K.e r10 = Y.f.t(r10)
            if (r10 != 0) goto L89
            goto L1a2
        L89:
            x0.m r11 = r21.j()
            if (r11 == 0) goto L9a
            int r10 = r11.f7837g
            long r10 = (long) r10
            android.view.autofill.AutofillId r10 = r2.a(r10)
            if (r10 != 0) goto La0
            goto L1a2
        L9a:
            java.lang.Object r10 = r10.f1792a
            android.view.autofill.AutofillId r10 = Z.v.d(r10)
        La0:
            long r11 = (long) r7
            if (r8 < r9) goto Lb3
            java.lang.Object r2 = r2.f7334a
            android.view.contentcapture.ContentCaptureSession r2 = r0.J0.b(r2)
            android.view.ViewStructure r2 = u0.b.c(r2, r10, r11)
            u0.i r8 = new u0.i
            r8.<init>(r2)
            goto Lb4
        Lb3:
            r8 = r4
        Lb4:
            if (r8 != 0) goto Lb8
            goto L1a2
        Lb8:
            x0.s r2 = x0.p.f7854C
            x0.i r9 = r1.f7834d
            java.util.LinkedHashMap r10 = r9.f7825d
            boolean r2 = r10.containsKey(r2)
            if (r2 == 0) goto Lc6
            goto L1a2
        Lc6:
            android.view.ViewStructure r11 = r8.f7336a
            android.os.Bundle r2 = u0.h.a(r11)
            if (r2 == 0) goto Ld5
            java.lang.String r12 = "android.view.contentcapture.EventTimestamp"
            long r13 = r0.f2970p
            r2.putLong(r12, r13)
        Ld5:
            x0.s r2 = x0.p.f7878t
            java.lang.Object r2 = r10.get(r2)
            if (r2 != 0) goto Lde
            r2 = r4
        Lde:
            java.lang.String r2 = (java.lang.String) r2
            if (r2 == 0) goto Le5
            r11.setId(r7, r4, r4, r2)
        Le5:
            x0.s r2 = x0.p.f7879u
            java.lang.Object r2 = r10.get(r2)
            if (r2 != 0) goto Lee
            r2 = r4
        Lee:
            java.util.List r2 = (java.util.List) r2
            java.lang.String r12 = "\n"
            android.view.ViewStructure r13 = r8.f7336a
            if (r2 == 0) goto L102
            java.lang.String r14 = "android.widget.TextView"
            u0.h.b(r13, r14)
            java.lang.String r2 = i0.c.q(r12, r2)
            u0.h.e(r13, r2)
        L102:
            x0.s r2 = x0.p.f7882x
            java.lang.Object r2 = r10.get(r2)
            if (r2 != 0) goto L10b
            r2 = r4
        L10b:
            z0.f r2 = (z0.C1011f) r2
            if (r2 == 0) goto L117
            java.lang.String r14 = "android.widget.EditText"
            u0.h.b(r13, r14)
            u0.h.e(r13, r2)
        L117:
            x0.s r2 = x0.p.f7859a
            java.lang.Object r2 = r10.get(r2)
            if (r2 != 0) goto L120
            r2 = r4
        L120:
            java.util.List r2 = (java.util.List) r2
            if (r2 == 0) goto L12b
            java.lang.String r2 = i0.c.q(r12, r2)
            u0.h.c(r11, r2)
        L12b:
            x0.s r2 = x0.p.f7877s
            java.lang.Object r2 = r10.get(r2)
            if (r2 != 0) goto L134
            r2 = r4
        L134:
            x0.f r2 = (x0.f) r2
            if (r2 == 0) goto L143
            int r2 = r2.f7794a
            java.lang.String r2 = r0.Q.q(r2)
            if (r2 == 0) goto L143
            u0.h.b(r13, r2)
        L143:
            z0.D r2 = r0.Q.g(r9)
            if (r2 == 0) goto L164
            z0.C r2 = r2.f8095a
            z0.G r9 = r2.f8086b
            z0.z r9 = r9.f8109a
            long r9 = r9.f8254b
            float r9 = L0.m.c(r9)
            L0.b r2 = r2.f8091g
            float r10 = r2.b()
            float r10 = r10 * r9
            float r2 = r2.q()
            float r2 = r2 * r10
            u0.h.f(r11, r2, r5, r5, r5)
        L164:
            x0.m r2 = r21.j()
            Y.e r9 = Y.e.f3096e
            if (r2 != 0) goto L16d
            goto L188
        L16d:
            q0.Z r10 = r21.c()
            if (r10 == 0) goto L188
            S.p r12 = r10.I0()
            boolean r12 = r12.f2873p
            if (r12 == 0) goto L17c
            r4 = r10
        L17c:
            if (r4 == 0) goto L188
            S.p r2 = r2.f7831a
            q0.Z r2 = q0.AbstractC0754f.r(r2, r3)
            Y.e r9 = r2.W(r4, r6)
        L188:
            float r2 = r9.f3097a
            int r12 = (int) r2
            float r2 = r9.f3098b
            int r13 = (int) r2
            float r2 = r9.c()
            int r2 = (int) r2
            float r4 = r9.b()
            int r4 = (int) r4
            r14 = 0
            r15 = 0
            r16 = r2
            r17 = r4
            u0.h.d(r11, r12, r13, r14, r15, r16, r17)
            r4 = r8
        L1a2:
            if (r4 != 0) goto L1a6
            goto L227
        L1a6:
            j.s r2 = r0.f2962h
            boolean r8 = r2.c(r7)
            if (r8 == 0) goto L222
            int r4 = java.lang.Integer.hashCode(r7)
            r8 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r4 = r4 * r8
            int r8 = r4 << 16
            r4 = r4 ^ r8
            r8 = r4 & 127(0x7f, float:1.78E-43)
            int r9 = r2.f4303c
            int r4 = r4 >>> 7
            r4 = r4 & r9
            r10 = r5
        L1c1:
            long[] r11 = r2.f4301a
            int r12 = r4 >> 3
            r13 = r4 & 7
            int r13 = r13 << 3
            r14 = r11[r12]
            long r14 = r14 >>> r13
            int r12 = r12 + r6
            r16 = r11[r12]
            int r11 = 64 - r13
            long r11 = r16 << r11
            long r5 = (long) r13
            long r5 = -r5
            r13 = 63
            long r5 = r5 >> r13
            long r5 = r5 & r11
            long r5 = r5 | r14
            long r11 = (long) r8
            r13 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r11 = r11 * r13
            long r11 = r11 ^ r5
            long r13 = r11 - r13
            long r11 = ~r11
            long r11 = r11 & r13
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
        L1ec:
            r18 = 0
            int r15 = (r11 > r18 ? 1 : (r11 == r18 ? 0 : -1))
            if (r15 == 0) goto L20a
            int r15 = java.lang.Long.numberOfTrailingZeros(r11)
            int r15 = r15 >> 3
            int r15 = r15 + r4
            r15 = r15 & r9
            int[] r3 = r2.f4302b
            r3 = r3[r15]
            if (r3 != r7) goto L201
            goto L214
        L201:
            r18 = 1
            long r18 = r11 - r18
            long r11 = r11 & r18
            r3 = 8
            goto L1ec
        L20a:
            long r11 = ~r5
            r3 = 6
            long r11 = r11 << r3
            long r5 = r5 & r11
            long r5 = r5 & r13
            int r3 = (r5 > r18 ? 1 : (r5 == r18 ? 0 : -1))
            if (r3 == 0) goto L21a
            r15 = -1
        L214:
            if (r15 < 0) goto L227
            r2.f(r15)
            goto L227
        L21a:
            r3 = 8
            int r10 = r10 + r3
            int r4 = r4 + r10
            r4 = r4 & r9
            r5 = 0
            r6 = 1
            goto L1c1
        L222:
            j.r r2 = r0.f2961g
            r2.h(r7, r4)
        L227:
            r2 = 4
            r3 = 1
            java.util.List r1 = x0.m.h(r1, r3, r2)
            int r2 = r1.size()
            r5 = 0
        L232:
            if (r5 >= r2) goto L240
            java.lang.Object r3 = r1.get(r5)
            x0.m r3 = (x0.m) r3
            r0.l(r3)
            int r5 = r5 + 1
            goto L232
        L240:
            return
    }

    public final void m(x0.m r4) {
            r3 = this;
            boolean r0 = r3.g()
            if (r0 != 0) goto L7
            return
        L7:
            int r0 = r4.f7837g
            j.r r1 = r3.f2961g
            boolean r2 = r1.c(r0)
            if (r2 == 0) goto L15
            r1.g(r0)
            goto L1a
        L15:
            j.s r1 = r3.f2962h
            r1.a(r0)
        L1a:
            r0 = 4
            r1 = 1
            java.util.List r4 = x0.m.h(r4, r1, r0)
            int r0 = r4.size()
            r1 = 0
        L25:
            if (r1 >= r0) goto L33
            java.lang.Object r2 = r4.get(r1)
            x0.m r2 = (x0.m) r2
            r3.m(r2)
            int r1 = r1 + 1
            goto L25
        L33:
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(android.view.View r1) {
            r0 = this;
            return
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(android.view.View r2) {
            r1 = this;
            android.os.Handler r2 = r1.f2968n
            C.t r0 = r1.f2974t
            r2.removeCallbacks(r0)
            r2 = 0
            r1.f2960f = r2
            return
    }
}
