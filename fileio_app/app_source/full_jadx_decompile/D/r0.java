package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class r0 {

    /* renamed from: a  reason: collision with root package name */
    public static final float f849a = 0.0f;

    static {
            r0 = 16
            float r0 = (float) r0
            D.r0.f849a = r0
            return
    }

    public static final void a(S.q r25, kotlin.jvm.functions.Function2 r26, kotlin.jvm.functions.Function2 r27, kotlin.jvm.functions.Function2 r28, kotlin.jvm.functions.Function2 r29, int r30, long r31, long r33, r.T r35, O.o r36, G.C0113p r37, int r38) {
            r12 = r31
            r14 = r37
            r15 = r38
            r0 = 2
            r1 = -1219521777(0xffffffffb74f930f, float:-1.2372401E-5)
            r14.W(r1)
            r1 = r15 | 54
            r2 = r15 & 384(0x180, float:5.38E-43)
            r11 = r27
            if (r2 != 0) goto L21
            boolean r2 = r14.h(r11)
            if (r2 == 0) goto L1e
            r2 = 256(0x100, float:3.59E-43)
            goto L20
        L1e:
            r2 = 128(0x80, float:1.8E-43)
        L20:
            r1 = r1 | r2
        L21:
            r2 = 224256(0x36c00, float:3.1425E-40)
            r1 = r1 | r2
            r2 = 1572864(0x180000, float:2.204052E-39)
            r2 = r2 & r15
            if (r2 != 0) goto L36
            boolean r2 = r14.e(r12)
            if (r2 == 0) goto L33
            r2 = 1048576(0x100000, float:1.469368E-39)
            goto L35
        L33:
            r2 = 524288(0x80000, float:7.34684E-40)
        L35:
            r1 = r1 | r2
        L36:
            r2 = 12582912(0xc00000, float:1.7632415E-38)
            r3 = r15 & r2
            if (r3 != 0) goto L3f
            r3 = 4194304(0x400000, float:5.877472E-39)
            r1 = r1 | r3
        L3f:
            r3 = 100663296(0x6000000, float:2.4074124E-35)
            r3 = r3 & r15
            if (r3 != 0) goto L47
            r3 = 33554432(0x2000000, float:9.403955E-38)
            r1 = r1 | r3
        L47:
            r3 = 805306368(0x30000000, float:4.656613E-10)
            r3 = r3 & r15
            r10 = r36
            if (r3 != 0) goto L5a
            boolean r3 = r14.h(r10)
            if (r3 == 0) goto L57
            r3 = 536870912(0x20000000, float:1.0842022E-19)
            goto L59
        L57:
            r3 = 268435456(0x10000000, float:2.524355E-29)
        L59:
            r1 = r1 | r3
        L5a:
            r3 = 306783379(0x12492493, float:6.34695E-28)
            r3 = r3 & r1
            r4 = 306783378(0x12492492, float:6.3469493E-28)
            if (r3 != r4) goto L7d
            boolean r3 = r37.B()
            if (r3 != 0) goto L6a
            goto L7d
        L6a:
            r37.P()
            r1 = r25
            r2 = r26
            r4 = r28
            r5 = r29
            r6 = r30
            r9 = r33
            r11 = r35
            goto L151
        L7d:
            r37.R()
            r3 = r15 & 1
            r4 = -264241153(0xfffffffff03fffff, float:-2.3768447E29)
            if (r3 == 0) goto La3
            boolean r3 = r37.z()
            if (r3 == 0) goto L8e
            goto La3
        L8e:
            r37.P()
            r1 = r1 & r4
            r2 = r25
            r17 = r26
            r18 = r28
            r19 = r29
            r20 = r30
            r21 = r33
            r23 = r1
            r1 = r35
            goto Lc6
        La3:
            S.n r3 = S.n.f2860a
            O.o r5 = D.H.f569a
            O.o r6 = D.H.f570b
            O.o r7 = D.H.f571c
            long r8 = D.E.a(r12, r14)
            java.util.WeakHashMap r16 = r.U.f6466u
            r.U r2 = r.C0786b.e(r37)
            r1 = r1 & r4
            r.a r2 = r2.f6473g
            r20 = r0
            r23 = r1
            r1 = r2
            r2 = r3
            r17 = r5
            r18 = r6
            r19 = r7
            r21 = r8
        Lc6:
            r37.q()
            boolean r3 = r14.f(r1)
            java.lang.Object r4 = r37.K()
            G.W r5 = G.C0105l.f1474a
            if (r3 != 0) goto Ld7
            if (r4 != r5) goto Ldf
        Ld7:
            E.h r4 = new E.h
            r4.<init>(r1)
            r14.e0(r4)
        Ldf:
            r9 = r4
            E.h r9 = (E.h) r9
            boolean r3 = r14.f(r9)
            boolean r4 = r14.f(r1)
            r3 = r3 | r4
            java.lang.Object r4 = r37.K()
            if (r3 != 0) goto Lf3
            if (r4 != r5) goto Lfb
        Lf3:
            A.y r4 = new A.y
            r4.<init>(r9, r0, r1)
            r14.e0(r4)
        Lfb:
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            p0.h r0 = r.W.f6488a
            r0.n r0 = r0.C0834n.f6859k
            A.j0 r3 = new A.j0
            r5 = 3
            r3.<init>(r5, r4)
            S.q r0 = S.a.b(r2, r0, r3)
            D.n0 r8 = new D.n0
            r3 = r8
            r4 = r20
            r5 = r17
            r6 = r36
            r7 = r18
            r25 = r1
            r1 = r8
            r8 = r19
            r10 = r27
            r3.<init>(r4, r5, r6, r7, r8, r9, r10)
            r3 = -1979205334(0xffffffff8a07b92a, float:-6.534839E-33)
            O.o r8 = O.t.b(r3, r1, r14)
            int r1 = r23 >> 12
            r1 = r1 & 896(0x380, float:1.256E-42)
            r3 = 12582912(0xc00000, float:1.7632415E-38)
            r10 = r1 | r3
            r6 = 0
            r7 = 0
            r1 = 0
            r16 = 114(0x72, float:1.6E-43)
            r23 = r25
            r24 = r2
            r2 = r31
            r4 = r21
            r9 = r37
            r11 = r16
            D.z0.a(r0, r1, r2, r4, r6, r7, r8, r9, r10, r11)
            r2 = r17
            r4 = r18
            r5 = r19
            r6 = r20
            r9 = r21
            r11 = r23
            r1 = r24
        L151:
            G.s0 r14 = r37.t()
            if (r14 == 0) goto L168
            D.o0 r7 = new D.o0
            r0 = r7
            r3 = r27
            r15 = r7
            r7 = r31
            r12 = r36
            r13 = r38
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r9, r11, r12, r13)
            r14.f1552d = r15
        L168:
            return
    }

    public static final void b(int r19, kotlin.jvm.functions.Function2 r20, O.o r21, kotlin.jvm.functions.Function2 r22, kotlin.jvm.functions.Function2 r23, r.T r24, kotlin.jvm.functions.Function2 r25, G.C0113p r26, int r27) {
            r0 = r26
            r8 = r27
            r1 = -975511942(0xffffffffc5dade7a, float:-7003.8096)
            r0.W(r1)
            r1 = r8 & 6
            if (r1 != 0) goto L1b
            r1 = r19
            boolean r3 = r0.d(r1)
            if (r3 == 0) goto L18
            r3 = 4
            goto L19
        L18:
            r3 = 2
        L19:
            r3 = r3 | r8
            goto L1e
        L1b:
            r1 = r19
            r3 = r8
        L1e:
            r4 = r8 & 48
            r5 = 32
            if (r4 != 0) goto L32
            r4 = r20
            boolean r6 = r0.h(r4)
            if (r6 == 0) goto L2e
            r6 = r5
            goto L30
        L2e:
            r6 = 16
        L30:
            r3 = r3 | r6
            goto L34
        L32:
            r4 = r20
        L34:
            r6 = r8 & 384(0x180, float:5.38E-43)
            if (r6 != 0) goto L47
            r6 = r21
            boolean r9 = r0.h(r6)
            if (r9 == 0) goto L43
            r9 = 256(0x100, float:3.59E-43)
            goto L45
        L43:
            r9 = 128(0x80, float:1.8E-43)
        L45:
            r3 = r3 | r9
            goto L49
        L47:
            r6 = r21
        L49:
            r9 = r8 & 3072(0xc00, float:4.305E-42)
            r10 = 2048(0x800, float:2.87E-42)
            r15 = r22
            if (r9 != 0) goto L5c
            boolean r9 = r0.h(r15)
            if (r9 == 0) goto L59
            r9 = r10
            goto L5b
        L59:
            r9 = 1024(0x400, float:1.435E-42)
        L5b:
            r3 = r3 | r9
        L5c:
            r9 = r8 & 24576(0x6000, float:3.4438E-41)
            r11 = 16384(0x4000, float:2.2959E-41)
            r14 = r23
            if (r9 != 0) goto L6f
            boolean r9 = r0.h(r14)
            if (r9 == 0) goto L6c
            r9 = r11
            goto L6e
        L6c:
            r9 = 8192(0x2000, float:1.148E-41)
        L6e:
            r3 = r3 | r9
        L6f:
            r9 = 196608(0x30000, float:2.75506E-40)
            r9 = r9 & r8
            r12 = 131072(0x20000, float:1.83671E-40)
            r13 = r24
            if (r9 != 0) goto L83
            boolean r9 = r0.f(r13)
            if (r9 == 0) goto L80
            r9 = r12
            goto L82
        L80:
            r9 = 65536(0x10000, float:9.1835E-41)
        L82:
            r3 = r3 | r9
        L83:
            r9 = 1572864(0x180000, float:2.204052E-39)
            r9 = r9 & r8
            if (r9 != 0) goto L98
            r9 = r25
            boolean r17 = r0.h(r9)
            if (r17 == 0) goto L93
            r17 = 1048576(0x100000, float:1.469368E-39)
            goto L95
        L93:
            r17 = 524288(0x80000, float:7.34684E-40)
        L95:
            r3 = r3 | r17
            goto L9a
        L98:
            r9 = r25
        L9a:
            r17 = 599187(0x92493, float:8.3964E-40)
            r7 = r3 & r17
            r2 = 599186(0x92492, float:8.39638E-40)
            if (r7 != r2) goto Lb0
            boolean r2 = r26.B()
            if (r2 != 0) goto Lab
            goto Lb0
        Lab:
            r26.P()
            goto L121
        Lb0:
            r2 = r3 & 112(0x70, float:1.57E-43)
            r7 = 0
            r18 = 1
            if (r2 != r5) goto Lba
            r2 = r18
            goto Lbb
        Lba:
            r2 = r7
        Lbb:
            r5 = r3 & 7168(0x1c00, float:1.0045E-41)
            if (r5 != r10) goto Lc2
            r5 = r18
            goto Lc3
        Lc2:
            r5 = r7
        Lc3:
            r2 = r2 | r5
            r5 = 458752(0x70000, float:6.42848E-40)
            r5 = r5 & r3
            if (r5 != r12) goto Lcc
            r5 = r18
            goto Lcd
        Lcc:
            r5 = r7
        Lcd:
            r2 = r2 | r5
            r5 = 57344(0xe000, float:8.0356E-41)
            r5 = r5 & r3
            if (r5 != r11) goto Ld7
            r5 = r18
            goto Ld8
        Ld7:
            r5 = r7
        Ld8:
            r2 = r2 | r5
            r5 = r3 & 14
            r10 = 4
            if (r5 != r10) goto Le1
            r5 = r18
            goto Le2
        Le1:
            r5 = r7
        Le2:
            r2 = r2 | r5
            r5 = 3670016(0x380000, float:5.142788E-39)
            r5 = r5 & r3
            r10 = 1048576(0x100000, float:1.469368E-39)
            if (r5 != r10) goto Led
            r5 = r18
            goto Lee
        Led:
            r5 = r7
        Lee:
            r2 = r2 | r5
            r3 = r3 & 896(0x380, float:1.256E-42)
            r5 = 256(0x100, float:3.59E-43)
            if (r3 != r5) goto Lf6
            goto Lf8
        Lf6:
            r18 = r7
        Lf8:
            r2 = r2 | r18
            java.lang.Object r3 = r26.K()
            if (r2 != 0) goto L104
            G.W r2 = G.C0105l.f1474a
            if (r3 != r2) goto L11b
        L104:
            D.n0 r3 = new D.n0
            r9 = r3
            r10 = r20
            r11 = r22
            r12 = r23
            r13 = r19
            r14 = r24
            r15 = r25
            r16 = r21
            r9.<init>(r10, r11, r12, r13, r14, r15, r16)
            r0.e0(r3)
        L11b:
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r2 = 0
            o0.AbstractC0542S.b(r2, r3, r0, r7)
        L121:
            G.s0 r9 = r26.t()
            if (r9 == 0) goto L13f
            D.q0 r10 = new D.q0
            r0 = r10
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            r7 = r25
            r8 = r27
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r9.f1552d = r10
        L13f:
            return
    }
}
