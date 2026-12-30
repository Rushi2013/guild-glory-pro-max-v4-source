package A0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class t implements z0.q {

    /* renamed from: a  reason: collision with root package name */
    public final java.util.ArrayList f277a;

    /* renamed from: b  reason: collision with root package name */
    public final java.lang.Object f278b;

    /* renamed from: c  reason: collision with root package name */
    public final java.util.List f279c;

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.Object f280d;

    /* renamed from: e  reason: collision with root package name */
    public java.lang.Object f281e;

    public t(android.text.Layout r6) {
            r5 = this;
            r5.<init>()
            r5.f278b = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r0 = 0
            r1 = r0
        Lc:
            java.lang.Object r2 = r5.f278b
            android.text.Layout r2 = (android.text.Layout) r2
            java.lang.CharSequence r2 = r2.getText()
            r3 = 4
            r4 = 10
            int r1 = L1.g.u0(r2, r4, r1, r0, r3)
            if (r1 >= 0) goto L2a
            java.lang.Object r1 = r5.f278b
            android.text.Layout r1 = (android.text.Layout) r1
            java.lang.CharSequence r1 = r1.getText()
            int r1 = r1.length()
            goto L2c
        L2a:
            int r1 = r1 + 1
        L2c:
            java.lang.Integer r2 = java.lang.Integer.valueOf(r1)
            r6.add(r2)
            java.lang.Object r2 = r5.f278b
            android.text.Layout r2 = (android.text.Layout) r2
            java.lang.CharSequence r2 = r2.getText()
            int r2 = r2.length()
            if (r1 < r2) goto Lc
            r5.f277a = r6
            int r6 = r6.size()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>(r6)
        L4c:
            if (r0 >= r6) goto L55
            r2 = 0
            r1.add(r2)
            int r0 = r0 + 1
            goto L4c
        L55:
            r5.f279c = r1
            java.util.ArrayList r6 = r5.f277a
            int r6 = r6.size()
            boolean[] r6 = new boolean[r6]
            r5.f280d = r6
            java.util.ArrayList r6 = r5.f277a
            r6.size()
            return
    }

    public t(z0.C1011f r33, z0.C1003G r34, java.util.List r35, L0.b r36, E0.e r37) {
            r32 = this;
            r0 = r32
            r1 = r33
            r2 = r34
            r32.<init>()
            r0.f278b = r1
            r3 = r35
            r0.f279c = r3
            z0.n r3 = new z0.n
            r4 = 1
            r3.<init>(r0, r4)
            r1.d r3 = Y.h.y(r3)
            r0.f280d = r3
            z0.n r3 = new z0.n
            r5 = 0
            r3.<init>(r0, r5)
            r1.d r3 = Y.h.y(r3)
            r0.f281e = r3
            z0.f r3 = z0.AbstractC1012g.f8136a
            java.lang.String r3 = r1.f8132a
            int r3 = r3.length()
            java.util.List r6 = r1.f8134c
            if (r6 != 0) goto L35
            s1.t r6 = s1.t.f7169d
        L35:
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            int r8 = r6.size()
            r9 = r5
            r10 = r9
        L40:
            z0.r r11 = r2.f8110b
            if (r9 >= r8) goto L6b
            java.lang.Object r12 = r6.get(r9)
            z0.d r12 = (z0.C1009d) r12
            java.lang.Object r13 = r12.f8128a
            z0.r r13 = (z0.r) r13
            int r14 = r12.f8129b
            if (r14 == r10) goto L5a
            z0.d r15 = new z0.d
            r15.<init>(r10, r14, r11)
            r7.add(r15)
        L5a:
            z0.d r10 = new z0.d
            z0.r r11 = r11.a(r13)
            int r12 = r12.f8130c
            r10.<init>(r14, r12, r11)
            r7.add(r10)
            int r9 = r9 + r4
            r10 = r12
            goto L40
        L6b:
            if (r10 == r3) goto L75
            z0.d r6 = new z0.d
            r6.<init>(r10, r3, r11)
            r7.add(r6)
        L75:
            boolean r3 = r7.isEmpty()
            if (r3 == 0) goto L83
            z0.d r3 = new z0.d
            r3.<init>(r5, r5, r11)
            r7.add(r3)
        L83:
            java.util.ArrayList r3 = new java.util.ArrayList
            int r6 = r7.size()
            r3.<init>(r6)
            int r6 = r7.size()
            r8 = r5
        L91:
            if (r8 >= r6) goto L19d
            java.lang.Object r9 = r7.get(r8)
            z0.d r9 = (z0.C1009d) r9
            int r10 = r9.f8129b
            z0.f r12 = new z0.f
            int r13 = r9.f8130c
            if (r10 == r13) goto Lad
            java.lang.String r14 = r1.f8132a
            java.lang.String r14 = r14.substring(r10, r13)
            java.lang.String r15 = "this as java.lang.String…ing(startIndex, endIndex)"
            D1.i.d(r14, r15)
            goto Laf
        Lad:
            java.lang.String r14 = ""
        Laf:
            java.util.List r10 = z0.AbstractC1012g.b(r1, r10, r13)
            r15 = 0
            r12.<init>(r14, r10, r15, r15)
            java.lang.Object r10 = r9.f8128a
            z0.r r10 = (z0.r) r10
            int r15 = r10.f8174b
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            boolean r5 = K0.i.a(r15, r5)
            if (r5 != 0) goto Ld0
            r30 = r3
            r28 = r6
            r27 = r7
            r29 = r8
            r31 = r14
            goto L107
        Ld0:
            int r5 = r11.f8174b
            z0.r r26 = new z0.r
            int r15 = r10.f8180h
            K0.n r4 = r10.f8181i
            int r1 = r10.f8173a
            r28 = r6
            r27 = r7
            long r6 = r10.f8175c
            r29 = r8
            K0.m r8 = r10.f8176d
            r30 = r3
            z0.t r3 = r10.f8177e
            r31 = r14
            K0.e r14 = r10.f8178f
            int r10 = r10.f8179g
            r24 = r15
            r15 = r26
            r16 = r1
            r17 = r5
            r18 = r6
            r20 = r8
            r21 = r3
            r22 = r14
            r23 = r10
            r25 = r4
            r15.<init>(r16, r17, r18, r20, r21, r22, r23, r24, r25)
            r10 = r26
        L107:
            z0.p r1 = new z0.p
            z0.G r3 = new z0.G
            z0.r r4 = r11.a(r10)
            z0.z r5 = r2.f8109a
            r3.<init>(r5, r4)
            java.util.List r18 = r12.a()
            java.util.List r4 = r0.f279c
            java.util.ArrayList r5 = new java.util.ArrayList
            int r6 = r4.size()
            r5.<init>(r6)
            int r6 = r4.size()
            r7 = 0
        L128:
            int r8 = r9.f8129b
            if (r7 >= r6) goto L143
            java.lang.Object r10 = r4.get(r7)
            r12 = r10
            z0.d r12 = (z0.C1009d) r12
            int r14 = r12.f8129b
            int r12 = r12.f8130c
            boolean r8 = z0.AbstractC1012g.c(r8, r13, r14, r12)
            if (r8 == 0) goto L140
            r5.add(r10)
        L140:
            r8 = 1
            int r7 = r7 + r8
            goto L128
        L143:
            java.util.ArrayList r4 = new java.util.ArrayList
            int r6 = r5.size()
            r4.<init>(r6)
            int r6 = r5.size()
            r7 = 0
        L151:
            if (r7 >= r6) goto L178
            java.lang.Object r9 = r5.get(r7)
            z0.d r9 = (z0.C1009d) r9
            int r10 = r9.f8129b
            if (r8 > r10) goto L170
            int r12 = r9.f8130c
            if (r12 > r13) goto L170
            z0.d r14 = new z0.d
            int r10 = r10 - r8
            int r12 = r12 - r8
            java.lang.Object r9 = r9.f8128a
            r14.<init>(r10, r12, r9)
            r4.add(r14)
            r9 = 1
            int r7 = r7 + r9
            goto L151
        L170:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "placeholder can not overlap with paragraph."
            r1.<init>(r2)
            throw r1
        L178:
            H0.d r5 = new H0.d
            r15 = r5
            r16 = r31
            r17 = r3
            r19 = r4
            r20 = r37
            r21 = r36
            r15.<init>(r16, r17, r18, r19, r20, r21)
            r1.<init>(r5, r8, r13)
            r3 = r30
            r3.add(r1)
            r1 = 1
            int r8 = r29 + 1
            r4 = r1
            r7 = r27
            r6 = r28
            r5 = 0
            r1 = r33
            goto L91
        L19d:
            r0.f277a = r3
            return
    }

    @Override // z0.q
    public float a() {
            r1 = this;
            java.lang.Object r0 = r1.f280d
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            return r0
    }

    @Override // z0.q
    public boolean b() {
            r5 = this;
            java.util.ArrayList r0 = r5.f277a
            int r1 = r0.size()
            r2 = 0
            r3 = r2
        L8:
            if (r3 >= r1) goto L1d
            java.lang.Object r4 = r0.get(r3)
            z0.p r4 = (z0.p) r4
            H0.d r4 = r4.f8170a
            boolean r4 = r4.b()
            if (r4 == 0) goto L1a
            r2 = 1
            goto L1d
        L1a:
            int r3 = r3 + 1
            goto L8
        L1d:
            return r2
    }

    @Override // z0.q
    public float c() {
            r1 = this;
            java.lang.Object r0 = r1.f281e
            java.lang.Object r0 = r0.getValue()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            return r0
    }

    public java.text.Bidi d(int r15) {
            r14 = this;
            java.lang.Object r0 = r14.f280d
            boolean[] r0 = (boolean[]) r0
            boolean r1 = r0[r15]
            java.util.List r2 = r14.f279c
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            if (r1 == 0) goto L13
            java.lang.Object r15 = r2.get(r15)
            java.text.Bidi r15 = (java.text.Bidi) r15
            return r15
        L13:
            java.util.ArrayList r1 = r14.f277a
            r3 = 0
            if (r15 != 0) goto L1a
            r4 = r3
            goto L26
        L1a:
            int r4 = r15 + (-1)
            java.lang.Object r4 = r1.get(r4)
            java.lang.Number r4 = (java.lang.Number) r4
            int r4 = r4.intValue()
        L26:
            java.lang.Object r1 = r1.get(r15)
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            int r10 = r1 - r4
            java.lang.Object r5 = r14.f281e
            char[] r5 = (char[]) r5
            if (r5 == 0) goto L3e
            int r6 = r5.length
            if (r6 >= r10) goto L3c
            goto L3e
        L3c:
            r12 = r5
            goto L41
        L3e:
            char[] r5 = new char[r10]
            goto L3c
        L41:
            java.lang.Object r5 = r14.f278b
            android.text.Layout r5 = (android.text.Layout) r5
            java.lang.CharSequence r6 = r5.getText()
            android.text.TextUtils.getChars(r6, r4, r1, r12, r3)
            boolean r1 = java.text.Bidi.requiresBidi(r12, r3, r10)
            r4 = 1
            r13 = 0
            if (r1 == 0) goto L76
            int r1 = r14.h(r15)
            int r1 = r5.getLineForOffset(r1)
            int r1 = r5.getParagraphDirection(r1)
            r5 = -1
            if (r1 != r5) goto L65
            r11 = r4
            goto L66
        L65:
            r11 = r3
        L66:
            java.text.Bidi r1 = new java.text.Bidi
            r9 = 0
            r7 = 0
            r8 = 0
            r5 = r1
            r6 = r12
            r5.<init>(r6, r7, r8, r9, r10, r11)
            int r3 = r1.getRunCount()
            if (r3 != r4) goto L77
        L76:
            r1 = r13
        L77:
            r2.set(r15, r1)
            r0[r15] = r4
            if (r1 == 0) goto L87
            java.lang.Object r15 = r14.f281e
            char[] r15 = (char[]) r15
            if (r12 != r15) goto L86
            r12 = r13
            goto L87
        L86:
            r12 = r15
        L87:
            r14.f281e = r12
            return r1
    }

    public float e(int r3, boolean r4) {
            r2 = this;
            java.lang.Object r0 = r2.f278b
            android.text.Layout r0 = (android.text.Layout) r0
            int r1 = r0.getLineForOffset(r3)
            int r1 = r0.getLineEnd(r1)
            if (r3 <= r1) goto Lf
            r3 = r1
        Lf:
            if (r4 == 0) goto L16
            float r3 = r0.getPrimaryHorizontal(r3)
            goto L1a
        L16:
            float r3 = r0.getSecondaryHorizontal(r3)
        L1a:
            return r3
    }

    public float f(int r18, boolean r19, boolean r20) {
            r17 = this;
            r0 = r17
            r1 = r18
            r2 = r20
            if (r2 != 0) goto Ld
            float r1 = r17.e(r18, r19)
            return r1
        Ld:
            java.lang.Object r3 = r0.f278b
            android.text.Layout r3 = (android.text.Layout) r3
            int r4 = A0.C.c(r3, r1, r2)
            int r5 = r3.getLineStart(r4)
            int r6 = r3.getLineEnd(r4)
            if (r1 == r5) goto L26
            if (r1 == r6) goto L26
            float r1 = r17.e(r18, r19)
            return r1
        L26:
            if (r1 == 0) goto L169
            java.lang.CharSequence r7 = r3.getText()
            int r7 = r7.length()
            if (r1 != r7) goto L34
            goto L169
        L34:
            int r2 = r0.g(r1, r2)
            int r7 = r0.h(r2)
            int r7 = r3.getLineForOffset(r7)
            int r7 = r3.getParagraphDirection(r7)
            r9 = -1
            r10 = 1
            if (r7 != r9) goto L4a
            r7 = r10
            goto L4b
        L4a:
            r7 = 0
        L4b:
            int r6 = r0.i(r6, r5)
            int r11 = r0.h(r2)
            int r12 = r5 - r11
            int r11 = r6 - r11
            java.text.Bidi r2 = r0.d(r2)
            if (r2 == 0) goto L62
            java.text.Bidi r2 = r2.createLineBidi(r12, r11)
            goto L63
        L62:
            r2 = 0
        L63:
            if (r2 == 0) goto L6b
            int r11 = r2.getRunCount()
            if (r11 != r10) goto L6e
        L6b:
            r13 = 0
            goto L147
        L6e:
            int r11 = r2.getRunCount()
            A0.s[] r12 = new A0.s[r11]
            r13 = 0
        L75:
            if (r13 >= r11) goto L98
            A0.s r14 = new A0.s
            int r15 = r2.getRunStart(r13)
            int r15 = r15 + r5
            int r16 = r2.getRunLimit(r13)
            int r9 = r16 + r5
            int r16 = r2.getRunLevel(r13)
            int r8 = r16 % 2
            if (r8 != r10) goto L8e
            r8 = r10
            goto L8f
        L8e:
            r8 = 0
        L8f:
            r14.<init>(r15, r9, r8)
            r12[r13] = r14
            int r13 = r13 + 1
            r9 = -1
            goto L75
        L98:
            int r8 = r2.getRunCount()
            byte[] r9 = new byte[r8]
            r13 = 0
        L9f:
            if (r13 >= r8) goto Lab
            int r14 = r2.getRunLevel(r13)
            byte r14 = (byte) r14
            r9[r13] = r14
            int r13 = r13 + 1
            goto L9f
        Lab:
            r13 = 0
            java.text.Bidi.reorderVisually(r9, r13, r12, r13, r11)
            if (r1 != r5) goto Lf9
            r2 = r13
        Lb2:
            if (r2 >= r11) goto Lbf
            r5 = r12[r2]
            int r5 = r5.f274a
            if (r5 != r1) goto Lbc
            r9 = r2
            goto Lc0
        Lbc:
            int r2 = r2 + 1
            goto Lb2
        Lbf:
            r9 = -1
        Lc0:
            r1 = r12[r9]
            if (r19 != 0) goto Lcb
            boolean r1 = r1.f276c
            if (r7 != r1) goto Lc9
            goto Lcb
        Lc9:
            r8 = r7
            goto Ld0
        Lcb:
            if (r7 != 0) goto Lcf
            r8 = r10
            goto Ld0
        Lcf:
            r8 = r13
        Ld0:
            if (r9 != 0) goto Ld9
            if (r8 == 0) goto Ld9
            float r1 = r3.getLineLeft(r4)
            return r1
        Ld9:
            int r11 = r11 - r10
            if (r9 != r11) goto Le3
            if (r8 != 0) goto Le3
            float r1 = r3.getLineRight(r4)
            return r1
        Le3:
            if (r8 == 0) goto Lef
            int r9 = r9 - r10
            r1 = r12[r9]
            int r1 = r1.f274a
            float r1 = r3.getPrimaryHorizontal(r1)
            return r1
        Lef:
            int r9 = r9 + r10
            r1 = r12[r9]
            int r1 = r1.f274a
            float r1 = r3.getPrimaryHorizontal(r1)
            return r1
        Lf9:
            if (r1 <= r6) goto Lff
            int r1 = r0.i(r1, r5)
        Lff:
            r2 = r13
        L100:
            if (r2 >= r11) goto L10d
            r5 = r12[r2]
            int r5 = r5.f275b
            if (r5 != r1) goto L10a
            r9 = r2
            goto L10e
        L10a:
            int r2 = r2 + 1
            goto L100
        L10d:
            r9 = -1
        L10e:
            r1 = r12[r9]
            if (r19 != 0) goto L11d
            boolean r1 = r1.f276c
            if (r7 != r1) goto L117
            goto L11d
        L117:
            if (r7 != 0) goto L11b
            r8 = r10
            goto L11e
        L11b:
            r8 = r13
            goto L11e
        L11d:
            r8 = r7
        L11e:
            if (r9 != 0) goto L127
            if (r8 == 0) goto L127
            float r1 = r3.getLineLeft(r4)
            return r1
        L127:
            int r11 = r11 - r10
            if (r9 != r11) goto L131
            if (r8 != 0) goto L131
            float r1 = r3.getLineRight(r4)
            return r1
        L131:
            if (r8 == 0) goto L13d
            int r9 = r9 - r10
            r1 = r12[r9]
            int r1 = r1.f275b
            float r1 = r3.getPrimaryHorizontal(r1)
            return r1
        L13d:
            int r9 = r9 + r10
            r1 = r12[r9]
            int r1 = r1.f275b
            float r1 = r3.getPrimaryHorizontal(r1)
            return r1
        L147:
            boolean r2 = r3.isRtlCharAt(r5)
            if (r19 != 0) goto L14f
            if (r7 != r2) goto L154
        L14f:
            if (r7 != 0) goto L153
            r7 = r10
            goto L154
        L153:
            r7 = r13
        L154:
            if (r1 != r5) goto L158
            r8 = r7
            goto L15d
        L158:
            if (r7 != 0) goto L15c
            r8 = r10
            goto L15d
        L15c:
            r8 = r13
        L15d:
            if (r8 == 0) goto L164
            float r1 = r3.getLineLeft(r4)
            goto L168
        L164:
            float r1 = r3.getLineRight(r4)
        L168:
            return r1
        L169:
            float r1 = r17.e(r18, r19)
            return r1
    }

    public int g(int r7, boolean r8) {
            r6 = this;
            java.util.ArrayList r0 = r6.f277a
            java.lang.Integer r1 = java.lang.Integer.valueOf(r7)
            int r2 = r0.size()
            java.lang.String r3 = "<this>"
            D1.i.e(r0, r3)
            int r3 = r0.size()
            java.lang.String r4 = ")."
            if (r2 < 0) goto L74
            if (r2 > r3) goto L55
            int r2 = r2 + (-1)
            r3 = 0
        L1c:
            if (r3 > r2) goto L36
            int r4 = r3 + r2
            int r4 = r4 >>> 1
            java.lang.Object r5 = r0.get(r4)
            java.lang.Comparable r5 = (java.lang.Comparable) r5
            int r5 = Y.h.k(r5, r1)
            if (r5 >= 0) goto L31
            int r3 = r4 + 1
            goto L1c
        L31:
            if (r5 <= 0) goto L39
            int r2 = r4 + (-1)
            goto L1c
        L36:
            int r3 = r3 + 1
            int r4 = -r3
        L39:
            if (r4 >= 0) goto L3f
            int r4 = r4 + 1
            int r1 = -r4
            goto L41
        L3f:
            int r1 = r4 + 1
        L41:
            if (r8 == 0) goto L54
            if (r1 <= 0) goto L54
            int r8 = r1 + (-1)
            java.lang.Object r0 = r0.get(r8)
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            if (r7 != r0) goto L54
            return r8
        L54:
            return r1
        L55:
            java.lang.IndexOutOfBoundsException r7 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "toIndex ("
            r8.<init>(r0)
            r8.append(r2)
            java.lang.String r0 = ") is greater than size ("
            r8.append(r0)
            r8.append(r3)
            r8.append(r4)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
        L74:
            java.lang.IllegalArgumentException r7 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "fromIndex (0) is greater than toIndex ("
            r8.<init>(r0)
            r8.append(r2)
            r8.append(r4)
            java.lang.String r8 = r8.toString()
            r7.<init>(r8)
            throw r7
    }

    public int h(int r2) {
            r1 = this;
            if (r2 != 0) goto L4
            r2 = 0
            goto L12
        L4:
            java.util.ArrayList r0 = r1.f277a
            int r2 = r2 + (-1)
            java.lang.Object r2 = r0.get(r2)
            java.lang.Number r2 = (java.lang.Number) r2
            int r2 = r2.intValue()
        L12:
            return r2
    }

    public int i(int r3, int r4) {
            r2 = this;
        L0:
            if (r3 <= r4) goto L3b
            java.lang.Object r0 = r2.f278b
            android.text.Layout r0 = (android.text.Layout) r0
            java.lang.CharSequence r0 = r0.getText()
            int r1 = r3 + (-1)
            char r0 = r0.charAt(r1)
            r1 = 32
            if (r0 == r1) goto L38
            r1 = 10
            if (r0 == r1) goto L38
            r1 = 5760(0x1680, float:8.071E-42)
            if (r0 == r1) goto L38
            r1 = 8192(0x2000, float:1.148E-41)
            int r1 = D1.i.f(r0, r1)
            if (r1 < 0) goto L30
            r1 = 8202(0x200a, float:1.1493E-41)
            int r1 = D1.i.f(r0, r1)
            if (r1 > 0) goto L30
            r1 = 8199(0x2007, float:1.1489E-41)
            if (r0 != r1) goto L38
        L30:
            r1 = 8287(0x205f, float:1.1613E-41)
            if (r0 == r1) goto L38
            r1 = 12288(0x3000, float:1.7219E-41)
            if (r0 != r1) goto L3b
        L38:
            int r3 = r3 + (-1)
            goto L0
        L3b:
            return r3
    }
}
