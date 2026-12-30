package z0;
/* renamed from: z0.A  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0997A {

    /* renamed from: a  reason: collision with root package name */
    public static final long f8079a = 0;

    /* renamed from: b  reason: collision with root package name */
    public static final long f8080b = 0;

    /* renamed from: c  reason: collision with root package name */
    public static final long f8081c = 0;

    /* renamed from: d  reason: collision with root package name */
    public static final K0.k f8082d = null;

    static {
            r0 = 14
            long r0 = F1.a.O(r0)
            z0.AbstractC0997A.f8079a = r0
            r0 = 0
            long r0 = F1.a.O(r0)
            z0.AbstractC0997A.f8080b = r0
            long r0 = Z.C0218t.f3287f
            z0.AbstractC0997A.f8081c = r0
            long r0 = Z.C0218t.f3283b
            r2 = 16
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 == 0) goto L21
            K0.c r2 = new K0.c
            r2.<init>(r0)
            goto L23
        L21:
            K0.j r2 = K0.j.f1835a
        L23:
            z0.AbstractC0997A.f8082d = r2
            return
    }

    public static final z0.z a(z0.z r19, long r20, Z.J r22, float r23, long r24, E0.l r26, E0.j r27, E0.k r28, E0.r r29, java.lang.String r30, long r31, K0.a r33, K0.l r34, G0.b r35, long r36, K0.h r38, Z.N r39, b0.AbstractC0274c r40) {
            r0 = r19
            r1 = r20
            r3 = r22
            r4 = r23
            r5 = r26
            r6 = r27
            r7 = r28
            r8 = r29
            r9 = r30
            r10 = r33
            r11 = r34
            r12 = r35
            r13 = r36
            r15 = r38
            boolean r16 = F1.a.Q(r24)
            r17 = 16
            if (r16 != 0) goto L37
            long r13 = r0.f8254b
            r11 = r24
            boolean r13 = L0.m.a(r11, r13)
            if (r13 == 0) goto L2f
            goto L39
        L2f:
            r13 = r34
        L31:
            r11 = r36
        L33:
            r15 = r40
            goto Lf8
        L37:
            r11 = r24
        L39:
            if (r3 != 0) goto L4b
            int r13 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
            if (r13 == 0) goto L4b
            K0.k r13 = r0.f8253a
            long r13 = r13.b()
            boolean r13 = Z.C0218t.c(r1, r13)
            if (r13 == 0) goto L2f
        L4b:
            if (r6 == 0) goto L55
            E0.j r13 = r0.f8256d
            boolean r13 = r6.equals(r13)
            if (r13 == 0) goto L2f
        L55:
            if (r5 == 0) goto L5f
            E0.l r13 = r0.f8255c
            boolean r13 = r5.equals(r13)
            if (r13 == 0) goto L2f
        L5f:
            if (r8 == 0) goto L65
            E0.r r13 = r0.f8258f
            if (r8 != r13) goto L2f
        L65:
            boolean r13 = F1.a.Q(r31)
            if (r13 != 0) goto L76
            long r13 = r0.f8260h
            r11 = r31
            boolean r13 = L0.m.a(r11, r13)
            if (r13 == 0) goto L2f
            goto L78
        L76:
            r11 = r31
        L78:
            if (r15 == 0) goto L82
            K0.h r13 = r0.f8265m
            boolean r13 = r15.equals(r13)
            if (r13 == 0) goto L2f
        L82:
            K0.k r13 = r0.f8253a
            Z.J r13 = r13.c()
            boolean r13 = D1.i.a(r3, r13)
            if (r13 == 0) goto L2f
            if (r3 == 0) goto L9a
            K0.k r13 = r0.f8253a
            float r13 = r13.a()
            int r13 = (r4 > r13 ? 1 : (r4 == r13 ? 0 : -1))
            if (r13 != 0) goto L2f
        L9a:
            if (r7 == 0) goto La4
            E0.k r13 = r0.f8257e
            boolean r13 = r7.equals(r13)
            if (r13 == 0) goto L2f
        La4:
            if (r9 == 0) goto Lae
            java.lang.String r13 = r0.f8259g
            boolean r13 = r9.equals(r13)
            if (r13 == 0) goto L2f
        Lae:
            if (r10 == 0) goto Lb8
            K0.a r13 = r0.f8261i
            boolean r13 = r10.equals(r13)
            if (r13 == 0) goto L2f
        Lb8:
            r13 = r34
            if (r13 == 0) goto Lc4
            K0.l r14 = r0.f8262j
            boolean r14 = r13.equals(r14)
            if (r14 == 0) goto L31
        Lc4:
            r14 = r35
            if (r14 == 0) goto Ld0
            G0.b r11 = r0.f8263k
            boolean r11 = r14.equals(r11)
            if (r11 == 0) goto L31
        Ld0:
            r11 = r36
            int r16 = (r11 > r17 ? 1 : (r11 == r17 ? 0 : -1))
            if (r16 == 0) goto Lde
            long r14 = r0.f8264l
            boolean r14 = Z.C0218t.c(r11, r14)
            if (r14 == 0) goto L33
        Lde:
            r14 = r39
            if (r14 == 0) goto Lea
            Z.N r15 = r0.f8266n
            boolean r15 = r14.equals(r15)
            if (r15 == 0) goto L33
        Lea:
            r15 = r40
            if (r15 == 0) goto Lf7
            b0.c r14 = r0.f8267o
            boolean r14 = r15.equals(r14)
            if (r14 != 0) goto Lf7
            goto Lf8
        Lf7:
            return r0
        Lf8:
            K0.j r14 = K0.j.f1835a
            if (r3 == 0) goto L129
            boolean r1 = r3 instanceof Z.Q
            if (r1 == 0) goto L115
            r1 = r3
            Z.Q r1 = (Z.Q) r1
            long r1 = r1.f3250e
            long r1 = a.AbstractC0220a.J(r4, r1)
            int r3 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
            if (r3 == 0) goto L113
            K0.c r3 = new K0.c
            r3.<init>(r1)
            goto L132
        L113:
            r3 = r14
            goto L132
        L115:
            boolean r1 = r3 instanceof Z.M
            if (r1 == 0) goto L123
            K0.b r1 = new K0.b
            r2 = r3
            Z.M r2 = (Z.M) r2
            r1.<init>(r2, r4)
            r3 = r1
            goto L132
        L123:
            M1.o r0 = new M1.o
            r0.<init>()
            throw r0
        L129:
            int r3 = (r1 > r17 ? 1 : (r1 == r17 ? 0 : -1))
            if (r3 == 0) goto L113
            K0.c r3 = new K0.c
            r3.<init>(r1)
        L132:
            K0.k r1 = r0.f8253a
            r1.getClass()
            boolean r2 = r3 instanceof K0.b
            if (r2 == 0) goto L159
            boolean r4 = r1 instanceof K0.b
            if (r4 == 0) goto L159
            K0.b r2 = new K0.b
            r4 = r3
            K0.b r4 = (K0.b) r4
            K0.b r3 = (K0.b) r3
            float r3 = r3.f1818b
            boolean r14 = java.lang.Float.isNaN(r3)
            if (r14 == 0) goto L152
            float r3 = r1.a()
        L152:
            Z.M r1 = r4.f1817a
            r2.<init>(r1, r3)
            r3 = r2
            goto L16e
        L159:
            if (r2 == 0) goto L160
            boolean r4 = r1 instanceof K0.b
            if (r4 != 0) goto L160
            goto L16e
        L160:
            if (r2 != 0) goto L168
            boolean r2 = r1 instanceof K0.b
            if (r2 == 0) goto L168
        L166:
            r3 = r1
            goto L16e
        L168:
            boolean r2 = r3.equals(r14)
            if (r2 != 0) goto L166
        L16e:
            if (r8 != 0) goto L173
            E0.r r1 = r0.f8258f
            goto L174
        L173:
            r1 = r8
        L174:
            boolean r2 = F1.a.Q(r24)
            r29 = r1
            if (r2 != 0) goto L17f
            r1 = r24
            goto L181
        L17f:
            long r1 = r0.f8254b
        L181:
            if (r5 != 0) goto L186
            E0.l r4 = r0.f8255c
            goto L187
        L186:
            r4 = r5
        L187:
            if (r6 != 0) goto L18c
            E0.j r5 = r0.f8256d
            goto L18d
        L18c:
            r5 = r6
        L18d:
            if (r7 != 0) goto L192
            E0.k r6 = r0.f8257e
            goto L193
        L192:
            r6 = r7
        L193:
            if (r9 != 0) goto L198
            java.lang.String r7 = r0.f8259g
            goto L199
        L198:
            r7 = r9
        L199:
            boolean r8 = F1.a.Q(r31)
            if (r8 != 0) goto L1a2
            r8 = r31
            goto L1a4
        L1a2:
            long r8 = r0.f8260h
        L1a4:
            if (r10 != 0) goto L1a8
            K0.a r10 = r0.f8261i
        L1a8:
            if (r13 != 0) goto L1ac
            K0.l r13 = r0.f8262j
        L1ac:
            if (r35 != 0) goto L1b1
            G0.b r14 = r0.f8263k
            goto L1b3
        L1b1:
            r14 = r35
        L1b3:
            int r16 = (r11 > r17 ? 1 : (r11 == r17 ? 0 : -1))
            if (r16 == 0) goto L1b8
            goto L1ba
        L1b8:
            long r11 = r0.f8264l
        L1ba:
            r33 = r11
            if (r38 != 0) goto L1c1
            K0.h r11 = r0.f8265m
            goto L1c3
        L1c1:
            r11 = r38
        L1c3:
            if (r39 != 0) goto L1c8
            Z.N r12 = r0.f8266n
            goto L1ca
        L1c8:
            r12 = r39
        L1ca:
            if (r15 != 0) goto L1cf
            b0.c r0 = r0.f8267o
            r15 = r0
        L1cf:
            z0.z r0 = new z0.z
            r19 = r0
            r20 = r3
            r21 = r1
            r23 = r4
            r24 = r5
            r25 = r6
            r26 = r29
            r27 = r7
            r28 = r8
            r30 = r10
            r31 = r13
            r32 = r14
            r35 = r11
            r36 = r12
            r37 = r15
            r19.<init>(r20, r21, r23, r24, r25, r26, r27, r28, r30, r31, r32, r33, r35, r36, r37)
            return r0
    }
}
