package L1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class g extends L1.n {
    public static java.lang.String A0(java.lang.String r2, java.lang.String r3) {
            java.lang.String r0 = "delimiter"
            D1.i.e(r3, r0)
            r0 = 6
            r1 = 0
            int r0 = t0(r1, r0, r2, r3, r1)
            r1 = -1
            if (r0 != r1) goto Lf
            goto L21
        Lf:
            int r3 = r3.length()
            int r3 = r3 + r0
            int r0 = r2.length()
            java.lang.String r2 = r2.substring(r3, r0)
            java.lang.String r3 = "substring(...)"
            D1.i.d(r2, r3)
        L21:
            return r2
    }

    public static java.lang.String B0(java.lang.String r2) {
            java.lang.String r0 = "<this>"
            D1.i.e(r2, r0)
            java.lang.String r0 = "missingDelimiterValue"
            D1.i.e(r2, r0)
            int r0 = r0(r2)
            r1 = 46
            int r0 = r2.lastIndexOf(r1, r0)
            r1 = -1
            if (r0 != r1) goto L18
            goto L27
        L18:
            int r0 = r0 + 1
            int r1 = r2.length()
            java.lang.String r2 = r2.substring(r0, r1)
            java.lang.String r0 = "substring(...)"
            D1.i.d(r2, r0)
        L27:
            return r2
    }

    public static java.lang.String C0(java.lang.String r1, int r2) {
            java.lang.String r0 = "<this>"
            D1.i.e(r1, r0)
            if (r2 < 0) goto L19
            int r0 = r1.length()
            if (r2 <= r0) goto Le
            r2 = r0
        Le:
            r0 = 0
            java.lang.String r1 = r1.substring(r0, r2)
            java.lang.String r2 = "substring(...)"
            D1.i.d(r1, r2)
            return r1
        L19:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r0 = "Requested character count "
            r1.<init>(r0)
            r1.append(r2)
            java.lang.String r2 = " is less than zero."
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }

    public static java.lang.CharSequence D0(java.lang.String r5) {
            java.lang.String r0 = "<this>"
            D1.i.e(r5, r0)
            int r0 = r5.length()
            r1 = 1
            int r0 = r0 - r1
            r2 = 0
            r3 = r2
        Ld:
            if (r2 > r0) goto L2b
            if (r3 != 0) goto L13
            r4 = r2
            goto L14
        L13:
            r4 = r0
        L14:
            char r4 = r5.charAt(r4)
            boolean r4 = i0.c.C(r4)
            if (r3 != 0) goto L25
            if (r4 != 0) goto L22
            r3 = r1
            goto Ld
        L22:
            int r2 = r2 + 1
            goto Ld
        L25:
            if (r4 != 0) goto L28
            goto L2b
        L28:
            int r0 = r0 + (-1)
            goto Ld
        L2b:
            int r0 = r0 + r1
            java.lang.CharSequence r5 = r5.subSequence(r2, r0)
            return r5
    }

    public static boolean q0(java.lang.String r2, java.lang.String r3, boolean r4) {
            java.lang.String r0 = "<this>"
            D1.i.e(r2, r0)
            r0 = 2
            r1 = 0
            int r2 = t0(r1, r0, r2, r3, r4)
            if (r2 < 0) goto Le
            r1 = 1
        Le:
            return r1
    }

    public static final int r0(java.lang.CharSequence r1) {
            java.lang.String r0 = "<this>"
            D1.i.e(r1, r0)
            int r1 = r1.length()
            int r1 = r1 + (-1)
            return r1
    }

    public static final int s0(java.lang.CharSequence r10, java.lang.String r11, int r12, boolean r13) {
            java.lang.String r0 = "<this>"
            D1.i.e(r10, r0)
            java.lang.String r0 = "string"
            D1.i.e(r11, r0)
            if (r13 != 0) goto L19
            boolean r0 = r10 instanceof java.lang.String
            if (r0 != 0) goto L11
            goto L19
        L11:
            java.lang.String r10 = (java.lang.String) r10
            int r10 = r10.indexOf(r11, r12)
            goto L72
        L19:
            int r0 = r10.length()
            r1 = -1
            r2 = 0
            I1.d r3 = new I1.d
            if (r12 >= 0) goto L24
            r12 = r2
        L24:
            int r2 = r10.length()
            if (r0 <= r2) goto L2b
            r0 = r2
        L2b:
            r2 = 1
            r3.<init>(r12, r0, r2)
            boolean r12 = r10 instanceof java.lang.String
            int r0 = r3.f1772f
            int r2 = r3.f1771e
            int r3 = r3.f1770d
            if (r12 == 0) goto L5a
            if (r11 == 0) goto L5a
            if (r0 <= 0) goto L3f
            if (r3 <= r2) goto L43
        L3f:
            if (r0 >= 0) goto L71
            if (r2 > r3) goto L71
        L43:
            r6 = r10
            java.lang.String r6 = (java.lang.String) r6
            int r8 = r11.length()
            r5 = 0
            r4 = r11
            r7 = r3
            r9 = r13
            boolean r12 = L1.n.l0(r4, r5, r6, r7, r8, r9)
            if (r12 == 0) goto L56
        L54:
            r10 = r3
            goto L72
        L56:
            if (r3 == r2) goto L71
            int r3 = r3 + r0
            goto L43
        L5a:
            if (r0 <= 0) goto L5e
            if (r3 <= r2) goto L62
        L5e:
            if (r0 >= 0) goto L71
            if (r2 > r3) goto L71
        L62:
            int r12 = r11.length()
            boolean r12 = y0(r3, r12, r10, r11, r13)
            if (r12 == 0) goto L6d
            goto L54
        L6d:
            if (r3 == r2) goto L71
            int r3 = r3 + r0
            goto L62
        L71:
            r10 = r1
        L72:
            return r10
    }

    public static /* synthetic */ int t0(int r2, int r3, java.lang.CharSequence r4, java.lang.String r5, boolean r6) {
            r0 = r3 & 2
            r1 = 0
            if (r0 == 0) goto L6
            r2 = r1
        L6:
            r3 = r3 & 4
            if (r3 == 0) goto Lb
            r6 = r1
        Lb:
            int r2 = s0(r4, r5, r2, r6)
            return r2
    }

    public static int u0(java.lang.CharSequence r4, char r5, int r6, boolean r7, int r8) {
            r0 = 1
            r1 = r8 & 2
            r2 = 0
            if (r1 == 0) goto L7
            r6 = r2
        L7:
            r8 = r8 & 4
            if (r8 == 0) goto Lc
            r7 = r2
        Lc:
            java.lang.String r8 = "<this>"
            D1.i.e(r4, r8)
            if (r7 != 0) goto L1f
            boolean r8 = r4 instanceof java.lang.String
            if (r8 != 0) goto L18
            goto L1f
        L18:
            java.lang.String r4 = (java.lang.String) r4
            int r4 = r4.indexOf(r5, r6)
            goto L63
        L1f:
            char[] r8 = new char[r0]
            r8[r2] = r5
            if (r7 != 0) goto L32
            boolean r5 = r4 instanceof java.lang.String
            if (r5 == 0) goto L32
            char r5 = r8[r2]
            java.lang.String r4 = (java.lang.String) r4
            int r4 = r4.indexOf(r5, r6)
            goto L63
        L32:
            if (r6 >= 0) goto L35
            r6 = r2
        L35:
            int r5 = r0(r4)
            if (r6 > r5) goto L62
        L3b:
            char r1 = r4.charAt(r6)
            char r3 = r8[r2]
            if (r3 != r1) goto L44
            goto L60
        L44:
            if (r7 != 0) goto L47
            goto L5c
        L47:
            char r3 = java.lang.Character.toUpperCase(r3)
            char r1 = java.lang.Character.toUpperCase(r1)
            if (r3 == r1) goto L60
            char r3 = java.lang.Character.toLowerCase(r3)
            char r1 = java.lang.Character.toLowerCase(r1)
            if (r3 != r1) goto L5c
            goto L60
        L5c:
            if (r6 == r5) goto L62
            int r6 = r6 + r0
            goto L3b
        L60:
            r4 = r6
            goto L63
        L62:
            r4 = -1
        L63:
            return r4
    }

    public static boolean v0(java.lang.CharSequence r3) {
            java.lang.String r0 = "<this>"
            D1.i.e(r3, r0)
            r0 = 0
            r1 = r0
        L7:
            int r2 = r3.length()
            if (r1 >= r2) goto L1b
            char r2 = r3.charAt(r1)
            boolean r2 = i0.c.C(r2)
            if (r2 != 0) goto L18
            goto L1c
        L18:
            int r1 = r1 + 1
            goto L7
        L1b:
            r0 = 1
        L1c:
            return r0
    }

    public static java.util.List w0(java.lang.CharSequence r3) {
            java.lang.String r0 = "<this>"
            D1.i.e(r3, r0)
            java.lang.String r0 = "\r\n"
            java.lang.String r1 = "\n"
            java.lang.String r2 = "\r"
            java.lang.String[] r0 = new java.lang.String[]{r0, r1, r2}
            r1 = 0
            L1.c r0 = x0(r3, r0, r1, r1)
            A.h0 r1 = new A.h0
            r2 = 6
            r1.<init>(r2, r3)
            B1.i r3 = new B1.i
            r3.<init>(r0, r1)
            java.util.List r3 = K1.h.n0(r3)
            return r3
    }

    public static L1.c x0(java.lang.CharSequence r2, java.lang.String[] r3, boolean r4, int r5) {
            if (r5 < 0) goto L12
            java.util.List r3 = s1.k.q0(r3)
            L1.c r0 = new L1.c
            L1.o r1 = new L1.o
            r1.<init>(r3, r4)
            r3 = 0
            r0.<init>(r2, r3, r5, r1)
            return r0
        L12:
            java.lang.String r2 = "Limit must be non-negative, but was "
            java.lang.String r2 = A.AbstractC0016m.d(r2, r5)
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r3.<init>(r2)
            throw r3
    }

    public static final boolean y0(int r4, int r5, java.lang.CharSequence r6, java.lang.String r7, boolean r8) {
            java.lang.String r0 = "<this>"
            D1.i.e(r7, r0)
            java.lang.String r0 = "other"
            D1.i.e(r6, r0)
            r0 = 0
            if (r4 < 0) goto L4a
            int r1 = r7.length()
            int r1 = r1 - r5
            if (r1 < 0) goto L4a
            int r1 = r6.length()
            int r1 = r1 - r5
            if (r4 <= r1) goto L1c
            goto L4a
        L1c:
            r1 = r0
        L1d:
            if (r1 >= r5) goto L48
            char r2 = r7.charAt(r1)
            int r3 = r4 + r1
            char r3 = r6.charAt(r3)
            if (r2 != r3) goto L2c
            goto L45
        L2c:
            if (r8 != 0) goto L2f
            goto L44
        L2f:
            char r2 = java.lang.Character.toUpperCase(r2)
            char r3 = java.lang.Character.toUpperCase(r3)
            if (r2 == r3) goto L45
            char r2 = java.lang.Character.toLowerCase(r2)
            char r3 = java.lang.Character.toLowerCase(r3)
            if (r2 != r3) goto L44
            goto L45
        L44:
            return r0
        L45:
            int r1 = r1 + 1
            goto L1d
        L48:
            r4 = 1
            return r4
        L4a:
            return r0
    }

    public static java.util.List z0(java.lang.String r7, java.lang.String[] r8, int r9, int r10) {
            r10 = r10 & 4
            r0 = 0
            if (r10 == 0) goto L6
            r9 = r0
        L6:
            int r10 = r8.length
            r1 = 1
            if (r10 != r1) goto L7c
            r10 = r8[r0]
            int r2 = r10.length()
            if (r2 != 0) goto L14
            goto L7c
        L14:
            if (r9 < 0) goto L6c
            int r8 = s0(r7, r10, r0, r0)
            r2 = -1
            if (r8 == r2) goto L63
            if (r9 != r1) goto L20
            goto L63
        L20:
            if (r9 <= 0) goto L24
            r3 = r1
            goto L25
        L24:
            r3 = r0
        L25:
            java.util.ArrayList r4 = new java.util.ArrayList
            r5 = 10
            if (r3 == 0) goto L2f
            if (r9 <= r5) goto L2e
            goto L2f
        L2e:
            r5 = r9
        L2f:
            r4.<init>(r5)
            r5 = r0
        L33:
            java.lang.CharSequence r5 = r7.subSequence(r5, r8)
            java.lang.String r5 = r5.toString()
            r4.add(r5)
            int r5 = r10.length()
            int r5 = r5 + r8
            if (r3 == 0) goto L4d
            int r8 = r4.size()
            int r6 = r9 + (-1)
            if (r8 == r6) goto L53
        L4d:
            int r8 = s0(r7, r10, r5, r0)
            if (r8 != r2) goto L33
        L53:
            int r8 = r7.length()
            java.lang.CharSequence r7 = r7.subSequence(r5, r8)
            java.lang.String r7 = r7.toString()
            r4.add(r7)
            goto Lb7
        L63:
            java.lang.String r7 = r7.toString()
            java.util.List r4 = Y.f.v(r7)
            goto Lb7
        L6c:
            java.lang.String r7 = "Limit must be non-negative, but was "
            java.lang.String r7 = A.AbstractC0016m.d(r7, r9)
            java.lang.IllegalArgumentException r8 = new java.lang.IllegalArgumentException
            java.lang.String r7 = r7.toString()
            r8.<init>(r7)
            throw r8
        L7c:
            L1.c r8 = x0(r7, r8, r0, r9)
            K1.j r9 = new K1.j
            r9.<init>(r8)
            java.util.ArrayList r4 = new java.util.ArrayList
            int r8 = s1.n.K(r9)
            r4.<init>(r8)
            java.util.Iterator r8 = r9.iterator()
        L92:
            r9 = r8
            L1.b r9 = (L1.b) r9
            boolean r10 = r9.hasNext()
            if (r10 == 0) goto Lb7
            java.lang.Object r9 = r9.next()
            I1.d r9 = (I1.d) r9
            java.lang.String r10 = "range"
            D1.i.e(r9, r10)
            int r10 = r9.f1771e
            int r10 = r10 + r1
            int r9 = r9.f1770d
            java.lang.CharSequence r9 = r7.subSequence(r9, r10)
            java.lang.String r9 = r9.toString()
            r4.add(r9)
            goto L92
        Lb7:
            return r4
    }
}
