package A0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class C {

    /* renamed from: a  reason: collision with root package name */
    public static final A0.x f216a = null;

    static {
            A0.x r0 = new A0.x
            r0.<init>()
            A0.C.f216a = r0
            return
    }

    public static final android.graphics.Rect a(android.text.TextPaint r16, java.lang.CharSequence r17, int r18, int r19) {
            r0 = r16
            r1 = r17
            r2 = r18
            r3 = r19
            boolean r4 = r1 instanceof android.text.Spanned
            if (r4 == 0) goto L7e
            r4 = r1
            android.text.Spanned r4 = (android.text.Spanned) r4
            int r6 = r2 + (-1)
            java.lang.Class<android.text.style.MetricAffectingSpan> r7 = android.text.style.MetricAffectingSpan.class
            int r6 = r4.nextSpanTransition(r6, r3, r7)
            if (r6 == r3) goto L7e
            android.graphics.Rect r6 = new android.graphics.Rect
            r6.<init>()
            android.graphics.Rect r8 = new android.graphics.Rect
            r8.<init>()
            android.text.TextPaint r9 = new android.text.TextPaint
            r9.<init>()
        L28:
            if (r2 >= r3) goto L7d
            int r10 = r4.nextSpanTransition(r2, r3, r7)
            java.lang.Object[] r11 = r4.getSpans(r2, r10, r7)
            android.text.style.MetricAffectingSpan[] r11 = (android.text.style.MetricAffectingSpan[]) r11
            r9.set(r0)
            int r12 = r11.length
            r13 = 0
        L39:
            if (r13 >= r12) goto L4d
            r14 = r11[r13]
            int r15 = r4.getSpanStart(r14)
            int r5 = r4.getSpanEnd(r14)
            if (r15 == r5) goto L4a
            r14.updateMeasureState(r9)
        L4a:
            int r13 = r13 + 1
            goto L39
        L4d:
            int r5 = android.os.Build.VERSION.SDK_INT
            r11 = 29
            if (r5 < r11) goto L57
            A0.w.a(r9, r1, r2, r10, r8)
            goto L5e
        L57:
            java.lang.String r5 = r17.toString()
            r9.getTextBounds(r5, r2, r10, r8)
        L5e:
            int r2 = r6.right
            int r5 = r8.width()
            int r5 = r5 + r2
            r6.right = r5
            int r2 = r6.top
            int r5 = r8.top
            int r2 = java.lang.Math.min(r2, r5)
            r6.top = r2
            int r2 = r6.bottom
            int r5 = r8.bottom
            int r2 = java.lang.Math.max(r2, r5)
            r6.bottom = r2
            r2 = r10
            goto L28
        L7d:
            return r6
        L7e:
            android.graphics.Rect r4 = new android.graphics.Rect
            r4.<init>()
            int r5 = android.os.Build.VERSION.SDK_INT
            r6 = 29
            if (r5 < r6) goto L8d
            A0.w.a(r0, r1, r2, r3, r4)
            goto L94
        L8d:
            java.lang.String r1 = r17.toString()
            r0.getTextBounds(r1, r2, r3, r4)
        L94:
            return r4
    }

    public static final float b(int r0, int r1, float[] r2) {
            int r0 = r0 - r1
            int r0 = r0 * 2
            int r0 = r0 + 1
            r0 = r2[r0]
            return r0
    }

    public static final int c(android.text.Layout r2, int r3, boolean r4) {
            if (r3 > 0) goto L4
            r2 = 0
            return r2
        L4:
            java.lang.CharSequence r0 = r2.getText()
            int r0 = r0.length()
            if (r3 < r0) goto L15
            int r2 = r2.getLineCount()
            int r2 = r2 + (-1)
            return r2
        L15:
            int r0 = r2.getLineForOffset(r3)
            int r1 = r2.getLineStart(r0)
            int r2 = r2.getLineEnd(r0)
            if (r1 == r3) goto L26
            if (r2 == r3) goto L26
            return r0
        L26:
            if (r1 != r3) goto L2d
            if (r4 == 0) goto L32
            int r0 = r0 + (-1)
            goto L32
        L2d:
            if (r4 == 0) goto L30
            goto L32
        L30:
            int r0 = r0 + 1
        L32:
            return r0
    }

    public static final int d(A0.H r19, android.text.Layout r20, A0.t r21, int r22, android.graphics.RectF r23, B0.e r24, D.C0075z r25, boolean r26) {
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = r23
            r5 = r24
            r6 = r25
            int r7 = r1.getLineTop(r3)
            int r8 = r1.getLineBottom(r3)
            int r9 = r1.getLineStart(r3)
            int r1 = r1.getLineEnd(r3)
            r10 = -1
            if (r9 != r1) goto L22
            return r10
        L22:
            int r1 = r1 - r9
            int r1 = r1 * 2
            float[] r11 = new float[r1]
            android.text.Layout r12 = r0.f246f
            int r13 = r12.getLineStart(r3)
            int r14 = r0.f(r3)
            int r15 = r14 - r13
            int r15 = r15 * 2
            if (r1 < r15) goto L2d0
            A0.q r1 = new A0.q
            r1.<init>(r0)
            int r0 = r12.getParagraphDirection(r3)
            r15 = 1
            r10 = 0
            if (r0 != r15) goto L46
            r0 = r15
            goto L47
        L46:
            r0 = r10
        L47:
            r16 = r10
        L49:
            if (r13 >= r14) goto La0
            boolean r17 = r12.isRtlCharAt(r13)
            if (r0 == 0) goto L60
            if (r17 != 0) goto L60
            float r17 = r1.a(r13, r10, r10, r15)
            int r10 = r13 + 1
            float r10 = r1.a(r10, r15, r15, r15)
            r18 = r0
            goto L92
        L60:
            if (r0 == 0) goto L76
            if (r17 == 0) goto L76
            r10 = 0
            float r17 = r1.a(r13, r10, r10, r10)
            r18 = r0
            int r0 = r13 + 1
            float r0 = r1.a(r0, r15, r15, r10)
            r10 = r17
            r17 = r0
            goto L92
        L76:
            r18 = r0
            r10 = 0
            if (r17 == 0) goto L87
            float r0 = r1.a(r13, r10, r10, r15)
            int r10 = r13 + 1
            float r17 = r1.a(r10, r15, r15, r15)
            r10 = r0
            goto L92
        L87:
            r0 = r10
            float r17 = r1.a(r13, r0, r0, r0)
            int r10 = r13 + 1
            float r10 = r1.a(r10, r15, r15, r0)
        L92:
            r11[r16] = r17
            int r0 = r16 + 1
            r11[r0] = r10
            int r16 = r16 + 2
            int r13 = r13 + 1
            r0 = r18
            r10 = 0
            goto L49
        La0:
            java.lang.Object r0 = r2.f278b
            android.text.Layout r0 = (android.text.Layout) r0
            int r1 = r0.getLineStart(r3)
            int r3 = r0.getLineEnd(r3)
            r10 = 0
            int r12 = r2.g(r1, r10)
            int r10 = r2.h(r12)
            int r13 = r1 - r10
            int r10 = r3 - r10
            java.text.Bidi r2 = r2.d(r12)
            if (r2 == 0) goto Lf2
            java.text.Bidi r2 = r2.createLineBidi(r13, r10)
            if (r2 != 0) goto Lc6
            goto Lf2
        Lc6:
            int r0 = r2.getRunCount()
            A0.s[] r3 = new A0.s[r0]
            r10 = 0
        Lcd:
            if (r10 >= r0) goto Lff
            A0.s r12 = new A0.s
            int r13 = r2.getRunStart(r10)
            int r13 = r13 + r1
            int r14 = r2.getRunLimit(r10)
            int r14 = r14 + r1
            int r16 = r2.getRunLevel(r10)
            r21 = r0
            int r0 = r16 % 2
            if (r0 != r15) goto Le7
            r0 = r15
            goto Le8
        Le7:
            r0 = 0
        Le8:
            r12.<init>(r13, r14, r0)
            r3[r10] = r12
            int r10 = r10 + 1
            r0 = r21
            goto Lcd
        Lf2:
            A0.s r2 = new A0.s
            boolean r0 = r0.isRtlCharAt(r1)
            r2.<init>(r1, r3, r0)
            A0.s[] r3 = new A0.s[]{r2}
        Lff:
            if (r26 == 0) goto L10a
            I1.d r0 = new I1.d
            int r1 = r3.length
            int r1 = r1 - r15
            r2 = 0
            r0.<init>(r2, r1, r15)
            goto L114
        L10a:
            r2 = 0
            int r0 = r3.length
            int r0 = r0 - r15
            I1.b r1 = new I1.b
            r10 = -1
            r1.<init>(r0, r2, r10)
            r0 = r1
        L114:
            int r1 = r0.f1770d
            int r2 = r0.f1771e
            int r0 = r0.f1772f
            if (r0 <= 0) goto L11e
            if (r1 <= r2) goto L122
        L11e:
            if (r0 >= 0) goto L2ce
            if (r2 > r1) goto L2ce
        L122:
            r10 = r3[r1]
            boolean r12 = r10.f276c
            int r13 = r10.f274a
            int r14 = r10.f275b
            if (r12 == 0) goto L135
            int r16 = r14 + (-1)
            int r16 = r16 - r9
            int r16 = r16 * 2
            r16 = r11[r16]
            goto L13b
        L135:
            int r16 = r13 - r9
            int r16 = r16 * 2
            r16 = r11[r16]
        L13b:
            if (r12 == 0) goto L142
            float r12 = b(r13, r9, r11)
            goto L148
        L142:
            int r12 = r14 + (-1)
            float r12 = b(r12, r9, r11)
        L148:
            boolean r10 = r10.f276c
            if (r26 == 0) goto L208
            float r15 = r4.left
            int r17 = (r12 > r15 ? 1 : (r12 == r15 ? 0 : -1))
            if (r17 < 0) goto L203
            r17 = r3
            float r3 = r4.right
            int r18 = (r16 > r3 ? 1 : (r16 == r3 ? 0 : -1))
            if (r18 > 0) goto L200
            if (r10 != 0) goto L160
            int r15 = (r15 > r16 ? 1 : (r15 == r16 ? 0 : -1))
            if (r15 <= 0) goto L166
        L160:
            if (r10 == 0) goto L16a
            int r3 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r3 < 0) goto L16a
        L166:
            r18 = r0
            r3 = r13
            goto L19b
        L16a:
            r12 = r13
            r3 = r14
        L16c:
            int r15 = r3 - r12
            r18 = r0
            r0 = 1
            if (r15 <= r0) goto L197
            int r0 = r3 + r12
            int r0 = r0 / 2
            int r15 = r0 - r9
            int r15 = r15 * 2
            r15 = r11[r15]
            r22 = r0
            if (r10 != 0) goto L187
            float r0 = r4.left
            int r0 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
            if (r0 > 0) goto L18f
        L187:
            if (r10 == 0) goto L194
            float r0 = r4.right
            int r0 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
            if (r0 >= 0) goto L194
        L18f:
            r3 = r22
        L191:
            r0 = r18
            goto L16c
        L194:
            r12 = r22
            goto L191
        L197:
            if (r10 == 0) goto L19a
            goto L19b
        L19a:
            r3 = r12
        L19b:
            int r0 = r5.j(r3)
            r3 = -1
            if (r0 != r3) goto L1a5
        L1a2:
            r13 = -1
            goto L2c0
        L1a5:
            int r3 = r5.g(r0)
            if (r3 < r14) goto L1ac
            goto L1a2
        L1ac:
            if (r3 >= r13) goto L1af
            goto L1b0
        L1af:
            r13 = r3
        L1b0:
            if (r0 <= r14) goto L1b3
            r0 = r14
        L1b3:
            android.graphics.RectF r3 = new android.graphics.RectF
            float r12 = (float) r7
            float r15 = (float) r8
            r22 = r0
            r0 = 0
            r3.<init>(r0, r12, r0, r15)
            r0 = r22
        L1bf:
            if (r10 == 0) goto L1c9
            int r12 = r0 + (-1)
            int r12 = r12 - r9
            int r12 = r12 * 2
            r12 = r11[r12]
            goto L1cf
        L1c9:
            int r12 = r13 - r9
            int r12 = r12 * 2
            r12 = r11[r12]
        L1cf:
            r3.left = r12
            if (r10 == 0) goto L1d8
            float r0 = b(r13, r9, r11)
            goto L1de
        L1d8:
            int r0 = r0 + (-1)
            float r0 = b(r0, r9, r11)
        L1de:
            r3.right = r0
            java.lang.Object r0 = r6.invoke(r3, r4)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L1ee
            goto L2c0
        L1ee:
            int r13 = r5.k(r13)
            r0 = -1
            if (r13 == r0) goto L1a2
            if (r13 < r14) goto L1f8
            goto L1a2
        L1f8:
            int r0 = r5.j(r13)
            if (r0 <= r14) goto L1bf
            r0 = r14
            goto L1bf
        L200:
            r18 = r0
            goto L1a2
        L203:
            r18 = r0
            r17 = r3
            goto L1a2
        L208:
            r18 = r0
            r17 = r3
            float r0 = r4.left
            int r3 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            if (r3 < 0) goto L262
            float r3 = r4.right
            int r15 = (r16 > r3 ? 1 : (r16 == r3 ? 0 : -1))
            if (r15 > 0) goto L262
            if (r10 != 0) goto L21e
            int r3 = (r3 > r12 ? 1 : (r3 == r12 ? 0 : -1))
            if (r3 >= 0) goto L224
        L21e:
            if (r10 == 0) goto L228
            int r0 = (r0 > r16 ? 1 : (r0 == r16 ? 0 : -1))
            if (r0 > 0) goto L228
        L224:
            int r0 = r14 + (-1)
        L226:
            r3 = 1
            goto L25a
        L228:
            r3 = r13
            r0 = r14
        L22a:
            int r12 = r0 - r3
            r15 = 1
            if (r12 <= r15) goto L251
            int r12 = r0 + r3
            int r12 = r12 / 2
            int r15 = r12 - r9
            int r15 = r15 * 2
            r15 = r11[r15]
            r22 = r0
            if (r10 != 0) goto L243
            float r0 = r4.right
            int r0 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
            if (r0 > 0) goto L24b
        L243:
            if (r10 == 0) goto L24d
            float r0 = r4.left
            int r0 = (r15 > r0 ? 1 : (r15 == r0 ? 0 : -1))
            if (r0 >= 0) goto L24d
        L24b:
            r0 = r12
            goto L22a
        L24d:
            r0 = r22
            r3 = r12
            goto L22a
        L251:
            r22 = r0
            if (r10 == 0) goto L258
            r0 = r22
            goto L226
        L258:
            r0 = r3
            goto L226
        L25a:
            int r0 = r0 + r3
            int r0 = r5.g(r0)
            r12 = -1
            if (r0 != r12) goto L264
        L262:
            r10 = -1
            goto L2bf
        L264:
            int r12 = r5.j(r0)
            if (r12 > r13) goto L26b
            goto L262
        L26b:
            if (r0 >= r13) goto L26e
            r0 = r13
        L26e:
            if (r12 <= r14) goto L271
            goto L272
        L271:
            r14 = r12
        L272:
            android.graphics.RectF r12 = new android.graphics.RectF
            float r15 = (float) r7
            float r3 = (float) r8
            r22 = r0
            r0 = 0
            r12.<init>(r0, r15, r0, r3)
            r0 = r22
        L27e:
            if (r10 == 0) goto L288
            int r3 = r14 + (-1)
            int r3 = r3 - r9
            int r3 = r3 * 2
            r3 = r11[r3]
            goto L28e
        L288:
            int r3 = r0 - r9
            int r3 = r3 * 2
            r3 = r11[r3]
        L28e:
            r12.left = r3
            if (r10 == 0) goto L297
            float r0 = b(r0, r9, r11)
            goto L29d
        L297:
            int r0 = r14 + (-1)
            float r0 = b(r0, r9, r11)
        L29d:
            r12.right = r0
            java.lang.Object r0 = r6.invoke(r12, r4)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 == 0) goto L2ad
            r10 = r14
            goto L2bf
        L2ad:
            int r14 = r5.l(r14)
            r0 = -1
            if (r14 == r0) goto L262
            if (r14 > r13) goto L2b7
            goto L262
        L2b7:
            int r0 = r5.g(r14)
            if (r0 >= r13) goto L27e
            r0 = r13
            goto L27e
        L2bf:
            r13 = r10
        L2c0:
            if (r13 < 0) goto L2c3
            return r13
        L2c3:
            if (r1 == r2) goto L2ce
            int r1 = r1 + r18
            r3 = r17
            r0 = r18
            r15 = 1
            goto L122
        L2ce:
            r0 = -1
            return r0
        L2d0:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "array.size - arrayStart must be greater or equal than (endOffset - startOffset) * 2"
            r0.<init>(r1)
            throw r0
    }

    public static final boolean e(android.text.Spanned r2, java.lang.Class r3) {
            int r0 = r2.length()
            r1 = -1
            int r3 = r2.nextSpanTransition(r1, r0, r3)
            int r2 = r2.length()
            if (r3 == r2) goto L11
            r2 = 1
            goto L12
        L11:
            r2 = 0
        L12:
            return r2
    }
}
