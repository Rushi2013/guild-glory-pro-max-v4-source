package z0;
/* renamed from: z0.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C1006a {

    /* renamed from: a  reason: collision with root package name */
    public final H0.d f8114a;

    /* renamed from: b  reason: collision with root package name */
    public final int f8115b;

    /* renamed from: c  reason: collision with root package name */
    public final long f8116c;

    /* renamed from: d  reason: collision with root package name */
    public final A0.H f8117d;

    /* renamed from: e  reason: collision with root package name */
    public final java.lang.CharSequence f8118e;

    /* renamed from: f  reason: collision with root package name */
    public final java.lang.Object f8119f;

    public C1006a(H0.d r24, int r25, boolean r26, long r27) {
            r23 = this;
            r10 = r23
            r0 = r24
            r11 = r25
            r23.<init>()
            r10.f8114a = r0
            r10.f8115b = r11
            r12 = r27
            r10.f8116c = r12
            int r1 = L0.a.i(r27)
            if (r1 != 0) goto L306
            int r1 = L0.a.j(r27)
            if (r1 != 0) goto L306
            r14 = 1
            if (r11 < r14) goto L2fe
            r15 = 0
            z0.G r9 = r0.f1718b
            java.lang.CharSequence r0 = r0.f1724h
            r1 = 5
            r2 = 4
            if (r26 == 0) goto L85
            z0.z r3 = r9.f8109a
            long r3 = r3.f8260h
            long r5 = F1.a.O(r15)
            boolean r3 = L0.m.a(r3, r5)
            if (r3 != 0) goto L85
            z0.z r3 = r9.f8109a
            long r3 = r3.f8260h
            long r5 = L0.m.f1922c
            boolean r3 = L0.m.a(r3, r5)
            if (r3 != 0) goto L85
            z0.r r3 = r9.f8110b
            int r4 = r3.f8173a
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            boolean r4 = K0.g.a(r4, r5)
            if (r4 != 0) goto L85
            int r3 = r3.f8173a
            boolean r4 = K0.g.a(r3, r1)
            if (r4 != 0) goto L85
            boolean r3 = K0.g.a(r3, r2)
            if (r3 != 0) goto L85
            int r3 = r0.length()
            if (r3 != 0) goto L64
            goto L85
        L64:
            boolean r3 = r0 instanceof android.text.Spannable
            if (r3 == 0) goto L6b
            android.text.Spannable r0 = (android.text.Spannable) r0
            goto L71
        L6b:
            android.text.SpannableString r3 = new android.text.SpannableString
            r3.<init>(r0)
            r0 = r3
        L71:
            C0.c r3 = new C0.c
            r3.<init>()
            int r4 = r0.length()
            int r4 = r4 - r14
            int r5 = r0.length()
            int r5 = r5 - r14
            r6 = 33
            r0.setSpan(r3, r4, r5, r6)
        L85:
            r10.f8118e = r0
            z0.r r0 = r9.f8110b
            int r0 = r0.f8173a
            boolean r3 = K0.g.a(r0, r14)
            r4 = 3
            r5 = 2
            if (r3 == 0) goto L95
            r0 = r4
            goto Lb5
        L95:
            boolean r3 = K0.g.a(r0, r5)
            if (r3 == 0) goto L9d
            r0 = r2
            goto Lb5
        L9d:
            boolean r3 = K0.g.a(r0, r4)
            if (r3 == 0) goto La5
            r0 = r5
            goto Lb5
        La5:
            boolean r1 = K0.g.a(r0, r1)
            if (r1 == 0) goto Lad
        Lab:
            r0 = r15
            goto Lb5
        Lad:
            r1 = 6
            boolean r0 = K0.g.a(r0, r1)
            if (r0 == 0) goto Lab
            r0 = r14
        Lb5:
            z0.r r1 = r9.f8110b
            int r3 = r1.f8173a
            boolean r16 = K0.g.a(r3, r2)
            int r3 = r1.f8180h
            boolean r3 = F1.a.F(r3, r5)
            if (r3 == 0) goto Ld1
            int r3 = android.os.Build.VERSION.SDK_INT
            r6 = 32
            if (r3 > r6) goto Lce
            r17 = r5
            goto Ld3
        Lce:
            r17 = r2
            goto Ld3
        Ld1:
            r17 = r15
        Ld3:
            int r1 = r1.f8179g
            r3 = r1 & 255(0xff, float:3.57E-43)
            boolean r6 = a.AbstractC0220a.y(r3, r14)
            if (r6 == 0) goto Le0
        Ldd:
            r18 = r15
            goto Lf1
        Le0:
            boolean r6 = a.AbstractC0220a.y(r3, r5)
            if (r6 == 0) goto Le9
            r18 = r14
            goto Lf1
        Le9:
            boolean r3 = a.AbstractC0220a.y(r3, r4)
            if (r3 == 0) goto Ldd
            r18 = r5
        Lf1:
            int r3 = r1 >> 8
            r3 = r3 & 255(0xff, float:3.57E-43)
            boolean r6 = i0.c.o(r3, r14)
            if (r6 == 0) goto Lfe
        Lfb:
            r19 = r15
            goto L118
        Lfe:
            boolean r6 = i0.c.o(r3, r5)
            if (r6 == 0) goto L107
            r19 = r14
            goto L118
        L107:
            boolean r6 = i0.c.o(r3, r4)
            if (r6 == 0) goto L110
            r19 = r5
            goto L118
        L110:
            boolean r2 = i0.c.o(r3, r2)
            if (r2 == 0) goto Lfb
            r19 = r4
        L118:
            int r1 = r1 >> 16
            r1 = r1 & 255(0xff, float:3.57E-43)
            if (r1 != r14) goto L121
        L11e:
            r20 = r15
            goto L125
        L121:
            if (r1 != r5) goto L11e
            r20 = r14
        L125:
            r21 = 0
            if (r26 == 0) goto L12e
            android.text.TextUtils$TruncateAt r1 = android.text.TextUtils.TruncateAt.END
            r22 = r1
            goto L130
        L12e:
            r22 = r21
        L130:
            r1 = r23
            r2 = r0
            r3 = r16
            r4 = r22
            r5 = r25
            r6 = r17
            r7 = r18
            r8 = r19
            r15 = r9
            r9 = r20
            A0.H r1 = r1.a(r2, r3, r4, r5, r6, r7, r8, r9)
            if (r26 == 0) goto L18c
            int r2 = r1.a()
            int r3 = L0.a.g(r27)
            if (r2 <= r3) goto L18c
            if (r11 <= r14) goto L18c
            int r2 = L0.a.g(r27)
            r3 = 0
        L159:
            int r4 = r1.f247g
            if (r3 >= r4) goto L16a
            float r4 = r1.e(r3)
            float r5 = (float) r2
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 <= 0) goto L167
            goto L16b
        L167:
            int r3 = r3 + 1
            goto L159
        L16a:
            r3 = r4
        L16b:
            if (r3 < 0) goto L189
            int r2 = r10.f8115b
            if (r3 == r2) goto L189
            if (r3 >= r14) goto L175
            r5 = r14
            goto L176
        L175:
            r5 = r3
        L176:
            r1 = r23
            r2 = r0
            r3 = r16
            r4 = r22
            r6 = r17
            r7 = r18
            r8 = r19
            r9 = r20
            A0.H r1 = r1.a(r2, r3, r4, r5, r6, r7, r8, r9)
        L189:
            r10.f8117d = r1
            goto L18e
        L18c:
            r10.f8117d = r1
        L18e:
            H0.d r0 = r10.f8114a
            z0.z r1 = r15.f8109a
            K0.k r2 = r1.f8253a
            Z.J r2 = r2.c()
            float r3 = r23.d()
            float r4 = r23.b()
            long r3 = Y.d.E(r3, r4)
            K0.k r1 = r1.f8253a
            float r1 = r1.a()
            H0.f r0 = r0.f1723g
            r0.c(r2, r3, r1)
            A0.H r0 = r10.f8117d
            android.text.Layout r1 = r0.f246f
            java.lang.CharSequence r1 = r1.getText()
            boolean r1 = r1 instanceof android.text.Spanned
            if (r1 != 0) goto L1be
        L1bb:
            r0 = r21
            goto L1f4
        L1be:
            android.text.Layout r0 = r0.f246f
            java.lang.CharSequence r1 = r0.getText()
            java.lang.String r2 = "null cannot be cast to non-null type android.text.Spanned"
            D1.i.c(r1, r2)
            android.text.Spanned r1 = (android.text.Spanned) r1
            int r3 = r1.length()
            r4 = -1
            java.lang.Class<J0.b> r5 = J0.b.class
            int r3 = r1.nextSpanTransition(r4, r3, r5)
            int r1 = r1.length()
            if (r3 == r1) goto L1bb
            java.lang.CharSequence r1 = r0.getText()
            D1.i.c(r1, r2)
            android.text.Spanned r1 = (android.text.Spanned) r1
            java.lang.CharSequence r0 = r0.getText()
            int r0 = r0.length()
            r2 = 0
            java.lang.Object[] r0 = r1.getSpans(r2, r0, r5)
            J0.b[] r0 = (J0.b[]) r0
        L1f4:
            if (r0 == 0) goto L227
            r1 = 0
        L1f7:
            int r2 = r0.length
            if (r1 >= r2) goto L1fc
            r2 = r14
            goto L1fd
        L1fc:
            r2 = 0
        L1fd:
            if (r2 == 0) goto L227
            int r2 = r1 + 1
            r1 = r0[r1]     // Catch: java.lang.ArrayIndexOutOfBoundsException -> L21b
            float r3 = r23.d()
            float r4 = r23.b()
            long r3 = Y.d.E(r3, r4)
            G.j0 r1 = r1.f1784c
            Y.i r5 = new Y.i
            r5.<init>(r3)
            r1.setValue(r5)
            r1 = r2
            goto L1f7
        L21b:
            r0 = move-exception
            r1 = r0
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.String r1 = r1.getMessage()
            r0.<init>(r1)
            throw r0
        L227:
            java.lang.CharSequence r0 = r10.f8118e
            boolean r1 = r0 instanceof android.text.Spanned
            if (r1 != 0) goto L231
            s1.t r0 = s1.t.f7169d
            goto L2fb
        L231:
            r1 = r0
            android.text.Spanned r1 = (android.text.Spanned) r1
            int r0 = r0.length()
            java.lang.Class<C0.h> r2 = C0.h.class
            r3 = 0
            java.lang.Object[] r0 = r1.getSpans(r3, r0, r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            int r3 = r0.length
            r2.<init>(r3)
            int r3 = r0.length
            r4 = 0
        L247:
            if (r4 >= r3) goto L2fa
            r5 = r0[r4]
            C0.h r5 = (C0.h) r5
            int r6 = r1.getSpanStart(r5)
            int r7 = r1.getSpanEnd(r5)
            A0.H r8 = r10.f8117d
            android.text.Layout r8 = r8.f246f
            int r8 = r8.getLineForOffset(r6)
            int r9 = r10.f8115b
            if (r8 < r9) goto L263
            r9 = r14
            goto L264
        L263:
            r9 = 0
        L264:
            A0.H r11 = r10.f8117d
            android.text.Layout r11 = r11.f246f
            int r11 = r11.getEllipsisCount(r8)
            if (r11 <= 0) goto L27a
            A0.H r11 = r10.f8117d
            android.text.Layout r11 = r11.f246f
            int r11 = r11.getEllipsisStart(r8)
            if (r7 <= r11) goto L27a
            r11 = r14
            goto L27b
        L27a:
            r11 = 0
        L27b:
            A0.H r12 = r10.f8117d
            int r12 = r12.f(r8)
            if (r7 <= r12) goto L285
            r7 = r14
            goto L286
        L285:
            r7 = 0
        L286:
            if (r11 != 0) goto L28c
            if (r7 != 0) goto L28c
            if (r9 == 0) goto L28e
        L28c:
            r11 = 0
            goto L2f1
        L28e:
            A0.H r7 = r10.f8117d
            android.text.Layout r7 = r7.f246f
            boolean r7 = r7.isRtlCharAt(r6)
            if (r7 == 0) goto L29b
            K0.f r7 = K0.f.f1827e
            goto L29d
        L29b:
            K0.f r7 = K0.f.f1826d
        L29d:
            int r7 = r7.ordinal()
            java.lang.String r9 = "PlaceholderSpan is not laid out yet."
            if (r7 == 0) goto L2c4
            if (r7 != r14) goto L2be
            A0.H r7 = r10.f8117d
            r11 = 0
            float r6 = r7.h(r6, r11)
            boolean r7 = r5.f451d
            if (r7 == 0) goto L2b8
            int r7 = r5.f449b
            float r7 = (float) r7
            float r6 = r6 - r7
            r11 = 0
            goto L2cb
        L2b8:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r9)
            throw r0
        L2be:
            M1.o r0 = new M1.o
            r0.<init>()
            throw r0
        L2c4:
            A0.H r7 = r10.f8117d
            r11 = 0
            float r6 = r7.h(r6, r11)
        L2cb:
            boolean r7 = r5.f451d
            if (r7 == 0) goto L2eb
            int r7 = r5.f449b
            float r7 = (float) r7
            float r7 = r7 + r6
            A0.H r9 = r10.f8117d
            float r8 = r9.d(r8)
            int r9 = r5.b()
            float r9 = (float) r9
            float r8 = r8 - r9
            int r5 = r5.b()
            float r5 = (float) r5
            float r5 = r5 + r8
            Y.e r9 = new Y.e
            r9.<init>(r6, r8, r7, r5)
            goto L2f3
        L2eb:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r9)
            throw r0
        L2f1:
            r9 = r21
        L2f3:
            r2.add(r9)
            int r4 = r4 + 1
            goto L247
        L2fa:
            r0 = r2
        L2fb:
            r10.f8119f = r0
            return
        L2fe:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "maxLines should be greater than 0"
            r0.<init>(r1)
            throw r0
        L306:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Setting Constraints.minWidth and Constraints.minHeight is not supported, these should be the default zero values instead."
            r0.<init>(r1)
            throw r0
    }

    public final A0.H a(int r18, int r19, android.text.TextUtils.TruncateAt r20, int r21, int r22, int r23, int r24, int r25) {
            r17 = this;
            r0 = r17
            float r3 = r17.d()
            H0.d r1 = r0.f8114a
            H0.a r2 = H0.b.f1714a
            z0.G r2 = r1.f1718b
            z0.u r2 = r2.f8111c
            A0.H r16 = new A0.H
            java.lang.CharSequence r2 = r0.f8118e
            H0.f r4 = r1.f1723g
            int r7 = r1.f1728l
            r8 = 0
            A0.u r15 = r1.f1725i
            r1 = r16
            r5 = r18
            r6 = r20
            r9 = r21
            r10 = r23
            r11 = r24
            r12 = r25
            r13 = r22
            r14 = r19
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            return r16
    }

    public final float b() {
            r1 = this;
            A0.H r0 = r1.f8117d
            int r0 = r0.a()
            float r0 = (float) r0
            return r0
    }

    public final long c(Y.e r22, int r23, A.C0021s r24) {
            r21 = this;
            r0 = r23
            android.graphics.RectF r8 = Z.J.A(r22)
            r9 = 0
            r10 = 1
            if (r0 != 0) goto Lc
            r1 = r10
            goto Ld
        Lc:
            r1 = r9
        Ld:
            if (r1 == 0) goto L11
        Lf:
            r0 = r9
            goto L14
        L11:
            if (r0 != r10) goto Lf
            r0 = r10
        L14:
            D.z r11 = new D.z
            r1 = 13
            r2 = r24
            r11.<init>(r1, r2)
            int r1 = android.os.Build.VERSION.SDK_INT
            r2 = 34
            r12 = r21
            A0.H r13 = r12.f8117d
            if (r1 < r2) goto L33
            r13.getClass()
            A0.c r1 = A0.C0031c.f261a
            int[] r0 = r1.a(r13, r8, r0, r11)
            r1 = r10
            goto L10e
        L33:
            A0.t r14 = r13.c()
            android.text.Layout r15 = r13.f246f
            if (r0 != r10) goto L4b
            y.s r0 = new y.s
            java.lang.CharSequence r1 = r15.getText()
            B0.f r2 = r13.j()
            r3 = 1
            r0.<init>(r1, r3, r2)
        L49:
            r7 = r0
            goto L62
        L4b:
            java.lang.CharSequence r0 = r15.getText()
            r2 = 29
            if (r1 < r2) goto L5c
            B0.c r1 = new B0.c
            android.text.TextPaint r2 = r13.f241a
            r1.<init>(r0, r2)
        L5a:
            r0 = r1
            goto L49
        L5c:
            B0.d r1 = new B0.d
            r1.<init>(r0)
            goto L5a
        L62:
            float r0 = r8.top
            int r0 = (int) r0
            int r0 = r15.getLineForVertical(r0)
            float r1 = r8.top
            float r2 = r13.e(r0)
            int r1 = (r1 > r2 ? 1 : (r1 == r2 ? 0 : -1))
            r16 = 0
            if (r1 <= 0) goto L80
            int r0 = r0 + 1
            int r1 = r13.f247g
            if (r0 < r1) goto L80
        L7b:
            r1 = r10
            r0 = r16
            goto L10e
        L80:
            r17 = r0
            float r0 = r8.bottom
            int r0 = (int) r0
            int r6 = r15.getLineForVertical(r0)
            if (r6 != 0) goto L96
            float r0 = r8.bottom
            float r1 = r13.g(r9)
            int r0 = (r0 > r1 ? 1 : (r0 == r1 ? 0 : -1))
            if (r0 >= 0) goto L96
            goto L7b
        L96:
            r18 = 1
            r0 = r13
            r1 = r15
            r2 = r14
            r3 = r17
            r4 = r8
            r5 = r7
            r9 = r6
            r6 = r11
            r23 = r7
            r7 = r18
            int r0 = A0.C.d(r0, r1, r2, r3, r4, r5, r6, r7)
            r7 = r0
        Laa:
            r6 = r17
            r5 = -1
            if (r7 != r5) goto Lc2
            if (r6 >= r9) goto Lc2
            int r17 = r6 + 1
            r7 = 1
            r0 = r13
            r1 = r15
            r2 = r14
            r3 = r17
            r4 = r8
            r5 = r23
            r6 = r11
            int r7 = A0.C.d(r0, r1, r2, r3, r4, r5, r6, r7)
            goto Laa
        Lc2:
            if (r7 != r5) goto Lc5
            goto L7b
        Lc5:
            r17 = 0
            r0 = r13
            r1 = r15
            r2 = r14
            r3 = r9
            r4 = r8
            r10 = r5
            r5 = r23
            r19 = r6
            r6 = r11
            r20 = r7
            r7 = r17
            int r0 = A0.C.d(r0, r1, r2, r3, r4, r5, r6, r7)
            r6 = r9
        Ldb:
            if (r0 != r10) goto Lf6
            r9 = r19
            if (r9 >= r6) goto Lf6
            int r17 = r6 + (-1)
            r7 = 0
            r0 = r13
            r1 = r15
            r2 = r14
            r3 = r17
            r4 = r8
            r5 = r23
            r6 = r11
            int r0 = A0.C.d(r0, r1, r2, r3, r4, r5, r6, r7)
            r19 = r9
            r6 = r17
            goto Ldb
        Lf6:
            if (r0 != r10) goto Lfc
            r0 = r16
            r1 = 1
            goto L10e
        Lfc:
            r1 = 1
            int r7 = r20 + 1
            r2 = r23
            int r3 = r2.g(r7)
            int r0 = r0 - r1
            int r0 = r2.j(r0)
            int[] r0 = new int[]{r3, r0}
        L10e:
            if (r0 != 0) goto L113
            long r0 = z0.C1002F.f8105b
            return r0
        L113:
            r2 = 0
            r2 = r0[r2]
            r0 = r0[r1]
            long r0 = Y.f.e(r2, r0)
            return r0
    }

    public final float d() {
            r2 = this;
            long r0 = r2.f8116c
            int r0 = L0.a.h(r0)
            float r0 = (float) r0
            return r0
    }

    public final void e(Z.InterfaceC0215p r6) {
            r5 = this;
            android.graphics.Canvas r6 = Z.AbstractC0203d.a(r6)
            A0.H r0 = r5.f8117d
            boolean r1 = r0.f244d
            r2 = 0
            if (r1 == 0) goto L19
            r6.save()
            float r1 = r5.d()
            float r3 = r5.b()
            r6.clipRect(r2, r2, r1, r3)
        L19:
            android.graphics.Rect r1 = r0.f256p
            boolean r1 = r6.getClipBounds(r1)
            if (r1 != 0) goto L22
            goto L3c
        L22:
            int r1 = r0.f248h
            if (r1 == 0) goto L2a
            float r3 = (float) r1
            r6.translate(r2, r3)
        L2a:
            A0.G r3 = A0.I.f258a
            r3.f240a = r6
            android.text.Layout r4 = r0.f246f
            r4.draw(r3)
            if (r1 == 0) goto L3c
            r3 = -1
            float r3 = (float) r3
            float r1 = (float) r1
            float r3 = r3 * r1
            r6.translate(r2, r3)
        L3c:
            boolean r0 = r0.f244d
            if (r0 == 0) goto L43
            r6.restore()
        L43:
            return
    }

    public final void f(Z.InterfaceC0215p r4, long r5, Z.N r7, K0.h r8, b0.AbstractC0274c r9, int r10) {
            r3 = this;
            H0.d r0 = r3.f8114a
            H0.f r1 = r0.f1723g
            int r2 = r1.f1734c
            r1.d(r5)
            r1.f(r7)
            r1.g(r8)
            r1.e(r9)
            r1.b(r10)
            r3.e(r4)
            H0.f r4 = r0.f1723g
            r4.b(r2)
            return
    }

    public final void g(Z.InterfaceC0215p r5, Z.J r6, float r7, Z.N r8, K0.h r9, b0.AbstractC0274c r10, int r11) {
            r4 = this;
            H0.d r0 = r4.f8114a
            H0.f r0 = r0.f1723g
            int r1 = r0.f1734c
            float r2 = r4.d()
            float r3 = r4.b()
            long r2 = Y.d.E(r2, r3)
            r0.c(r6, r2, r7)
            r0.f(r8)
            r0.g(r9)
            r0.e(r10)
            r0.b(r11)
            r4.e(r5)
            r0.b(r1)
            return
    }
}
