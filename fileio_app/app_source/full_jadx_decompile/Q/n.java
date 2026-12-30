package Q;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class n implements java.lang.Iterable, E1.a {

    /* renamed from: h  reason: collision with root package name */
    public static final Q.n f2640h = null;

    /* renamed from: d  reason: collision with root package name */
    public final long f2641d;

    /* renamed from: e  reason: collision with root package name */
    public final long f2642e;

    /* renamed from: f  reason: collision with root package name */
    public final int f2643f;

    /* renamed from: g  reason: collision with root package name */
    public final int[] f2644g;

    static {
            Q.n r7 = new Q.n
            r1 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r0 = r7
            r0.<init>(r1, r3, r5, r6)
            Q.n.f2640h = r7
            return
    }

    public n(long r1, long r3, int r5, int[] r6) {
            r0 = this;
            r0.<init>()
            r0.f2641d = r1
            r0.f2642e = r3
            r0.f2643f = r5
            r0.f2644g = r6
            return
    }

    public final Q.n a(Q.n r15) {
            r14 = this;
            Q.n r0 = Q.n.f2640h
            if (r15 != r0) goto L5
            return r14
        L5:
            if (r14 != r0) goto L8
            return r0
        L8:
            int r0 = r15.f2643f
            int[] r1 = r15.f2644g
            long r2 = r15.f2642e
            long r4 = r15.f2641d
            int r11 = r14.f2643f
            if (r0 != r11) goto L29
            int[] r12 = r14.f2644g
            if (r1 != r12) goto L29
            Q.n r15 = new Q.n
            long r0 = r14.f2641d
            long r4 = ~r4
            long r7 = r0 & r4
            long r0 = r14.f2642e
            long r2 = ~r2
            long r9 = r0 & r2
            r6 = r15
            r6.<init>(r7, r9, r11, r12)
            goto L73
        L29:
            r0 = 0
            if (r1 == 0) goto L3a
            int r6 = r1.length
            r8 = r14
            r7 = r0
        L2f:
            if (r7 >= r6) goto L3b
            r9 = r1[r7]
            Q.n r8 = r8.b(r9)
            int r7 = r7 + 1
            goto L2f
        L3a:
            r8 = r14
        L3b:
            r6 = 0
            int r1 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            r9 = 1
            r11 = 64
            int r15 = r15.f2643f
            if (r1 == 0) goto L5a
            r1 = r0
        L48:
            if (r1 >= r11) goto L5a
            long r12 = r9 << r1
            long r12 = r12 & r2
            int r12 = (r12 > r6 ? 1 : (r12 == r6 ? 0 : -1))
            if (r12 == 0) goto L57
            int r12 = r1 + r15
            Q.n r8 = r8.b(r12)
        L57:
            int r1 = r1 + 1
            goto L48
        L5a:
            int r1 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r1 == 0) goto L72
        L5e:
            if (r0 >= r11) goto L72
            long r1 = r9 << r0
            long r1 = r1 & r4
            int r1 = (r1 > r6 ? 1 : (r1 == r6 ? 0 : -1))
            if (r1 == 0) goto L6f
            int r1 = r0 + 64
            int r1 = r1 + r15
            Q.n r1 = r8.b(r1)
            r8 = r1
        L6f:
            int r0 = r0 + 1
            goto L5e
        L72:
            r15 = r8
        L73:
            return r15
    }

    public final Q.n b(int r20) {
            r19 = this;
            r0 = r19
            r1 = r20
            int r6 = r0.f2643f
            int r2 = r1 - r6
            r3 = 0
            r7 = 1
            r5 = 64
            if (r2 < 0) goto L2a
            if (r2 >= r5) goto L2a
            long r1 = r7 << r2
            long r7 = r0.f2642e
            long r9 = r7 & r1
            int r3 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r3 == 0) goto L89
            Q.n r9 = new Q.n
            long r1 = ~r1
            long r4 = r7 & r1
            int[] r7 = r0.f2644g
            long r2 = r0.f2641d
            r1 = r9
            r1.<init>(r2, r4, r6, r7)
            return r9
        L2a:
            if (r2 < r5) goto L49
            r9 = 128(0x80, float:1.8E-43)
            if (r2 >= r9) goto L49
            int r2 = r2 - r5
            long r1 = r7 << r2
            long r7 = r0.f2641d
            long r9 = r7 & r1
            int r3 = (r9 > r3 ? 1 : (r9 == r3 ? 0 : -1))
            if (r3 == 0) goto L89
            Q.n r9 = new Q.n
            long r1 = ~r1
            long r2 = r7 & r1
            long r4 = r0.f2642e
            int[] r7 = r0.f2644g
            r1 = r9
            r1.<init>(r2, r4, r6, r7)
            return r9
        L49:
            if (r2 >= 0) goto L89
            int[] r2 = r0.f2644g
            if (r2 == 0) goto L89
            int r1 = Q.t.b(r2, r1)
            if (r1 < 0) goto L89
            int r3 = r2.length
            int r4 = r3 + (-1)
            if (r4 != 0) goto L68
            Q.n r1 = new Q.n
            long r6 = r0.f2641d
            long r8 = r0.f2642e
            int r10 = r0.f2643f
            r11 = 0
            r5 = r1
            r5.<init>(r6, r8, r10, r11)
            return r1
        L68:
            int[] r5 = new int[r4]
            if (r1 <= 0) goto L70
            r6 = 0
            s1.k.s0(r2, r5, r6, r6, r1)
        L70:
            if (r1 >= r4) goto L77
            int r4 = r1 + 1
            s1.k.s0(r2, r5, r1, r4, r3)
        L77:
            Q.n r1 = new Q.n
            int r2 = r0.f2643f
            long r13 = r0.f2641d
            long r3 = r0.f2642e
            r12 = r1
            r15 = r3
            r17 = r2
            r18 = r5
            r12.<init>(r13, r15, r17, r18)
            return r1
        L89:
            return r0
    }

    public final boolean c(int r11) {
            r10 = this;
            int r0 = r10.f2643f
            int r0 = r11 - r0
            r1 = 0
            r3 = 1
            r5 = 1
            r6 = 64
            r7 = 0
            if (r0 < 0) goto L1b
            if (r0 >= r6) goto L1b
            long r3 = r3 << r0
            long r8 = r10.f2642e
            long r3 = r3 & r8
            int r11 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r11 == 0) goto L19
            goto L1a
        L19:
            r5 = r7
        L1a:
            return r5
        L1b:
            if (r0 < r6) goto L2d
            r8 = 128(0x80, float:1.8E-43)
            if (r0 >= r8) goto L2d
            int r0 = r0 - r6
            long r3 = r3 << r0
            long r8 = r10.f2641d
            long r3 = r3 & r8
            int r11 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r11 == 0) goto L2b
            goto L2c
        L2b:
            r5 = r7
        L2c:
            return r5
        L2d:
            if (r0 <= 0) goto L30
            return r7
        L30:
            int[] r0 = r10.f2644g
            if (r0 == 0) goto L3d
            int r11 = Q.t.b(r0, r11)
            if (r11 < 0) goto L3b
            goto L3c
        L3b:
            r5 = r7
        L3c:
            r7 = r5
        L3d:
            return r7
    }

    public final Q.n d(Q.n r20) {
            r19 = this;
            r0 = r19
            r1 = r20
            Q.n r2 = Q.n.f2640h
            if (r1 != r2) goto L9
            return r0
        L9:
            if (r0 != r2) goto Lc
            return r1
        Lc:
            int r2 = r1.f2643f
            long r3 = r0.f2642e
            long r5 = r0.f2641d
            int[] r7 = r1.f2644g
            long r8 = r1.f2642e
            long r10 = r1.f2641d
            int r15 = r0.f2643f
            if (r2 != r15) goto L31
            int[] r2 = r0.f2644g
            if (r7 != r2) goto L31
            Q.n r1 = new Q.n
            long r13 = r5 | r10
            long r3 = r3 | r8
            r12 = r1
            r5 = r15
            r15 = r3
            r17 = r5
            r18 = r2
            r12.<init>(r13, r15, r17, r18)
            goto Lc0
        L31:
            r12 = 1
            r2 = 64
            r15 = 0
            int[] r14 = r0.f2644g
            if (r14 != 0) goto L7b
            if (r14 == 0) goto L4a
            int r7 = r14.length
            r8 = 0
        L3f:
            if (r8 >= r7) goto L4a
            r9 = r14[r8]
            Q.n r1 = r1.e(r9)
            int r8 = r8 + 1
            goto L3f
        L4a:
            int r7 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            int r8 = r0.f2643f
            if (r7 == 0) goto L63
            r7 = 0
        L51:
            if (r7 >= r2) goto L63
            long r9 = r12 << r7
            long r9 = r9 & r3
            int r9 = (r9 > r15 ? 1 : (r9 == r15 ? 0 : -1))
            if (r9 == 0) goto L60
            int r9 = r7 + r8
            Q.n r1 = r1.e(r9)
        L60:
            int r7 = r7 + 1
            goto L51
        L63:
            int r3 = (r5 > r15 ? 1 : (r5 == r15 ? 0 : -1))
            if (r3 == 0) goto Lc0
            r14 = 0
        L68:
            if (r14 >= r2) goto Lc0
            long r3 = r12 << r14
            long r3 = r3 & r5
            int r3 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            if (r3 == 0) goto L78
            int r3 = r14 + 64
            int r3 = r3 + r8
            Q.n r1 = r1.e(r3)
        L78:
            int r14 = r14 + 1
            goto L68
        L7b:
            if (r7 == 0) goto L8b
            int r3 = r7.length
            r5 = r0
            r4 = 0
        L80:
            if (r4 >= r3) goto L8c
            r6 = r7[r4]
            Q.n r5 = r5.e(r6)
            int r4 = r4 + 1
            goto L80
        L8b:
            r5 = r0
        L8c:
            int r3 = (r8 > r15 ? 1 : (r8 == r15 ? 0 : -1))
            int r1 = r1.f2643f
            if (r3 == 0) goto La6
            r3 = 0
        L93:
            if (r3 >= r2) goto La6
            long r6 = r12 << r3
            long r6 = r6 & r8
            int r4 = (r6 > r15 ? 1 : (r6 == r15 ? 0 : -1))
            if (r4 == 0) goto La3
            int r4 = r3 + r1
            Q.n r4 = r5.e(r4)
            r5 = r4
        La3:
            int r3 = r3 + 1
            goto L93
        La6:
            int r3 = (r10 > r15 ? 1 : (r10 == r15 ? 0 : -1))
            if (r3 == 0) goto Lbf
            r14 = 0
        Lab:
            if (r14 >= r2) goto Lbf
            long r3 = r12 << r14
            long r3 = r3 & r10
            int r3 = (r3 > r15 ? 1 : (r3 == r15 ? 0 : -1))
            if (r3 == 0) goto Lbc
            int r3 = r14 + 64
            int r3 = r3 + r1
            Q.n r3 = r5.e(r3)
            r5 = r3
        Lbc:
            int r14 = r14 + 1
            goto Lab
        Lbf:
            r1 = r5
        Lc0:
            return r1
    }

    public final Q.n e(int r24) {
            r23 = this;
            r0 = r23
            r1 = r24
            int r6 = r0.f2643f
            int r2 = r1 - r6
            long r4 = r0.f2642e
            r7 = 1
            r9 = 0
            r3 = 64
            if (r2 < 0) goto L28
            if (r2 >= r3) goto L28
            long r1 = r7 << r2
            long r7 = r4 & r1
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 != 0) goto L104
            Q.n r8 = new Q.n
            long r4 = r4 | r1
            int[] r7 = r0.f2644g
            long r2 = r0.f2641d
            r1 = r8
            r1.<init>(r2, r4, r6, r7)
            return r8
        L28:
            long r11 = r0.f2641d
            r13 = 128(0x80, float:1.8E-43)
            if (r2 < r3) goto L44
            if (r2 >= r13) goto L44
            int r2 = r2 - r3
            long r1 = r7 << r2
            long r7 = r11 & r1
            int r3 = (r7 > r9 ? 1 : (r7 == r9 ? 0 : -1))
            if (r3 != 0) goto L104
            Q.n r8 = new Q.n
            long r2 = r11 | r1
            int[] r7 = r0.f2644g
            r1 = r8
            r1.<init>(r2, r4, r6, r7)
            return r8
        L44:
            int[] r14 = r0.f2644g
            if (r2 < r13) goto Ld0
            boolean r2 = r23.c(r24)
            if (r2 != 0) goto L104
            int r2 = r1 + 1
            int r2 = r2 / r3
            int r2 = r2 * r3
            int r6 = r0.f2643f
            r13 = 0
            r17 = r11
        L57:
            if (r6 >= r2) goto L9b
            int r11 = (r4 > r9 ? 1 : (r4 == r9 ? 0 : -1))
            if (r11 == 0) goto L8c
            if (r13 != 0) goto L76
            java.util.ArrayList r13 = new java.util.ArrayList
            r13.<init>()
            if (r14 == 0) goto L76
            int r11 = r14.length
            r12 = 0
        L68:
            if (r12 >= r11) goto L76
            r16 = r14[r12]
            java.lang.Integer r15 = java.lang.Integer.valueOf(r16)
            r13.add(r15)
            int r12 = r12 + 1
            goto L68
        L76:
            r11 = 0
        L77:
            if (r11 >= r3) goto L8c
            long r15 = r7 << r11
            long r15 = r15 & r4
            int r12 = (r15 > r9 ? 1 : (r15 == r9 ? 0 : -1))
            if (r12 == 0) goto L89
            int r12 = r11 + r6
            java.lang.Integer r12 = java.lang.Integer.valueOf(r12)
            r13.add(r12)
        L89:
            int r11 = r11 + 1
            goto L77
        L8c:
            int r4 = (r17 > r9 ? 1 : (r17 == r9 ? 0 : -1))
            if (r4 != 0) goto L94
            r21 = r2
            r4 = r9
            goto L9d
        L94:
            int r6 = r6 + 64
            r4 = r17
            r17 = r9
            goto L57
        L9b:
            r21 = r6
        L9d:
            Q.n r2 = new Q.n
            if (r13 == 0) goto Lc2
            int r3 = r13.size()
            int[] r14 = new int[r3]
            java.util.Iterator r3 = r13.iterator()
            r15 = 0
        Lac:
            boolean r6 = r3.hasNext()
            if (r6 == 0) goto Lc2
            java.lang.Object r6 = r3.next()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            int r7 = r15 + 1
            r14[r15] = r6
            r15 = r7
            goto Lac
        Lc2:
            r22 = r14
            r16 = r2
            r19 = r4
            r16.<init>(r17, r19, r21, r22)
            Q.n r1 = r2.e(r1)
            return r1
        Ld0:
            if (r14 != 0) goto Lde
            Q.n r8 = new Q.n
            int[] r7 = new int[]{r24}
            r1 = r8
            r2 = r11
            r1.<init>(r2, r4, r6, r7)
            return r8
        Lde:
            int r2 = Q.t.b(r14, r1)
            if (r2 >= 0) goto L104
            int r2 = r2 + 1
            int r2 = -r2
            int r3 = r14.length
            int r4 = r3 + 1
            int[] r11 = new int[r4]
            r4 = 0
            s1.k.s0(r14, r11, r4, r4, r2)
            int r4 = r2 + 1
            s1.k.s0(r14, r11, r4, r2, r3)
            r11[r2] = r1
            Q.n r1 = new Q.n
            int r10 = r0.f2643f
            long r6 = r0.f2641d
            long r8 = r0.f2642e
            r5 = r1
            r5.<init>(r6, r8, r10, r11)
            return r1
        L104:
            return r0
    }

    @Override // java.lang.Iterable
    public final java.util.Iterator iterator() {
            r2 = this;
            Q.m r0 = new Q.m
            r1 = 0
            r0.<init>(r2, r1)
            K1.g r0 = F1.a.R(r0)
            return r0
    }

    public final java.lang.String toString() {
            r10 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = super.toString()
            r0.append(r1)
            java.lang.String r1 = " ["
            r0.append(r1)
            java.util.ArrayList r1 = new java.util.ArrayList
            int r2 = s1.n.K(r10)
            r1.<init>(r2)
            java.util.Iterator r2 = r10.iterator()
        L1e:
            r3 = r2
            K1.g r3 = (K1.g) r3
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L39
            java.lang.Object r3 = r3.next()
            java.lang.Number r3 = (java.lang.Number) r3
            int r3 = r3.intValue()
            java.lang.String r3 = java.lang.String.valueOf(r3)
            r1.add(r3)
            goto L1e
        L39:
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = ""
            r2.append(r3)
            int r4 = r1.size()
            r5 = 0
            r6 = r5
        L49:
            if (r5 >= r4) goto L7d
            java.lang.Object r7 = r1.get(r5)
            r8 = 1
            int r6 = r6 + r8
            if (r6 <= r8) goto L58
            java.lang.String r9 = ", "
            r2.append(r9)
        L58:
            if (r7 != 0) goto L5b
            goto L5d
        L5b:
            boolean r8 = r7 instanceof java.lang.CharSequence
        L5d:
            if (r8 == 0) goto L65
            java.lang.CharSequence r7 = (java.lang.CharSequence) r7
            r2.append(r7)
            goto L7a
        L65:
            boolean r8 = r7 instanceof java.lang.Character
            if (r8 == 0) goto L73
            java.lang.Character r7 = (java.lang.Character) r7
            char r7 = r7.charValue()
            r2.append(r7)
            goto L7a
        L73:
            java.lang.String r7 = java.lang.String.valueOf(r7)
            r2.append(r7)
        L7a:
            int r5 = r5 + 1
            goto L49
        L7d:
            r2.append(r3)
            java.lang.String r1 = r2.toString()
            r0.append(r1)
            r1 = 93
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
