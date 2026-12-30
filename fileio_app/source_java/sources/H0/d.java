package H0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class d implements z0.q {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.String f1717a;

    /* renamed from: b  reason: collision with root package name */
    public final z0.C1003G f1718b;

    /* renamed from: c  reason: collision with root package name */
    public final java.util.List f1719c;

    /* renamed from: d  reason: collision with root package name */
    public final java.util.List f1720d;

    /* renamed from: e  reason: collision with root package name */
    public final E0.e f1721e;

    /* renamed from: f  reason: collision with root package name */
    public final L0.b f1722f;

    /* renamed from: g  reason: collision with root package name */
    public final H0.f f1723g;

    /* renamed from: h  reason: collision with root package name */
    public final java.lang.CharSequence f1724h;

    /* renamed from: i  reason: collision with root package name */
    public final A0.u f1725i;

    /* renamed from: j  reason: collision with root package name */
    public F0.n f1726j;

    /* renamed from: k  reason: collision with root package name */
    public final boolean f1727k;

    /* renamed from: l  reason: collision with root package name */
    public final int f1728l;

    public d(java.lang.String r37, z0.C1003G r38, java.util.List r39, java.util.List r40, E0.e r41, L0.b r42) {
            r36 = this;
            r1 = r36
            r0 = r38
            r2 = r41
            r3 = r42
            r7 = 4294967296(0x100000000, double:2.121995791E-314)
            r9 = 2
            r10 = 0
            r11 = 1
            r36.<init>()
            r12 = r37
            r1.f1717a = r12
            r1.f1718b = r0
            r12 = r39
            r1.f1719c = r12
            r13 = r40
            r1.f1720d = r13
            r1.f1721e = r2
            r1.f1722f = r3
            H0.f r13 = new H0.f
            float r14 = r42.b()
            r13.<init>(r11)
            r13.density = r14
            K0.h r14 = K0.h.f1830b
            r13.f1733b = r14
            r14 = 3
            r13.f1734c = r14
            Z.N r15 = Z.N.f3230d
            r13.f1735d = r15
            r1.f1723g = r13
            z0.u r15 = r0.f8111c
            A.Z r15 = H0.j.f1744a
            A.Z r15 = H0.j.f1744a
            java.lang.Object r4 = r15.f81e
            G.S0 r4 = (G.S0) r4
            if (r4 == 0) goto L4a
            goto L59
        L4a:
            boolean r4 = c1.i.c()
            if (r4 == 0) goto L57
            G.S0 r4 = r15.r()
            r15.f81e = r4
            goto L59
        L57:
            H0.l r4 = H0.k.f1745a
        L59:
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            r1.f1727k = r4
            z0.r r4 = r0.f8110b
            int r4 = r4.f8174b
            z0.z r15 = r0.f8109a
            G0.b r15 = r15.f8263k
            r5 = 4
            boolean r5 = K0.i.a(r4, r5)
            if (r5 == 0) goto L76
        L74:
            r4 = r9
            goto Lba
        L76:
            r5 = 5
            boolean r5 = K0.i.a(r4, r5)
            if (r5 == 0) goto L7f
        L7d:
            r4 = r14
            goto Lba
        L7f:
            boolean r5 = K0.i.a(r4, r11)
            if (r5 == 0) goto L87
            r4 = r10
            goto Lba
        L87:
            boolean r5 = K0.i.a(r4, r9)
            if (r5 == 0) goto L8f
            r4 = r11
            goto Lba
        L8f:
            boolean r5 = K0.i.a(r4, r14)
            if (r5 == 0) goto L97
            r4 = r11
            goto L9d
        L97:
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            boolean r4 = K0.i.a(r4, r5)
        L9d:
            if (r4 == 0) goto L98d
            if (r15 == 0) goto Lad
            java.util.List r4 = r15.f1653d
            java.lang.Object r4 = r4.get(r10)
            G0.a r4 = (G0.a) r4
            java.util.Locale r4 = r4.f1651a
            if (r4 != 0) goto Lb1
        Lad:
            java.util.Locale r4 = java.util.Locale.getDefault()
        Lb1:
            int r4 = android.text.TextUtils.getLayoutDirectionFromLocale(r4)
            if (r4 == 0) goto L74
            if (r4 == r11) goto L7d
            goto L74
        Lba:
            r1.f1728l = r4
            H0.c r4 = new H0.c
            r4.<init>(r10, r1)
            z0.r r5 = r0.f8110b
            K0.n r5 = r5.f8181i
            if (r5 != 0) goto Lc9
            K0.n r5 = K0.n.f1842c
        Lc9:
            boolean r6 = r5.f1845b
            if (r6 == 0) goto Ld4
            int r6 = r13.getFlags()
            r6 = r6 | 128(0x80, float:1.8E-43)
            goto Lda
        Ld4:
            int r6 = r13.getFlags()
            r6 = r6 & (-129(0xffffffffffffff7f, float:NaN))
        Lda:
            r13.setFlags(r6)
            int r5 = r5.f1844a
            if (r5 != r11) goto Le3
            r6 = r11
            goto Le4
        Le3:
            r6 = r10
        Le4:
            if (r6 == 0) goto Lf3
            int r5 = r13.getFlags()
            r5 = r5 | 64
            r13.setFlags(r5)
            r13.setHinting(r10)
            goto L112
        Lf3:
            if (r5 != r9) goto Lf7
            r6 = r11
            goto Lf8
        Lf7:
            r6 = r10
        Lf8:
            if (r6 == 0) goto L101
            r13.getFlags()
            r13.setHinting(r11)
            goto L112
        L101:
            if (r5 != r14) goto L105
            r5 = r11
            goto L106
        L105:
            r5 = r10
        L106:
            if (r5 == 0) goto L10f
            r13.getFlags()
            r13.setHinting(r10)
            goto L112
        L10f:
            r13.getFlags()
        L112:
            z0.z r0 = r0.f8109a
            boolean r5 = r39.isEmpty()
            long r14 = r0.f8254b
            long r14 = L0.m.b(r14)
            boolean r6 = L0.n.a(r14, r7)
            long r9 = r0.f8254b
            if (r6 == 0) goto L12e
            float r6 = r3.I(r9)
            r13.setTextSize(r6)
            goto L145
        L12e:
            r7 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r6 = L0.n.a(r14, r7)
            if (r6 == 0) goto L145
            float r6 = r13.getTextSize()
            float r7 = L0.m.c(r9)
            float r7 = r7 * r6
            r13.setTextSize(r7)
        L145:
            E0.r r6 = r0.f8258f
            if (r6 != 0) goto L154
            E0.j r7 = r0.f8256d
            if (r7 != 0) goto L154
            E0.l r7 = r0.f8255c
            if (r7 == 0) goto L152
            goto L154
        L152:
            r7 = 0
            goto L155
        L154:
            r7 = r11
        L155:
            if (r7 == 0) goto L194
            E0.l r7 = r0.f8255c
            if (r7 != 0) goto L15d
            E0.l r7 = E0.l.f990f
        L15d:
            E0.j r8 = r0.f8256d
            if (r8 == 0) goto L164
            int r8 = r8.f987a
            goto L165
        L164:
            r8 = 0
        L165:
            E0.k r9 = r0.f8257e
            if (r9 == 0) goto L16c
            int r9 = r9.f988a
            goto L16d
        L16c:
            r9 = r11
        L16d:
            E0.f r2 = (E0.f) r2
            E0.t r2 = r2.b(r6, r7, r8, r9)
            boolean r6 = r2 instanceof E0.t
            java.lang.String r7 = "null cannot be cast to non-null type android.graphics.Typeface"
            if (r6 != 0) goto L18a
            F0.n r6 = new F0.n
            F0.n r8 = r1.f1726j
            r6.<init>(r2, r8)
            r1.f1726j = r6
            java.lang.Object r2 = r6.f1268a
            D1.i.c(r2, r7)
            android.graphics.Typeface r2 = (android.graphics.Typeface) r2
            goto L191
        L18a:
            java.lang.Object r2 = r2.f1009d
            D1.i.c(r2, r7)
            android.graphics.Typeface r2 = (android.graphics.Typeface) r2
        L191:
            r13.setTypeface(r2)
        L194:
            G0.b r2 = r0.f8263k
            if (r2 == 0) goto L1eb
            G0.b r6 = G0.b.f1652f
            F0.n r6 = G0.c.f1655a
            r6.getClass()
            android.os.LocaleList r7 = android.os.LocaleList.getDefault()
            java.lang.Object r8 = r6.f1270c
            E0.a r8 = (E0.a) r8
            monitor-enter(r8)
            java.lang.Object r9 = r6.f1268a     // Catch: java.lang.Throwable -> L1d1
            G0.b r9 = (G0.b) r9     // Catch: java.lang.Throwable -> L1d1
            if (r9 == 0) goto L1b6
            java.lang.Object r10 = r6.f1269b     // Catch: java.lang.Throwable -> L1d1
            android.os.LocaleList r10 = (android.os.LocaleList) r10     // Catch: java.lang.Throwable -> L1d1
            if (r7 != r10) goto L1b6
            monitor-exit(r8)
            goto L1dd
        L1b6:
            int r9 = r7.size()     // Catch: java.lang.Throwable -> L1d1
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L1d1
            r10.<init>(r9)     // Catch: java.lang.Throwable -> L1d1
            r14 = 0
        L1c0:
            if (r14 >= r9) goto L1d3
            G0.a r15 = new G0.a     // Catch: java.lang.Throwable -> L1d1
            java.util.Locale r11 = r7.get(r14)     // Catch: java.lang.Throwable -> L1d1
            r15.<init>(r11)     // Catch: java.lang.Throwable -> L1d1
            r10.add(r15)     // Catch: java.lang.Throwable -> L1d1
            r11 = 1
            int r14 = r14 + r11
            goto L1c0
        L1d1:
            r0 = move-exception
            goto L1e9
        L1d3:
            G0.b r9 = new G0.b     // Catch: java.lang.Throwable -> L1d1
            r9.<init>(r10)     // Catch: java.lang.Throwable -> L1d1
            r6.f1269b = r7     // Catch: java.lang.Throwable -> L1d1
            r6.f1268a = r9     // Catch: java.lang.Throwable -> L1d1
            monitor-exit(r8)
        L1dd:
            boolean r6 = r2.equals(r9)
            if (r6 != 0) goto L1eb
            I0.a r6 = I0.a.f1767a
            r6.b(r13, r2)
            goto L1eb
        L1e9:
            monitor-exit(r8)
            throw r0
        L1eb:
            java.lang.String r2 = r0.f8259g
            if (r2 == 0) goto L1fa
            java.lang.String r6 = ""
            boolean r6 = r2.equals(r6)
            if (r6 != 0) goto L1fa
            r13.setFontFeatureSettings(r2)
        L1fa:
            K0.l r2 = r0.f8262j
            if (r2 == 0) goto L21a
            K0.l r6 = K0.l.f1836c
            boolean r6 = r2.equals(r6)
            if (r6 != 0) goto L21a
            float r6 = r13.getTextScaleX()
            float r7 = r2.f1837a
            float r6 = r6 * r7
            r13.setTextScaleX(r6)
            float r6 = r13.getTextSkewX()
            float r2 = r2.f1838b
            float r6 = r6 + r2
            r13.setTextSkewX(r6)
        L21a:
            K0.k r2 = r0.f8253a
            long r6 = r2.b()
            r13.d(r6)
            Z.J r6 = r2.c()
            float r2 = r2.a()
            r7 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            r13.c(r6, r7, r2)
            Z.N r2 = r0.f8266n
            r13.f(r2)
            K0.h r2 = r0.f8265m
            r13.g(r2)
            b0.c r2 = r0.f8267o
            r13.e(r2)
            long r6 = r0.f8260h
            long r8 = L0.m.b(r6)
            r10 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r2 = L0.n.a(r8, r10)
            r8 = 0
            if (r2 == 0) goto L274
            float r2 = L0.m.c(r6)
            int r2 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r2 != 0) goto L25d
            goto L274
        L25d:
            float r2 = r13.getTextSize()
            float r9 = r13.getTextScaleX()
            float r9 = r9 * r2
            float r2 = r3.I(r6)
            int r3 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r3 != 0) goto L26f
            goto L28a
        L26f:
            float r2 = r2 / r9
            r13.setLetterSpacing(r2)
            goto L28a
        L274:
            long r2 = L0.m.b(r6)
            r9 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r2 = L0.n.a(r2, r9)
            if (r2 == 0) goto L28a
            float r2 = L0.m.c(r6)
            r13.setLetterSpacing(r2)
        L28a:
            if (r5 != 0) goto L2a6
            long r2 = L0.m.b(r6)
            r9 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r2 = L0.n.a(r2, r9)
            if (r2 == 0) goto L2a6
            float r2 = L0.m.c(r6)
            int r2 = (r2 > r8 ? 1 : (r2 == r8 ? 0 : -1))
            if (r2 != 0) goto L2a4
            goto L2a6
        L2a4:
            r2 = 1
            goto L2a7
        L2a6:
            r2 = 0
        L2a7:
            long r9 = Z.C0218t.f3288g
            long r13 = r0.f8264l
            boolean r3 = Z.C0218t.c(r13, r9)
            r40 = r9
            if (r3 != 0) goto L2bd
            long r8 = Z.C0218t.f3287f
            boolean r3 = Z.C0218t.c(r13, r8)
            if (r3 != 0) goto L2bd
            r3 = 1
            goto L2be
        L2bd:
            r3 = 0
        L2be:
            K0.a r0 = r0.f8261i
            if (r0 == 0) goto L2ce
            float r5 = r0.f1816a
            r8 = 0
            int r5 = java.lang.Float.compare(r5, r8)
            if (r5 != 0) goto L2cc
            goto L2ce
        L2cc:
            r5 = 1
            goto L2cf
        L2ce:
            r5 = 0
        L2cf:
            if (r2 != 0) goto L2d7
            if (r3 != 0) goto L2d7
            if (r5 != 0) goto L2d7
            r0 = 0
            goto L30d
        L2d7:
            if (r2 == 0) goto L2dc
        L2d9:
            r26 = r6
            goto L2df
        L2dc:
            long r6 = L0.m.f1922c
            goto L2d9
        L2df:
            if (r3 == 0) goto L2e4
            r31 = r13
            goto L2e6
        L2e4:
            r31 = r40
        L2e6:
            if (r5 == 0) goto L2eb
            r28 = r0
            goto L2ed
        L2eb:
            r28 = 0
        L2ed:
            z0.z r0 = new z0.z
            r16 = r0
            r33 = 0
            r34 = 0
            r17 = 0
            r19 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r25 = 0
            r29 = 0
            r30 = 0
            r35 = 63103(0xf67f, float:8.8426E-41)
            r16.<init>(r17, r19, r21, r22, r23, r24, r25, r26, r28, r29, r30, r31, r33, r34, r35)
        L30d:
            if (r0 == 0) goto L33e
            int r2 = r39.size()
            r3 = 1
            int r2 = r2 + r3
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>(r2)
            r5 = 0
        L31b:
            if (r5 >= r2) goto L33d
            if (r5 != 0) goto L32d
            z0.d r6 = new z0.d
            java.lang.String r7 = r1.f1717a
            int r7 = r7.length()
            r9 = 0
            r6.<init>(r9, r7, r0)
            r7 = 1
            goto L338
        L32d:
            java.util.List r6 = r1.f1719c
            r7 = 1
            int r9 = r5 + (-1)
            java.lang.Object r6 = r6.get(r9)
            z0.d r6 = (z0.C1009d) r6
        L338:
            r3.add(r6)
            int r5 = r5 + r7
            goto L31b
        L33d:
            r12 = r3
        L33e:
            java.lang.String r0 = r1.f1717a
            H0.f r2 = r1.f1723g
            float r2 = r2.getTextSize()
            z0.G r3 = r1.f1718b
            java.util.List r5 = r1.f1720d
            L0.b r6 = r1.f1722f
            boolean r7 = r1.f1727k
            H0.a r9 = H0.b.f1714a
            java.lang.Class<c1.v> r9 = c1.v.class
            if (r7 == 0) goto L46c
            boolean r7 = c1.i.c()
            if (r7 == 0) goto L46c
            z0.u r7 = r3.f8111c
            if (r7 == 0) goto L360
            z0.t r7 = r7.f8184a
        L360:
            c1.i r7 = c1.i.a()
            int r10 = r0.length()
            int r11 = r7.b()
            r13 = 1
            if (r11 != r13) goto L371
            r11 = 1
            goto L372
        L371:
            r11 = 0
        L372:
            java.lang.String r13 = "Not initialized yet"
            if (r11 == 0) goto L466
            java.lang.String r11 = "end cannot be negative"
            if (r10 < 0) goto L460
            if (r10 < 0) goto L37e
            r11 = 1
            goto L37f
        L37e:
            r11 = 0
        L37f:
            java.lang.String r13 = "start should be <= than end"
            if (r11 == 0) goto L45a
            int r11 = r0.length()
            if (r11 < 0) goto L38b
            r11 = 1
            goto L38c
        L38b:
            r11 = 0
        L38c:
            java.lang.String r13 = "start should be < than charSequence length"
            if (r11 == 0) goto L454
            int r11 = r0.length()
            if (r10 > r11) goto L398
            r11 = 1
            goto L399
        L398:
            r11 = 0
        L399:
            java.lang.String r13 = "end should be < than charSequence length"
            if (r11 == 0) goto L44e
            int r11 = r0.length()
            if (r11 == 0) goto L449
            if (r10 != 0) goto L3a7
            goto L449
        L3a7:
            c1.f r7 = r7.f3915e
            F0.n r7 = r7.f3905b
            r7.getClass()
            boolean r11 = r0 instanceof android.text.Spannable
            if (r11 == 0) goto L3bb
            c1.x r11 = new c1.x
            r13 = r0
            android.text.Spannable r13 = (android.text.Spannable) r13
            r11.<init>(r13)
            goto L3dd
        L3bb:
            boolean r11 = r0 instanceof android.text.Spanned
            if (r11 == 0) goto L3dc
            r11 = r0
            android.text.Spanned r11 = (android.text.Spanned) r11
            r13 = 1
            int r14 = r10 + 1
            r13 = -1
            int r11 = r11.nextSpanTransition(r13, r14, r9)
            if (r11 > r10) goto L3dc
            c1.x r11 = new c1.x
            r11.<init>()
            r13 = 0
            r11.f3957a = r13
            android.text.SpannableString r13 = new android.text.SpannableString
            r13.<init>(r0)
            r11.f3958b = r13
            goto L3dd
        L3dc:
            r11 = 0
        L3dd:
            if (r11 == 0) goto L41a
            android.text.Spannable r13 = r11.f3958b
            r14 = 0
            java.lang.Object[] r13 = r13.getSpans(r14, r10, r9)
            c1.v[] r13 = (c1.v[]) r13
            if (r13 == 0) goto L41a
            int r14 = r13.length
            if (r14 <= 0) goto L41a
            int r14 = r13.length
            r8 = 0
            r15 = 0
        L3f0:
            if (r15 >= r14) goto L41b
            r16 = r14
            r14 = r13[r15]
            r39 = r13
            android.text.Spannable r13 = r11.f3958b
            int r13 = r13.getSpanStart(r14)
            android.text.Spannable r1 = r11.f3958b
            int r1 = r1.getSpanEnd(r14)
            if (r13 == r10) goto L409
            r11.removeSpan(r14)
        L409:
            int r8 = java.lang.Math.min(r13, r8)
            int r10 = java.lang.Math.max(r1, r10)
            r1 = 1
            int r15 = r15 + r1
            r1 = r36
            r13 = r39
            r14 = r16
            goto L3f0
        L41a:
            r8 = 0
        L41b:
            if (r8 == r10) goto L449
            int r1 = r0.length()
            if (r8 < r1) goto L424
            goto L449
        L424:
            y.s r1 = new y.s
            java.lang.Object r13 = r7.f1269b
            E0.a r13 = (E0.a) r13
            r14 = 9
            r1.<init>(r11, r14, r13)
            r20 = 2147483647(0x7fffffff, float:NaN)
            r21 = 0
            r16 = r7
            r17 = r0
            r18 = r8
            r19 = r10
            r22 = r1
            java.lang.Object r1 = r16.u(r17, r18, r19, r20, r21, r22)
            c1.x r1 = (c1.x) r1
            if (r1 == 0) goto L449
            android.text.Spannable r1 = r1.f3958b
            goto L44a
        L449:
            r1 = r0
        L44a:
            D1.i.b(r1)
            goto L46d
        L44e:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r13)
            throw r0
        L454:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r13)
            throw r0
        L45a:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r13)
            throw r0
        L460:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            r0.<init>(r11)
            throw r0
        L466:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r13)
            throw r0
        L46c:
            r1 = r0
        L46d:
            boolean r7 = r12.isEmpty()
            if (r7 == 0) goto L493
            boolean r7 = r5.isEmpty()
            if (r7 == 0) goto L493
            z0.r r7 = r3.f8110b
            K0.m r7 = r7.f8176d
            K0.m r8 = K0.m.f1839c
            boolean r7 = D1.i.a(r7, r8)
            if (r7 == 0) goto L493
            z0.r r7 = r3.f8110b
            long r7 = r7.f8175c
            boolean r7 = F1.a.Q(r7)
            if (r7 == 0) goto L493
        L48f:
            r2 = r36
            goto L975
        L493:
            boolean r7 = r1 instanceof android.text.Spannable
            if (r7 == 0) goto L49a
            android.text.Spannable r1 = (android.text.Spannable) r1
            goto L4a0
        L49a:
            android.text.SpannableString r7 = new android.text.SpannableString
            r7.<init>(r1)
            r1 = r7
        L4a0:
            z0.z r7 = r3.f8109a
            K0.h r7 = r7.f8265m
            K0.h r8 = K0.h.f1831c
            boolean r7 = D1.i.a(r7, r8)
            if (r7 == 0) goto L4b8
            H0.a r7 = H0.b.f1714a
            int r0 = r0.length()
            r8 = 0
            r10 = 33
            r1.setSpan(r7, r8, r0, r10)
        L4b8:
            z0.r r0 = r3.f8110b
            K0.e r7 = r0.f8178f
            if (r7 != 0) goto L4c0
            K0.e r7 = K0.e.f1823c
        L4c0:
            long r10 = r0.f8175c
            long r13 = L0.m.b(r10)
            r39 = r9
            r8 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r0 = L0.n.a(r13, r8)
            if (r0 == 0) goto L4f7
            float r0 = r6.q()
            double r8 = (double) r0
            r13 = 4607407598781385933(0x3ff0cccccccccccd, double:1.05)
            int r0 = (r8 > r13 ? 1 : (r8 == r13 ? 0 : -1))
            if (r0 <= 0) goto L4f2
            long r8 = r6.U(r2)
            float r0 = L0.m.c(r10)
            float r8 = L0.m.c(r8)
            float r0 = r0 / r8
        L4ee:
            float r0 = r0 * r2
        L4ef:
            r17 = r0
            goto L50a
        L4f2:
            float r0 = r6.I(r10)
            goto L4ef
        L4f7:
            r8 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r0 = L0.n.a(r13, r8)
            if (r0 == 0) goto L507
            float r0 = L0.m.c(r10)
            goto L4ee
        L507:
            r0 = 2143289344(0x7fc00000, float:NaN)
            goto L4ef
        L50a:
            boolean r0 = java.lang.Float.isNaN(r17)
            if (r0 != 0) goto L56a
            int r0 = r1.length()
            if (r0 != 0) goto L517
            goto L529
        L517:
            int r0 = r1.length()
            if (r0 == 0) goto L562
            int r0 = L1.g.r0(r1)
            char r0 = r1.charAt(r0)
            r8 = 10
            if (r0 != r8) goto L532
        L529:
            int r0 = r1.length()
            r8 = 1
            int r0 = r0 + r8
        L52f:
            r18 = r0
            goto L538
        L532:
            r8 = 1
            int r0 = r1.length()
            goto L52f
        L538:
            C0.g r0 = new C0.g
            int r9 = r7.f1825b
            r10 = r9 & 1
            if (r10 <= 0) goto L543
            r19 = 1
            goto L545
        L543:
            r19 = 0
        L545:
            r8 = r9 & 16
            if (r8 <= 0) goto L54c
            r20 = 1
            goto L54e
        L54c:
            r20 = 0
        L54e:
            float r7 = r7.f1824a
            r16 = r0
            r21 = r7
            r16.<init>(r17, r18, r19, r20, r21)
            int r7 = r1.length()
            r8 = 0
            r9 = 33
            r1.setSpan(r0, r8, r7, r9)
            goto L56a
        L562:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "Char sequence is empty."
            r0.<init>(r1)
            throw r0
        L56a:
            z0.r r0 = r3.f8110b
            K0.m r0 = r0.f8176d
            if (r0 == 0) goto L60a
            r7 = 0
            long r8 = F1.a.O(r7)
            long r10 = r0.f1840a
            boolean r8 = L0.m.a(r10, r8)
            long r13 = r0.f1841b
            if (r8 == 0) goto L589
            long r8 = F1.a.O(r7)
            boolean r0 = L0.m.a(r13, r8)
            if (r0 != 0) goto L60a
        L589:
            boolean r0 = F1.a.Q(r10)
            if (r0 != 0) goto L60a
            boolean r0 = F1.a.Q(r13)
            if (r0 == 0) goto L597
            goto L60a
        L597:
            long r7 = L0.m.b(r10)
            r40 = r4
            r0 = r5
            r4 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r9 = L0.n.a(r7, r4)
            if (r9 == 0) goto L5b3
            float r8 = r6.I(r10)
            r4 = 8589934592(0x200000000, double:4.243991582E-314)
            goto L5c6
        L5b3:
            r4 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r7 = L0.n.a(r7, r4)
            if (r7 == 0) goto L5c5
            float r7 = L0.m.c(r10)
            float r8 = r7 * r2
            goto L5c6
        L5c5:
            r8 = 0
        L5c6:
            long r9 = L0.m.b(r13)
            r4 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r7 = L0.n.a(r9, r4)
            if (r7 == 0) goto L5da
            float r2 = r6.I(r13)
            goto L5ec
        L5da:
            r4 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r7 = L0.n.a(r9, r4)
            if (r7 == 0) goto L5eb
            float r4 = L0.m.c(r13)
            float r2 = r2 * r4
            goto L5ec
        L5eb:
            r2 = 0
        L5ec:
            android.text.style.LeadingMarginSpan$Standard r4 = new android.text.style.LeadingMarginSpan$Standard
            double r7 = (double) r8
            double r7 = java.lang.Math.ceil(r7)
            float r5 = (float) r7
            int r5 = (int) r5
            double r7 = (double) r2
            double r7 = java.lang.Math.ceil(r7)
            float r2 = (float) r7
            int r2 = (int) r2
            r4.<init>(r5, r2)
            int r2 = r1.length()
            r5 = 0
            r7 = 33
            r1.setSpan(r4, r5, r2, r7)
            goto L60d
        L60a:
            r40 = r4
            r0 = r5
        L60d:
            java.util.ArrayList r2 = new java.util.ArrayList
            int r4 = r12.size()
            r2.<init>(r4)
            int r4 = r12.size()
            r5 = 0
        L61b:
            if (r5 >= r4) goto L64a
            java.lang.Object r7 = r12.get(r5)
            r8 = r7
            z0.d r8 = (z0.C1009d) r8
            java.lang.Object r8 = r8.f8128a
            r9 = r8
            z0.z r9 = (z0.z) r9
            E0.r r10 = r9.f8258f
            if (r10 != 0) goto L638
            E0.j r10 = r9.f8256d
            if (r10 != 0) goto L638
            E0.l r9 = r9.f8255c
            if (r9 == 0) goto L636
            goto L638
        L636:
            r9 = 0
            goto L639
        L638:
            r9 = 1
        L639:
            if (r9 != 0) goto L644
            z0.z r8 = (z0.z) r8
            E0.k r8 = r8.f8257e
            if (r8 == 0) goto L642
            goto L644
        L642:
            r7 = 1
            goto L648
        L644:
            r2.add(r7)
            goto L642
        L648:
            int r5 = r5 + r7
            goto L61b
        L64a:
            z0.z r3 = r3.f8109a
            E0.r r4 = r3.f8258f
            if (r4 != 0) goto L65b
            E0.j r5 = r3.f8256d
            if (r5 != 0) goto L65b
            E0.l r5 = r3.f8255c
            if (r5 == 0) goto L659
            goto L65b
        L659:
            r5 = 0
            goto L65c
        L65b:
            r5 = 1
        L65c:
            if (r5 != 0) goto L665
            E0.k r5 = r3.f8257e
            if (r5 == 0) goto L663
            goto L665
        L663:
            r5 = 0
            goto L691
        L665:
            z0.z r5 = new z0.z
            r16 = r5
            E0.l r7 = r3.f8255c
            r21 = r7
            E0.j r7 = r3.f8256d
            r22 = r7
            E0.k r3 = r3.f8257e
            r23 = r3
            r34 = 0
            r35 = 65475(0xffc3, float:9.175E-41)
            r17 = 0
            r19 = 0
            r25 = 0
            r26 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r31 = 0
            r33 = 0
            r24 = r4
            r16.<init>(r17, r19, r21, r22, r23, r24, r25, r26, r28, r29, r30, r31, r33, r34, r35)
        L691:
            A.J r3 = new A.J
            r4 = r40
            r7 = 1
            r3.<init>(r1, r7, r4)
            int r4 = r2.size()
            if (r4 > r7) goto L6d4
            boolean r4 = r2.isEmpty()
            if (r4 != 0) goto L783
            r4 = 0
            java.lang.Object r7 = r2.get(r4)
            z0.d r7 = (z0.C1009d) r7
            java.lang.Object r7 = r7.f8128a
            z0.z r7 = (z0.z) r7
            if (r5 != 0) goto L6b3
            goto L6b7
        L6b3:
            z0.z r7 = r5.c(r7)
        L6b7:
            java.lang.Object r5 = r2.get(r4)
            z0.d r5 = (z0.C1009d) r5
            int r5 = r5.f8129b
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            java.lang.Object r2 = r2.get(r4)
            z0.d r2 = (z0.C1009d) r2
            int r2 = r2.f8130c
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            r3.invoke(r7, r5, r2)
            goto L783
        L6d4:
            int r4 = r2.size()
            r7 = 2
            int r9 = r4 * 2
            java.lang.Integer[] r7 = new java.lang.Integer[r9]
            r8 = 0
        L6de:
            if (r8 >= r9) goto L6ea
            r10 = 0
            java.lang.Integer r11 = java.lang.Integer.valueOf(r10)
            r7[r8] = r11
            r10 = 1
            int r8 = r8 + r10
            goto L6de
        L6ea:
            int r8 = r2.size()
            r10 = 0
        L6ef:
            if (r10 >= r8) goto L70c
            java.lang.Object r11 = r2.get(r10)
            z0.d r11 = (z0.C1009d) r11
            int r13 = r11.f8129b
            java.lang.Integer r13 = java.lang.Integer.valueOf(r13)
            r7[r10] = r13
            int r13 = r10 + r4
            int r11 = r11.f8130c
            java.lang.Integer r11 = java.lang.Integer.valueOf(r11)
            r7[r13] = r11
            r11 = 1
            int r10 = r10 + r11
            goto L6ef
        L70c:
            r11 = 1
            r4 = r7
            java.lang.Comparable[] r4 = (java.lang.Comparable[]) r4
            int r8 = r4.length
            if (r8 <= r11) goto L716
            java.util.Arrays.sort(r4)
        L716:
            if (r9 == 0) goto L983
            r4 = 0
            r8 = r7[r4]
            int r4 = r8.intValue()
            r8 = 0
        L720:
            if (r8 >= r9) goto L783
            r10 = r7[r8]
            int r11 = r10.intValue()
            if (r11 != r4) goto L732
            r40 = r2
            r41 = r5
            r16 = r7
            r2 = 1
            goto L77b
        L732:
            int r13 = r2.size()
            r15 = r5
            r14 = 0
        L738:
            if (r14 >= r13) goto L76a
            java.lang.Object r16 = r2.get(r14)
            r40 = r2
            r2 = r16
            z0.d r2 = (z0.C1009d) r2
            r41 = r5
            int r5 = r2.f8129b
            r16 = r7
            int r7 = r2.f8130c
            if (r5 == r7) goto L761
            boolean r5 = z0.AbstractC1012g.c(r4, r11, r5, r7)
            if (r5 == 0) goto L761
            java.lang.Object r2 = r2.f8128a
            z0.z r2 = (z0.z) r2
            if (r15 != 0) goto L75c
        L75a:
            r15 = r2
            goto L761
        L75c:
            z0.z r2 = r15.c(r2)
            goto L75a
        L761:
            r2 = 1
            int r14 = r14 + r2
            r2 = r40
            r5 = r41
            r7 = r16
            goto L738
        L76a:
            r40 = r2
            r41 = r5
            r16 = r7
            r2 = 1
            if (r15 == 0) goto L77a
            java.lang.Integer r4 = java.lang.Integer.valueOf(r4)
            r3.invoke(r15, r4, r10)
        L77a:
            r4 = r11
        L77b:
            int r8 = r8 + r2
            r2 = r40
            r5 = r41
            r7 = r16
            goto L720
        L783:
            int r2 = r12.size()
            r3 = 0
            r9 = 0
        L789:
            if (r9 >= r2) goto L8c9
            java.lang.Object r4 = r12.get(r9)
            z0.d r4 = (z0.C1009d) r4
            int r5 = r4.f8129b
            if (r5 < 0) goto L7a5
            int r7 = r1.length()
            if (r5 >= r7) goto L7a5
            int r7 = r4.f8130c
            if (r7 <= r5) goto L7a5
            int r5 = r1.length()
            if (r7 <= r5) goto L7a8
        L7a5:
            r15 = 0
            goto L8c5
        L7a8:
            java.lang.Object r5 = r4.f8128a
            z0.z r5 = (z0.z) r5
            K0.a r7 = r5.f8261i
            int r8 = r4.f8129b
            int r4 = r4.f8130c
            if (r7 == 0) goto L7c1
            C0.a r10 = new C0.a
            float r7 = r7.f1816a
            r11 = 0
            r10.<init>(r7, r11)
            r7 = 33
            r1.setSpan(r10, r8, r4, r7)
        L7c1:
            K0.k r7 = r5.f8253a
            long r10 = r7.b()
            F1.a.b0(r1, r10, r8, r4)
            Z.J r10 = r7.c()
            float r7 = r7.a()
            if (r10 == 0) goto L7ec
            boolean r11 = r10 instanceof Z.Q
            if (r11 == 0) goto L7e0
            Z.Q r10 = (Z.Q) r10
            long r10 = r10.f3250e
            F1.a.b0(r1, r10, r8, r4)
            goto L7ec
        L7e0:
            J0.b r11 = new J0.b
            Z.M r10 = (Z.M) r10
            r11.<init>(r10, r7)
            r7 = 33
            r1.setSpan(r11, r8, r4, r7)
        L7ec:
            K0.h r7 = r5.f8265m
            if (r7 == 0) goto L80e
            C0.j r10 = new C0.j
            int r7 = r7.f1833a
            r11 = 1
            r13 = r7 | 1
            if (r13 != r7) goto L7fc
            r11 = 1
        L7fa:
            r13 = 2
            goto L7fe
        L7fc:
            r11 = 0
            goto L7fa
        L7fe:
            r14 = r7 | 2
            if (r14 != r7) goto L804
            r7 = 1
            goto L805
        L804:
            r7 = 0
        L805:
            r10.<init>(r11, r7)
            r7 = 33
            r1.setSpan(r10, r8, r4, r7)
            goto L80f
        L80e:
            r13 = 2
        L80f:
            long r10 = r5.f8254b
            r16 = r1
            r17 = r10
            r19 = r6
            r20 = r8
            r21 = r4
            F1.a.c0(r16, r17, r19, r20, r21)
            java.lang.String r7 = r5.f8259g
            if (r7 == 0) goto L82e
            C0.b r10 = new C0.b
            r11 = 0
            r10.<init>(r11, r7)
            r7 = 33
            r1.setSpan(r10, r8, r4, r7)
            goto L830
        L82e:
            r7 = 33
        L830:
            K0.l r10 = r5.f8262j
            if (r10 == 0) goto L849
            android.text.style.ScaleXSpan r11 = new android.text.style.ScaleXSpan
            float r14 = r10.f1837a
            r11.<init>(r14)
            r1.setSpan(r11, r8, r4, r7)
            C0.a r11 = new C0.a
            float r10 = r10.f1838b
            r14 = 1
            r11.<init>(r10, r14)
            r1.setSpan(r11, r8, r4, r7)
        L849:
            G0.b r10 = r5.f8263k
            if (r10 == 0) goto L856
            I0.a r11 = I0.a.f1767a
            java.lang.Object r10 = r11.a(r10)
            r1.setSpan(r10, r8, r4, r7)
        L856:
            long r10 = r5.f8264l
            r14 = 16
            int r7 = (r10 > r14 ? 1 : (r10 == r14 ? 0 : -1))
            if (r7 == 0) goto L86c
            android.text.style.BackgroundColorSpan r7 = new android.text.style.BackgroundColorSpan
            int r10 = Z.J.B(r10)
            r7.<init>(r10)
            r10 = 33
            r1.setSpan(r7, r8, r4, r10)
        L86c:
            Z.N r7 = r5.f8266n
            if (r7 == 0) goto L893
            C0.i r10 = new C0.i
            long r14 = r7.f3231a
            int r11 = Z.J.B(r14)
            long r14 = r7.f3232b
            float r13 = Y.c.d(r14)
            float r14 = Y.c.e(r14)
            float r7 = r7.f3233c
            r15 = 0
            int r16 = (r7 > r15 ? 1 : (r7 == r15 ? 0 : -1))
            if (r16 != 0) goto L88a
            r7 = 1
        L88a:
            r10.<init>(r13, r14, r7, r11)
            r7 = 33
            r1.setSpan(r10, r8, r4, r7)
            goto L896
        L893:
            r7 = 33
            r15 = 0
        L896:
            b0.c r10 = r5.f8267o
            if (r10 == 0) goto L8a2
            J0.a r11 = new J0.a
            r11.<init>(r10)
            r1.setSpan(r11, r8, r4, r7)
        L8a2:
            long r7 = r5.f8260h
            long r7 = L0.m.b(r7)
            r10 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r4 = L0.n.a(r7, r10)
            if (r4 != 0) goto L8c4
            long r4 = r5.f8260h
            long r4 = L0.m.b(r4)
            r7 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r4 = L0.n.a(r4, r7)
            if (r4 == 0) goto L8c5
        L8c4:
            r3 = 1
        L8c5:
            r4 = 1
            int r9 = r9 + r4
            goto L789
        L8c9:
            if (r3 == 0) goto L942
            int r2 = r12.size()
            r9 = 0
        L8d0:
            if (r9 >= r2) goto L942
            java.lang.Object r3 = r12.get(r9)
            z0.d r3 = (z0.C1009d) r3
            int r4 = r3.f8129b
            java.lang.Object r5 = r3.f8128a
            z0.z r5 = (z0.z) r5
            if (r4 < 0) goto L938
            int r7 = r1.length()
            if (r4 >= r7) goto L938
            int r3 = r3.f8130c
            if (r3 <= r4) goto L938
            int r7 = r1.length()
            if (r3 <= r7) goto L8f9
            r3 = 1
            r7 = 33
            r13 = 8589934592(0x200000000, double:4.243991582E-314)
            goto L940
        L8f9:
            long r7 = r5.f8260h
            long r10 = L0.m.b(r7)
            r13 = 4294967296(0x100000000, double:2.121995791E-314)
            boolean r5 = L0.n.a(r10, r13)
            if (r5 == 0) goto L919
            C0.f r5 = new C0.f
            float r7 = r6.I(r7)
            r5.<init>(r7)
            r13 = 8589934592(0x200000000, double:4.243991582E-314)
            goto L92f
        L919:
            r13 = 8589934592(0x200000000, double:4.243991582E-314)
            boolean r5 = L0.n.a(r10, r13)
            if (r5 == 0) goto L92e
            C0.e r5 = new C0.e
            float r7 = L0.m.c(r7)
            r5.<init>(r7)
            goto L92f
        L92e:
            r5 = 0
        L92f:
            r7 = 33
            if (r5 == 0) goto L936
            r1.setSpan(r5, r4, r3, r7)
        L936:
            r3 = 1
            goto L940
        L938:
            r7 = 33
            r13 = 8589934592(0x200000000, double:4.243991582E-314)
            goto L936
        L940:
            int r9 = r9 + r3
            goto L8d0
        L942:
            int r2 = r0.size()
            if (r2 <= 0) goto L48f
            r2 = 0
            java.lang.Object r0 = r0.get(r2)
            z0.d r0 = (z0.C1009d) r0
            java.lang.Object r3 = r0.f8128a
            if (r3 != 0) goto L96f
            int r3 = r0.f8129b
            int r0 = r0.f8130c
            r4 = r39
            java.lang.Object[] r0 = r1.getSpans(r3, r0, r4)
            int r3 = r0.length
            r10 = r2
        L95f:
            if (r10 >= r3) goto L96b
            r2 = r0[r10]
            c1.v r2 = (c1.v) r2
            r1.removeSpan(r2)
            r2 = 1
            int r10 = r10 + r2
            goto L95f
        L96b:
            C0.h r0 = new C0.h
            r0 = 0
            throw r0
        L96f:
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
        L975:
            r2.f1724h = r1
            A0.u r0 = new A0.u
            H0.f r3 = r2.f1723g
            int r4 = r2.f1728l
            r0.<init>(r1, r3, r4)
            r2.f1725i = r0
            return
        L983:
            r2 = r36
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = "Array is empty."
            r0.<init>(r1)
            throw r0
        L98d:
            r2 = r1
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Invalid TextDirection."
            r0.<init>(r1)
            throw r0
    }

    @Override // z0.q
    public final float a() {
            r11 = this;
            A0.u r0 = r11.f1725i
            float r1 = r0.f286e
            boolean r1 = java.lang.Float.isNaN(r1)
            if (r1 != 0) goto Le
            float r0 = r0.f286e
            goto Lb7
        Le:
            android.text.TextPaint r1 = r0.f283b
            java.util.Locale r2 = r1.getTextLocale()
            java.text.BreakIterator r2 = java.text.BreakIterator.getLineInstance(r2)
            A0.p r3 = new A0.p
            java.lang.CharSequence r4 = r0.f282a
            int r5 = r4.length()
            r3.<init>(r4, r5)
            r2.setText(r3)
            java.util.PriorityQueue r3 = new java.util.PriorityQueue
            A0.v r5 = new A0.v
            r6 = 0
            r5.<init>(r6)
            r6 = 10
            r3.<init>(r6, r5)
            int r5 = r2.next()
            r7 = 0
        L38:
            r8 = -1
            if (r5 == r8) goto L8a
            int r8 = r3.size()
            if (r8 >= r6) goto L52
            r1.g r8 = new r1.g
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r5)
            r8.<init>(r7, r9)
            r3.add(r8)
            goto L82
        L52:
            java.lang.Object r8 = r3.peek()
            r1.g r8 = (r1.C0865g) r8
            if (r8 == 0) goto L82
            java.lang.Object r9 = r8.f7012e
            java.lang.Number r9 = (java.lang.Number) r9
            int r9 = r9.intValue()
            java.lang.Object r8 = r8.f7011d
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            int r9 = r9 - r8
            int r8 = r5 - r7
            if (r9 >= r8) goto L82
            r3.poll()
            r1.g r8 = new r1.g
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)
            java.lang.Integer r9 = java.lang.Integer.valueOf(r5)
            r8.<init>(r7, r9)
            r3.add(r8)
        L82:
            int r7 = r2.next()
            r10 = r7
            r7 = r5
            r5 = r10
            goto L38
        L8a:
            java.util.Iterator r2 = r3.iterator()
            r3 = 0
        L8f:
            boolean r5 = r2.hasNext()
            if (r5 == 0) goto Lb4
            java.lang.Object r5 = r2.next()
            r1.g r5 = (r1.C0865g) r5
            java.lang.Object r6 = r5.f7011d
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            java.lang.Object r5 = r5.f7012e
            java.lang.Number r5 = (java.lang.Number) r5
            int r5 = r5.intValue()
            float r5 = android.text.Layout.getDesiredWidth(r4, r6, r5, r1)
            float r3 = java.lang.Math.max(r3, r5)
            goto L8f
        Lb4:
            r0.f286e = r3
            r0 = r3
        Lb7:
            return r0
    }

    @Override // z0.q
    public final boolean b() {
            r3 = this;
            F0.n r0 = r3.f1726j
            r1 = 0
            if (r0 == 0) goto La
            boolean r0 = r0.s()
            goto Lb
        La:
            r0 = r1
        Lb:
            if (r0 != 0) goto L3b
            boolean r0 = r3.f1727k
            if (r0 != 0) goto L3c
            z0.G r0 = r3.f1718b
            z0.u r0 = r0.f8111c
            A.Z r0 = H0.j.f1744a
            A.Z r0 = H0.j.f1744a
            java.lang.Object r2 = r0.f81e
            G.S0 r2 = (G.S0) r2
            if (r2 == 0) goto L20
            goto L2f
        L20:
            boolean r2 = c1.i.c()
            if (r2 == 0) goto L2d
            G.S0 r2 = r0.r()
            r0.f81e = r2
            goto L2f
        L2d:
            H0.l r2 = H0.k.f1745a
        L2f:
            java.lang.Object r0 = r2.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L3c
        L3b:
            r1 = 1
        L3c:
            return r1
    }

    @Override // z0.q
    public final float c() {
            r1 = this;
            A0.u r0 = r1.f1725i
            float r0 = r0.b()
            return r0
    }
}
