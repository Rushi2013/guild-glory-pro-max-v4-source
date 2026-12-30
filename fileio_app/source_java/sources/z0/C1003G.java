package z0;
/* renamed from: z0.G  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C1003G {

    /* renamed from: d  reason: collision with root package name */
    public static final z0.C1003G f8108d = null;

    /* renamed from: a  reason: collision with root package name */
    public final z0.z f8109a;

    /* renamed from: b  reason: collision with root package name */
    public final z0.r f8110b;

    /* renamed from: c  reason: collision with root package name */
    public final z0.u f8111c;

    static {
            z0.G r13 = new z0.G
            r9 = 0
            r10 = 0
            r1 = 0
            r3 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r12 = 16777215(0xffffff, float:2.3509886E-38)
            r0 = r13
            r0.<init>(r1, r3, r5, r6, r7, r9, r10, r12)
            z0.C1003G.f8108d = r13
            return
    }

    public C1003G(long r26, long r28, E0.l r30, E0.n r31, long r32, int r34, long r35, int r37) {
            r25 = this;
            r0 = r37
            r1 = r0 & 1
            if (r1 == 0) goto La
            long r1 = Z.C0218t.f3288g
            r4 = r1
            goto Lc
        La:
            r4 = r26
        Lc:
            r1 = r0 & 2
            if (r1 == 0) goto L14
            long r1 = L0.m.f1922c
            r6 = r1
            goto L16
        L14:
            r6 = r28
        L16:
            r1 = r0 & 4
            r2 = 0
            if (r1 == 0) goto L1d
            r8 = r2
            goto L1f
        L1d:
            r8 = r30
        L1f:
            r1 = r0 & 32
            if (r1 == 0) goto L25
            r11 = r2
            goto L27
        L25:
            r11 = r31
        L27:
            r1 = r0 & 128(0x80, float:1.8E-43)
            if (r1 == 0) goto L2f
            long r9 = L0.m.f1922c
            r13 = r9
            goto L31
        L2f:
            r13 = r32
        L31:
            long r18 = Z.C0218t.f3288g
            r1 = 32768(0x8000, float:4.5918E-41)
            r1 = r1 & r0
            if (r1 == 0) goto L3c
            r1 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L3e
        L3c:
            r1 = r34
        L3e:
            r3 = 131072(0x20000, float:1.83671E-40)
            r0 = r0 & r3
            if (r0 == 0) goto L48
            long r9 = L0.m.f1922c
            r23 = r9
            goto L4a
        L48:
            r23 = r35
        L4a:
            z0.z r0 = new z0.z
            r9 = 0
            r10 = 0
            r12 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r3 = r0
            r3.<init>(r4, r6, r8, r9, r10, r11, r12, r13, r15, r16, r17, r18, r20, r21, r22)
            z0.r r3 = new z0.r
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            r9 = 0
            r26 = r3
            r27 = r1
            r28 = r4
            r29 = r23
            r31 = r5
            r32 = r2
            r33 = r6
            r34 = r7
            r35 = r8
            r36 = r9
            r26.<init>(r27, r28, r29, r31, r32, r33, r34, r35, r36)
            r1 = 0
            r2 = r25
            r2.<init>(r0, r3, r1)
            return
    }

    public C1003G(z0.z r3, z0.r r4) {
            r2 = this;
            r3.getClass()
            z0.t r0 = r4.f8177e
            if (r0 != 0) goto L9
            r0 = 0
            goto Lf
        L9:
            z0.u r1 = new z0.u
            r1.<init>(r0)
            r0 = r1
        Lf:
            r2.<init>(r3, r4, r0)
            return
    }

    public C1003G(z0.z r1, z0.r r2, z0.u r3) {
            r0 = this;
            r0.<init>()
            r0.f8109a = r1
            r0.f8110b = r2
            r0.f8111c = r3
            return
    }

    public static z0.C1003G a(z0.C1003G r35, long r36, E0.l r38, E0.r r39, long r40, long r42, z0.u r44, K0.e r45, int r46) {
            r0 = r35
            r1 = r46
            z0.z r2 = r0.f8109a
            K0.k r2 = r2.f8253a
            long r2 = r2.b()
            r4 = r1 & 2
            if (r4 == 0) goto L16
            z0.z r4 = r0.f8109a
            long r4 = r4.f8254b
            r8 = r4
            goto L18
        L16:
            r8 = r36
        L18:
            r4 = r1 & 4
            if (r4 == 0) goto L22
            z0.z r4 = r0.f8109a
            E0.l r4 = r4.f8255c
            r10 = r4
            goto L24
        L22:
            r10 = r38
        L24:
            z0.z r4 = r0.f8109a
            E0.j r11 = r4.f8256d
            E0.k r12 = r4.f8257e
            r5 = r1 & 32
            if (r5 == 0) goto L32
            E0.r r5 = r4.f8258f
            r13 = r5
            goto L34
        L32:
            r13 = r39
        L34:
            java.lang.String r14 = r4.f8259g
            r5 = r1 & 128(0x80, float:1.8E-43)
            if (r5 == 0) goto L3e
            long r5 = r4.f8260h
            r15 = r5
            goto L40
        L3e:
            r15 = r40
        L40:
            K0.a r5 = r4.f8261i
            K0.l r7 = r4.f8262j
            G0.b r6 = r4.f8263k
            r17 = r14
            r36 = r15
            long r14 = r4.f8264l
            r18 = r5
            K0.h r5 = r4.f8265m
            r22 = r5
            Z.N r5 = r4.f8266n
            r23 = r5
            b0.c r5 = r4.f8267o
            r16 = r6
            z0.r r6 = r0.f8110b
            r24 = r5
            int r5 = r6.f8173a
            r25 = r5
            int r5 = r6.f8174b
            r19 = 131072(0x20000, float:1.83671E-40)
            r19 = r1 & r19
            if (r19 == 0) goto L71
            r19 = r14
            long r14 = r6.f8175c
            r27 = r14
            goto L75
        L71:
            r19 = r14
            r27 = r42
        L75:
            K0.m r15 = r6.f8176d
            r14 = 524288(0x80000, float:7.34684E-40)
            r14 = r14 & r1
            if (r14 == 0) goto L7f
            z0.u r0 = r0.f8111c
            goto L81
        L7f:
            r0 = r44
        L81:
            r14 = 1048576(0x100000, float:1.469368E-39)
            r1 = r1 & r14
            if (r1 == 0) goto L8b
            K0.e r1 = r6.f8178f
            r31 = r1
            goto L8d
        L8b:
            r31 = r45
        L8d:
            int r1 = r6.f8179g
            int r14 = r6.f8180h
            K0.n r6 = r6.f8181i
            r32 = r1
            z0.G r1 = new z0.G
            r35 = r1
            z0.z r1 = new z0.z
            r21 = r6
            K0.k r6 = r4.f8253a
            r26 = r7
            long r6 = r6.b()
            boolean r6 = Z.C0218t.c(r2, r6)
            if (r6 == 0) goto Lb3
            K0.k r2 = r4.f8253a
            r7 = r2
        Lae:
            r2 = r16
            r3 = r21
            goto Lc3
        Lb3:
            r6 = 16
            int r4 = (r2 > r6 ? 1 : (r2 == r6 ? 0 : -1))
            if (r4 == 0) goto Lbf
            K0.c r4 = new K0.c
            r4.<init>(r2)
            goto Lc1
        Lbf:
            K0.j r4 = K0.j.f1835a
        Lc1:
            r7 = r4
            goto Lae
        Lc3:
            r6 = r1
            r4 = r26
            r33 = r14
            r20 = r19
            r14 = r17
            r29 = r15
            r15 = r36
            r17 = r18
            r18 = r4
            r19 = r2
            r6.<init>(r7, r8, r10, r11, r12, r13, r14, r15, r17, r18, r19, r20, r22, r23, r24)
            z0.r r2 = new z0.r
            if (r0 == 0) goto Le2
            z0.t r4 = r0.f8184a
        Ldf:
            r30 = r4
            goto Le4
        Le2:
            r4 = 0
            goto Ldf
        Le4:
            r24 = r2
            r26 = r5
            r34 = r3
            r24.<init>(r25, r26, r27, r29, r30, r31, r32, r33, r34)
            r3 = r35
            r3.<init>(r1, r2, r0)
            return r3
    }

    public static z0.C1003G e(z0.C1003G r28, long r29, long r31, E0.l r33, E0.j r34, E0.r r35, long r36, K0.h r38, int r39, long r40, int r42) {
            r0 = r28
            r1 = r42
            r2 = r1 & 2
            if (r2 == 0) goto Lc
            long r2 = L0.m.f1922c
            r9 = r2
            goto Le
        Lc:
            r9 = r31
        Le:
            r2 = r1 & 4
            r3 = 0
            if (r2 == 0) goto L15
            r11 = r3
            goto L17
        L15:
            r11 = r33
        L17:
            r2 = r1 & 8
            if (r2 == 0) goto L1d
            r12 = r3
            goto L1f
        L1d:
            r12 = r34
        L1f:
            r2 = r1 & 32
            if (r2 == 0) goto L25
            r14 = r3
            goto L27
        L25:
            r14 = r35
        L27:
            r2 = r1 & 128(0x80, float:1.8E-43)
            if (r2 == 0) goto L30
            long r4 = L0.m.f1922c
            r16 = r4
            goto L32
        L30:
            r16 = r36
        L32:
            long r21 = Z.C0218t.f3288g
            r2 = r1 & 4096(0x1000, float:5.74E-42)
            if (r2 == 0) goto L3b
            r23 = r3
            goto L3d
        L3b:
            r23 = r38
        L3d:
            r2 = 32768(0x8000, float:4.5918E-41)
            r2 = r2 & r1
            if (r2 == 0) goto L46
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            goto L48
        L46:
            r2 = r39
        L48:
            r4 = 131072(0x20000, float:1.83671E-40)
            r1 = r1 & r4
            if (r1 == 0) goto L52
            long r4 = L0.m.f1922c
            r26 = r4
            goto L54
        L52:
            r26 = r40
        L54:
            z0.z r4 = r0.f8109a
            r8 = 2143289344(0x7fc00000, float:NaN)
            r7 = 0
            r13 = 0
            r15 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r24 = 0
            r25 = 0
            r5 = r29
            z0.z r1 = z0.AbstractC0997A.a(r4, r5, r7, r8, r9, r11, r12, r13, r14, r15, r16, r18, r19, r20, r21, r23, r24, r25)
            z0.r r4 = r0.f8110b
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = -2147483648(0xffffffff80000000, float:-0.0)
            r10 = 0
            r29 = r4
            r30 = r2
            r31 = r5
            r32 = r26
            r34 = r6
            r35 = r3
            r36 = r7
            r37 = r8
            r38 = r9
            r39 = r10
            z0.r r2 = z0.s.a(r29, r30, r31, r32, r34, r35, r36, r37, r38, r39)
            z0.z r3 = r0.f8109a
            if (r3 != r1) goto L96
            z0.r r3 = r0.f8110b
            if (r3 != r2) goto L96
            goto L9b
        L96:
            z0.G r0 = new z0.G
            r0.<init>(r1, r2)
        L9b:
            return r0
    }

    public final long b() {
            r2 = this;
            z0.z r0 = r2.f8109a
            K0.k r0 = r0.f8253a
            long r0 = r0.b()
            return r0
    }

    public final boolean c(z0.C1003G r3) {
            r2 = this;
            if (r2 == r3) goto L19
            z0.r r0 = r3.f8110b
            z0.r r1 = r2.f8110b
            boolean r0 = D1.i.a(r1, r0)
            if (r0 == 0) goto L17
            z0.z r0 = r2.f8109a
            z0.z r3 = r3.f8109a
            boolean r3 = r0.a(r3)
            if (r3 == 0) goto L17
            goto L19
        L17:
            r3 = 0
            goto L1a
        L19:
            r3 = 1
        L1a:
            return r3
    }

    public final z0.C1003G d(z0.C1003G r4) {
            r3 = this;
            if (r4 == 0) goto L21
            z0.G r0 = z0.C1003G.f8108d
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Lb
            goto L21
        Lb:
            z0.G r0 = new z0.G
            z0.z r1 = r3.f8109a
            z0.z r2 = r4.f8109a
            z0.z r1 = r1.c(r2)
            z0.r r2 = r3.f8110b
            z0.r r4 = r4.f8110b
            z0.r r4 = r2.a(r4)
            r0.<init>(r1, r4)
            return r0
        L21:
            return r3
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof z0.C1003G
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            z0.G r5 = (z0.C1003G) r5
            z0.z r1 = r5.f8109a
            z0.z r3 = r4.f8109a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            z0.r r1 = r4.f8110b
            z0.r r3 = r5.f8110b
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            z0.u r1 = r4.f8111c
            z0.u r5 = r5.f8111c
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L2d
            return r2
        L2d:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            z0.z r0 = r2.f8109a
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            z0.r r1 = r2.f8110b
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            z0.u r0 = r2.f8111c
            if (r0 == 0) goto L1a
            int r0 = r0.hashCode()
            goto L1b
        L1a:
            r0 = 0
        L1b:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r5 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "TextStyle(color="
            r0.<init>(r1)
            long r1 = r5.b()
            java.lang.String r1 = Z.C0218t.i(r1)
            r0.append(r1)
            java.lang.String r1 = ", brush="
            r0.append(r1)
            z0.z r1 = r5.f8109a
            K0.k r2 = r1.f8253a
            Z.J r2 = r2.c()
            r0.append(r2)
            java.lang.String r2 = ", alpha="
            r0.append(r2)
            K0.k r2 = r1.f8253a
            float r2 = r2.a()
            r0.append(r2)
            java.lang.String r2 = ", fontSize="
            r0.append(r2)
            long r2 = r1.f8254b
            java.lang.String r2 = L0.m.d(r2)
            r0.append(r2)
            java.lang.String r2 = ", fontWeight="
            r0.append(r2)
            E0.l r2 = r1.f8255c
            r0.append(r2)
            java.lang.String r2 = ", fontStyle="
            r0.append(r2)
            E0.j r2 = r1.f8256d
            r0.append(r2)
            java.lang.String r2 = ", fontSynthesis="
            r0.append(r2)
            E0.k r2 = r1.f8257e
            r0.append(r2)
            java.lang.String r2 = ", fontFamily="
            r0.append(r2)
            E0.r r2 = r1.f8258f
            r0.append(r2)
            java.lang.String r2 = ", fontFeatureSettings="
            r0.append(r2)
            java.lang.String r2 = r1.f8259g
            r0.append(r2)
            java.lang.String r2 = ", letterSpacing="
            r0.append(r2)
            long r2 = r1.f8260h
            java.lang.String r2 = L0.m.d(r2)
            r0.append(r2)
            java.lang.String r2 = ", baselineShift="
            r0.append(r2)
            K0.a r2 = r1.f8261i
            r0.append(r2)
            java.lang.String r2 = ", textGeometricTransform="
            r0.append(r2)
            K0.l r2 = r1.f8262j
            r0.append(r2)
            java.lang.String r2 = ", localeList="
            r0.append(r2)
            G0.b r2 = r1.f8263k
            r0.append(r2)
            java.lang.String r2 = ", background="
            r0.append(r2)
            long r2 = r1.f8264l
            java.lang.String r4 = ", textDecoration="
            A.AbstractC0016m.l(r2, r0, r4)
            K0.h r2 = r1.f8265m
            r0.append(r2)
            java.lang.String r2 = ", shadow="
            r0.append(r2)
            Z.N r2 = r1.f8266n
            r0.append(r2)
            java.lang.String r2 = ", drawStyle="
            r0.append(r2)
            b0.c r1 = r1.f8267o
            r0.append(r1)
            java.lang.String r1 = ", textAlign="
            r0.append(r1)
            z0.r r1 = r5.f8110b
            int r2 = r1.f8173a
            java.lang.String r2 = K0.g.b(r2)
            r0.append(r2)
            java.lang.String r2 = ", textDirection="
            r0.append(r2)
            int r2 = r1.f8174b
            java.lang.String r2 = K0.i.b(r2)
            r0.append(r2)
            java.lang.String r2 = ", lineHeight="
            r0.append(r2)
            long r2 = r1.f8175c
            java.lang.String r2 = L0.m.d(r2)
            r0.append(r2)
            java.lang.String r2 = ", textIndent="
            r0.append(r2)
            K0.m r2 = r1.f8176d
            r0.append(r2)
            java.lang.String r2 = ", platformStyle="
            r0.append(r2)
            z0.u r2 = r5.f8111c
            r0.append(r2)
            java.lang.String r2 = ", lineHeightStyle="
            r0.append(r2)
            K0.e r2 = r1.f8178f
            r0.append(r2)
            java.lang.String r2 = ", lineBreak="
            r0.append(r2)
            int r2 = r1.f8179g
            java.lang.String r2 = F1.a.i0(r2)
            r0.append(r2)
            java.lang.String r2 = ", hyphens="
            r0.append(r2)
            int r2 = r1.f8180h
            java.lang.String r2 = F1.a.h0(r2)
            r0.append(r2)
            java.lang.String r2 = ", textMotion="
            r0.append(r2)
            K0.n r1 = r1.f8181i
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
