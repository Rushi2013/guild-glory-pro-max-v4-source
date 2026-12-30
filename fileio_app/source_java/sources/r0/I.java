package r0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class I extends Y0.AbstractC0179b {

    /* renamed from: N  reason: collision with root package name */
    public static final j.q f6602N = null;

    /* renamed from: A  reason: collision with root package name */
    public j.r f6603A;
    public final j.s B;

    /* renamed from: C  reason: collision with root package name */
    public final j.p f6604C;

    /* renamed from: D  reason: collision with root package name */
    public final j.p f6605D;

    /* renamed from: E  reason: collision with root package name */
    public final java.lang.String f6606E;

    /* renamed from: F  reason: collision with root package name */
    public final java.lang.String f6607F;

    /* renamed from: G  reason: collision with root package name */
    public final F0.n f6608G;

    /* renamed from: H  reason: collision with root package name */
    public final j.r f6609H;

    /* renamed from: I  reason: collision with root package name */
    public r0.Q0 f6610I;

    /* renamed from: J  reason: collision with root package name */
    public boolean f6611J;

    /* renamed from: K  reason: collision with root package name */
    public final C.t f6612K;

    /* renamed from: L  reason: collision with root package name */
    public final java.util.ArrayList f6613L;

    /* renamed from: M  reason: collision with root package name */
    public final r0.F f6614M;

    /* renamed from: d  reason: collision with root package name */
    public final r0.C0851w f6615d;

    /* renamed from: e  reason: collision with root package name */
    public int f6616e;

    /* renamed from: f  reason: collision with root package name */
    public final r0.F f6617f;

    /* renamed from: g  reason: collision with root package name */
    public final android.view.accessibility.AccessibilityManager f6618g;

    /* renamed from: h  reason: collision with root package name */
    public long f6619h;

    /* renamed from: i  reason: collision with root package name */
    public final r0.accessibility.AccessibilityManager$AccessibilityStateChangeListenerC0853x f6620i;

    /* renamed from: j  reason: collision with root package name */
    public final r0.accessibility.AccessibilityManager$TouchExplorationStateChangeListenerC0855y f6621j;

    /* renamed from: k  reason: collision with root package name */
    public java.util.List f6622k;

    /* renamed from: l  reason: collision with root package name */
    public final android.os.Handler f6623l;

    /* renamed from: m  reason: collision with root package name */
    public final y.s f6624m;

    /* renamed from: n  reason: collision with root package name */
    public int f6625n;

    /* renamed from: o  reason: collision with root package name */
    public Z0.e f6626o;

    /* renamed from: p  reason: collision with root package name */
    public boolean f6627p;

    /* renamed from: q  reason: collision with root package name */
    public final j.r f6628q;

    /* renamed from: r  reason: collision with root package name */
    public final j.r f6629r;

    /* renamed from: s  reason: collision with root package name */
    public final j.I f6630s;

    /* renamed from: t  reason: collision with root package name */
    public final j.I f6631t;

    /* renamed from: u  reason: collision with root package name */
    public int f6632u;

    /* renamed from: v  reason: collision with root package name */
    public java.lang.Integer f6633v;

    /* renamed from: w  reason: collision with root package name */
    public final j.C0380g f6634w;

    /* renamed from: x  reason: collision with root package name */
    public final O1.b f6635x;

    /* renamed from: y  reason: collision with root package name */
    public boolean f6636y;

    /* renamed from: z  reason: collision with root package name */
    public r0.D f6637z;

    static {
            r0 = 32
            int[] r1 = new int[r0]
            r1 = {x0046: FILL_ARRAY_DATA  , data: [2131034113, 2131034114, 2131034125, 2131034136, 2131034139, 2131034140, 2131034141, 2131034142, 2131034143, 2131034144, 2131034115, 2131034116, 2131034117, 2131034118, 2131034119, 2131034120, 2131034121, 2131034122, 2131034123, 2131034124, 2131034126, 2131034127, 2131034128, 2131034129, 2131034130, 2131034131, 2131034132, 2131034133, 2131034134, 2131034135, 2131034137, 2131034138} // fill-array
            int r2 = j.AbstractC0382i.f4270a
            j.q r2 = new j.q
            r2.<init>(r0)
            int r3 = r2.f4294b
            if (r3 < 0) goto L2e
            int r4 = r3 + 32
            r2.b(r4)
            int[] r5 = r2.f4293a
            int r6 = r2.f4294b
            if (r3 == r6) goto L20
            s1.k.s0(r5, r5, r4, r3, r6)
        L20:
            r4 = 0
            r6 = 12
            s1.k.u0(r1, r5, r3, r4, r6)
            int r1 = r2.f4294b
            int r1 = r1 + r0
            r2.f4294b = r1
            r0.I.f6602N = r2
            return
        L2e:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "Index "
            java.lang.String r4 = " must be in 0.."
            java.lang.StringBuilder r1 = A.AbstractC0016m.h(r1, r3, r4)
            int r2 = r2.f4294b
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public I(r0.C0851w r5) {
            r4 = this;
            r4.<init>()
            r4.f6615d = r5
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            r4.f6616e = r0
            r0.F r1 = new r0.F
            r2 = 0
            r1.<init>(r4, r2)
            r4.f6617f = r1
            android.content.Context r1 = r5.getContext()
            java.lang.String r2 = "accessibility"
            java.lang.Object r1 = r1.getSystemService(r2)
            java.lang.String r2 = "null cannot be cast to non-null type android.view.accessibility.AccessibilityManager"
            D1.i.c(r1, r2)
            android.view.accessibility.AccessibilityManager r1 = (android.view.accessibility.AccessibilityManager) r1
            r4.f6618g = r1
            r2 = 100
            r4.f6619h = r2
            r0.x r2 = new r0.x
            r2.<init>(r4)
            r4.f6620i = r2
            r0.y r2 = new r0.y
            r2.<init>(r4)
            r4.f6621j = r2
            r2 = -1
            java.util.List r1 = r1.getEnabledAccessibilityServiceList(r2)
            r4.f6622k = r1
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r3 = android.os.Looper.getMainLooper()
            r1.<init>(r3)
            r4.f6623l = r1
            y.s r1 = new y.s
            r1.<init>(r4)
            r4.f6624m = r1
            r4.f6625n = r0
            j.r r0 = new j.r
            r0.<init>()
            r4.f6628q = r0
            j.r r0 = new j.r
            r0.<init>()
            r4.f6629r = r0
            j.I r0 = new j.I
            r0.<init>()
            r4.f6630s = r0
            j.I r0 = new j.I
            r0.<init>()
            r4.f6631t = r0
            r4.f6632u = r2
            j.g r0 = new j.g
            r1 = 0
            r0.<init>(r1)
            r4.f6634w = r0
            r0 = 6
            r2 = 1
            O1.b r0 = O1.i.a(r2, r1, r0)
            r4.f6635x = r0
            r4.f6636y = r2
            j.r r0 = j.j.f4271a
            java.lang.String r1 = "null cannot be cast to non-null type androidx.collection.IntObjectMap<V of androidx.collection.IntObjectMapKt.intObjectMapOf>"
            D1.i.c(r0, r1)
            r4.f6603A = r0
            j.s r2 = new j.s
            r2.<init>()
            r4.B = r2
            j.p r2 = new j.p
            r2.<init>()
            r4.f6604C = r2
            j.p r2 = new j.p
            r2.<init>()
            r4.f6605D = r2
            java.lang.String r2 = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALBEFORE_VAL"
            r4.f6606E = r2
            java.lang.String r2 = "android.view.accessibility.extra.EXTRA_DATA_TEST_TRAVERSALAFTER_VAL"
            r4.f6607F = r2
            F0.n r2 = new F0.n
            r3 = 4
            r2.<init>(r3)
            r4.f6608G = r2
            j.r r2 = new j.r
            r2.<init>()
            r4.f6609H = r2
            r0.Q0 r2 = new r0.Q0
            x0.n r3 = r5.getSemanticsOwner()
            x0.m r3 = r3.a()
            D1.i.c(r0, r1)
            r2.<init>(r3, r0)
            r4.f6610I = r2
            r0.z r0 = new r0.z
            r1 = 0
            r0.<init>(r1, r4)
            r5.addOnAttachStateChangeListener(r0)
            C.t r5 = new C.t
            r0 = 10
            r5.<init>(r0, r4)
            r4.f6612K = r5
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r4.f6613L = r5
            r0.F r5 = new r0.F
            r0 = 1
            r5.<init>(r4, r0)
            r4.f6614M = r5
            return
    }

    public static /* synthetic */ void A(r0.I r1, int r2, int r3, java.lang.Integer r4, int r5) {
            r5 = r5 & 4
            r0 = 0
            if (r5 == 0) goto L6
            r4 = r0
        L6:
            r1.z(r2, r3, r4, r0)
            return
    }

    public static java.lang.CharSequence I(java.lang.CharSequence r3) {
            int r0 = r3.length()
            if (r0 != 0) goto L7
            goto L10
        L7:
            int r0 = r3.length()
            r1 = 100000(0x186a0, float:1.4013E-40)
            if (r0 > r1) goto L11
        L10:
            return r3
        L11:
            r0 = 99999(0x1869f, float:1.40128E-40)
            char r2 = r3.charAt(r0)
            boolean r2 = java.lang.Character.isHighSurrogate(r2)
            if (r2 == 0) goto L29
            char r2 = r3.charAt(r1)
            boolean r2 = java.lang.Character.isLowSurrogate(r2)
            if (r2 == 0) goto L29
            r1 = r0
        L29:
            r0 = 0
            java.lang.CharSequence r3 = r3.subSequence(r0, r1)
            java.lang.String r0 = "null cannot be cast to non-null type T of androidx.compose.ui.platform.AndroidComposeViewAccessibilityDelegateCompat.trimToSize"
            D1.i.c(r3, r0)
            return r3
    }

    public static boolean m(x0.m r6) {
            x0.i r0 = r6.f7834d
            x0.s r1 = x0.p.B
            java.util.LinkedHashMap r0 = r0.f7825d
            java.lang.Object r0 = r0.get(r1)
            r1 = 0
            if (r0 != 0) goto Le
            r0 = r1
        Le:
            y0.a r0 = (y0.EnumC0985a) r0
            x0.s r2 = x0.p.f7877s
            x0.i r6 = r6.f7834d
            java.util.LinkedHashMap r6 = r6.f7825d
            java.lang.Object r2 = r6.get(r2)
            if (r2 != 0) goto L1d
            r2 = r1
        L1d:
            x0.f r2 = (x0.f) r2
            r3 = 1
            r4 = 0
            if (r0 == 0) goto L25
            r0 = r3
            goto L26
        L25:
            r0 = r4
        L26:
            x0.s r5 = x0.p.f7853A
            java.lang.Object r6 = r6.get(r5)
            if (r6 != 0) goto L2f
            goto L30
        L2f:
            r1 = r6
        L30:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            if (r1 == 0) goto L43
            if (r2 != 0) goto L37
            goto L3e
        L37:
            int r6 = r2.f7794a
            r1 = 4
            boolean r4 = x0.f.a(r6, r1)
        L3e:
            if (r4 != 0) goto L41
            goto L42
        L41:
            r3 = r0
        L42:
            r0 = r3
        L43:
            return r0
    }

    public static z0.C1011f o(x0.m r3) {
            x0.i r0 = r3.f7834d
            x0.s r1 = x0.p.f7882x
            java.util.LinkedHashMap r0 = r0.f7825d
            java.lang.Object r0 = r0.get(r1)
            r1 = 0
            if (r0 != 0) goto Le
            r0 = r1
        Le:
            z0.f r0 = (z0.C1011f) r0
            x0.s r2 = x0.p.f7879u
            x0.i r3 = r3.f7834d
            java.util.LinkedHashMap r3 = r3.f7825d
            java.lang.Object r3 = r3.get(r2)
            if (r3 != 0) goto L1d
            r3 = r1
        L1d:
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L28
            java.lang.Object r3 = s1.l.Q(r3)
            r1 = r3
            z0.f r1 = (z0.C1011f) r1
        L28:
            if (r0 != 0) goto L2b
            r0 = r1
        L2b:
            return r0
    }

    public static java.lang.String p(x0.m r4) {
            r0 = 0
            if (r4 != 0) goto L4
            return r0
        L4:
            x0.s r1 = x0.p.f7859a
            x0.i r4 = r4.f7834d
            java.util.LinkedHashMap r2 = r4.f7825d
            boolean r3 = r2.containsKey(r1)
            if (r3 == 0) goto L1d
            java.lang.Object r4 = r4.b(r1)
            java.util.List r4 = (java.util.List) r4
            java.lang.String r0 = ","
            java.lang.String r4 = i0.c.q(r0, r4)
            return r4
        L1d:
            x0.s r4 = x0.p.f7882x
            boolean r1 = r2.containsKey(r4)
            if (r1 == 0) goto L33
            java.lang.Object r4 = r2.get(r4)
            if (r4 != 0) goto L2c
            r4 = r0
        L2c:
            z0.f r4 = (z0.C1011f) r4
            if (r4 == 0) goto L32
            java.lang.String r0 = r4.f8132a
        L32:
            return r0
        L33:
            x0.s r4 = x0.p.f7879u
            java.lang.Object r4 = r2.get(r4)
            if (r4 != 0) goto L3c
            r4 = r0
        L3c:
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto L4a
            java.lang.Object r4 = s1.l.Q(r4)
            z0.f r4 = (z0.C1011f) r4
            if (r4 == 0) goto L4a
            java.lang.String r0 = r4.f8132a
        L4a:
            return r0
    }

    public static final boolean t(x0.g r3, float r4) {
            r0 = 0
            int r1 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            D1.j r2 = r3.f7795a
            if (r1 >= 0) goto L15
            java.lang.Object r1 = r2.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            int r1 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r1 > 0) goto L33
        L15:
            int r4 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r4 <= 0) goto L35
            java.lang.Object r4 = r2.invoke()
            java.lang.Number r4 = (java.lang.Number) r4
            float r4 = r4.floatValue()
            D1.j r3 = r3.f7796b
            java.lang.Object r3 = r3.invoke()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 >= 0) goto L35
        L33:
            r3 = 1
            goto L36
        L35:
            r3 = 0
        L36:
            return r3
    }

    public static final boolean u(x0.g r3) {
            D1.j r0 = r3.f7795a
            java.lang.Object r1 = r0.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            r2 = 0
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            boolean r2 = r3.f7797c
            if (r1 <= 0) goto L15
            if (r2 == 0) goto L31
        L15:
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            D1.j r3 = r3.f7796b
            java.lang.Object r3 = r3.invoke()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 >= 0) goto L33
            if (r2 == 0) goto L33
        L31:
            r3 = 1
            goto L34
        L33:
            r3 = 0
        L34:
            return r3
    }

    public static final boolean v(x0.g r3) {
            D1.j r0 = r3.f7795a
            java.lang.Object r1 = r0.invoke()
            java.lang.Number r1 = (java.lang.Number) r1
            float r1 = r1.floatValue()
            D1.j r2 = r3.f7796b
            java.lang.Object r2 = r2.invoke()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            boolean r3 = r3.f7797c
            if (r1 >= 0) goto L20
            if (r3 == 0) goto L31
        L20:
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            r1 = 0
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 <= 0) goto L33
            if (r3 == 0) goto L33
        L31:
            r3 = 1
            goto L34
        L33:
            r3 = 0
        L34:
            return r3
    }

    public final void B(java.lang.String r2, int r3, int r4) {
            r1 = this;
            int r3 = r1.w(r3)
            r0 = 32
            android.view.accessibility.AccessibilityEvent r3 = r1.g(r3, r0)
            r3.setContentChangeTypes(r4)
            if (r2 == 0) goto L16
            java.util.List r4 = r3.getText()
            r4.add(r2)
        L16:
            r1.y(r3)
            return
    }

    public final void C(int r7) {
            r6 = this;
            r0.D r0 = r6.f6637z
            if (r0 == 0) goto L46
            x0.m r1 = r0.f6562a
            int r2 = r1.f7837g
            if (r7 == r2) goto Lb
            return
        Lb:
            long r2 = android.os.SystemClock.uptimeMillis()
            long r4 = r0.f6567f
            long r2 = r2 - r4
            r4 = 1000(0x3e8, double:4.94E-321)
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 > 0) goto L46
            int r7 = r1.f7837g
            int r7 = r6.w(r7)
            r2 = 131072(0x20000, float:1.83671E-40)
            android.view.accessibility.AccessibilityEvent r7 = r6.g(r7, r2)
            int r2 = r0.f6565d
            r7.setFromIndex(r2)
            int r2 = r0.f6566e
            r7.setToIndex(r2)
            int r2 = r0.f6563b
            r7.setAction(r2)
            int r0 = r0.f6564c
            r7.setMovementGranularity(r0)
            java.util.List r0 = r7.getText()
            java.lang.String r1 = p(r1)
            r0.add(r1)
            r6.y(r7)
        L46:
            r7 = 0
            r6.f6637z = r7
            return
    }

    public final void D(j.r r40) {
            r39 = this;
            r6 = r39
            r7 = r40
            java.util.ArrayList r8 = new java.util.ArrayList
            java.util.ArrayList r9 = r6.f6613L
            r8.<init>(r9)
            r9.clear()
            int[] r10 = r7.f4296b
            long[] r11 = r7.f4295a
            int r0 = r11.length
            r12 = 2
            int r13 = r0 + (-2)
            if (r13 < 0) goto L679
            r15 = 0
        L19:
            r0 = r11[r15]
            long r2 = ~r0
            r4 = 7
            long r2 = r2 << r4
            long r2 = r2 & r0
            r4 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r2 = r2 & r4
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 == 0) goto L661
            int r2 = r15 - r13
            int r2 = ~r2
            int r2 = r2 >>> 31
            r5 = 8
            int r4 = 8 - r2
            r16 = r0
            r3 = 0
        L35:
            if (r3 >= r4) goto L651
            r0 = 255(0xff, double:1.26E-321)
            long r0 = r16 & r0
            r18 = 128(0x80, double:6.3E-322)
            int r0 = (r0 > r18 ? 1 : (r0 == r18 ? 0 : -1))
            if (r0 >= 0) goto L631
            int r0 = r15 << 3
            int r0 = r0 + r3
            r2 = r10[r0]
            j.r r0 = r6.f6609H
            java.lang.Object r0 = r0.e(r2)
            r1 = r0
            r0.Q0 r1 = (r0.Q0) r1
            if (r1 != 0) goto L53
            goto L631
        L53:
            java.lang.Object r0 = r7.e(r2)
            r0.R0 r0 = (r0.R0) r0
            r18 = 0
            if (r0 == 0) goto L60
            x0.m r0 = r0.f6679a
            goto L62
        L60:
            r0 = r18
        L62:
            if (r0 == 0) goto L62b
            x0.i r12 = r0.f7834d
            java.util.Iterator r20 = r12.iterator()
            r21 = 0
        L6c:
            boolean r22 = r20.hasNext()
            x0.i r14 = r1.f6677a
            if (r22 == 0) goto L5df
            java.lang.Object r22 = r20.next()
            java.util.Map$Entry r22 = (java.util.Map.Entry) r22
            java.lang.Object r5 = r22.getKey()
            r27 = r1
            x0.s r1 = x0.p.f7873o
            boolean r5 = D1.i.a(r5, r1)
            if (r5 != 0) goto L99
            java.lang.Object r5 = r22.getKey()
            r28 = r3
            x0.s r3 = x0.p.f7874p
            boolean r3 = D1.i.a(r5, r3)
            if (r3 == 0) goto L97
            goto L9b
        L97:
            r5 = 0
            goto Lcb
        L99:
            r28 = r3
        L9b:
            int r3 = r8.size()
            r5 = 0
        La0:
            if (r5 >= r3) goto Lbc
            java.lang.Object r29 = r8.get(r5)
            r30 = r3
            r3 = r29
            r0.P0 r3 = (r0.P0) r3
            int r3 = r3.f6669d
            if (r3 != r2) goto Lb7
            java.lang.Object r3 = r8.get(r5)
            r0.P0 r3 = (r0.P0) r3
            goto Lbe
        Lb7:
            int r5 = r5 + 1
            r3 = r30
            goto La0
        Lbc:
            r3 = r18
        Lbe:
            if (r3 == 0) goto Lc2
            r5 = 0
            goto Lc8
        Lc2:
            r0.P0 r3 = new r0.P0
            r3.<init>(r2, r9)
            r5 = 1
        Lc8:
            r9.add(r3)
        Lcb:
            java.util.LinkedHashMap r3 = r14.f7825d
            if (r5 != 0) goto Lfa
            java.lang.Object r5 = r22.getValue()
            java.lang.Object r14 = r22.getKey()
            x0.s r14 = (x0.s) r14
            java.lang.Object r14 = r3.get(r14)
            if (r14 != 0) goto Le1
            r14 = r18
        Le1:
            boolean r5 = D1.i.a(r5, r14)
            if (r5 == 0) goto Lfa
        Le7:
            r14 = r2
            r31 = r8
            r32 = r10
            r37 = r11
            r38 = r13
            r19 = r27
            r27 = r28
            r13 = 8
            r10 = r0
        Lf7:
            r0 = r4
            goto L549
        Lfa:
            java.lang.Object r5 = r22.getKey()
            x0.s r5 = (x0.s) r5
            x0.s r14 = x0.p.f7862d
            boolean r29 = D1.i.a(r5, r14)
            if (r29 == 0) goto L12e
            java.lang.Object r1 = r22.getValue()
            java.lang.String r5 = "null cannot be cast to non-null type kotlin.String"
            D1.i.c(r1, r5)
            java.lang.String r1 = (java.lang.String) r1
            boolean r3 = r3.containsKey(r14)
            if (r3 == 0) goto Le7
            r3 = 8
            r6.B(r1, r2, r3)
            r14 = r2
            r31 = r8
            r32 = r10
            r37 = r11
            r38 = r13
            r19 = r27
            r27 = r28
            r10 = r0
            r13 = r3
            goto Lf7
        L12e:
            x0.s r14 = x0.p.f7860b
            boolean r14 = D1.i.a(r5, r14)
            if (r14 == 0) goto L138
            r14 = 1
            goto L13e
        L138:
            x0.s r14 = x0.p.B
            boolean r14 = D1.i.a(r5, r14)
        L13e:
            r29 = 64
            if (r14 == 0) goto L16e
            int r1 = r6.w(r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r29)
            r5 = 2048(0x800, float:2.87E-42)
            r14 = 8
            A(r6, r1, r5, r3, r14)
            int r1 = r6.w(r2)
            r23 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r23)
            A(r6, r1, r5, r3, r14)
            r31 = r8
            r32 = r10
            r37 = r11
            r38 = r13
            r13 = r14
            r19 = r27
            r27 = r28
            r10 = r0
            r14 = r2
            goto Lf7
        L16e:
            r30 = r4
            r14 = 8
            r23 = 0
            x0.s r4 = x0.p.f7861c
            boolean r4 = D1.i.a(r5, r4)
            if (r4 == 0) goto L1a7
            int r1 = r6.w(r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r29)
            r4 = 2048(0x800, float:2.87E-42)
            A(r6, r1, r4, r3, r14)
            int r1 = r6.w(r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r23)
            A(r6, r1, r4, r3, r14)
            r31 = r8
            r32 = r10
            r37 = r11
            r38 = r13
            r13 = r14
            r19 = r27
            r27 = r28
            r10 = r0
            r14 = r2
        L1a3:
            r0 = r30
            goto L549
        L1a7:
            x0.s r4 = x0.p.f7853A
            boolean r14 = D1.i.a(r5, r4)
            q0.D r7 = r0.f7833c
            r31 = r8
            java.util.LinkedHashMap r8 = r12.f7825d
            r32 = r10
            r10 = 4
            if (r14 == 0) goto L284
            x0.s r1 = x0.p.f7877s
            java.lang.Object r1 = r8.get(r1)
            if (r1 != 0) goto L1c2
            r1 = r18
        L1c2:
            x0.f r1 = (x0.f) r1
            if (r1 != 0) goto L1c8
            r1 = 0
            goto L1ce
        L1c8:
            int r1 = r1.f7794a
            boolean r1 = x0.f.a(r1, r10)
        L1ce:
            if (r1 == 0) goto L268
            java.lang.Object r1 = r8.get(r4)
            if (r1 != 0) goto L1d8
            r1 = r18
        L1d8:
            java.lang.Boolean r3 = java.lang.Boolean.TRUE
            boolean r1 = D1.i.a(r1, r3)
            if (r1 == 0) goto L249
            int r1 = r6.w(r2)
            android.view.accessibility.AccessibilityEvent r1 = r6.g(r1, r10)
            x0.m r3 = new x0.m
            S.p r4 = r0.f7831a
            r14 = 1
            r3.<init>(r4, r14, r7, r12)
            x0.i r4 = r3.i()
            x0.s r5 = x0.p.f7859a
            java.util.LinkedHashMap r4 = r4.f7825d
            java.lang.Object r4 = r4.get(r5)
            if (r4 != 0) goto L200
            r4 = r18
        L200:
            java.util.List r4 = (java.util.List) r4
            java.lang.String r5 = ","
            if (r4 == 0) goto L20b
            java.lang.String r4 = i0.c.q(r5, r4)
            goto L20d
        L20b:
            r4 = r18
        L20d:
            x0.i r3 = r3.i()
            x0.s r7 = x0.p.f7879u
            java.util.LinkedHashMap r3 = r3.f7825d
            java.lang.Object r3 = r3.get(r7)
            if (r3 != 0) goto L21d
            r3 = r18
        L21d:
            java.util.List r3 = (java.util.List) r3
            if (r3 == 0) goto L226
            java.lang.String r3 = i0.c.q(r5, r3)
            goto L228
        L226:
            r3 = r18
        L228:
            if (r4 == 0) goto L22d
            r1.setContentDescription(r4)
        L22d:
            if (r3 == 0) goto L236
            java.util.List r4 = r1.getText()
            r4.add(r3)
        L236:
            r6.y(r1)
            r10 = r0
            r14 = r2
            r37 = r11
            r38 = r13
            r19 = r27
            r27 = r28
            r0 = r30
            r13 = 8
            goto L549
        L249:
            int r1 = r6.w(r2)
            r3 = 0
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            r5 = 8
            r7 = 2048(0x800, float:2.87E-42)
            A(r6, r1, r7, r4, r5)
        L259:
            r10 = r0
            r14 = r2
            r37 = r11
            r38 = r13
            r19 = r27
            r27 = r28
            r0 = r30
            r13 = r5
            goto L549
        L268:
            r3 = 0
            r5 = 8
            r7 = 2048(0x800, float:2.87E-42)
            int r1 = r6.w(r2)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r29)
            A(r6, r1, r7, r4, r5)
            int r1 = r6.w(r2)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r3)
            A(r6, r1, r7, r4, r5)
            goto L259
        L284:
            r14 = 1
            r24 = 8
            x0.s r4 = x0.p.f7859a
            boolean r4 = D1.i.a(r5, r4)
            if (r4 == 0) goto L2b5
            int r1 = r6.w(r2)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r10)
            java.lang.Object r4 = r22.getValue()
            java.lang.String r5 = "null cannot be cast to non-null type kotlin.collections.List<kotlin.String>"
            D1.i.c(r4, r5)
            java.util.List r4 = (java.util.List) r4
            r5 = 2048(0x800, float:2.87E-42)
            r6.z(r1, r5, r3, r4)
            r10 = r0
            r14 = r2
            r37 = r11
            r38 = r13
            r13 = r24
            r19 = r27
            r27 = r28
            goto L1a3
        L2b5:
            x0.s r4 = x0.p.f7882x
            boolean r10 = D1.i.a(r5, r4)
            r33 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r25 = 32
            java.lang.String r29 = ""
            if (r10 == 0) goto L3fe
            x0.s r1 = x0.h.f7807i
            boolean r1 = r8.containsKey(r1)
            if (r1 == 0) goto L3e1
            java.lang.Object r1 = r3.get(r4)
            if (r1 != 0) goto L2d6
            r1 = r18
        L2d6:
            z0.f r1 = (z0.C1011f) r1
            if (r1 == 0) goto L2db
            goto L2dd
        L2db:
            r1 = r29
        L2dd:
            java.lang.Object r4 = r8.get(r4)
            if (r4 != 0) goto L2e5
            r4 = r18
        L2e5:
            z0.f r4 = (z0.C1011f) r4
            if (r4 == 0) goto L2ea
            goto L2ec
        L2ea:
            r4 = r29
        L2ec:
            java.lang.CharSequence r5 = I(r4)
            int r7 = r1.length()
            int r10 = r4.length()
            if (r7 <= r10) goto L2fc
            r14 = r10
            goto L2fd
        L2fc:
            r14 = r7
        L2fd:
            r36 = r0
            r0 = 0
        L300:
            r37 = r11
            if (r0 >= r14) goto L318
            char r11 = r1.charAt(r0)
            r38 = r13
            char r13 = r4.charAt(r0)
            if (r11 == r13) goto L311
            goto L31a
        L311:
            int r0 = r0 + 1
            r11 = r37
            r13 = r38
            goto L300
        L318:
            r38 = r13
        L31a:
            r11 = 0
        L31b:
            int r13 = r14 - r0
            if (r11 >= r13) goto L338
            int r13 = r7 + (-1)
            int r13 = r13 - r11
            char r13 = r1.charAt(r13)
            int r22 = r10 + (-1)
            r26 = r14
            int r14 = r22 - r11
            char r14 = r4.charAt(r14)
            if (r13 == r14) goto L333
            goto L338
        L333:
            int r11 = r11 + 1
            r14 = r26
            goto L31b
        L338:
            int r7 = r7 - r11
            int r7 = r7 - r0
            int r4 = r10 - r11
            int r4 = r4 - r0
            x0.s r11 = x0.p.f7854C
            boolean r13 = r3.containsKey(r11)
            boolean r8 = r8.containsKey(r11)
            x0.s r11 = x0.p.f7882x
            boolean r3 = r3.containsKey(r11)
            if (r3 == 0) goto L355
            if (r13 != 0) goto L355
            if (r8 == 0) goto L355
            r11 = 1
            goto L356
        L355:
            r11 = 0
        L356:
            if (r3 == 0) goto L35f
            if (r13 == 0) goto L35f
            if (r8 != 0) goto L35f
            r35 = 1
            goto L361
        L35f:
            r35 = 0
        L361:
            if (r11 != 0) goto L38f
            if (r35 == 0) goto L366
            goto L38f
        L366:
            int r3 = r6.w(r2)
            r8 = 16
            android.view.accessibility.AccessibilityEvent r3 = r6.g(r3, r8)
            r3.setFromIndex(r0)
            r3.setRemovedCount(r7)
            r3.setAddedCount(r4)
            r3.setBeforeText(r1)
            java.util.List r0 = r3.getText()
            r0.add(r5)
            r14 = r2
            r7 = r24
            r13 = r27
            r27 = r28
            r8 = r30
            r10 = r36
            goto L3b4
        L38f:
            int r1 = r6.w(r2)
            r0 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r4 = java.lang.Integer.valueOf(r0)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r10)
            r10 = r36
            r0 = r39
            r13 = r27
            r14 = r2
            r2 = r3
            r27 = r28
            r3 = r4
            r8 = r30
            r4 = r7
            r7 = r24
            android.view.accessibility.AccessibilityEvent r3 = r0.h(r1, r2, r3, r4, r5)
        L3b4:
            java.lang.String r0 = "android.widget.EditText"
            r3.setClassName(r0)
            r6.y(r3)
            if (r11 != 0) goto L3c7
            if (r35 == 0) goto L3c1
            goto L3c7
        L3c1:
            r0 = r8
            r19 = r13
            r13 = r7
            goto L549
        L3c7:
            x0.s r0 = x0.p.f7883y
            java.lang.Object r0 = r12.b(r0)
            z0.F r0 = (z0.C1002F) r0
            long r0 = r0.f8107a
            long r4 = r0 >> r25
            int r2 = (int) r4
            r3.setFromIndex(r2)
            long r0 = r0 & r33
            int r0 = (int) r0
            r3.setToIndex(r0)
            r6.y(r3)
            goto L3c1
        L3e1:
            r10 = r0
            r14 = r2
            r37 = r11
            r38 = r13
            r7 = r24
            r13 = r27
            r27 = r28
            r8 = r30
            int r0 = r6.w(r14)
            r11 = 2
            java.lang.Integer r1 = java.lang.Integer.valueOf(r11)
            r2 = 2048(0x800, float:2.87E-42)
            A(r6, r0, r2, r1, r7)
            goto L3c1
        L3fe:
            r10 = r0
            r14 = r2
            r37 = r11
            r38 = r13
            r13 = r27
            r27 = r28
            r0 = r30
            r11 = 2
            x0.s r2 = x0.p.f7883y
            boolean r19 = D1.i.a(r5, r2)
            int r11 = r10.f7837g
            if (r19 == 0) goto L465
            java.lang.Object r1 = r8.get(r4)
            if (r1 != 0) goto L41d
            r1 = r18
        L41d:
            z0.f r1 = (z0.C1011f) r1
            if (r1 == 0) goto L428
            java.lang.String r1 = r1.f8132a
            if (r1 != 0) goto L426
            goto L428
        L426:
            r29 = r1
        L428:
            java.lang.Object r1 = r12.b(r2)
            z0.F r1 = (z0.C1002F) r1
            int r2 = r6.w(r14)
            long r3 = r1.f8107a
            long r7 = r3 >> r25
            int r1 = (int) r7
            java.lang.Integer r5 = java.lang.Integer.valueOf(r1)
            long r3 = r3 & r33
            int r1 = (int) r3
            java.lang.Integer r3 = java.lang.Integer.valueOf(r1)
            int r1 = r29.length()
            java.lang.Integer r4 = java.lang.Integer.valueOf(r1)
            java.lang.CharSequence r7 = I(r29)
            r8 = r0
            r0 = r39
            r1 = r2
            r19 = r13
            r13 = 8
            r2 = r5
            r5 = r7
            android.view.accessibility.AccessibilityEvent r0 = r0.h(r1, r2, r3, r4, r5)
            r6.y(r0)
            r6.C(r11)
            r0 = r8
            goto L549
        L465:
            r19 = r13
            r13 = 8
            boolean r2 = D1.i.a(r5, r1)
            if (r2 == 0) goto L471
            r2 = 1
            goto L477
        L471:
            x0.s r2 = x0.p.f7874p
            boolean r2 = D1.i.a(r5, r2)
        L477:
            if (r2 == 0) goto L4d4
            r6.s(r7)
            int r2 = r9.size()
            r3 = 0
        L481:
            if (r3 >= r2) goto L497
            java.lang.Object r4 = r9.get(r3)
            r0.P0 r4 = (r0.P0) r4
            int r4 = r4.f6669d
            if (r4 != r14) goto L494
            java.lang.Object r2 = r9.get(r3)
            r0.P0 r2 = (r0.P0) r2
            goto L499
        L494:
            int r3 = r3 + 1
            goto L481
        L497:
            r2 = r18
        L499:
            D1.i.b(r2)
            java.lang.Object r1 = r8.get(r1)
            if (r1 != 0) goto L4a4
            r1 = r18
        L4a4:
            x0.g r1 = (x0.g) r1
            r2.f6673h = r1
            x0.s r1 = x0.p.f7874p
            java.lang.Object r1 = r8.get(r1)
            if (r1 != 0) goto L4b2
            r1 = r18
        L4b2:
            x0.g r1 = (x0.g) r1
            r2.f6674i = r1
            java.util.ArrayList r1 = r2.f6670e
            boolean r1 = r1.contains(r2)
            if (r1 != 0) goto L4c0
            goto L549
        L4c0:
            r0.w r1 = r6.f6615d
            q0.h0 r1 = r1.getSnapshotObserver()
            A.g0 r3 = new A.g0
            r4 = 9
            r3.<init>(r2, r4, r6)
            r0.F r4 = r6.f6614M
            r1.a(r2, r4, r3)
            goto L549
        L4d4:
            x0.s r1 = x0.p.f7869k
            boolean r1 = D1.i.a(r5, r1)
            if (r1 == 0) goto L507
            java.lang.Object r1 = r22.getValue()
            java.lang.String r2 = "null cannot be cast to non-null type kotlin.Boolean"
            D1.i.c(r1, r2)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            if (r1 == 0) goto L4f8
            int r1 = r6.w(r11)
            android.view.accessibility.AccessibilityEvent r1 = r6.g(r1, r13)
            r6.y(r1)
        L4f8:
            int r1 = r6.w(r11)
            r2 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r2 = 2048(0x800, float:2.87E-42)
            A(r6, r1, r2, r3, r13)
            goto L549
        L507:
            x0.s r1 = x0.h.f7820v
            boolean r2 = D1.i.a(r5, r1)
            if (r2 == 0) goto L595
            java.lang.Object r2 = r12.b(r1)
            java.util.List r2 = (java.util.List) r2
            java.lang.Object r1 = r3.get(r1)
            if (r1 != 0) goto L51d
            r1 = r18
        L51d:
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L579
            java.util.LinkedHashSet r3 = new java.util.LinkedHashSet
            r3.<init>()
            int r4 = r2.size()
            if (r4 > 0) goto L56b
            java.util.LinkedHashSet r2 = new java.util.LinkedHashSet
            r2.<init>()
            int r4 = r1.size()
            if (r4 > 0) goto L55d
            boolean r1 = r3.containsAll(r2)
            if (r1 == 0) goto L547
            boolean r1 = r2.containsAll(r3)
            if (r1 != 0) goto L544
            goto L547
        L544:
            r21 = 0
            goto L549
        L547:
            r21 = 1
        L549:
            r7 = r40
            r4 = r0
            r0 = r10
            r5 = r13
            r2 = r14
            r1 = r19
            r3 = r27
            r8 = r31
            r10 = r32
            r11 = r37
            r13 = r38
            goto L6c
        L55d:
            r3 = 0
            java.lang.Object r0 = r1.get(r3)
            r0.getClass()
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
        L56b:
            r3 = 0
            java.lang.Object r0 = r2.get(r3)
            r0.getClass()
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
        L579:
            boolean r1 = r2.isEmpty()
            if (r1 != 0) goto L549
            r7 = r40
            r4 = r0
            r0 = r10
            r5 = r13
            r2 = r14
            r1 = r19
            r3 = r27
            r8 = r31
            r10 = r32
            r11 = r37
            r13 = r38
            r21 = 1
            goto L6c
        L595:
            java.lang.Object r1 = r22.getValue()
            boolean r1 = r1 instanceof x0.C0972a
            if (r1 == 0) goto L547
            java.lang.Object r1 = r22.getValue()
            java.lang.String r2 = "null cannot be cast to non-null type androidx.compose.ui.semantics.AccessibilityAction<*>"
            D1.i.c(r1, r2)
            x0.a r1 = (x0.C0972a) r1
            java.lang.Object r2 = r22.getKey()
            x0.s r2 = (x0.s) r2
            java.lang.Object r2 = r3.get(r2)
            if (r2 != 0) goto L5b6
            r2 = r18
        L5b6:
            if (r1 != r2) goto L5ba
        L5b8:
            r1 = 1
            goto L5db
        L5ba:
            boolean r3 = r2 instanceof x0.C0972a
            if (r3 != 0) goto L5c0
        L5be:
            r1 = 0
            goto L5db
        L5c0:
            x0.a r2 = (x0.C0972a) r2
            java.lang.String r3 = r2.f7785a
            java.lang.String r4 = r1.f7785a
            boolean r3 = D1.i.a(r4, r3)
            if (r3 != 0) goto L5cd
            goto L5be
        L5cd:
            r1.c r2 = r2.f7786b
            r1.c r1 = r1.f7786b
            if (r1 != 0) goto L5d6
            if (r2 == 0) goto L5d6
            goto L5be
        L5d6:
            if (r1 == 0) goto L5b8
            if (r2 != 0) goto L5b8
            goto L5be
        L5db:
            if (r1 != 0) goto L544
            goto L547
        L5df:
            r1 = r2
            r27 = r3
            r31 = r8
            r32 = r10
            r37 = r11
            r38 = r13
            r2 = 1
            r13 = 8
            r10 = r0
            r0 = r4
            if (r21 != 0) goto L618
            java.util.Iterator r3 = r14.iterator()
        L5f5:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L616
            java.lang.Object r4 = r3.next()
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4
            x0.i r5 = r10.i()
            java.lang.Object r4 = r4.getKey()
            x0.s r4 = (x0.s) r4
            java.util.LinkedHashMap r5 = r5.f7825d
            boolean r4 = r5.containsKey(r4)
            if (r4 != 0) goto L5f5
            r21 = r2
            goto L618
        L616:
            r21 = 0
        L618:
            if (r21 == 0) goto L629
            int r1 = r6.w(r1)
            r2 = 0
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            r4 = 2048(0x800, float:2.87E-42)
            A(r6, r1, r4, r3, r13)
            goto L63e
        L629:
            r2 = 0
            goto L63e
        L62b:
            java.lang.String r0 = "no value for specified key"
            Y.h.J(r0)
            throw r18
        L631:
            r27 = r3
            r0 = r4
            r31 = r8
            r32 = r10
            r37 = r11
            r38 = r13
            r2 = 0
            r13 = r5
        L63e:
            long r16 = r16 >> r13
            int r3 = r27 + 1
            r7 = r40
            r4 = r0
            r5 = r13
            r8 = r31
            r10 = r32
            r11 = r37
            r13 = r38
            r12 = 2
            goto L35
        L651:
            r0 = r4
            r31 = r8
            r32 = r10
            r37 = r11
            r38 = r13
            r2 = 0
            r13 = r5
            if (r0 != r13) goto L679
            r0 = r38
            goto L669
        L661:
            r31 = r8
            r32 = r10
            r37 = r11
            r2 = 0
            r0 = r13
        L669:
            if (r15 == r0) goto L679
            int r15 = r15 + 1
            r7 = r40
            r13 = r0
            r8 = r31
            r10 = r32
            r11 = r37
            r12 = 2
            goto L19
        L679:
            return
    }

    public final void E(q0.C0743D r6, j.s r7) {
            r5 = this;
            boolean r0 = r6.D()
            if (r0 != 0) goto L7
            return
        L7:
            r0.w r0 = r5.f6615d
            r0.g0 r0 = r0.getAndroidViewsHandler$ui_release()
            java.util.HashMap r0 = r0.getLayoutNodeToHolder()
            boolean r0 = r0.containsKey(r6)
            if (r0 == 0) goto L18
            return
        L18:
            G.t r0 = r6.f6120y
            r1 = 8
            boolean r0 = r0.f(r1)
            r2 = 0
            if (r0 == 0) goto L24
            goto L39
        L24:
            q0.D r6 = r6.s()
        L28:
            if (r6 == 0) goto L38
            G.t r0 = r6.f6120y
            boolean r0 = r0.f(r1)
            if (r0 == 0) goto L33
            goto L39
        L33:
            q0.D r6 = r6.s()
            goto L28
        L38:
            r6 = r2
        L39:
            if (r6 == 0) goto L77
            x0.i r0 = r6.o()
            if (r0 != 0) goto L42
            goto L77
        L42:
            boolean r0 = r0.f7826e
            r3 = 1
            if (r0 != 0) goto L61
            q0.D r0 = r6.s()
        L4b:
            if (r0 == 0) goto L5e
            x0.i r4 = r0.o()
            if (r4 == 0) goto L59
            boolean r4 = r4.f7826e
            if (r4 != r3) goto L59
            r2 = r0
            goto L5e
        L59:
            q0.D r0 = r0.s()
            goto L4b
        L5e:
            if (r2 == 0) goto L61
            r6 = r2
        L61:
            int r6 = r6.f6100e
            boolean r7 = r7.a(r6)
            if (r7 != 0) goto L6a
            return
        L6a:
            int r6 = r5.w(r6)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r3)
            r0 = 2048(0x800, float:2.87E-42)
            A(r5, r6, r0, r7, r1)
        L77:
            return
    }

    public final void F(q0.C0743D r4) {
            r3 = this;
            boolean r0 = r4.D()
            if (r0 != 0) goto L7
            return
        L7:
            r0.w r0 = r3.f6615d
            r0.g0 r0 = r0.getAndroidViewsHandler$ui_release()
            java.util.HashMap r0 = r0.getLayoutNodeToHolder()
            boolean r0 = r0.containsKey(r4)
            if (r0 == 0) goto L18
            return
        L18:
            int r4 = r4.f6100e
            j.r r0 = r3.f6628q
            java.lang.Object r0 = r0.e(r4)
            x0.g r0 = (x0.g) r0
            j.r r1 = r3.f6629r
            java.lang.Object r1 = r1.e(r4)
            x0.g r1 = (x0.g) r1
            if (r0 != 0) goto L2f
            if (r1 != 0) goto L2f
            return
        L2f:
            r2 = 4096(0x1000, float:5.74E-42)
            android.view.accessibility.AccessibilityEvent r4 = r3.g(r4, r2)
            if (r0 == 0) goto L57
            D1.j r2 = r0.f7795a
            java.lang.Object r2 = r2.invoke()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            int r2 = (int) r2
            r4.setScrollX(r2)
            D1.j r0 = r0.f7796b
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = (int) r0
            r4.setMaxScrollX(r0)
        L57:
            if (r1 == 0) goto L79
            D1.j r0 = r1.f7795a
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = (int) r0
            r4.setScrollY(r0)
            D1.j r0 = r1.f7796b
            java.lang.Object r0 = r0.invoke()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            int r0 = (int) r0
            r4.setMaxScrollY(r0)
        L79:
            r3.y(r4)
            return
    }

    public final boolean G(x0.m r10, int r11, int r12, boolean r13) {
            r9 = this;
            x0.i r0 = r10.f7834d
            x0.s r1 = x0.h.f7806h
            java.util.LinkedHashMap r0 = r0.f7825d
            boolean r0 = r0.containsKey(r1)
            r2 = 0
            if (r0 == 0) goto L38
            boolean r0 = r0.Q.a(r10)
            if (r0 == 0) goto L38
            x0.i r10 = r10.f7834d
            java.lang.Object r10 = r10.b(r1)
            x0.a r10 = (x0.C0972a) r10
            r1.c r10 = r10.f7786b
            kotlin.jvm.functions.Function3 r10 = (kotlin.jvm.functions.Function3) r10
            if (r10 == 0) goto L37
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            java.lang.Boolean r13 = java.lang.Boolean.valueOf(r13)
            java.lang.Object r10 = r10.invoke(r11, r12, r13)
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r2 = r10.booleanValue()
        L37:
            return r2
        L38:
            if (r11 != r12) goto L3f
            int r13 = r9.f6632u
            if (r12 != r13) goto L3f
            return r2
        L3f:
            java.lang.String r8 = p(r10)
            if (r8 != 0) goto L46
            return r2
        L46:
            if (r11 < 0) goto L51
            if (r11 != r12) goto L51
            int r13 = r8.length()
            if (r12 > r13) goto L51
            goto L52
        L51:
            r11 = -1
        L52:
            r9.f6632u = r11
            int r11 = r8.length()
            r12 = 1
            if (r11 <= 0) goto L5c
            r2 = r12
        L5c:
            int r10 = r10.f7837g
            int r4 = r9.w(r10)
            r11 = 0
            if (r2 == 0) goto L6d
            int r13 = r9.f6632u
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            r5 = r13
            goto L6e
        L6d:
            r5 = r11
        L6e:
            if (r2 == 0) goto L78
            int r13 = r9.f6632u
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            r6 = r13
            goto L79
        L78:
            r6 = r11
        L79:
            if (r2 == 0) goto L83
            int r11 = r8.length()
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
        L83:
            r7 = r11
            r3 = r9
            android.view.accessibility.AccessibilityEvent r11 = r3.h(r4, r5, r6, r7, r8)
            r9.y(r11)
            r9.C(r10)
            return r12
    }

    public final java.util.ArrayList H(boolean r18, java.util.ArrayList r19) {
            r17 = this;
            r0 = r17
            r1 = 1
            j.r r2 = j.j.f4271a
            j.r r2 = new j.r
            r2.<init>()
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r4 = r19.size()
            r6 = 0
        L14:
            if (r6 >= r4) goto L23
            r7 = r19
            java.lang.Object r8 = r7.get(r6)
            x0.m r8 = (x0.m) r8
            r0.i(r8, r3, r2)
            int r6 = r6 + r1
            goto L14
        L23:
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            int r6 = s1.m.G(r3)
            if (r6 < 0) goto Ld1
            r7 = 0
        L2f:
            java.lang.Object r8 = r3.get(r7)
            x0.m r8 = (x0.m) r8
            if (r7 == 0) goto Lb8
            Y.e r9 = r8.f()
            Y.e r10 = r8.f()
            float r9 = r9.f3098b
            float r10 = r10.f3100d
            int r11 = (r9 > r10 ? 1 : (r9 == r10 ? 0 : -1))
            if (r11 < 0) goto L49
            r11 = r1
            goto L4a
        L49:
            r11 = 0
        L4a:
            int r12 = s1.m.G(r4)
            if (r12 < 0) goto Lb8
            r13 = 0
        L51:
            java.lang.Object r14 = r4.get(r13)
            r1.g r14 = (r1.C0865g) r14
            java.lang.Object r14 = r14.f7011d
            Y.e r14 = (Y.e) r14
            float r15 = r14.f3098b
            float r5 = r14.f3100d
            int r16 = (r15 > r5 ? 1 : (r15 == r5 ? 0 : -1))
            if (r16 < 0) goto L66
            r16 = r1
            goto L68
        L66:
            r16 = 0
        L68:
            if (r11 != 0) goto Lb4
            if (r16 != 0) goto Lb4
            float r15 = java.lang.Math.max(r9, r15)
            float r16 = java.lang.Math.min(r10, r5)
            int r15 = (r15 > r16 ? 1 : (r15 == r16 ? 0 : -1))
            if (r15 >= 0) goto Lb4
            Y.e r11 = new Y.e
            float r12 = r14.f3097a
            r15 = 0
            float r12 = java.lang.Math.max(r12, r15)
            float r15 = r14.f3098b
            float r9 = java.lang.Math.max(r15, r9)
            float r14 = r14.f3099c
            r15 = 2139095040(0x7f800000, float:Infinity)
            float r14 = java.lang.Math.min(r14, r15)
            float r5 = java.lang.Math.min(r5, r10)
            r11.<init>(r12, r9, r14, r5)
            r1.g r5 = new r1.g
            java.lang.Object r9 = r4.get(r13)
            r1.g r9 = (r1.C0865g) r9
            java.lang.Object r9 = r9.f7012e
            r5.<init>(r11, r9)
            r4.set(r13, r5)
            java.lang.Object r5 = r4.get(r13)
            r1.g r5 = (r1.C0865g) r5
            java.lang.Object r5 = r5.f7012e
            java.util.List r5 = (java.util.List) r5
            r5.add(r8)
            goto Lcc
        Lb4:
            if (r13 == r12) goto Lb8
            int r13 = r13 + r1
            goto L51
        Lb8:
            Y.e r5 = r8.f()
            r1.g r9 = new r1.g
            x0.m[] r8 = new x0.m[]{r8}
            java.util.ArrayList r8 = s1.m.I(r8)
            r9.<init>(r5, r8)
            r4.add(r9)
        Lcc:
            if (r7 == r6) goto Ld1
            int r7 = r7 + r1
            goto L2f
        Ld1:
            r0.C r3 = r0.C.f6559d
            s1.q.L(r4, r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            int r5 = r4.size()
            r6 = 0
        Le0:
            if (r6 >= r5) goto L109
            java.lang.Object r7 = r4.get(r6)
            r1.g r7 = (r1.C0865g) r7
            java.lang.Object r8 = r7.f7012e
            java.util.List r8 = (java.util.List) r8
            if (r18 == 0) goto Lf1
            r0.C r9 = r0.C.f6558c
            goto Lf3
        Lf1:
            r0.C r9 = r0.C.f6557b
        Lf3:
            r0.G r10 = new r0.G
            r10.<init>(r9)
            r0.G r9 = new r0.G
            r9.<init>(r10)
            s1.q.L(r8, r9)
            java.lang.Object r7 = r7.f7012e
            java.util.Collection r7 = (java.util.Collection) r7
            r3.addAll(r7)
            int r6 = r6 + r1
            goto Le0
        L109:
            A0.v r4 = new A0.v
            r5 = 4
            r4.<init>(r5)
            s1.q.L(r3, r4)
            r5 = 0
        L113:
            int r4 = s1.m.G(r3)
            if (r5 > r4) goto L145
            java.lang.Object r4 = r3.get(r5)
            x0.m r4 = (x0.m) r4
            int r4 = r4.f7837g
            java.lang.Object r4 = r2.e(r4)
            java.util.List r4 = (java.util.List) r4
            if (r4 == 0) goto L143
            java.lang.Object r6 = r3.get(r5)
            x0.m r6 = (x0.m) r6
            boolean r6 = r0.r(r6)
            if (r6 != 0) goto L139
            r3.remove(r5)
            goto L13a
        L139:
            int r5 = r5 + r1
        L13a:
            r3.addAll(r5, r4)
            int r4 = r4.size()
            int r5 = r5 + r4
            goto L113
        L143:
            int r5 = r5 + r1
            goto L113
        L145:
            return r3
    }

    public final void J() {
            r29 = this;
            r0 = r29
            j.s r1 = new j.s
            r1.<init>()
            j.s r2 = r0.B
            int[] r3 = r2.f4302b
            long[] r4 = r2.f4301a
            int r5 = r4.length
            int r5 = r5 + (-2)
            j.r r6 = r0.f6609H
            r12 = 7
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            r15 = 8
            if (r5 < 0) goto L9c
            r7 = 0
        L1d:
            r8 = r4[r7]
            long r10 = ~r8
            long r10 = r10 << r12
            long r10 = r10 & r8
            long r10 = r10 & r13
            int r10 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r10 == 0) goto L91
            int r10 = r7 - r5
            int r10 = ~r10
            int r10 = r10 >>> 31
            int r10 = 8 - r10
            r11 = 0
        L2f:
            if (r11 >= r10) goto L8f
            r18 = 255(0xff, double:1.26E-321)
            long r20 = r8 & r18
            r16 = 128(0x80, double:6.3E-322)
            int r20 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r20 >= 0) goto L85
            int r20 = r7 << 3
            int r20 = r20 + r11
            r13 = r3[r20]
            j.r r14 = r29.l()
            java.lang.Object r14 = r14.e(r13)
            r0.R0 r14 = (r0.R0) r14
            r20 = 0
            if (r14 == 0) goto L52
            x0.m r14 = r14.f6679a
            goto L54
        L52:
            r14 = r20
        L54:
            if (r14 == 0) goto L62
            x0.s r12 = x0.p.f7862d
            x0.i r14 = r14.f7834d
            java.util.LinkedHashMap r14 = r14.f7825d
            boolean r12 = r14.containsKey(r12)
            if (r12 != 0) goto L85
        L62:
            r1.a(r13)
            java.lang.Object r12 = r6.e(r13)
            r0.Q0 r12 = (r0.Q0) r12
            if (r12 == 0) goto L7e
            x0.i r12 = r12.f6677a
            x0.s r14 = x0.p.f7862d
            java.util.LinkedHashMap r12 = r12.f7825d
            java.lang.Object r12 = r12.get(r14)
            if (r12 != 0) goto L7a
            goto L7c
        L7a:
            r20 = r12
        L7c:
            java.lang.String r20 = (java.lang.String) r20
        L7e:
            r12 = r20
            r14 = 32
            r0.B(r12, r13, r14)
        L85:
            long r8 = r8 >> r15
            int r11 = r11 + 1
            r12 = 7
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L2f
        L8f:
            if (r10 != r15) goto L9c
        L91:
            if (r7 == r5) goto L9c
            int r7 = r7 + 1
            r12 = 7
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L1d
        L9c:
            int[] r3 = r1.f4302b
            long[] r1 = r1.f4301a
            int r4 = r1.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L19b
            r5 = 0
        La6:
            r7 = r1[r5]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r11 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r11
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 == 0) goto L18b
            int r9 = r5 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            int r9 = 8 - r9
            r10 = 0
        Lbe:
            if (r10 >= r9) goto L180
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r7 & r11
            r11 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r13 >= 0) goto L16d
            int r11 = r5 << 3
            int r11 = r11 + r10
            r11 = r3[r11]
            int r12 = java.lang.Integer.hashCode(r11)
            r13 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r12 = r12 * r13
            int r13 = r12 << 16
            r12 = r12 ^ r13
            r13 = r12 & 127(0x7f, float:1.78E-43)
            int r14 = r2.f4303c
            r20 = 7
            int r12 = r12 >>> 7
            r12 = r12 & r14
            r20 = 0
        Le5:
            long[] r15 = r2.f4301a
            int r23 = r12 >> 3
            r24 = r12 & 7
            r25 = r1
            int r1 = r24 << 3
            r26 = r15[r23]
            long r26 = r26 >>> r1
            int r23 = r23 + 1
            r23 = r15[r23]
            int r15 = 64 - r1
            long r23 = r23 << r15
            long r0 = (long) r1
            long r0 = -r0
            r15 = 63
            long r0 = r0 >> r15
            long r0 = r23 & r0
            long r0 = r26 | r0
            r15 = r3
            r23 = r4
            long r3 = (long) r13
            r26 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r3 = r3 * r26
            long r3 = r3 ^ r0
            long r26 = r3 - r26
            long r3 = ~r3
            long r3 = r26 & r3
            r21 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r3 = r3 & r21
        L11c:
            r26 = 0
            int r24 = (r3 > r26 ? 1 : (r3 == r26 ? 0 : -1))
            if (r24 == 0) goto L140
            int r24 = java.lang.Long.numberOfTrailingZeros(r3)
            int r24 = r24 >> 3
            int r24 = r12 + r24
            r24 = r24 & r14
            r28 = r13
            int[] r13 = r2.f4302b
            r13 = r13[r24]
            if (r13 != r11) goto L137
        L134:
            r0 = r24
            goto L153
        L137:
            r26 = 1
            long r26 = r3 - r26
            long r3 = r3 & r26
            r13 = r28
            goto L11c
        L140:
            r28 = r13
            long r3 = ~r0
            r13 = 6
            long r3 = r3 << r13
            long r0 = r0 & r3
            r3 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r0 = r0 & r3
            int r0 = (r0 > r26 ? 1 : (r0 == r26 ? 0 : -1))
            if (r0 == 0) goto L15b
            r24 = -1
            goto L134
        L153:
            if (r0 < 0) goto L158
            r2.f(r0)
        L158:
            r0 = 8
            goto L173
        L15b:
            r0 = 8
            int r20 = r20 + 8
            int r12 = r12 + r20
            r12 = r12 & r14
            r0 = r29
            r3 = r15
            r4 = r23
            r1 = r25
            r13 = r28
            goto Le5
        L16d:
            r25 = r1
            r23 = r4
            r0 = r15
            r15 = r3
        L173:
            long r7 = r7 >> r0
            int r10 = r10 + 1
            r3 = r15
            r4 = r23
            r1 = r25
            r15 = r0
            r0 = r29
            goto Lbe
        L180:
            r25 = r1
            r23 = r4
            r0 = r15
            r15 = r3
            if (r9 != r0) goto L19b
            r4 = r23
            goto L18e
        L18b:
            r25 = r1
            r15 = r3
        L18e:
            if (r5 == r4) goto L19b
            int r5 = r5 + 1
            r0 = r29
            r3 = r15
            r1 = r25
            r15 = 8
            goto La6
        L19b:
            r6.a()
            j.r r0 = r29.l()
            int[] r1 = r0.f4296b
            java.lang.Object[] r3 = r0.f4297c
            long[] r0 = r0.f4295a
            int r4 = r0.length
            int r4 = r4 + (-2)
            if (r4 < 0) goto L23a
            r5 = 0
        L1ae:
            r7 = r0[r5]
            long r9 = ~r7
            r11 = 7
            long r9 = r9 << r11
            long r9 = r9 & r7
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r9 = r9 & r12
            int r9 = (r9 > r12 ? 1 : (r9 == r12 ? 0 : -1))
            if (r9 == 0) goto L22c
            int r9 = r5 - r4
            int r9 = ~r9
            int r9 = r9 >>> 31
            r10 = 8
            int r15 = 8 - r9
            r9 = 0
        L1c8:
            if (r9 >= r15) goto L221
            r18 = 255(0xff, double:1.26E-321)
            long r20 = r7 & r18
            r16 = 128(0x80, double:6.3E-322)
            int r10 = (r20 > r16 ? 1 : (r20 == r16 ? 0 : -1))
            if (r10 >= 0) goto L214
            int r10 = r5 << 3
            int r10 = r10 + r9
            r14 = r1[r10]
            r10 = r3[r10]
            r0.R0 r10 = (r0.R0) r10
            x0.m r11 = r10.f6679a
            x0.i r11 = r11.f7834d
            x0.s r12 = x0.p.f7862d
            java.util.LinkedHashMap r11 = r11.f7825d
            boolean r11 = r11.containsKey(r12)
            x0.m r10 = r10.f6679a
            if (r11 == 0) goto L203
            boolean r11 = r2.a(r14)
            if (r11 == 0) goto L203
            x0.i r11 = r10.f7834d
            java.lang.Object r11 = r11.b(r12)
            java.lang.String r11 = (java.lang.String) r11
            r12 = 16
            r13 = r29
            r13.B(r11, r14, r12)
            goto L205
        L203:
            r13 = r29
        L205:
            r0.Q0 r11 = new r0.Q0
            j.r r12 = r29.l()
            r11.<init>(r10, r12)
            r6.h(r14, r11)
        L211:
            r10 = 8
            goto L217
        L214:
            r13 = r29
            goto L211
        L217:
            long r7 = r7 >> r10
            int r9 = r9 + 1
            r11 = 7
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            goto L1c8
        L221:
            r10 = 8
            r16 = 128(0x80, double:6.3E-322)
            r18 = 255(0xff, double:1.26E-321)
            r13 = r29
            if (r15 != r10) goto L23c
            goto L234
        L22c:
            r10 = 8
            r16 = 128(0x80, double:6.3E-322)
            r18 = 255(0xff, double:1.26E-321)
            r13 = r29
        L234:
            if (r5 == r4) goto L23c
            int r5 = r5 + 1
            goto L1ae
        L23a:
            r13 = r29
        L23c:
            r0.Q0 r0 = new r0.Q0
            r0.w r1 = r13.f6615d
            x0.n r1 = r1.getSemanticsOwner()
            x0.m r1 = r1.a()
            j.r r2 = r29.l()
            r0.<init>(r1, r2)
            r13.f6610I = r0
            return
    }

    @Override // Y0.AbstractC0179b
    public final y.s a(android.view.View r1) {
            r0 = this;
            y.s r1 = r0.f6624m
            return r1
    }

    public final void b(int r17, Z0.e r18, java.lang.String r19, android.os.Bundle r20) {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r19
            r3 = r20
            j.r r4 = r16.l()
            java.lang.Object r4 = r4.e(r1)
            r0.R0 r4 = (r0.R0) r4
            if (r4 == 0) goto L176
            x0.m r4 = r4.f6679a
            if (r4 != 0) goto L1a
            goto L176
        L1a:
            java.lang.String r5 = p(r4)
            java.lang.String r6 = r0.f6606E
            boolean r6 = D1.i.a(r2, r6)
            r7 = -1
            r8 = r18
            android.view.accessibility.AccessibilityNodeInfo r8 = r8.f3310a
            if (r6 == 0) goto L44
            j.p r3 = r0.f6604C
            int r1 = r3.c(r1)
            if (r1 < 0) goto L38
            int[] r3 = r3.f4289c
            r1 = r3[r1]
            goto L39
        L38:
            r1 = r7
        L39:
            if (r1 == r7) goto L176
            android.os.Bundle r3 = r8.getExtras()
            r3.putInt(r2, r1)
            goto L176
        L44:
            java.lang.String r6 = r0.f6607F
            boolean r6 = D1.i.a(r2, r6)
            if (r6 == 0) goto L65
            j.p r3 = r0.f6605D
            int r1 = r3.c(r1)
            if (r1 < 0) goto L59
            int[] r3 = r3.f4289c
            r1 = r3[r1]
            goto L5a
        L59:
            r1 = r7
        L5a:
            if (r1 == r7) goto L176
            android.os.Bundle r3 = r8.getExtras()
            r3.putInt(r2, r1)
            goto L176
        L65:
            x0.s r1 = x0.h.f7799a
            x0.i r6 = r4.f7834d
            java.util.LinkedHashMap r9 = r6.f7825d
            boolean r1 = r9.containsKey(r1)
            r10 = 0
            if (r1 == 0) goto L13e
            if (r3 == 0) goto L13e
            java.lang.String r1 = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY"
            boolean r1 = D1.i.a(r2, r1)
            if (r1 == 0) goto L13e
            java.lang.String r1 = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_START_INDEX"
            int r1 = r3.getInt(r1, r7)
            java.lang.String r9 = "android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_ARG_LENGTH"
            int r3 = r3.getInt(r9, r7)
            if (r3 <= 0) goto L136
            if (r1 < 0) goto L136
            if (r5 == 0) goto L93
            int r5 = r5.length()
            goto L96
        L93:
            r5 = 2147483647(0x7fffffff, float:NaN)
        L96:
            if (r1 < r5) goto L9a
            goto L136
        L9a:
            z0.D r5 = r0.Q.g(r6)
            if (r5 != 0) goto La1
            return
        La1:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r7 = 0
            r9 = r7
        La8:
            if (r9 >= r3) goto L126
            int r11 = r1 + r9
            z0.C r12 = r5.f8095a
            z0.f r12 = r12.f8085a
            java.lang.String r12 = r12.f8132a
            int r12 = r12.length()
            if (r11 < r12) goto Lbc
            r6.add(r10)
            goto L122
        Lbc:
            Y.e r11 = r5.b(r11)
            q0.Z r12 = r4.c()
            r13 = 0
            if (r12 == 0) goto Ld8
            S.p r15 = r12.I0()
            boolean r15 = r15.f2873p
            if (r15 == 0) goto Ld1
            goto Ld2
        Ld1:
            r12 = r10
        Ld2:
            if (r12 == 0) goto Ld8
            long r13 = r12.M(r13)
        Ld8:
            Y.e r11 = r11.h(r13)
            Y.e r12 = r4.e()
            boolean r13 = r11.f(r12)
            if (r13 == 0) goto Leb
            Y.e r11 = r11.d(r12)
            goto Lec
        Leb:
            r11 = r10
        Lec:
            if (r11 == 0) goto L11e
            float r12 = r11.f3097a
            float r13 = r11.f3098b
            long r12 = Y.d.z(r12, r13)
            r0.w r14 = r0.f6615d
            long r12 = r14.s(r12)
            float r15 = r11.f3099c
            float r11 = r11.f3100d
            long r10 = Y.d.z(r15, r11)
            long r10 = r14.s(r10)
            android.graphics.RectF r14 = new android.graphics.RectF
            float r15 = Y.c.d(r12)
            float r12 = Y.c.e(r12)
            float r13 = Y.c.d(r10)
            float r10 = Y.c.e(r10)
            r14.<init>(r15, r12, r13, r10)
            goto L11f
        L11e:
            r14 = 0
        L11f:
            r6.add(r14)
        L122:
            int r9 = r9 + 1
            r10 = 0
            goto La8
        L126:
            android.os.Bundle r1 = r8.getExtras()
            android.graphics.RectF[] r3 = new android.graphics.RectF[r7]
            java.lang.Object[] r3 = r6.toArray(r3)
            android.os.Parcelable[] r3 = (android.os.Parcelable[]) r3
            r1.putParcelableArray(r2, r3)
            goto L176
        L136:
            java.lang.String r1 = "AccessibilityDelegate"
            java.lang.String r2 = "Invalid arguments for accessibility character locations"
            android.util.Log.e(r1, r2)
            return
        L13e:
            x0.s r1 = x0.p.f7878t
            boolean r5 = r9.containsKey(r1)
            if (r5 == 0) goto L165
            if (r3 == 0) goto L165
            java.lang.String r3 = "androidx.compose.ui.semantics.testTag"
            boolean r3 = D1.i.a(r2, r3)
            if (r3 == 0) goto L165
            java.lang.Object r1 = r9.get(r1)
            if (r1 != 0) goto L158
            r10 = 0
            goto L159
        L158:
            r10 = r1
        L159:
            java.lang.String r10 = (java.lang.String) r10
            if (r10 == 0) goto L176
            android.os.Bundle r1 = r8.getExtras()
            r1.putCharSequence(r2, r10)
            goto L176
        L165:
            java.lang.String r1 = "androidx.compose.ui.semantics.id"
            boolean r1 = D1.i.a(r2, r1)
            if (r1 == 0) goto L176
            android.os.Bundle r1 = r8.getExtras()
            int r3 = r4.f7837g
            r1.putInt(r2, r3)
        L176:
            return
    }

    public final android.graphics.Rect c(r0.R0 r8) {
            r7 = this;
            android.graphics.Rect r8 = r8.f6680b
            int r0 = r8.left
            float r0 = (float) r0
            int r1 = r8.top
            float r1 = (float) r1
            long r0 = Y.d.z(r0, r1)
            r0.w r2 = r7.f6615d
            long r0 = r2.s(r0)
            int r3 = r8.right
            float r3 = (float) r3
            int r8 = r8.bottom
            float r8 = (float) r8
            long r3 = Y.d.z(r3, r8)
            long r2 = r2.s(r3)
            android.graphics.Rect r8 = new android.graphics.Rect
            float r4 = Y.c.d(r0)
            double r4 = (double) r4
            double r4 = java.lang.Math.floor(r4)
            float r4 = (float) r4
            int r4 = (int) r4
            float r0 = Y.c.e(r0)
            double r0 = (double) r0
            double r0 = java.lang.Math.floor(r0)
            float r0 = (float) r0
            int r0 = (int) r0
            float r1 = Y.c.d(r2)
            double r5 = (double) r1
            double r5 = java.lang.Math.ceil(r5)
            float r1 = (float) r5
            int r1 = (int) r1
            float r2 = Y.c.e(r2)
            double r2 = (double) r2
            double r2 = java.lang.Math.ceil(r2)
            float r2 = (float) r2
            int r2 = (int) r2
            r8.<init>(r4, r0, r1, r2)
            return r8
    }

    public final java.lang.Object d(x1.c r12) {
            r11 = this;
            boolean r0 = r12 instanceof r0.E
            if (r0 == 0) goto L13
            r0 = r12
            r0.E r0 = (r0.E) r0
            int r1 = r0.f6574l
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f6574l = r1
            goto L18
        L13:
            r0.E r0 = new r0.E
            r0.<init>(r11, r12)
        L18:
            java.lang.Object r12 = r0.f6572j
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f6574l
            r3 = 1
            r4 = 2
            if (r2 == 0) goto L46
            if (r2 == r3) goto L3c
            if (r2 != r4) goto L34
            O1.a r2 = r0.f6571i
            j.s r5 = r0.f6570h
            r0.I r6 = r0.f6569g
            Y.d.o0(r12)     // Catch: java.lang.Throwable -> L31
            goto Lc1
        L31:
            r12 = move-exception
            goto Ld0
        L34:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L3c:
            O1.a r2 = r0.f6571i
            j.s r5 = r0.f6570h
            r0.I r6 = r0.f6569g
            Y.d.o0(r12)     // Catch: java.lang.Throwable -> L31
            goto L6c
        L46:
            Y.d.o0(r12)
            j.s r12 = new j.s     // Catch: java.lang.Throwable -> Lce
            r12.<init>()     // Catch: java.lang.Throwable -> Lce
            O1.b r2 = r11.f6635x     // Catch: java.lang.Throwable -> Lce
            r2.getClass()     // Catch: java.lang.Throwable -> Lce
            O1.a r5 = new O1.a     // Catch: java.lang.Throwable -> Lce
            r5.<init>(r2)     // Catch: java.lang.Throwable -> Lce
            r6 = r11
        L59:
            r0.f6569g = r6     // Catch: java.lang.Throwable -> L31
            r0.f6570h = r12     // Catch: java.lang.Throwable -> L31
            r0.f6571i = r5     // Catch: java.lang.Throwable -> L31
            r0.f6574l = r3     // Catch: java.lang.Throwable -> L31
            java.lang.Object r2 = r5.b(r0)     // Catch: java.lang.Throwable -> L31
            if (r2 != r1) goto L68
            return r1
        L68:
            r10 = r5
            r5 = r12
            r12 = r2
            r2 = r10
        L6c:
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch: java.lang.Throwable -> L31
            boolean r12 = r12.booleanValue()     // Catch: java.lang.Throwable -> L31
            if (r12 == 0) goto Lc4
            r2.c()     // Catch: java.lang.Throwable -> L31
            boolean r12 = r6.q()     // Catch: java.lang.Throwable -> L31
            j.g r7 = r6.f6634w
            if (r12 == 0) goto Lc1
            int r12 = r7.f4268f     // Catch: java.lang.Throwable -> L31
            r8 = 0
        L82:
            if (r8 >= r12) goto L93
            java.lang.Object[] r9 = r7.f4267e     // Catch: java.lang.Throwable -> L31
            r9 = r9[r8]     // Catch: java.lang.Throwable -> L31
            q0.D r9 = (q0.C0743D) r9     // Catch: java.lang.Throwable -> L31
            r6.E(r9, r5)     // Catch: java.lang.Throwable -> L31
            r6.F(r9)     // Catch: java.lang.Throwable -> L31
            int r8 = r8 + 1
            goto L82
        L93:
            r5.b()     // Catch: java.lang.Throwable -> L31
            boolean r12 = r6.f6611J     // Catch: java.lang.Throwable -> L31
            if (r12 != 0) goto La3
            r6.f6611J = r3     // Catch: java.lang.Throwable -> L31
            android.os.Handler r12 = r6.f6623l     // Catch: java.lang.Throwable -> L31
            C.t r8 = r6.f6612K     // Catch: java.lang.Throwable -> L31
            r12.post(r8)     // Catch: java.lang.Throwable -> L31
        La3:
            r7.clear()     // Catch: java.lang.Throwable -> L31
            j.r r12 = r6.f6628q     // Catch: java.lang.Throwable -> L31
            r12.a()     // Catch: java.lang.Throwable -> L31
            j.r r12 = r6.f6629r     // Catch: java.lang.Throwable -> L31
            r12.a()     // Catch: java.lang.Throwable -> L31
            long r7 = r6.f6619h     // Catch: java.lang.Throwable -> L31
            r0.f6569g = r6     // Catch: java.lang.Throwable -> L31
            r0.f6570h = r5     // Catch: java.lang.Throwable -> L31
            r0.f6571i = r2     // Catch: java.lang.Throwable -> L31
            r0.f6574l = r4     // Catch: java.lang.Throwable -> L31
            java.lang.Object r12 = M1.AbstractC0157x.e(r7, r0)     // Catch: java.lang.Throwable -> L31
            if (r12 != r1) goto Lc1
            return r1
        Lc1:
            r12 = r5
            r5 = r2
            goto L59
        Lc4:
            j.g r12 = r6.f6634w
            r12.clear()
            r1.m r12 = r1.C0871m.f7018a
            return r12
        Lcc:
            r6 = r11
            goto Ld0
        Lce:
            r12 = move-exception
            goto Lcc
        Ld0:
            j.g r0 = r6.f6634w
            r0.clear()
            throw r12
    }

    public final boolean e(boolean r22, int r23, long r24) {
            r21 = this;
            r0 = r22
            r1 = r23
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            java.lang.Thread r2 = r2.getThread()
            java.lang.Thread r3 = java.lang.Thread.currentThread()
            boolean r2 = D1.i.a(r2, r3)
            r3 = 0
            if (r2 != 0) goto L18
            return r3
        L18:
            j.r r2 = r21.l()
            r4 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r6 = r24
            boolean r4 = Y.c.b(r6, r4)
            if (r4 != 0) goto L130
            boolean r4 = Y.c.f(r24)
            if (r4 != 0) goto L31
            goto L130
        L31:
            r4 = 1
            if (r0 != r4) goto L37
            x0.s r0 = x0.p.f7874p
            goto L3b
        L37:
            if (r0 != 0) goto L12a
            x0.s r0 = x0.p.f7873o
        L3b:
            java.lang.Object[] r5 = r2.f4297c
            long[] r2 = r2.f4295a
            int r8 = r2.length
            int r8 = r8 + (-2)
            if (r8 < 0) goto L130
            r9 = r3
            r10 = r9
        L46:
            r11 = r2[r9]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto L118
            int r13 = r9 - r8
            int r13 = ~r13
            int r13 = r13 >>> 31
            r14 = 8
            int r13 = 8 - r13
            r15 = r3
        L60:
            if (r15 >= r13) goto L110
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r11 & r16
            r18 = 128(0x80, double:6.3E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto Lff
            int r16 = r9 << 3
            int r16 = r16 + r15
            r16 = r5[r16]
            r3 = r16
            r0.R0 r3 = (r0.R0) r3
            android.graphics.Rect r4 = r3.f6680b
            int r14 = r4.left
            float r14 = (float) r14
            r18 = r2
            int r2 = r4.top
            float r2 = (float) r2
            r19 = r5
            int r5 = r4.right
            float r5 = (float) r5
            int r4 = r4.bottom
            float r4 = (float) r4
            float r20 = Y.c.d(r24)
            int r14 = (r20 > r14 ? 1 : (r20 == r14 ? 0 : -1))
            if (r14 < 0) goto Laa
            float r14 = Y.c.d(r24)
            int r5 = (r14 > r5 ? 1 : (r14 == r5 ? 0 : -1))
            if (r5 >= 0) goto Laa
            float r5 = Y.c.e(r24)
            int r2 = (r5 > r2 ? 1 : (r5 == r2 ? 0 : -1))
            if (r2 < 0) goto Laa
            float r2 = Y.c.e(r24)
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 >= 0) goto Laa
            r2 = 1
            goto Lab
        Laa:
            r2 = 0
        Lab:
            if (r2 != 0) goto Lae
            goto Lfc
        Lae:
            x0.m r2 = r3.f6679a
            x0.i r2 = r2.f7834d
            java.util.LinkedHashMap r2 = r2.f7825d
            java.lang.Object r2 = r2.get(r0)
            if (r2 != 0) goto Lbb
            r2 = 0
        Lbb:
            x0.g r2 = (x0.g) r2
            if (r2 != 0) goto Lc0
            goto Lfc
        Lc0:
            boolean r3 = r2.f7797c
            if (r3 == 0) goto Lc6
            int r4 = -r1
            goto Lc7
        Lc6:
            r4 = r1
        Lc7:
            if (r1 != 0) goto Lcc
            if (r3 == 0) goto Lcc
            r4 = -1
        Lcc:
            D1.j r3 = r2.f7795a
            if (r4 >= 0) goto Le1
            java.lang.Object r2 = r3.invoke()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            r3 = 0
            int r2 = (r2 > r3 ? 1 : (r2 == r3 ? 0 : -1))
            if (r2 <= 0) goto Lfc
        Ldf:
            r10 = 1
            goto Lfc
        Le1:
            java.lang.Object r3 = r3.invoke()
            java.lang.Number r3 = (java.lang.Number) r3
            float r3 = r3.floatValue()
            D1.j r2 = r2.f7796b
            java.lang.Object r2 = r2.invoke()
            java.lang.Number r2 = (java.lang.Number) r2
            float r2 = r2.floatValue()
            int r2 = (r3 > r2 ? 1 : (r3 == r2 ? 0 : -1))
            if (r2 >= 0) goto Lfc
            goto Ldf
        Lfc:
            r2 = 8
            goto L104
        Lff:
            r18 = r2
            r19 = r5
            r2 = r14
        L104:
            long r11 = r11 >> r2
            int r15 = r15 + 1
            r14 = r2
            r2 = r18
            r5 = r19
            r3 = 0
            r4 = 1
            goto L60
        L110:
            r18 = r2
            r19 = r5
            r2 = r14
            if (r13 != r2) goto L128
            goto L11c
        L118:
            r18 = r2
            r19 = r5
        L11c:
            if (r9 == r8) goto L128
            int r9 = r9 + 1
            r2 = r18
            r5 = r19
            r3 = 0
            r4 = 1
            goto L46
        L128:
            r3 = r10
            goto L131
        L12a:
            M1.o r0 = new M1.o
            r0.<init>()
            throw r0
        L130:
            r3 = 0
        L131:
            return r3
    }

    public final void f() {
            r2 = this;
            java.lang.String r0 = "sendAccessibilitySemanticsStructureChangeEvents"
            android.os.Trace.beginSection(r0)
            boolean r0 = r2.q()     // Catch: java.lang.Throwable -> L1b
            if (r0 == 0) goto L1d
            r0.w r0 = r2.f6615d     // Catch: java.lang.Throwable -> L1b
            x0.n r0 = r0.getSemanticsOwner()     // Catch: java.lang.Throwable -> L1b
            x0.m r0 = r0.a()     // Catch: java.lang.Throwable -> L1b
            r0.Q0 r1 = r2.f6610I     // Catch: java.lang.Throwable -> L1b
            r2.x(r0, r1)     // Catch: java.lang.Throwable -> L1b
            goto L1d
        L1b:
            r0 = move-exception
            goto L45
        L1d:
            android.os.Trace.endSection()
            java.lang.String r0 = "sendSemanticsPropertyChangeEvents"
            android.os.Trace.beginSection(r0)
            j.r r0 = r2.l()     // Catch: java.lang.Throwable -> L40
            r2.D(r0)     // Catch: java.lang.Throwable -> L40
            android.os.Trace.endSection()
            java.lang.String r0 = "updateSemanticsNodesCopyAndPanes"
            android.os.Trace.beginSection(r0)
            r2.J()     // Catch: java.lang.Throwable -> L3b
            android.os.Trace.endSection()
            return
        L3b:
            r0 = move-exception
            android.os.Trace.endSection()
            throw r0
        L40:
            r0 = move-exception
            android.os.Trace.endSection()
            throw r0
        L45:
            android.os.Trace.endSection()
            throw r0
    }

    public final android.view.accessibility.AccessibilityEvent g(int r3, int r4) {
            r2 = this;
            android.view.accessibility.AccessibilityEvent r4 = android.view.accessibility.AccessibilityEvent.obtain(r4)
            r0 = 1
            r4.setEnabled(r0)
            java.lang.String r0 = "android.view.View"
            r4.setClassName(r0)
            r0.w r0 = r2.f6615d
            android.content.Context r1 = r0.getContext()
            java.lang.String r1 = r1.getPackageName()
            r4.setPackageName(r1)
            r4.setSource(r0, r3)
            boolean r0 = r2.q()
            if (r0 == 0) goto L3e
            j.r r0 = r2.l()
            java.lang.Object r3 = r0.e(r3)
            r0.R0 r3 = (r0.R0) r3
            if (r3 == 0) goto L3e
            x0.m r3 = r3.f6679a
            x0.i r3 = r3.f7834d
            x0.s r0 = x0.p.f7854C
            java.util.LinkedHashMap r3 = r3.f7825d
            boolean r3 = r3.containsKey(r0)
            r4.setPassword(r3)
        L3e:
            return r4
    }

    public final android.view.accessibility.AccessibilityEvent h(int r2, java.lang.Integer r3, java.lang.Integer r4, java.lang.Integer r5, java.lang.CharSequence r6) {
            r1 = this;
            r0 = 8192(0x2000, float:1.148E-41)
            android.view.accessibility.AccessibilityEvent r2 = r1.g(r2, r0)
            if (r3 == 0) goto Lf
            int r3 = r3.intValue()
            r2.setFromIndex(r3)
        Lf:
            if (r4 == 0) goto L18
            int r3 = r4.intValue()
            r2.setToIndex(r3)
        L18:
            if (r5 == 0) goto L21
            int r3 = r5.intValue()
            r2.setItemCount(r3)
        L21:
            if (r6 == 0) goto L2a
            java.util.List r3 = r2.getText()
            r3.add(r6)
        L2a:
            return r2
    }

    public final void i(x0.m r6, java.util.ArrayList r7, j.r r8) {
            r5 = this;
            boolean r0 = r0.Q.b(r6)
            x0.s r1 = x0.p.f7870l
            x0.i r2 = r6.f7834d
            java.util.LinkedHashMap r2 = r2.f7825d
            java.lang.Object r1 = r2.get(r1)
            if (r1 != 0) goto L12
            java.lang.Boolean r1 = java.lang.Boolean.FALSE
        L12:
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            int r2 = r6.f7837g
            if (r1 != 0) goto L22
            boolean r3 = r5.r(r6)
            if (r3 == 0) goto L2f
        L22:
            j.r r3 = r5.l()
            boolean r3 = r3.c(r2)
            if (r3 == 0) goto L2f
            r7.add(r6)
        L2f:
            r3 = 7
            r4 = 0
            if (r1 == 0) goto L43
            java.util.List r6 = x0.m.h(r6, r4, r3)
            java.util.ArrayList r6 = s1.l.e0(r6)
            java.util.ArrayList r6 = r5.H(r0, r6)
            r8.h(r2, r6)
            goto L59
        L43:
            java.util.List r6 = x0.m.h(r6, r4, r3)
            int r0 = r6.size()
        L4b:
            if (r4 >= r0) goto L59
            java.lang.Object r1 = r6.get(r4)
            x0.m r1 = (x0.m) r1
            r5.i(r1, r7, r8)
            int r4 = r4 + 1
            goto L4b
        L59:
            return
    }

    public final int j(x0.m r5) {
            r4 = this;
            x0.i r0 = r5.f7834d
            x0.s r1 = x0.p.f7859a
            java.util.LinkedHashMap r0 = r0.f7825d
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto L28
            x0.s r0 = x0.p.f7883y
            x0.i r5 = r5.f7834d
            java.util.LinkedHashMap r1 = r5.f7825d
            boolean r1 = r1.containsKey(r0)
            if (r1 == 0) goto L28
            java.lang.Object r5 = r5.b(r0)
            z0.F r5 = (z0.C1002F) r5
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r2 = r5.f8107a
            long r0 = r0 & r2
            int r5 = (int) r0
            return r5
        L28:
            int r5 = r4.f6632u
            return r5
    }

    public final int k(x0.m r4) {
            r3 = this;
            x0.i r0 = r4.f7834d
            x0.s r1 = x0.p.f7859a
            java.util.LinkedHashMap r0 = r0.f7825d
            boolean r0 = r0.containsKey(r1)
            if (r0 != 0) goto L26
            x0.s r0 = x0.p.f7883y
            x0.i r4 = r4.f7834d
            java.util.LinkedHashMap r1 = r4.f7825d
            boolean r1 = r1.containsKey(r0)
            if (r1 == 0) goto L26
            java.lang.Object r4 = r4.b(r0)
            z0.F r4 = (z0.C1002F) r4
            r0 = 32
            long r1 = r4.f8107a
            long r0 = r1 >> r0
            int r4 = (int) r0
            return r4
        L26:
            int r4 = r3.f6632u
            return r4
    }

    public final j.r l() {
            r7 = this;
            boolean r0 = r7.f6636y
            if (r0 == 0) goto L6b
            r0 = 0
            r7.f6636y = r0
            r0.w r0 = r7.f6615d
            x0.n r0 = r0.getSemanticsOwner()
            j.r r0 = r0.Q.e(r0)
            r7.f6603A = r0
            boolean r0 = r7.q()
            if (r0 == 0) goto L6b
            j.p r0 = r7.f6604C
            r0.a()
            j.p r1 = r7.f6605D
            r1.a()
            j.r r2 = r7.l()
            r3 = -1
            java.lang.Object r2 = r2.e(r3)
            r0.R0 r2 = (r0.R0) r2
            if (r2 == 0) goto L33
            x0.m r2 = r2.f6679a
            goto L34
        L33:
            r2 = 0
        L34:
            D1.i.b(r2)
            boolean r3 = r0.Q.b(r2)
            x0.m[] r2 = new x0.m[]{r2}
            java.util.ArrayList r2 = s1.m.I(r2)
            java.util.ArrayList r2 = r7.H(r3, r2)
            int r3 = s1.m.G(r2)
            r4 = 1
            if (r4 > r3) goto L6b
        L4e:
            int r5 = r4 + (-1)
            java.lang.Object r5 = r2.get(r5)
            x0.m r5 = (x0.m) r5
            int r5 = r5.f7837g
            java.lang.Object r6 = r2.get(r4)
            x0.m r6 = (x0.m) r6
            int r6 = r6.f7837g
            r0.f(r5, r6)
            r1.f(r6, r5)
            if (r4 == r3) goto L6b
            int r4 = r4 + 1
            goto L4e
        L6b:
            j.r r0 = r7.f6603A
            return r0
    }

    public final java.lang.String n(x0.m r11) {
            r10 = this;
            x0.i r0 = r11.f7834d
            x0.s r1 = x0.p.f7860b
            java.util.LinkedHashMap r0 = r0.f7825d
            java.lang.Object r0 = r0.get(r1)
            r1 = 0
            if (r0 != 0) goto Le
            r0 = r1
        Le:
            x0.s r2 = x0.p.B
            x0.i r3 = r11.f7834d
            java.util.LinkedHashMap r4 = r3.f7825d
            java.lang.Object r2 = r4.get(r2)
            if (r2 != 0) goto L1b
            r2 = r1
        L1b:
            y0.a r2 = (y0.EnumC0985a) r2
            x0.s r5 = x0.p.f7877s
            java.lang.Object r5 = r4.get(r5)
            if (r5 != 0) goto L26
            r5 = r1
        L26:
            x0.f r5 = (x0.f) r5
            r6 = 1
            r7 = 0
            r0.w r8 = r10.f6615d
            if (r2 == 0) goto L87
            int r2 = r2.ordinal()
            r9 = 2
            if (r2 == 0) goto L6a
            if (r2 == r6) goto L4c
            if (r2 == r9) goto L3a
            goto L87
        L3a:
            if (r0 != 0) goto L87
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources r0 = r0.getResources()
            r2 = 2131361807(0x7f0a000f, float:1.8343377E38)
            java.lang.String r0 = r0.getString(r2)
            goto L87
        L4c:
            if (r5 != 0) goto L50
            r2 = r7
            goto L56
        L50:
            int r2 = r5.f7794a
            boolean r2 = x0.f.a(r2, r9)
        L56:
            if (r2 == 0) goto L87
            if (r0 != 0) goto L87
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources r0 = r0.getResources()
            r2 = 2131361871(0x7f0a004f, float:1.8343507E38)
            java.lang.String r0 = r0.getString(r2)
            goto L87
        L6a:
            if (r5 != 0) goto L6e
            r2 = r7
            goto L74
        L6e:
            int r2 = r5.f7794a
            boolean r2 = x0.f.a(r2, r9)
        L74:
            if (r2 == 0) goto L87
            if (r0 != 0) goto L87
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources r0 = r0.getResources()
            r2 = 2131361872(0x7f0a0050, float:1.8343509E38)
            java.lang.String r0 = r0.getString(r2)
        L87:
            x0.s r2 = x0.p.f7853A
            java.lang.Object r2 = r4.get(r2)
            if (r2 != 0) goto L90
            r2 = r1
        L90:
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            if (r2 == 0) goto Lc8
            boolean r2 = r2.booleanValue()
            if (r5 != 0) goto L9c
            r5 = r7
            goto La3
        L9c:
            int r5 = r5.f7794a
            r9 = 4
            boolean r5 = x0.f.a(r5, r9)
        La3:
            if (r5 != 0) goto Lc8
            if (r0 != 0) goto Lc8
            if (r2 == 0) goto Lb9
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources r0 = r0.getResources()
            r2 = 2131361869(0x7f0a004d, float:1.8343503E38)
            java.lang.String r0 = r0.getString(r2)
            goto Lc8
        Lb9:
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources r0 = r0.getResources()
            r2 = 2131361866(0x7f0a004a, float:1.8343496E38)
            java.lang.String r0 = r0.getString(r2)
        Lc8:
            x0.s r2 = x0.p.f7861c
            java.lang.Object r2 = r4.get(r2)
            if (r2 != 0) goto Ld1
            r2 = r1
        Ld1:
            x0.e r2 = (x0.e) r2
            if (r2 == 0) goto L149
            x0.e r5 = x0.e.f7791c
            if (r2 == r5) goto L138
            if (r0 != 0) goto L149
            I1.a r0 = r2.f7792a
            float r2 = r0.f1769b
            float r0 = r0.f1768a
            float r5 = r2 - r0
            r9 = 0
            int r5 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r5 != 0) goto Lea
            r5 = r6
            goto Leb
        Lea:
            r5 = r7
        Leb:
            if (r5 == 0) goto Lef
            r5 = r9
            goto Lf3
        Lef:
            float r5 = r9 - r0
            float r2 = r2 - r0
            float r5 = r5 / r2
        Lf3:
            int r0 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r0 >= 0) goto Lf8
            r5 = r9
        Lf8:
            r0 = 1065353216(0x3f800000, float:1.0)
            int r2 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r2 <= 0) goto Lff
            r5 = r0
        Lff:
            int r2 = (r5 > r9 ? 1 : (r5 == r9 ? 0 : -1))
            if (r2 != 0) goto L105
            r2 = r6
            goto L106
        L105:
            r2 = r7
        L106:
            if (r2 == 0) goto L109
            goto L120
        L109:
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 != 0) goto L10e
            r7 = r6
        L10e:
            r0 = 100
            if (r7 == 0) goto L114
            r7 = r0
            goto L120
        L114:
            float r0 = (float) r0
            float r5 = r5 * r0
            int r0 = java.lang.Math.round(r5)
            r2 = 99
            int r7 = a.AbstractC0220a.u(r0, r6, r2)
        L120:
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources r0 = r0.getResources()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r7)
            java.lang.Object[] r2 = new java.lang.Object[]{r2}
            r5 = 2131361876(0x7f0a0054, float:1.8343517E38)
            java.lang.String r0 = r0.getString(r5, r2)
            goto L149
        L138:
            if (r0 != 0) goto L149
            android.content.Context r0 = r8.getContext()
            android.content.res.Resources r0 = r0.getResources()
            r2 = 2131361806(0x7f0a000e, float:1.8343375E38)
            java.lang.String r0 = r0.getString(r2)
        L149:
            x0.s r2 = x0.p.f7882x
            boolean r4 = r4.containsKey(r2)
            if (r4 == 0) goto L1a7
            x0.m r0 = new x0.m
            S.p r4 = r11.f7831a
            q0.D r11 = r11.f7833c
            r0.<init>(r4, r6, r11, r3)
            x0.i r11 = r0.i()
            x0.s r0 = x0.p.f7859a
            java.util.LinkedHashMap r11 = r11.f7825d
            java.lang.Object r0 = r11.get(r0)
            if (r0 != 0) goto L169
            r0 = r1
        L169:
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L173
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1a6
        L173:
            x0.s r0 = x0.p.f7879u
            java.lang.Object r0 = r11.get(r0)
            if (r0 != 0) goto L17c
            r0 = r1
        L17c:
            java.util.Collection r0 = (java.util.Collection) r0
            if (r0 == 0) goto L186
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L1a6
        L186:
            java.lang.Object r11 = r11.get(r2)
            if (r11 != 0) goto L18d
            r11 = r1
        L18d:
            java.lang.CharSequence r11 = (java.lang.CharSequence) r11
            if (r11 == 0) goto L197
            int r11 = r11.length()
            if (r11 != 0) goto L1a6
        L197:
            android.content.Context r11 = r8.getContext()
            android.content.res.Resources r11 = r11.getResources()
            r0 = 2131361870(0x7f0a004e, float:1.8343505E38)
            java.lang.String r1 = r11.getString(r0)
        L1a6:
            r0 = r1
        L1a7:
            java.lang.String r0 = (java.lang.String) r0
            return r0
    }

    public final boolean q() {
            r1 = this;
            android.view.accessibility.AccessibilityManager r0 = r1.f6618g
            boolean r0 = r0.isEnabled()
            if (r0 == 0) goto L12
            java.util.List r0 = r1.f6622k
            boolean r0 = r0.isEmpty()
            if (r0 != 0) goto L12
            r0 = 1
            goto L13
        L12:
            r0 = 0
        L13:
            return r0
    }

    public final boolean r(x0.m r5) {
            r4 = this;
            x0.i r0 = r5.f7834d
            x0.s r1 = x0.p.f7859a
            java.util.LinkedHashMap r0 = r0.f7825d
            java.lang.Object r0 = r0.get(r1)
            r1 = 0
            if (r0 != 0) goto Le
            r0 = r1
        Le:
            java.util.List r0 = (java.util.List) r0
            if (r0 == 0) goto L19
            java.lang.Object r0 = s1.l.Q(r0)
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
        L19:
            r0 = 1
            r2 = 0
            if (r1 != 0) goto L32
            z0.f r1 = o(r5)
            if (r1 != 0) goto L32
            java.lang.String r1 = r4.n(r5)
            if (r1 != 0) goto L32
            boolean r1 = m(r5)
            if (r1 == 0) goto L30
            goto L32
        L30:
            r1 = r2
            goto L33
        L32:
            r1 = r0
        L33:
            boolean r3 = r0.Q.l(r5)
            if (r3 == 0) goto L48
            x0.i r3 = r5.f7834d
            boolean r3 = r3.f7826e
            if (r3 != 0) goto L49
            boolean r5 = r5.m()
            if (r5 == 0) goto L48
            if (r1 == 0) goto L48
            goto L49
        L48:
            r0 = r2
        L49:
            return r0
    }

    public final void s(q0.C0743D r2) {
            r1 = this;
            j.g r0 = r1.f6634w
            boolean r2 = r0.add(r2)
            if (r2 == 0) goto Lf
            r1.m r2 = r1.C0871m.f7018a
            O1.b r0 = r1.f6635x
            r0.m(r2)
        Lf:
            return
    }

    public final int w(int r2) {
            r1 = this;
            r0.w r0 = r1.f6615d
            x0.n r0 = r0.getSemanticsOwner()
            x0.m r0 = r0.a()
            int r0 = r0.f7837g
            if (r2 != r0) goto Lf
            r2 = -1
        Lf:
            return r2
    }

    public final void x(x0.m r21, r0.Q0 r22) {
            r20 = this;
            r0 = r20
            r1 = r21
            r2 = r22
            r3 = 1
            int[] r4 = j.k.f4272a
            j.s r4 = new j.s
            r4.<init>()
            r5 = 4
            java.util.List r6 = x0.m.h(r1, r3, r5)
            int r7 = r6.size()
            r9 = 0
        L18:
            q0.D r10 = r1.f7833c
            if (r9 >= r7) goto L41
            java.lang.Object r11 = r6.get(r9)
            x0.m r11 = (x0.m) r11
            j.r r12 = r20.l()
            int r13 = r11.f7837g
            boolean r12 = r12.b(r13)
            if (r12 == 0) goto L3f
            j.s r12 = r2.f6678b
            int r11 = r11.f7837g
            boolean r12 = r12.c(r11)
            if (r12 != 0) goto L3c
            r0.s(r10)
            return
        L3c:
            r4.a(r11)
        L3f:
            int r9 = r9 + r3
            goto L18
        L41:
            j.s r2 = r2.f6678b
            int[] r6 = r2.f4302b
            long[] r2 = r2.f4301a
            int r7 = r2.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L8c
            r9 = 0
        L4d:
            r11 = r2[r9]
            long r13 = ~r11
            r15 = 7
            long r13 = r13 << r15
            long r13 = r13 & r11
            r15 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r13 = r13 & r15
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 == 0) goto L88
            int r13 = r9 - r7
            int r13 = ~r13
            int r13 = r13 >>> 31
            r14 = 8
            int r13 = 8 - r13
            r15 = 0
        L67:
            if (r15 >= r13) goto L86
            r16 = 255(0xff, double:1.26E-321)
            long r16 = r11 & r16
            r18 = 128(0x80, double:6.3E-322)
            int r16 = (r16 > r18 ? 1 : (r16 == r18 ? 0 : -1))
            if (r16 >= 0) goto L83
            int r16 = r9 << 3
            int r16 = r16 + r15
            r8 = r6[r16]
            boolean r8 = r4.c(r8)
            if (r8 != 0) goto L83
            r0.s(r10)
            return
        L83:
            long r11 = r11 >> r14
            int r15 = r15 + r3
            goto L67
        L86:
            if (r13 != r14) goto L8c
        L88:
            if (r9 == r7) goto L8c
            int r9 = r9 + r3
            goto L4d
        L8c:
            java.util.List r1 = x0.m.h(r1, r3, r5)
            int r2 = r1.size()
            r8 = 0
        L95:
            if (r8 >= r2) goto Lbb
            java.lang.Object r4 = r1.get(r8)
            x0.m r4 = (x0.m) r4
            j.r r5 = r20.l()
            int r6 = r4.f7837g
            boolean r5 = r5.b(r6)
            if (r5 == 0) goto Lb9
            j.r r5 = r0.f6609H
            int r6 = r4.f7837g
            java.lang.Object r5 = r5.e(r6)
            D1.i.b(r5)
            r0.Q0 r5 = (r0.Q0) r5
            r0.x(r4, r5)
        Lb9:
            int r8 = r8 + r3
            goto L95
        Lbb:
            return
    }

    public final boolean y(android.view.accessibility.AccessibilityEvent r4) {
            r3 = this;
            boolean r0 = r3.q()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            int r0 = r4.getEventType()
            r2 = 2048(0x800, float:2.87E-42)
            if (r0 == r2) goto L19
            int r0 = r4.getEventType()
            r2 = 32768(0x8000, float:4.5918E-41)
            if (r0 != r2) goto L1c
        L19:
            r0 = 1
            r3.f6627p = r0
        L1c:
            r0.F r0 = r3.f6617f     // Catch: java.lang.Throwable -> L2b
            java.lang.Object r4 = r0.invoke(r4)     // Catch: java.lang.Throwable -> L2b
            java.lang.Boolean r4 = (java.lang.Boolean) r4     // Catch: java.lang.Throwable -> L2b
            boolean r4 = r4.booleanValue()     // Catch: java.lang.Throwable -> L2b
            r3.f6627p = r1
            return r4
        L2b:
            r4 = move-exception
            r3.f6627p = r1
            throw r4
    }

    public final boolean z(int r2, int r3, java.lang.Integer r4, java.util.List r5) {
            r1 = this;
            r0 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r2 == r0) goto L35
            boolean r0 = r1.q()
            if (r0 != 0) goto Lb
            goto L35
        Lb:
            android.view.accessibility.AccessibilityEvent r2 = r1.g(r2, r3)
            if (r4 == 0) goto L18
            int r3 = r4.intValue()
            r2.setContentChangeTypes(r3)
        L18:
            if (r5 == 0) goto L23
            java.lang.String r3 = ","
            java.lang.String r3 = i0.c.q(r3, r5)
            r2.setContentDescription(r3)
        L23:
            java.lang.String r3 = "sendEvent"
            android.os.Trace.beginSection(r3)
            boolean r2 = r1.y(r2)     // Catch: java.lang.Throwable -> L30
            android.os.Trace.endSection()
            return r2
        L30:
            r2 = move-exception
            android.os.Trace.endSection()
            throw r2
        L35:
            r2 = 0
            return r2
    }
}
