package D;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class P {

    /* renamed from: a  reason: collision with root package name */
    public static final S.q f595a = null;

    static {
            S.n r0 = S.n.f2860a
            float r1 = F.e.f1055a
            S.q r0 = androidx.compose.foundation.layout.b.o(r0, r1)
            D.P.f595a = r0
            return
    }

    public static final void a(f0.C0326e r18, java.lang.String r19, S.q r20, long r21, G.C0113p r23, int r24) {
            r1 = r18
            r0 = r23
            r9 = r24
            r2 = -126890956(0xfffffffff86fcc34, float:-1.9454698E34)
            r0.W(r2)
            r2 = r9 & 6
            if (r2 != 0) goto L1b
            boolean r2 = r0.f(r1)
            if (r2 == 0) goto L18
            r2 = 4
            goto L19
        L18:
            r2 = 2
        L19:
            r2 = r2 | r9
            goto L1c
        L1b:
            r2 = r9
        L1c:
            r3 = r9 & 48
            r4 = 32
            r10 = r19
            if (r3 != 0) goto L2f
            boolean r3 = r0.f(r10)
            if (r3 == 0) goto L2c
            r3 = r4
            goto L2e
        L2c:
            r3 = 16
        L2e:
            r2 = r2 | r3
        L2f:
            r3 = r9 & 384(0x180, float:5.38E-43)
            r11 = r20
            if (r3 != 0) goto L41
            boolean r3 = r0.f(r11)
            if (r3 == 0) goto L3e
            r3 = 256(0x100, float:3.59E-43)
            goto L40
        L3e:
            r3 = 128(0x80, float:1.8E-43)
        L40:
            r2 = r2 | r3
        L41:
            r3 = r9 & 3072(0xc00, float:4.305E-42)
            r12 = r21
            if (r3 != 0) goto L53
            boolean r3 = r0.e(r12)
            if (r3 == 0) goto L50
            r3 = 2048(0x800, float:2.87E-42)
            goto L52
        L50:
            r3 = 1024(0x400, float:1.435E-42)
        L52:
            r2 = r2 | r3
        L53:
            r3 = r2 & 1171(0x493, float:1.641E-42)
            r5 = 1170(0x492, float:1.64E-42)
            if (r3 != r5) goto L65
            boolean r3 = r23.B()
            if (r3 != 0) goto L60
            goto L65
        L60:
            r23.P()
            goto L158
        L65:
            r23.R()
            r3 = r9 & 1
            if (r3 == 0) goto L76
            boolean r3 = r23.z()
            if (r3 == 0) goto L73
            goto L76
        L73:
            r23.P()
        L76:
            r23.q()
            G.T0 r3 = r0.AbstractC0833m0.f6831f
            java.lang.Object r3 = r0.k(r3)
            L0.b r3 = (L0.b) r3
            int r5 = r1.f4084j
            float r5 = (float) r5
            float r6 = r3.b()
            int r5 = java.lang.Float.floatToRawIntBits(r5)
            long r7 = (long) r5
            int r5 = java.lang.Float.floatToRawIntBits(r6)
            long r5 = (long) r5
            long r7 = r7 << r4
            r14 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r5 & r14
            long r4 = r4 | r7
            boolean r4 = r0.e(r4)
            java.lang.Object r5 = r23.K()
            if (r4 != 0) goto La9
            G.W r4 = G.C0105l.f1474a
            if (r5 != r4) goto L13d
        La9:
            f0.b r4 = new f0.b
            r4.<init>()
            f0.x r5 = r1.f4080f
            Y.d.P(r4, r5)
            float r5 = r1.f4076b
            float r5 = r3.H(r5)
            float r6 = r1.f4077c
            float r3 = r3.H(r6)
            long r5 = Y.d.E(r5, r3)
            float r3 = r1.f4078d
            boolean r7 = java.lang.Float.isNaN(r3)
            if (r7 == 0) goto Lcf
            float r3 = Y.i.d(r5)
        Lcf:
            float r7 = r1.f4079e
            boolean r8 = java.lang.Float.isNaN(r7)
            if (r8 == 0) goto Ldb
            float r7 = Y.i.b(r5)
        Ldb:
            long r7 = Y.d.E(r3, r7)
            f0.A r3 = new f0.A
            r3.<init>(r4)
            long r14 = r1.f4081g
            r16 = 16
            int r4 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r4 == 0) goto L10e
            Z.l r4 = new Z.l
            int r9 = android.os.Build.VERSION.SDK_INT
            r10 = 29
            int r11 = r1.f4082h
            if (r9 < r10) goto Lfd
            Z.m r9 = Z.C0212m.f3278a
            android.graphics.BlendModeColorFilter r9 = r9.a(r14, r11)
            goto L10a
        Lfd:
            android.graphics.PorterDuffColorFilter r9 = new android.graphics.PorterDuffColorFilter
            int r10 = Z.J.B(r14)
            android.graphics.PorterDuff$Mode r12 = Z.J.E(r11)
            r9.<init>(r10, r12)
        L10a:
            r4.<init>(r14, r11, r9)
            goto L10f
        L10e:
            r4 = 0
        L10f:
            Y.i r9 = new Y.i
            r9.<init>(r5)
            G.j0 r5 = r3.f4008d
            r5.setValue(r9)
            boolean r5 = r1.f4083i
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)
            G.j0 r6 = r3.f4009e
            r6.setValue(r5)
            f0.w r5 = r3.f4010f
            G.j0 r6 = r5.f4147g
            r6.setValue(r4)
            Y.i r4 = new Y.i
            r4.<init>(r7)
            G.j0 r6 = r5.f4149i
            r6.setValue(r4)
            java.lang.String r4 = r1.f4075a
            r5.f4143c = r4
            r0.e0(r3)
            r5 = r3
        L13d:
            r3 = r5
            f0.A r3 = (f0.C0320A) r3
            r4 = r2 & 112(0x70, float:1.57E-43)
            r5 = 8
            r4 = r4 | r5
            r5 = r2 & 896(0x380, float:1.256E-42)
            r4 = r4 | r5
            r2 = r2 & 7168(0x1c00, float:1.0045E-41)
            r8 = r4 | r2
            r2 = r3
            r3 = r19
            r4 = r20
            r5 = r21
            r7 = r23
            b(r2, r3, r4, r5, r7, r8)
        L158:
            G.s0 r8 = r23.t()
            if (r8 == 0) goto L171
            D.O r9 = new D.O
            r7 = 0
            r0 = r9
            r1 = r18
            r2 = r19
            r3 = r20
            r4 = r21
            r6 = r24
            r0.<init>(r1, r2, r3, r4, r6, r7)
            r8.f1552d = r9
        L171:
            return
    }

    public static final void b(f0.C0320A r16, java.lang.String r17, S.q r18, long r19, G.C0113p r21, int r22) {
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r0 = r21
            r6 = r22
            r7 = -2142239481(0xffffffff80500507, float:-7.348643E-39)
            r0.W(r7)
            r7 = r6 & 6
            if (r7 != 0) goto L21
            boolean r7 = r0.h(r1)
            if (r7 == 0) goto L1e
            r7 = 4
            goto L1f
        L1e:
            r7 = 2
        L1f:
            r7 = r7 | r6
            goto L22
        L21:
            r7 = r6
        L22:
            r8 = r6 & 48
            r9 = 32
            if (r8 != 0) goto L33
            boolean r8 = r0.f(r2)
            if (r8 == 0) goto L30
            r8 = r9
            goto L32
        L30:
            r8 = 16
        L32:
            r7 = r7 | r8
        L33:
            r8 = r6 & 384(0x180, float:5.38E-43)
            if (r8 != 0) goto L43
            boolean r8 = r0.f(r3)
            if (r8 == 0) goto L40
            r8 = 256(0x100, float:3.59E-43)
            goto L42
        L40:
            r8 = 128(0x80, float:1.8E-43)
        L42:
            r7 = r7 | r8
        L43:
            r8 = r6 & 3072(0xc00, float:4.305E-42)
            r10 = 2048(0x800, float:2.87E-42)
            if (r8 != 0) goto L54
            boolean r8 = r0.e(r4)
            if (r8 == 0) goto L51
            r8 = r10
            goto L53
        L51:
            r8 = 1024(0x400, float:1.435E-42)
        L53:
            r7 = r7 | r8
        L54:
            r8 = r7 & 1171(0x493, float:1.641E-42)
            r11 = 1170(0x492, float:1.64E-42)
            if (r8 != r11) goto L66
            boolean r8 = r21.B()
            if (r8 != 0) goto L61
            goto L66
        L61:
            r21.P()
            goto L12e
        L66:
            r21.R()
            r8 = r6 & 1
            if (r8 == 0) goto L77
            boolean r8 = r21.z()
            if (r8 == 0) goto L74
            goto L77
        L74:
            r21.P()
        L77:
            r21.q()
            r8 = r7 & 7168(0x1c00, float:1.0045E-41)
            r8 = r8 ^ 3072(0xc00, float:4.305E-42)
            r12 = 0
            if (r8 <= r10) goto L87
            boolean r8 = r0.e(r4)
            if (r8 != 0) goto L8b
        L87:
            r8 = r7 & 3072(0xc00, float:4.305E-42)
            if (r8 != r10) goto L8d
        L8b:
            r8 = 1
            goto L8e
        L8d:
            r8 = r12
        L8e:
            java.lang.Object r10 = r21.K()
            G.W r13 = G.C0105l.f1474a
            if (r8 != 0) goto L98
            if (r10 != r13) goto Lc7
        L98:
            long r14 = Z.C0218t.f3288g
            boolean r8 = Z.C0218t.c(r4, r14)
            if (r8 == 0) goto La3
            r8 = 0
        La1:
            r10 = r8
            goto Lc4
        La3:
            Z.l r8 = new Z.l
            int r10 = android.os.Build.VERSION.SDK_INT
            r14 = 29
            r15 = 5
            if (r10 < r14) goto Lb3
            Z.m r10 = Z.C0212m.f3278a
            android.graphics.BlendModeColorFilter r10 = r10.a(r4, r15)
            goto Lc0
        Lb3:
            android.graphics.PorterDuffColorFilter r10 = new android.graphics.PorterDuffColorFilter
            int r14 = Z.J.B(r19)
            android.graphics.PorterDuff$Mode r11 = Z.J.E(r15)
            r10.<init>(r14, r11)
        Lc0:
            r8.<init>(r4, r15, r10)
            goto La1
        Lc4:
            r0.e0(r10)
        Lc7:
            Z.l r10 = (Z.C0211l) r10
            r8 = -2144891392(0xffffffff80278e00, float:-3.632524E-39)
            r0.U(r8)
            S.n r8 = S.n.f2860a
            if (r2 == 0) goto Lf2
            r7 = r7 & 112(0x70, float:1.57E-43)
            if (r7 != r9) goto Ld9
            r11 = 1
            goto Lda
        Ld9:
            r11 = r12
        Lda:
            java.lang.Object r7 = r21.K()
            if (r11 != 0) goto Le2
            if (r7 != r13) goto Leb
        Le2:
            D.l r7 = new D.l
            r9 = 1
            r7.<init>(r2, r9)
            r0.e0(r7)
        Leb:
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            S.q r7 = x0.j.a(r8, r7)
            goto Lf3
        Lf2:
            r7 = r8
        Lf3:
            r0.p(r12)
            long r13 = r16.b()
            r4 = 9205357640488583168(0x7fc000007fc00000, double:2.247117487993712E307)
            boolean r4 = Y.i.a(r13, r4)
            if (r4 != 0) goto L11d
            long r4 = r16.b()
            float r9 = Y.i.d(r4)
            boolean r9 = java.lang.Float.isInfinite(r9)
            if (r9 == 0) goto L11f
            float r4 = Y.i.b(r4)
            boolean r4 = java.lang.Float.isInfinite(r4)
            if (r4 == 0) goto L11f
        L11d:
            S.q r8 = D.P.f595a
        L11f:
            S.q r4 = r3.i(r8)
            S.q r4 = androidx.compose.ui.draw.a.d(r4, r1, r10)
            S.q r4 = r4.i(r7)
            r.AbstractC0798n.a(r4, r0, r12)
        L12e:
            G.s0 r8 = r21.t()
            if (r8 == 0) goto L147
            D.O r9 = new D.O
            r7 = 1
            r0 = r9
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r6 = r22
            r0.<init>(r1, r2, r3, r4, r6, r7)
            r8.f1552d = r9
        L147:
            return
    }
}
