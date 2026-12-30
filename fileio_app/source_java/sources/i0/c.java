package i0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class c {

    /* renamed from: a  reason: collision with root package name */
    public static f0.C0326e f4207a;

    /* renamed from: b  reason: collision with root package name */
    public static f0.C0326e f4208b;

    /* renamed from: c  reason: collision with root package name */
    public static f0.C0326e f4209c;

    /* renamed from: d  reason: collision with root package name */
    public static f0.C0326e f4210d;

    /* renamed from: e  reason: collision with root package name */
    public static f0.C0326e f4211e;

    /* renamed from: f  reason: collision with root package name */
    public static f0.C0326e f4212f;

    public c() {
            r1 = this;
            r1.<init>()
            java.util.concurrent.ConcurrentHashMap r0 = new java.util.concurrent.ConcurrentHashMap
            r0.<init>()
            return
    }

    public static final int A(android.view.KeyEvent r1) {
            int r1 = r1.getAction()
            if (r1 == 0) goto Lb
            r0 = 1
            if (r1 == r0) goto Lc
            r0 = 0
            goto Lc
        Lb:
            r0 = 2
        Lc:
            return r0
    }

    public static final int B(int r0, int r1) {
            int r0 = r0 >> r1
            r0 = r0 & 31
            return r0
    }

    public static boolean C(char r1) {
            boolean r0 = java.lang.Character.isWhitespace(r1)
            if (r0 != 0) goto Lf
            boolean r1 = java.lang.Character.isSpaceChar(r1)
            if (r1 == 0) goto Ld
            goto Lf
        Ld:
            r1 = 0
            goto L10
        Lf:
            r1 = 1
        L10:
            return r1
    }

    public static final byte[] D(java.io.InputStream r3) {
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            int r1 = r3.available()
            r2 = 8192(0x2000, float:1.148E-41)
            int r1 = java.lang.Math.max(r2, r1)
            r0.<init>(r1)
            l(r3, r0, r2)
            byte[] r3 = r0.toByteArray()
            java.lang.String r0 = "toByteArray(...)"
            D1.i.d(r3, r0)
            return r3
    }

    public static java.util.List E(android.content.res.Resources r8, int r9) {
            if (r9 != 0) goto L7
            java.util.List r8 = java.util.Collections.emptyList()
            return r8
        L7:
            android.content.res.TypedArray r0 = r8.obtainTypedArray(r9)
            int r1 = r0.length()     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto L1b
            java.util.List r8 = java.util.Collections.emptyList()     // Catch: java.lang.Throwable -> L19
            r0.recycle()
            return r8
        L19:
            r8 = move-exception
            goto L74
        L1b:
            java.util.ArrayList r1 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L19
            r1.<init>()     // Catch: java.lang.Throwable -> L19
            r2 = 0
            int r3 = r0.getType(r2)     // Catch: java.lang.Throwable -> L19
            r4 = 1
            if (r3 != r4) goto L54
            r9 = r2
        L29:
            int r3 = r0.length()     // Catch: java.lang.Throwable -> L19
            if (r9 >= r3) goto L70
            int r3 = r0.getResourceId(r9, r2)     // Catch: java.lang.Throwable -> L19
            if (r3 == 0) goto L51
            java.lang.String[] r3 = r8.getStringArray(r3)     // Catch: java.lang.Throwable -> L19
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L19
            r4.<init>()     // Catch: java.lang.Throwable -> L19
            int r5 = r3.length     // Catch: java.lang.Throwable -> L19
            r6 = r2
        L40:
            if (r6 >= r5) goto L4e
            r7 = r3[r6]     // Catch: java.lang.Throwable -> L19
            byte[] r7 = android.util.Base64.decode(r7, r2)     // Catch: java.lang.Throwable -> L19
            r4.add(r7)     // Catch: java.lang.Throwable -> L19
            int r6 = r6 + 1
            goto L40
        L4e:
            r1.add(r4)     // Catch: java.lang.Throwable -> L19
        L51:
            int r9 = r9 + 1
            goto L29
        L54:
            java.lang.String[] r8 = r8.getStringArray(r9)     // Catch: java.lang.Throwable -> L19
            java.util.ArrayList r9 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L19
            r9.<init>()     // Catch: java.lang.Throwable -> L19
            int r3 = r8.length     // Catch: java.lang.Throwable -> L19
            r4 = r2
        L5f:
            if (r4 >= r3) goto L6d
            r5 = r8[r4]     // Catch: java.lang.Throwable -> L19
            byte[] r5 = android.util.Base64.decode(r5, r2)     // Catch: java.lang.Throwable -> L19
            r9.add(r5)     // Catch: java.lang.Throwable -> L19
            int r4 = r4 + 1
            goto L5f
        L6d:
            r1.add(r9)     // Catch: java.lang.Throwable -> L19
        L70:
            r0.recycle()
            return r1
        L74:
            r0.recycle()
            throw r8
    }

    public static final java.lang.String F(java.io.Reader r4) {
            java.io.StringWriter r0 = new java.io.StringWriter
            r0.<init>()
            r1 = 8192(0x2000, float:1.148E-41)
            char[] r1 = new char[r1]
            int r2 = r4.read(r1)
        Ld:
            if (r2 < 0) goto L18
            r3 = 0
            r0.write(r1, r3, r2)
            int r2 = r4.read(r1)
            goto Ld
        L18:
            java.lang.String r4 = r0.toString()
            java.lang.String r0 = "toString(...)"
            D1.i.d(r4, r0)
            return r4
    }

    public static final java.lang.Object G(java.lang.Object[] r9, y.s r10, kotlin.jvm.functions.Function0 r11, G.C0113p r12, int r13, int r14) {
            r13 = r14 & 2
            if (r13 == 0) goto L6
            y.s r10 = P.o.f2465a
        L6:
            int r13 = r12.f1510P
            r14 = 36
            j(r14)
            java.lang.String r13 = java.lang.Integer.toString(r13, r14)
            java.lang.String r14 = "toString(this, checkRadix(radix))"
            D1.i.d(r13, r14)
            java.lang.String r14 = "null cannot be cast to non-null type androidx.compose.runtime.saveable.Saver<T of androidx.compose.runtime.saveable.RememberSaveableKt.rememberSaveable, kotlin.Any>"
            D1.i.c(r10, r14)
            G.T0 r14 = P.m.f2464a
            java.lang.Object r14 = r12.k(r14)
            P.k r14 = (P.k) r14
            java.lang.Object r0 = r12.K()
            G.W r6 = G.C0105l.f1474a
            r7 = 0
            if (r0 != r6) goto L52
            if (r14 == 0) goto L3d
            java.lang.Object r0 = r14.d(r13)
            if (r0 == 0) goto L3d
            java.lang.Object r1 = r10.f7950f
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            java.lang.Object r0 = r1.invoke(r0)
            goto L3e
        L3d:
            r0 = r7
        L3e:
            if (r0 != 0) goto L44
            java.lang.Object r0 = r11.invoke()
        L44:
            r4 = r0
            P.b r8 = new P.b
            r0 = r8
            r1 = r10
            r2 = r14
            r3 = r13
            r5 = r9
            r0.<init>(r1, r2, r3, r4, r5)
            r12.e0(r8)
        L52:
            r1 = r0
            P.b r1 = (P.b) r1
            java.lang.Object[] r0 = r1.f2434h
            boolean r0 = java.util.Arrays.equals(r9, r0)
            if (r0 == 0) goto L5f
            java.lang.Object r7 = r1.f2433g
        L5f:
            if (r7 != 0) goto L65
            java.lang.Object r7 = r11.invoke()
        L65:
            boolean r11 = r12.h(r1)
            boolean r0 = r12.h(r10)
            r11 = r11 | r0
            boolean r0 = r12.h(r14)
            r11 = r11 | r0
            boolean r0 = r12.f(r13)
            r11 = r11 | r0
            boolean r0 = r12.h(r7)
            r11 = r11 | r0
            boolean r0 = r12.h(r9)
            r11 = r11 | r0
            java.lang.Object r0 = r12.K()
            if (r11 != 0) goto L8a
            if (r0 != r6) goto L98
        L8a:
            P.a r11 = new P.a
            r0 = r11
            r2 = r10
            r3 = r14
            r4 = r13
            r5 = r7
            r6 = r9
            r0.<init>(r1, r2, r3, r4, r5, r6)
            r12.e0(r11)
        L98:
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            G.C0089d.g(r0, r12)
            return r7
    }

    public static S.q H(S.q r9, float r10, v.C0926d r11, long r12, long r14, int r16) {
            r1 = r10
            r0 = 0
            float r2 = (float) r0
            int r2 = java.lang.Float.compare(r10, r2)
            if (r2 <= 0) goto Lc
            r2 = 1
            r3 = r2
            goto Ld
        Lc:
            r3 = r0
        Ld:
            r2 = r16 & 8
            if (r2 == 0) goto L14
            long r4 = Z.B.f3192a
            goto L15
        L14:
            r4 = r12
        L15:
            r2 = r16 & 16
            if (r2 == 0) goto L1c
            long r6 = Z.B.f3192a
            goto L1d
        L1c:
            r6 = r14
        L1d:
            float r0 = (float) r0
            int r0 = java.lang.Float.compare(r10, r0)
            if (r0 > 0) goto L29
            if (r3 == 0) goto L27
            goto L29
        L27:
            r0 = r9
            goto L36
        L29:
            androidx.compose.ui.draw.ShadowGraphicsLayerElement r8 = new androidx.compose.ui.draw.ShadowGraphicsLayerElement
            r0 = r8
            r1 = r10
            r2 = r11
            r0.<init>(r1, r2, r3, r4, r6)
            r0 = r9
            S.q r0 = r9.i(r8)
        L36:
            return r0
    }

    public static final long I(long r3) {
            r0 = 32
            long r0 = r3 >> r0
            int r0 = (int) r0
            float r0 = (float) r0
            r1 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r1
            int r3 = (int) r3
            float r3 = (float) r3
            long r3 = Y.d.E(r0, r3)
            return r3
    }

    public static final java.lang.String J(float r5) {
            boolean r0 = java.lang.Float.isNaN(r5)
            if (r0 == 0) goto L9
            java.lang.String r5 = "NaN"
            return r5
        L9:
            boolean r0 = java.lang.Float.isInfinite(r5)
            if (r0 == 0) goto L1a
            r0 = 0
            int r5 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r5 >= 0) goto L17
            java.lang.String r5 = "-Infinity"
            goto L19
        L17:
            java.lang.String r5 = "Infinity"
        L19:
            return r5
        L1a:
            r0 = 0
            r1 = 1
            int r0 = java.lang.Math.max(r1, r0)
            r1 = 1092616192(0x41200000, float:10.0)
            double r1 = (double) r1
            double r3 = (double) r0
            double r1 = java.lang.Math.pow(r1, r3)
            float r1 = (float) r1
            float r5 = r5 * r1
            int r2 = (int) r5
            float r3 = (float) r2
            float r5 = r5 - r3
            r3 = 1056964608(0x3f000000, float:0.5)
            int r5 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r5 < 0) goto L35
            int r2 = r2 + 1
        L35:
            float r5 = (float) r2
            float r5 = r5 / r1
            if (r0 <= 0) goto L3e
            java.lang.String r5 = java.lang.String.valueOf(r5)
            goto L43
        L3e:
            int r5 = (int) r5
            java.lang.String r5 = java.lang.String.valueOf(r5)
        L43:
            return r5
    }

    public static final Y.e K(o0.InterfaceC0564p r5) {
            Y.e r0 = o0.AbstractC0542S.e(r5)
            float r1 = r0.f3097a
            float r2 = r0.f3098b
            long r1 = Y.d.z(r1, r2)
            long r1 = r5.d(r1)
            float r3 = r0.f3099c
            float r0 = r0.f3100d
            long r3 = Y.d.z(r3, r0)
            long r3 = r5.d(r3)
            Y.e r5 = new Y.e
            float r0 = Y.c.d(r1)
            float r1 = Y.c.e(r1)
            float r2 = Y.c.d(r3)
            float r3 = Y.c.e(r3)
            r5.<init>(r0, r1, r2, r3)
            return r5
    }

    public static final L0.d a(android.content.Context r3) {
            android.content.res.Resources r0 = r3.getResources()
            android.content.res.Configuration r0 = r0.getConfiguration()
            float r0 = r0.fontScale
            L0.d r1 = new L0.d
            android.content.res.Resources r3 = r3.getResources()
            android.util.DisplayMetrics r3 = r3.getDisplayMetrics()
            float r3 = r3.density
            M0.a r2 = M0.b.a(r0)
            if (r2 != 0) goto L21
            L0.l r2 = new L0.l
            r2.<init>(r0)
        L21:
            r1.<init>(r3, r0, r2)
            return r1
    }

    public static final long b(float r4, float r5) {
            int r4 = java.lang.Float.floatToRawIntBits(r4)
            long r0 = (long) r4
            int r4 = java.lang.Float.floatToRawIntBits(r5)
            long r4 = (long) r4
            r2 = 32
            long r0 = r0 << r2
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            return r4
    }

    public static final long c(int r4, int r5) {
            long r0 = (long) r4
            r4 = 32
            long r0 = r0 << r4
            long r4 = (long) r5
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r4 = r4 & r2
            long r4 = r4 | r0
            return r4
    }

    public static final A.r d(A.V r4, A.InterfaceC0014k r5) {
            int r0 = r4.c()
            r1 = 1
            r2 = 0
            if (r0 != r1) goto La
            r0 = r1
            goto Lb
        La:
            r0 = r2
        Lb:
            A.r r3 = new A.r
            java.lang.Object r4 = r4.f66d
            A.p r4 = (A.C0019p) r4
            A.q r1 = h(r4, r0, r1, r5)
            A.q r4 = h(r4, r0, r2, r5)
            r3.<init>(r1, r4, r0)
            return r3
    }

    public static final void e(int r3, java.util.List r4) {
            int r4 = r4.size()
            if (r3 < 0) goto L9
            if (r3 >= r4) goto L9
            return
        L9:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Index "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = " is out of bounds. The list has "
            r1.append(r3)
            r1.append(r4)
            java.lang.String r3 = " elements."
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            r0.<init>(r3)
            throw r0
    }

    public static final void f(java.util.List r2, int r3, int r4) {
            int r2 = r2.size()
            if (r3 > r4) goto L45
            if (r3 < 0) goto L2c
            if (r4 > r2) goto Lb
            return
        Lb:
            java.lang.IndexOutOfBoundsException r3 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "toIndex ("
            r0.<init>(r1)
            r0.append(r4)
            java.lang.String r4 = ") is more than than the list size ("
            r0.append(r4)
            r0.append(r2)
            r2 = 41
            r0.append(r2)
            java.lang.String r2 = r0.toString()
            r3.<init>(r2)
            throw r3
        L2c:
            java.lang.IndexOutOfBoundsException r2 = new java.lang.IndexOutOfBoundsException
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "fromIndex ("
            r4.<init>(r0)
            r4.append(r3)
            java.lang.String r3 = ") is less than 0."
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r2.<init>(r3)
            throw r2
        L45:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Indices are out of order. fromIndex ("
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = ") is greater than toIndex ("
            r0.append(r3)
            r0.append(r4)
            java.lang.String r3 = ")."
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            r2.<init>(r3)
            throw r2
    }

    public static final A.C0020q g(A.V r12, A.C0019p r13, A.C0020q r14) {
            boolean r0 = r12.f64b
            int r1 = r13.f177c
            int r2 = r13.f176b
            if (r0 == 0) goto La
            r9 = r2
            goto Lb
        La:
            r9 = r1
        Lb:
            A.v r3 = new A.v
            r3.<init>(r13, r9)
            r1.d r10 = Y.h.y(r3)
            if (r0 == 0) goto L18
            r6 = r1
            goto L19
        L18:
            r6 = r2
        L19:
            A.u r11 = new A.u
            r3 = r11
            r4 = r13
            r5 = r9
            r7 = r12
            r8 = r10
            r3.<init>(r4, r5, r6, r7, r8)
            r1.d r12 = Y.h.y(r11)
            long r3 = r14.f182c
            r5 = 1
            int r3 = (r5 > r3 ? 1 : (r5 == r3 ? 0 : -1))
            if (r3 == 0) goto L3a
            r1.n r12 = (r1.C0872n) r12
            java.lang.Object r12 = r12.getValue()
            r14 = r12
            A.q r14 = (A.C0020q) r14
            goto La3
        L3a:
            int r3 = r13.f178d
            if (r9 != r3) goto L40
            goto La3
        L40:
            java.lang.Object r4 = r13.f179e
            z0.D r4 = (z0.C1000D) r4
            int r5 = r4.e(r3)
            r1.n r10 = (r1.C0872n) r10
            java.lang.Object r6 = r10.getValue()
            java.lang.Number r6 = (java.lang.Number) r6
            int r6 = r6.intValue()
            if (r6 == r5) goto L60
            r1.n r12 = (r1.C0872n) r12
            java.lang.Object r12 = r12.getValue()
            r14 = r12
            A.q r14 = (A.C0020q) r14
            goto La3
        L60:
            int r14 = r14.f181b
            long r4 = r4.k(r14)
            r6 = -1
            if (r3 != r6) goto L6a
            goto L7d
        L6a:
            if (r9 != r3) goto L6d
            goto L9f
        L6d:
            if (r2 >= r1) goto L70
            goto L74
        L70:
            if (r2 <= r1) goto L74
            r1 = 1
            goto L75
        L74:
            r1 = 0
        L75:
            r0 = r0 ^ r1
            if (r0 == 0) goto L7b
            if (r9 >= r3) goto L9f
            goto L7d
        L7b:
            if (r9 <= r3) goto L9f
        L7d:
            int r0 = z0.C1002F.f8106c
            r0 = 32
            long r0 = r4 >> r0
            int r0 = (int) r0
            if (r14 == r0) goto L95
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r4
            int r0 = (int) r0
            if (r14 != r0) goto L90
            goto L95
        L90:
            A.q r14 = r13.a(r9)
            goto La3
        L95:
            r1.n r12 = (r1.C0872n) r12
            java.lang.Object r12 = r12.getValue()
            r14 = r12
            A.q r14 = (A.C0020q) r14
            goto La3
        L9f:
            A.q r14 = r13.a(r9)
        La3:
            return r14
    }

    public static final A.C0020q h(A.C0019p r2, boolean r3, boolean r4, A.InterfaceC0014k r5) {
            if (r4 == 0) goto L5
            int r0 = r2.f176b
            goto L7
        L5:
            int r0 = r2.f177c
        L7:
            long r0 = r5.a(r2, r0)
            r3 = r3 ^ r4
            if (r3 == 0) goto L16
            int r3 = z0.C1002F.f8106c
            r3 = 32
            long r3 = r0 >> r3
        L14:
            int r3 = (int) r3
            goto L1f
        L16:
            int r3 = z0.C1002F.f8106c
            r3 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r3 = r3 & r0
            goto L14
        L1f:
            A.q r2 = r2.a(r3)
            return r2
    }

    public static final A.C0020q i(A.C0020q r2, A.C0019p r3, int r4) {
            java.lang.Object r3 = r3.f179e
            z0.D r3 = (z0.C1000D) r3
            K0.f r3 = r3.a(r4)
            long r0 = r2.f182c
            A.q r2 = new A.q
            r2.<init>(r3, r4, r0)
            return r2
    }

    public static void j(int r5) {
            r0 = 2
            if (r0 > r5) goto L8
            r1 = 37
            if (r5 >= r1) goto L8
            return
        L8:
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException
            java.lang.String r2 = "radix "
            java.lang.String r3 = " was not in valid range "
            java.lang.StringBuilder r5 = A.AbstractC0016m.h(r2, r5, r3)
            I1.d r2 = new I1.d
            r3 = 1
            r4 = 36
            r2.<init>(r0, r4, r3)
            r5.append(r2)
            java.lang.String r5 = r5.toString()
            r1.<init>(r5)
            throw r1
    }

    public static final boolean k(Y.e r2, float r3, float r4) {
            float r0 = r2.f3097a
            float r1 = r2.f3099c
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 > 0) goto L1a
            int r3 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r3 > 0) goto L1a
            float r3 = r2.f3100d
            int r3 = (r4 > r3 ? 1 : (r4 == r3 ? 0 : -1))
            if (r3 > 0) goto L1a
            float r2 = r2.f3098b
            int r2 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r2 > 0) goto L1a
            r2 = 1
            goto L1b
        L1a:
            r2 = 0
        L1b:
            return r2
    }

    public static final long l(java.io.InputStream r5, java.io.OutputStream r6, int r7) {
            byte[] r7 = new byte[r7]
            int r0 = r5.read(r7)
            r1 = 0
        L8:
            if (r0 < 0) goto L15
            r3 = 0
            r6.write(r7, r3, r0)
            long r3 = (long) r0
            long r1 = r1 + r3
            int r0 = r5.read(r7)
            goto L8
        L15:
            return r1
    }

    public static final boolean o(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    public static final boolean p(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    public static java.lang.String q(java.lang.String r7, java.util.List r8) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = ""
            r0.append(r1)
            int r2 = r8.size()
            r3 = 0
            r4 = r3
        L10:
            if (r3 >= r2) goto L42
            java.lang.Object r5 = r8.get(r3)
            r6 = 1
            int r4 = r4 + r6
            if (r4 <= r6) goto L1d
            r0.append(r7)
        L1d:
            if (r5 != 0) goto L20
            goto L22
        L20:
            boolean r6 = r5 instanceof java.lang.CharSequence
        L22:
            if (r6 == 0) goto L2a
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            r0.append(r5)
            goto L3f
        L2a:
            boolean r6 = r5 instanceof java.lang.Character
            if (r6 == 0) goto L38
            java.lang.Character r5 = (java.lang.Character) r5
            char r5 = r5.charValue()
            r0.append(r5)
            goto L3f
        L38:
            java.lang.String r5 = java.lang.String.valueOf(r5)
            r0.append(r5)
        L3f:
            int r3 = r3 + 1
            goto L10
        L42:
            r0.append(r1)
            java.lang.String r7 = r0.toString()
            return r7
    }

    public static final java.lang.String s(java.lang.Object r1) {
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r0.append(r1)
            java.lang.String r1 = " cannot be saved using the current SaveableStateRegistry. The default implementation only supports types which can be stored inside the Bundle. Please consider implementing a custom Saver for this class and pass it to rememberSaveable()."
            r0.append(r1)
            java.lang.String r1 = r0.toString()
            return r1
    }

    public static final int t(E0.l r2, int r3) {
            E0.l r0 = E0.l.f989e
            int r2 = r2.f996d
            int r0 = r0.f996d
            int r2 = D1.i.f(r2, r0)
            r0 = 0
            r1 = 1
            if (r2 < 0) goto L10
            r2 = r1
            goto L11
        L10:
            r2 = r0
        L11:
            boolean r3 = E0.j.a(r3, r1)
            if (r3 == 0) goto L1b
            if (r2 == 0) goto L1b
            r0 = 3
            goto L22
        L1b:
            if (r2 == 0) goto L1f
            r0 = r1
            goto L22
        L1f:
            if (r3 == 0) goto L22
            r0 = 2
        L22:
            return r0
    }

    public static final long u(android.view.KeyEvent r2) {
            int r2 = r2.getKeyCode()
            long r0 = Y.d.u(r2)
            return r0
    }

    public static java.lang.Object v(java.lang.String r2, android.os.Bundle r3) {
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto Lb
            java.lang.Object r2 = V0.b.a(r2, r3)
            return r2
        Lb:
            android.os.Parcelable r2 = r3.getParcelable(r2)
            java.lang.Class<e.b> r3 = e.C0307b.class
            boolean r3 = r3.isInstance(r2)
            if (r3 == 0) goto L18
            goto L19
        L18:
            r2 = 0
        L19:
            return r2
    }

    public static final f0.C0326e w() {
            f0.e r0 = i0.c.f4211e
            if (r0 == 0) goto L5
            return r0
        L5:
            f0.d r0 = new f0.d
            java.lang.String r1 = "Rounded.PlayArrow"
            r0.<init>(r1)
            int r1 = f0.AbstractC0346y.f4164a
            Z.Q r1 = new Z.Q
            long r2 = Z.C0218t.f3283b
            r1.<init>(r2)
            java.util.ArrayList r2 = new java.util.ArrayList
            r3 = 32
            r2.<init>(r3)
            f0.l r3 = new f0.l
            r4 = 1090519040(0x41000000, float:8.0)
            r5 = 1088044401(0x40da3d71, float:6.82)
            r3.<init>(r4, r5)
            r2.add(r3)
            f0.r r3 = new f0.r
            r4 = 1092993679(0x4125c28f, float:10.36)
            r3.<init>(r4)
            r2.add(r3)
            f0.n r3 = new f0.n
            r10 = 1069883064(0x3fc51eb8, float:1.54)
            r11 = 1062668861(0x3f570a3d, float:0.84)
            r6 = 0
            r7 = 1061830001(0x3f4a3d71, float:0.79)
            r8 = 1063172178(0x3f5eb852, float:0.87)
            r9 = 1067618140(0x3fa28f5c, float:1.27)
            r5 = r3
            r5.<init>(r6, r7, r8, r9, r10, r11)
            r2.add(r3)
            f0.p r3 = new f0.p
            r4 = 1090665841(0x41023d71, float:8.14)
            r5 = -1062878577(0xffffffffc0a5c28f, float:-5.18)
            r3.<init>(r4, r5)
            r2.add(r3)
            f0.n r3 = new f0.n
            r11 = 0
            r12 = -1076342292(0xffffffffbfd851ec, float:-1.69)
            r7 = 1058977874(0x3f1eb852, float:0.62)
            r8 = -1094210028(0xffffffffbec7ae14, float:-0.39)
            r9 = 1058977874(0x3f1eb852, float:0.62)
            r10 = -1079697736(0xffffffffbfa51eb8, float:-1.29)
            r6 = r3
            r6.<init>(r7, r8, r9, r10, r11, r12)
            r2.add(r3)
            f0.k r3 = new f0.k
            r4 = 1092133847(0x4118a3d7, float:9.54)
            r5 = 1086282793(0x40bf5c29, float:5.98)
            r3.<init>(r4, r5)
            r2.add(r3)
            f0.i r3 = new f0.i
            r11 = 1090519040(0x41000000, float:8.0)
            r12 = 1088044401(0x40da3d71, float:6.82)
            r7 = 1091431301(0x410deb85, float:8.87)
            r8 = 1085381018(0x40b1999a, float:5.55)
            r9 = 1090519040(0x41000000, float:8.0)
            r10 = 1086387651(0x40c0f5c3, float:6.03)
            r6 = r3
            r6.<init>(r7, r8, r9, r10, r11, r12)
            r2.add(r3)
            f0.h r3 = f0.C0329h.f4107b
            r2.add(r3)
            f0.C0325d.a(r0, r2, r1)
            f0.e r0 = r0.b()
            i0.c.f4211e = r0
            return r0
    }

    public static final z0.C1011f x(F0.y r3) {
            z0.f r0 = r3.f1289a
            r0.getClass()
            long r1 = r3.f1290b
            int r3 = z0.C1002F.e(r1)
            int r1 = z0.C1002F.d(r1)
            z0.f r3 = r0.b(r3, r1)
            return r3
    }

    public static final z0.C1011f y(F0.y r4, int r5) {
            z0.f r0 = r4.f1289a
            long r1 = r4.f1290b
            int r3 = z0.C1002F.d(r1)
            int r1 = z0.C1002F.d(r1)
            int r1 = r1 + r5
            z0.f r4 = r4.f1289a
            java.lang.String r4 = r4.f8132a
            int r4 = r4.length()
            int r4 = java.lang.Math.min(r1, r4)
            z0.f r4 = r0.b(r3, r4)
            return r4
    }

    public static final z0.C1011f z(F0.y r3, int r4) {
            z0.f r0 = r3.f1289a
            long r1 = r3.f1290b
            int r3 = z0.C1002F.e(r1)
            int r3 = r3 - r4
            r4 = 0
            int r3 = java.lang.Math.max(r4, r3)
            int r4 = z0.C1002F.e(r1)
            z0.f r3 = r0.b(r3, r4)
            return r3
    }

    public abstract android.graphics.Typeface m(android.content.Context r1, W0.d[] r2);

    public android.graphics.Typeface n(android.content.Context r6, java.io.InputStream r7) {
            r5 = this;
            java.io.File r6 = r6.getCacheDir()
            r0 = 0
            if (r6 != 0) goto L9
        L7:
            r3 = r0
            goto L4d
        L9:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = ".font"
            r1.<init>(r2)
            int r2 = android.os.Process.myPid()
            r1.append(r2)
            java.lang.String r2 = "-"
            r1.append(r2)
            int r3 = android.os.Process.myTid()
            r1.append(r3)
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r2 = 0
        L2b:
            r3 = 100
            if (r2 >= r3) goto L7
            java.io.File r3 = new java.io.File
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r1)
            r4.append(r2)
            java.lang.String r4 = r4.toString()
            r3.<init>(r6, r4)
            boolean r4 = r3.createNewFile()     // Catch: java.io.IOException -> L4a
            if (r4 == 0) goto L4a
            goto L4d
        L4a:
            int r2 = r2 + 1
            goto L2b
        L4d:
            if (r3 != 0) goto L50
            return r0
        L50:
            boolean r6 = F1.a.z(r3, r7)     // Catch: java.lang.Throwable -> L66 java.lang.RuntimeException -> L6b
            if (r6 != 0) goto L5a
            r3.delete()
            return r0
        L5a:
            java.lang.String r6 = r3.getPath()     // Catch: java.lang.Throwable -> L66 java.lang.RuntimeException -> L6b
            android.graphics.Typeface r6 = android.graphics.Typeface.createFromFile(r6)     // Catch: java.lang.Throwable -> L66 java.lang.RuntimeException -> L6b
            r3.delete()
            return r6
        L66:
            r6 = move-exception
            r3.delete()
            throw r6
        L6b:
            r3.delete()
            return r0
    }

    public W0.d r(W0.d[] r8) {
            r7 = this;
            int r0 = r8.length
            r1 = 0
            r2 = 0
            r3 = 2147483647(0x7fffffff, float:NaN)
        L6:
            if (r1 >= r0) goto L20
            r4 = r8[r1]
            int r5 = r4.f3036c
            int r5 = r5 + (-400)
            int r5 = java.lang.Math.abs(r5)
            int r5 = r5 * 2
            boolean r6 = r4.f3037d
            int r6 = r6 + r5
            if (r2 == 0) goto L1b
            if (r3 <= r6) goto L1d
        L1b:
            r2 = r4
            r3 = r6
        L1d:
            int r1 = r1 + 1
            goto L6
        L20:
            return r2
    }
}
