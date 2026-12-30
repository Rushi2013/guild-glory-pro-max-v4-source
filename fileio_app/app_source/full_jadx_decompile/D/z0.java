package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class z0 {

    /* renamed from: a  reason: collision with root package name */
    public static final G.C0130z f906a = null;

    static {
            D.D r0 = D.D.f541o
            G.W r1 = G.W.f1429i
            G.z r2 = new G.z
            r2.<init>(r1, r0)
            D.z0.f906a = r2
            return
    }

    public static final void a(S.q r12, Z.O r13, long r14, long r16, float r18, float r19, O.o r20, G.C0113p r21, int r22, int r23) {
            r0 = r21
            r1 = r23 & 1
            if (r1 == 0) goto La
            S.n r1 = S.n.f2860a
            r3 = r1
            goto Lb
        La:
            r3 = r12
        Lb:
            r1 = r23 & 2
            if (r1 == 0) goto L13
            E0.a r1 = Z.J.f3203a
            r4 = r1
            goto L14
        L13:
            r4 = r13
        L14:
            r1 = r23 & 8
            r5 = r14
            if (r1 == 0) goto L1e
            long r1 = D.E.a(r14, r0)
            goto L20
        L1e:
            r1 = r16
        L20:
            r7 = r23 & 16
            r8 = 0
            if (r7 == 0) goto L27
            float r7 = (float) r8
            goto L29
        L27:
            r7 = r18
        L29:
            r9 = r23 & 32
            if (r9 == 0) goto L2f
            float r8 = (float) r8
            goto L31
        L2f:
            r8 = r19
        L31:
            G.z r9 = D.z0.f906a
            java.lang.Object r10 = r0.k(r9)
            L0.e r10 = (L0.e) r10
            float r10 = r10.f1907d
            float r7 = r7 + r10
            G.z r10 = D.I.f572a
            Z.t r11 = new Z.t
            r11.<init>(r1)
            G.q0 r1 = r10.a(r11)
            L0.e r2 = new L0.e
            r2.<init>(r7)
            G.q0 r2 = r9.a(r2)
            G.q0[] r1 = new G.C0116q0[]{r1, r2}
            D.x0 r10 = new D.x0
            r2 = r10
            r5 = r14
            r9 = r20
            r2.<init>(r3, r4, r5, r7, r8, r9)
            r2 = -70914509(0xfffffffffbc5ee33, float:-2.0554275E36)
            O.o r2 = O.t.b(r2, r10, r0)
            r3 = 56
            G.C0089d.b(r1, r2, r0, r3)
            return
    }

    public static final S.q b(S.q r8, Z.O r9, long r10, float r12) {
            r0 = 0
            int r0 = (r12 > r0 ? 1 : (r12 == r0 ? 0 : -1))
            S.n r7 = S.n.f2860a
            if (r0 <= 0) goto L14
            r5 = 0
            r6 = 124895(0x1e7df, float:1.75015E-40)
            r2 = 0
            r1 = r7
            r3 = r12
            r4 = r9
            S.q r12 = androidx.compose.ui.graphics.a.b(r1, r2, r3, r4, r5, r6)
            goto L15
        L14:
            r12 = r7
        L15:
            S.q r8 = r8.i(r12)
            S.q r8 = r8.i(r7)
            S.q r8 = androidx.compose.foundation.a.b(r8, r10, r9)
            S.q r8 = a.AbstractC0220a.p(r8, r9)
            return r8
    }

    public static final long c(long r20, float r22, G.C0113p r23) {
            r0 = r22
            r1 = r23
            G.T0 r2 = D.E.f560a
            java.lang.Object r2 = r1.k(r2)
            D.C r2 = (D.C) r2
            G.T0 r3 = D.E.f561b
            java.lang.Object r1 = r1.k(r3)
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            boolean r1 = r1.booleanValue()
            long r3 = r2.f520p
            r5 = r20
            boolean r3 = Z.C0218t.c(r5, r3)
            if (r3 == 0) goto L1df
            if (r1 == 0) goto L1df
            r1 = 0
            float r3 = (float) r1
            boolean r3 = L0.e.a(r0, r3)
            long r4 = r2.f520p
            if (r3 == 0) goto L31
            r0 = r4
            goto L1e0
        L31:
            r3 = 1
            float r6 = (float) r3
            float r0 = r0 + r6
            double r6 = (double) r0
            double r6 = java.lang.Math.log(r6)
            float r0 = (float) r6
            r6 = 1083179008(0x40900000, float:4.5)
            float r0 = r0 * r6
            r6 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 + r6
            r6 = 1120403456(0x42c80000, float:100.0)
            float r0 = r0 / r6
            long r6 = r2.f524t
            long r6 = Z.C0218t.b(r0, r6)
            a0.c r0 = Z.C0218t.f(r4)
            long r6 = Z.C0218t.a(r6, r0)
            float r0 = Z.C0218t.d(r4)
            float r2 = Z.C0218t.d(r6)
            r8 = 1065353216(0x3f800000, float:1.0)
            float r9 = r8 - r2
            float r10 = r0 * r9
            float r10 = r10 + r2
            float r11 = Z.C0218t.h(r6)
            float r12 = Z.C0218t.h(r4)
            r13 = 0
            int r14 = (r10 > r13 ? 1 : (r10 == r13 ? 0 : -1))
            if (r14 != 0) goto L6f
            r12 = r13
            goto L74
        L6f:
            float r11 = r11 * r2
            float r12 = r12 * r0
            float r12 = r12 * r9
            float r12 = r12 + r11
            float r12 = r12 / r10
        L74:
            float r11 = Z.C0218t.g(r6)
            float r15 = Z.C0218t.g(r4)
            if (r14 != 0) goto L80
            r15 = r13
            goto L85
        L80:
            float r11 = r11 * r2
            float r15 = r15 * r0
            float r15 = r15 * r9
            float r15 = r15 + r11
            float r15 = r15 / r10
        L85:
            float r6 = Z.C0218t.e(r6)
            float r7 = Z.C0218t.e(r4)
            if (r14 != 0) goto L91
            r7 = r13
            goto L96
        L91:
            float r6 = r6 * r2
            float r7 = r7 * r0
            float r7 = r7 * r9
            float r7 = r7 + r6
            float r7 = r7 / r10
        L96:
            a0.c r0 = Z.C0218t.f(r4)
            boolean r2 = r0.c()
            r4 = 32
            r5 = 16
            r6 = 1056964608(0x3f000000, float:0.5)
            if (r2 == 0) goto Lc0
            r0 = 1132396544(0x437f0000, float:255.0)
            float r10 = r10 * r0
            float r10 = r10 + r6
            int r1 = (int) r10
            int r1 = r1 << 24
            float r12 = r12 * r0
            float r12 = r12 + r6
            int r2 = (int) r12
            int r2 = r2 << r5
            r1 = r1 | r2
            float r15 = r15 * r0
            float r15 = r15 + r6
            int r2 = (int) r15
            int r2 = r2 << 8
            r1 = r1 | r2
            float r7 = r7 * r0
            float r7 = r7 + r6
            int r0 = (int) r7
            r0 = r0 | r1
            long r0 = (long) r0
            long r0 = r0 << r4
            goto L1e0
        Lc0:
            int r2 = java.lang.Float.floatToRawIntBits(r12)
            int r9 = r2 >>> 31
            int r11 = r2 >>> 23
            r12 = 255(0xff, float:3.57E-43)
            r11 = r11 & r12
            r14 = 8388607(0x7fffff, float:1.1754942E-38)
            r16 = r2 & r14
            r1 = 31
            r17 = 8388608(0x800000, float:1.1754944E-38)
            r5 = -10
            r18 = 49
            r19 = 512(0x200, float:7.17E-43)
            if (r11 != r12) goto Le4
            if (r16 == 0) goto Le1
            r2 = r19
            goto Le2
        Le1:
            r2 = 0
        Le2:
            r11 = r1
            goto L113
        Le4:
            int r11 = r11 + (-112)
            if (r11 < r1) goto Lec
            r11 = r18
            r2 = 0
            goto L113
        Lec:
            if (r11 > 0) goto L101
            if (r11 < r5) goto Lff
            r2 = r16 | r17
            int r11 = 1 - r11
            int r2 = r2 >> r11
            r11 = r2 & 4096(0x1000, float:5.74E-42)
            if (r11 == 0) goto Lfb
            int r2 = r2 + 8192
        Lfb:
            int r2 = r2 >> 13
        Lfd:
            r11 = 0
            goto L113
        Lff:
            r2 = 0
            goto Lfd
        L101:
            int r16 = r16 >> 13
            r2 = r2 & 4096(0x1000, float:5.74E-42)
            if (r2 == 0) goto L111
            int r2 = r11 << 10
            r2 = r2 | r16
            int r2 = r2 + r3
            int r9 = r9 << 15
            r2 = r2 | r9
        L10f:
            short r2 = (short) r2
            goto L11a
        L111:
            r2 = r16
        L113:
            int r9 = r9 << 15
            int r11 = r11 << 10
            r9 = r9 | r11
            r2 = r2 | r9
            goto L10f
        L11a:
            int r9 = java.lang.Float.floatToRawIntBits(r15)
            int r11 = r9 >>> 31
            int r15 = r9 >>> 23
            r15 = r15 & r12
            r16 = r9 & r14
            if (r15 != r12) goto L12f
            if (r16 == 0) goto L12c
            r9 = r19
            goto L12d
        L12c:
            r9 = 0
        L12d:
            r15 = r1
            goto L15e
        L12f:
            int r15 = r15 + (-112)
            if (r15 < r1) goto L137
            r15 = r18
            r9 = 0
            goto L15e
        L137:
            if (r15 > 0) goto L14c
            if (r15 < r5) goto L14a
            r9 = r16 | r17
            int r15 = 1 - r15
            int r9 = r9 >> r15
            r15 = r9 & 4096(0x1000, float:5.74E-42)
            if (r15 == 0) goto L146
            int r9 = r9 + 8192
        L146:
            int r9 = r9 >> 13
        L148:
            r15 = 0
            goto L15e
        L14a:
            r9 = 0
            goto L148
        L14c:
            int r16 = r16 >> 13
            r9 = r9 & 4096(0x1000, float:5.74E-42)
            if (r9 == 0) goto L15c
            int r9 = r15 << 10
            r9 = r9 | r16
            int r9 = r9 + r3
            int r11 = r11 << 15
            r9 = r9 | r11
        L15a:
            short r9 = (short) r9
            goto L165
        L15c:
            r9 = r16
        L15e:
            int r11 = r11 << 15
            int r15 = r15 << 10
            r11 = r11 | r15
            r9 = r9 | r11
            goto L15a
        L165:
            int r7 = java.lang.Float.floatToRawIntBits(r7)
            int r11 = r7 >>> 31
            int r15 = r7 >>> 23
            r15 = r15 & r12
            r14 = r14 & r7
            if (r15 != r12) goto L174
            if (r14 == 0) goto L17a
            goto L1a6
        L174:
            int r15 = r15 + (-112)
            if (r15 < r1) goto L17d
            r1 = r18
        L17a:
            r19 = 0
            goto L1a6
        L17d:
            if (r15 > 0) goto L194
            if (r15 < r5) goto L192
            r1 = r14 | r17
            int r3 = 1 - r15
            int r1 = r1 >> r3
            r3 = r1 & 4096(0x1000, float:5.74E-42)
            if (r3 == 0) goto L18c
            int r1 = r1 + 8192
        L18c:
            int r1 = r1 >> 13
            r19 = r1
            r1 = 0
            goto L1a6
        L192:
            r1 = 0
            goto L17a
        L194:
            int r1 = r14 >> 13
            r5 = r7 & 4096(0x1000, float:5.74E-42)
            if (r5 == 0) goto L1a3
            int r5 = r15 << 10
            r1 = r1 | r5
            int r1 = r1 + r3
            int r3 = r11 << 15
            r1 = r1 | r3
        L1a1:
            short r1 = (short) r1
            goto L1ae
        L1a3:
            r19 = r1
            r1 = r15
        L1a6:
            int r3 = r11 << 15
            int r1 = r1 << 10
            r1 = r1 | r3
            r1 = r1 | r19
            goto L1a1
        L1ae:
            float r3 = java.lang.Math.min(r10, r8)
            float r3 = java.lang.Math.max(r13, r3)
            r5 = 1149222912(0x447fc000, float:1023.0)
            float r3 = r3 * r5
            float r3 = r3 + r6
            int r3 = (int) r3
            long r5 = (long) r2
            r7 = 65535(0xffff, double:3.23786E-319)
            long r5 = r5 & r7
            r2 = 48
            long r5 = r5 << r2
            long r9 = (long) r9
            long r9 = r9 & r7
            long r9 = r9 << r4
            long r4 = r5 | r9
            long r1 = (long) r1
            long r1 = r1 & r7
            r6 = 16
            long r1 = r1 << r6
            long r1 = r1 | r4
            long r3 = (long) r3
            r5 = 1023(0x3ff, double:5.054E-321)
            long r3 = r3 & r5
            r5 = 6
            long r3 = r3 << r5
            long r1 = r1 | r3
            int r0 = r0.f3331c
            long r3 = (long) r0
            r5 = 63
            long r3 = r3 & r5
            long r0 = r1 | r3
            goto L1e0
        L1df:
            r0 = r5
        L1e0:
            return r0
    }
}
