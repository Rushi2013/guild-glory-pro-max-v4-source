package A0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class H {

    /* renamed from: a  reason: collision with root package name */
    public final android.text.TextPaint f241a;

    /* renamed from: b  reason: collision with root package name */
    public final boolean f242b;

    /* renamed from: c  reason: collision with root package name */
    public final boolean f243c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f244d;

    /* renamed from: e  reason: collision with root package name */
    public B0.f f245e;

    /* renamed from: f  reason: collision with root package name */
    public final android.text.Layout f246f;

    /* renamed from: g  reason: collision with root package name */
    public final int f247g;

    /* renamed from: h  reason: collision with root package name */
    public final int f248h;

    /* renamed from: i  reason: collision with root package name */
    public final int f249i;

    /* renamed from: j  reason: collision with root package name */
    public final float f250j;

    /* renamed from: k  reason: collision with root package name */
    public final float f251k;

    /* renamed from: l  reason: collision with root package name */
    public final boolean f252l;

    /* renamed from: m  reason: collision with root package name */
    public final android.graphics.Paint.FontMetricsInt f253m;

    /* renamed from: n  reason: collision with root package name */
    public final int f254n;

    /* renamed from: o  reason: collision with root package name */
    public final C0.g[] f255o;

    /* renamed from: p  reason: collision with root package name */
    public final android.graphics.Rect f256p;

    /* renamed from: q  reason: collision with root package name */
    public A0.t f257q;

    public H(java.lang.CharSequence r40, float r41, android.text.TextPaint r42, int r43, android.text.TextUtils.TruncateAt r44, int r45, boolean r46, int r47, int r48, int r49, int r50, int r51, int r52, A0.u r53) {
            r39 = this;
            r1 = r39
            r0 = r40
            r2 = r41
            r3 = r43
            r15 = r46
            r14 = r47
            r13 = 1
            r39.<init>()
            r6 = r42
            r1.f241a = r6
            r1.f242b = r15
            r12 = 1
            r1.f243c = r12
            android.graphics.Rect r4 = new android.graphics.Rect
            r4.<init>()
            r1.f256p = r4
            int r4 = r40.length()
            android.text.TextDirectionHeuristic r36 = A0.I.a(r45)
            android.text.Layout$Alignment r5 = A0.F.f238a
            if (r3 == 0) goto L47
            if (r3 == r13) goto L44
            r5 = 2
            if (r3 == r5) goto L41
            r5 = 3
            if (r3 == r5) goto L3e
            r5 = 4
            if (r3 == r5) goto L3b
            android.text.Layout$Alignment r3 = android.text.Layout.Alignment.ALIGN_NORMAL
        L39:
            r9 = r3
            goto L4a
        L3b:
            android.text.Layout$Alignment r3 = A0.F.f239b
            goto L39
        L3e:
            android.text.Layout$Alignment r3 = A0.F.f238a
            goto L39
        L41:
            android.text.Layout$Alignment r3 = android.text.Layout.Alignment.ALIGN_CENTER
            goto L39
        L44:
            android.text.Layout$Alignment r3 = android.text.Layout.Alignment.ALIGN_OPPOSITE
            goto L39
        L47:
            android.text.Layout$Alignment r3 = android.text.Layout.Alignment.ALIGN_NORMAL
            goto L39
        L4a:
            boolean r3 = r0 instanceof android.text.Spanned
            if (r3 == 0) goto L5c
            r3 = r0
            android.text.Spanned r3 = (android.text.Spanned) r3
            r5 = -1
            java.lang.Class<C0.a> r7 = C0.a.class
            int r3 = r3.nextSpanTransition(r5, r4, r7)
            if (r3 >= r4) goto L5c
            r3 = r13
            goto L5d
        L5c:
            r3 = 0
        L5d:
            java.lang.String r4 = "TextLayout:initLayout"
            android.os.Trace.beginSection(r4)
            android.text.BoringLayout$Metrics r8 = r53.a()     // Catch: java.lang.Throwable -> Ld4
            double r4 = (double) r2     // Catch: java.lang.Throwable -> Ld4
            double r11 = java.lang.Math.ceil(r4)     // Catch: java.lang.Throwable -> Ld4
            float r7 = (float) r11
            int r12 = (int) r7
            A0.x r11 = A0.C.f216a
            r10 = 33
            if (r8 == 0) goto Ld7
            float r7 = r53.b()     // Catch: java.lang.Throwable -> Ld4
            int r2 = (r7 > r2 ? 1 : (r7 == r2 ? 0 : -1))
            if (r2 > 0) goto Ld7
            if (r3 != 0) goto Ld7
            r1.f252l = r13     // Catch: java.lang.Throwable -> Ld4
            if (r12 < 0) goto Lcc
            if (r12 < 0) goto Lc4
            int r2 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> Ld4
            if (r2 < r10) goto La6
            r7 = 1065353216(0x3f800000, float:1.0)
            r17 = 0
            r2 = r40
            r3 = r42
            r4 = r12
            r5 = r9
            r6 = r7
            r7 = r17
            r9 = r46
            r16 = 1
            r10 = r16
            r37 = r11
            r14 = 0
            r11 = r44
            r24 = r16
            android.text.BoringLayout r2 = A0.AbstractC0033e.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12)     // Catch: java.lang.Throwable -> Ld4
            goto Lbf
        La6:
            r37 = r11
            r14 = 0
            r24 = 1
            r7 = 1065353216(0x3f800000, float:1.0)
            r10 = 0
            r2 = r40
            r3 = r42
            r4 = r12
            r5 = r9
            r6 = r7
            r7 = r10
            r9 = r46
            r10 = r44
            r11 = r12
            android.text.BoringLayout r2 = A0.AbstractC0034f.a(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11)     // Catch: java.lang.Throwable -> Ld4
        Lbf:
            r3 = r2
            r2 = r37
            goto L125
        Lc4:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> Ld4
            java.lang.String r2 = "negative ellipsized width"
            r0.<init>(r2)     // Catch: java.lang.Throwable -> Ld4
            throw r0     // Catch: java.lang.Throwable -> Ld4
        Lcc:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException     // Catch: java.lang.Throwable -> Ld4
            java.lang.String r2 = "negative width"
            r0.<init>(r2)     // Catch: java.lang.Throwable -> Ld4
            throw r0     // Catch: java.lang.Throwable -> Ld4
        Ld4:
            r0 = move-exception
            goto L349
        Ld7:
            r37 = r11
            r14 = 0
            r24 = 1
            r1.f252l = r14     // Catch: java.lang.Throwable -> Ld4
            int r7 = r40.length()     // Catch: java.lang.Throwable -> Ld4
            double r2 = java.lang.Math.ceil(r4)     // Catch: java.lang.Throwable -> Ld4
            float r2 = (float) r2     // Catch: java.lang.Throwable -> Ld4
            int r11 = (int) r2     // Catch: java.lang.Throwable -> Ld4
            A0.E r10 = new A0.E     // Catch: java.lang.Throwable -> Ld4
            r4 = 0
            r23 = 0
            r22 = 0
            r2 = 1065353216(0x3f800000, float:1.0)
            r8 = r13
            r13 = r2
            r2 = 0
            r5 = r47
            r3 = r14
            r14 = r2
            r2 = r10
            r3 = r40
            r5 = r7
            r6 = r42
            r7 = r12
            r12 = r8
            r8 = r36
            r38 = r10
            r10 = r47
            r16 = r11
            r11 = r44
            r12 = r16
            r15 = r52
            r16 = r46
            r17 = r24
            r18 = r48
            r19 = r49
            r20 = r50
            r21 = r51
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23)     // Catch: java.lang.Throwable -> Ld4
            r2 = r37
            r3 = r38
            android.text.StaticLayout r3 = r2.a(r3)     // Catch: java.lang.Throwable -> Ld4
        L125:
            r1.f246f = r3     // Catch: java.lang.Throwable -> Ld4
            android.os.Trace.endSection()
            int r4 = r3.getLineCount()
            r5 = r47
            int r4 = java.lang.Math.min(r4, r5)
            r1.f247g = r4
            r6 = 1
            int r7 = r4 + (-1)
            if (r4 >= r5) goto L13d
        L13b:
            r13 = 0
            goto L14e
        L13d:
            int r5 = r3.getEllipsisCount(r7)
            if (r5 > 0) goto L14d
            int r5 = r3.getLineEnd(r7)
            int r0 = r40.length()
            if (r5 == r0) goto L13b
        L14d:
            r13 = r6
        L14e:
            r1.f244d = r13
            long r8 = A0.I.f259b
            r10 = 4294967295(0xffffffff, double:2.1219957905E-314)
            r0 = 32
            if (r46 != 0) goto L1d4
            boolean r5 = r1.f252l
            if (r5 == 0) goto L16f
            r5 = r3
            android.text.BoringLayout r5 = (android.text.BoringLayout) r5
            int r12 = android.os.Build.VERSION.SDK_INT
            r13 = 33
            if (r12 < r13) goto L16d
            boolean r5 = A0.AbstractC0033e.c(r5)
            goto L186
        L16d:
            r5 = 0
            goto L186
        L16f:
            r13 = 33
            r5 = r3
            android.text.StaticLayout r5 = (android.text.StaticLayout) r5
            int r12 = android.os.Build.VERSION.SDK_INT
            if (r12 < r13) goto L17d
            boolean r12 = A0.B.a(r5)
            goto L185
        L17d:
            r5 = 28
            if (r12 < r5) goto L184
            r12 = r24
            goto L185
        L184:
            r12 = 0
        L185:
            r5 = r12
        L186:
            if (r5 == 0) goto L189
            goto L1d4
        L189:
            android.text.TextPaint r5 = r3.getPaint()
            java.lang.CharSequence r12 = r3.getText()
            r15 = 0
            int r14 = r3.getLineStart(r15)
            int r13 = r3.getLineEnd(r15)
            android.graphics.Rect r13 = A0.C.a(r5, r12, r14, r13)
            int r14 = r3.getLineAscent(r15)
            int r15 = r13.top
            if (r15 >= r14) goto L1a8
            int r14 = r14 - r15
            goto L1ac
        L1a8:
            int r14 = r3.getTopPadding()
        L1ac:
            if (r4 != r6) goto L1af
            goto L1bb
        L1af:
            int r4 = r3.getLineStart(r7)
            int r13 = r3.getLineEnd(r7)
            android.graphics.Rect r13 = A0.C.a(r5, r12, r4, r13)
        L1bb:
            int r4 = r3.getLineDescent(r7)
            int r5 = r13.bottom
            if (r5 <= r4) goto L1c5
            int r5 = r5 - r4
            goto L1c9
        L1c5:
            int r5 = r3.getBottomPadding()
        L1c9:
            if (r14 != 0) goto L1ce
            if (r5 != 0) goto L1ce
            goto L1d4
        L1ce:
            long r12 = (long) r14
            long r12 = r12 << r0
            long r4 = (long) r5
            long r4 = r4 & r10
            long r4 = r4 | r12
            goto L1d5
        L1d4:
            r4 = r8
        L1d5:
            java.lang.CharSequence r12 = r3.getText()
            boolean r12 = r12 instanceof android.text.Spanned
            if (r12 != 0) goto L1df
        L1dd:
            r3 = 0
            goto L215
        L1df:
            java.lang.CharSequence r12 = r3.getText()
            java.lang.String r14 = "null cannot be cast to non-null type android.text.Spanned"
            D1.i.c(r12, r14)
            android.text.Spanned r12 = (android.text.Spanned) r12
            java.lang.Class<C0.g> r15 = C0.g.class
            boolean r12 = A0.C.e(r12, r15)
            if (r12 != 0) goto L1fd
            java.lang.CharSequence r12 = r3.getText()
            int r12 = r12.length()
            if (r12 <= 0) goto L1fd
            goto L1dd
        L1fd:
            java.lang.CharSequence r12 = r3.getText()
            D1.i.c(r12, r14)
            android.text.Spanned r12 = (android.text.Spanned) r12
            java.lang.CharSequence r3 = r3.getText()
            int r3 = r3.length()
            r14 = 0
            java.lang.Object[] r3 = r12.getSpans(r14, r3, r15)
            C0.g[] r3 = (C0.g[]) r3
        L215:
            r1.f255o = r3
            if (r3 == 0) goto L248
            int r8 = r3.length
            r9 = 0
            r12 = 0
            r14 = 0
        L21d:
            if (r9 >= r8) goto L23c
            r15 = r3[r9]
            int r13 = r15.f446j
            if (r13 >= 0) goto L22d
            int r13 = java.lang.Math.abs(r13)
            int r12 = java.lang.Math.max(r12, r13)
        L22d:
            int r13 = r15.f447k
            if (r13 >= 0) goto L23a
            int r13 = java.lang.Math.abs(r13)
            int r13 = java.lang.Math.max(r12, r13)
            r14 = r13
        L23a:
            int r9 = r9 + r6
            goto L21d
        L23c:
            if (r12 != 0) goto L243
            if (r14 != 0) goto L243
            long r8 = A0.I.f259b
            goto L248
        L243:
            long r8 = (long) r12
            long r8 = r8 << r0
            long r12 = (long) r14
            long r12 = r12 & r10
            long r8 = r8 | r12
        L248:
            long r12 = r4 >> r0
            int r3 = (int) r12
            long r12 = r8 >> r0
            int r0 = (int) r12
            int r0 = java.lang.Math.max(r3, r0)
            r1.f248h = r0
            long r3 = r4 & r10
            int r0 = (int) r3
            long r3 = r8 & r10
            int r3 = (int) r3
            int r0 = java.lang.Math.max(r0, r3)
            r1.f249i = r0
            android.text.TextPaint r0 = r1.f241a
            C0.g[] r3 = r1.f255o
            int r4 = r1.f247g
            int r4 = r4 - r6
            android.text.Layout r5 = r1.f246f
            int r6 = r5.getLineStart(r4)
            int r5 = r5.getLineEnd(r4)
            if (r6 != r5) goto L318
            if (r3 == 0) goto L318
            int r5 = r3.length
            if (r5 != 0) goto L27a
            goto L318
        L27a:
            android.text.SpannableString r15 = new android.text.SpannableString
            java.lang.String r5 = "\u200b"
            r15.<init>(r5)
            int r5 = r3.length
            if (r5 == 0) goto L310
            r5 = 0
            r3 = r3[r5]
            int r5 = r15.length()
            if (r4 == 0) goto L293
            boolean r4 = r3.f440d
            if (r4 == 0) goto L293
            r11 = 0
            goto L295
        L293:
            boolean r11 = r3.f440d
        L295:
            C0.g r4 = new C0.g
            boolean r6 = r3.f440d
            float r8 = r3.f441e
            float r3 = r3.f437a
            r44 = r4
            r45 = r3
            r46 = r5
            r47 = r11
            r48 = r6
            r49 = r8
            r44.<init>(r45, r46, r47, r48, r49)
            int r3 = r15.length()
            r5 = 0
            r6 = 33
            r15.setSpan(r4, r5, r3, r6)
            int r17 = r15.length()
            android.text.Layout$Alignment r21 = A0.r.f273a
            A0.E r3 = new A0.E
            r14 = r3
            boolean r4 = r1.f242b
            r28 = r4
            boolean r4 = r1.f243c
            r29 = r4
            r32 = 0
            r33 = 0
            r16 = 0
            r19 = 2147483647(0x7fffffff, float:NaN)
            r22 = 2147483647(0x7fffffff, float:NaN)
            r23 = 0
            r24 = 2147483647(0x7fffffff, float:NaN)
            r25 = 1065353216(0x3f800000, float:1.0)
            r26 = 0
            r27 = 0
            r30 = 0
            r31 = 0
            r34 = 0
            r35 = 0
            r4 = r5
            r18 = r0
            r20 = r36
            r14.<init>(r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28, r29, r30, r31, r32, r33, r34, r35)
            android.text.StaticLayout r0 = r2.a(r3)
            android.graphics.Paint$FontMetricsInt r13 = new android.graphics.Paint$FontMetricsInt
            r13.<init>()
            int r2 = r0.getLineAscent(r4)
            r13.ascent = r2
            int r2 = r0.getLineDescent(r4)
            r13.descent = r2
            int r2 = r0.getLineTop(r4)
            r13.top = r2
            int r0 = r0.getLineBottom(r4)
            r13.bottom = r0
            goto L31a
        L310:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r2 = "Array is empty."
            r0.<init>(r2)
            throw r0
        L318:
            r4 = 0
            r13 = 0
        L31a:
            if (r13 == 0) goto L32b
            int r0 = r13.bottom
            float r2 = r1.e(r7)
            float r3 = r1.g(r7)
            float r2 = r2 - r3
            int r2 = (int) r2
            int r11 = r0 - r2
            goto L32c
        L32b:
            r11 = r4
        L32c:
            r1.f254n = r11
            r1.f253m = r13
            android.text.Layout r0 = r1.f246f
            android.text.TextPaint r2 = r0.getPaint()
            float r0 = F1.a.K(r0, r7, r2)
            r1.f250j = r0
            android.text.Layout r0 = r1.f246f
            android.text.TextPaint r2 = r0.getPaint()
            float r0 = F1.a.L(r0, r7, r2)
            r1.f251k = r0
            return
        L349:
            android.os.Trace.endSection()
            throw r0
    }

    public final int a() {
            r2 = this;
            boolean r0 = r2.f244d
            android.text.Layout r1 = r2.f246f
            if (r0 == 0) goto Lf
            int r0 = r2.f247g
            int r0 = r0 + (-1)
            int r0 = r1.getLineBottom(r0)
            goto L13
        Lf:
            int r0 = r1.getHeight()
        L13:
            int r1 = r2.f248h
            int r0 = r0 + r1
            int r1 = r2.f249i
            int r0 = r0 + r1
            int r1 = r2.f254n
            int r0 = r0 + r1
            return r0
    }

    public final float b(int r2) {
            r1 = this;
            int r0 = r1.f247g
            int r0 = r0 + (-1)
            if (r2 != r0) goto Lc
            float r2 = r1.f250j
            float r0 = r1.f251k
            float r2 = r2 + r0
            goto Ld
        Lc:
            r2 = 0
        Ld:
            return r2
    }

    public final A0.t c() {
            r2 = this;
            A0.t r0 = r2.f257q
            if (r0 != 0) goto Ld
            A0.t r0 = new A0.t
            android.text.Layout r1 = r2.f246f
            r0.<init>(r1)
            r2.f257q = r0
        Ld:
            return r0
    }

    public final float d(int r3) {
            r2 = this;
            int r0 = r2.f248h
            float r0 = (float) r0
            int r1 = r2.f247g
            int r1 = r1 + (-1)
            if (r3 != r1) goto L16
            android.graphics.Paint$FontMetricsInt r1 = r2.f253m
            if (r1 == 0) goto L16
            float r3 = r2.g(r3)
            int r1 = r1.ascent
            float r1 = (float) r1
            float r3 = r3 - r1
            goto L1d
        L16:
            android.text.Layout r1 = r2.f246f
            int r3 = r1.getLineBaseline(r3)
            float r3 = (float) r3
        L1d:
            float r0 = r0 + r3
            return r0
    }

    public final float e(int r4) {
            r3 = this;
            int r0 = r3.f247g
            int r1 = r0 + (-1)
            android.text.Layout r2 = r3.f246f
            if (r4 != r1) goto L18
            android.graphics.Paint$FontMetricsInt r1 = r3.f253m
            if (r1 == 0) goto L18
            int r4 = r4 + (-1)
            int r4 = r2.getLineBottom(r4)
            float r4 = (float) r4
            int r0 = r1.bottom
            float r0 = (float) r0
            float r4 = r4 + r0
            return r4
        L18:
            int r1 = r3.f248h
            float r1 = (float) r1
            int r2 = r2.getLineBottom(r4)
            float r2 = (float) r2
            float r1 = r1 + r2
            int r0 = r0 + (-1)
            if (r4 != r0) goto L28
            int r4 = r3.f249i
            goto L29
        L28:
            r4 = 0
        L29:
            float r4 = (float) r4
            float r1 = r1 + r4
            return r1
    }

    public final int f(int r3) {
            r2 = this;
            android.text.Layout r0 = r2.f246f
            int r1 = r0.getEllipsisStart(r3)
            if (r1 != 0) goto Ld
            int r3 = r0.getLineEnd(r3)
            goto L15
        Ld:
            java.lang.CharSequence r3 = r0.getText()
            int r3 = r3.length()
        L15:
            return r3
    }

    public final float g(int r2) {
            r1 = this;
            android.text.Layout r0 = r1.f246f
            int r0 = r0.getLineTop(r2)
            float r0 = (float) r0
            if (r2 != 0) goto Lb
            r2 = 0
            goto Ld
        Lb:
            int r2 = r1.f248h
        Ld:
            float r2 = (float) r2
            float r0 = r0 + r2
            return r0
    }

    public final float h(int r3, boolean r4) {
            r2 = this;
            A0.t r0 = r2.c()
            r1 = 1
            float r4 = r0.f(r3, r1, r4)
            android.text.Layout r0 = r2.f246f
            int r3 = r0.getLineForOffset(r3)
            float r3 = r2.b(r3)
            float r3 = r3 + r4
            return r3
    }

    public final float i(int r3, boolean r4) {
            r2 = this;
            A0.t r0 = r2.c()
            r1 = 0
            float r4 = r0.f(r3, r1, r4)
            android.text.Layout r0 = r2.f246f
            int r3 = r0.getLineForOffset(r3)
            float r3 = r2.b(r3)
            float r3 = r3 + r4
            return r3
    }

    public final B0.f j() {
            r4 = this;
            B0.f r0 = r4.f245e
            if (r0 == 0) goto L5
            return r0
        L5:
            B0.f r0 = new B0.f
            android.text.Layout r1 = r4.f246f
            java.lang.CharSequence r2 = r1.getText()
            java.lang.CharSequence r1 = r1.getText()
            int r1 = r1.length()
            android.text.TextPaint r3 = r4.f241a
            java.util.Locale r3 = r3.getTextLocale()
            r0.<init>(r2, r1, r3)
            r4.f245e = r0
            return r0
    }
}
