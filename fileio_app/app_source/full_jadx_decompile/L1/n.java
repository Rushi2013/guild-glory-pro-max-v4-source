package L1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class n extends L1.m {
    public static final boolean l0(java.lang.String r6, int r7, java.lang.String r8, int r9, int r10, boolean r11) {
            java.lang.String r0 = "<this>"
            D1.i.e(r6, r0)
            java.lang.String r0 = "other"
            D1.i.e(r8, r0)
            if (r11 != 0) goto L11
            boolean r6 = r6.regionMatches(r7, r8, r9, r10)
            goto L1b
        L11:
            r0 = r6
            r1 = r11
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            boolean r6 = r0.regionMatches(r1, r2, r3, r4, r5)
        L1b:
            return r6
    }

    public static java.lang.String m0() {
            java.lang.String r0 = "H"
            r1 = 0
            char r0 = r0.charAt(r1)
            r2 = 10
            char[] r3 = new char[r2]
        Lb:
            if (r1 >= r2) goto L12
            r3[r1] = r0
            int r1 = r1 + 1
            goto Lb
        L12:
            java.lang.String r0 = new java.lang.String
            r0.<init>(r3)
            return r0
    }

    public static java.lang.String n0(java.lang.String r7, java.lang.String r8, java.lang.String r9) {
            java.lang.String r0 = "<this>"
            D1.i.e(r7, r0)
            r0 = 0
            int r1 = L1.g.s0(r7, r8, r0, r0)
            if (r1 >= 0) goto Ld
            goto L4d
        Ld:
            int r2 = r8.length()
            r3 = 1
            if (r2 >= r3) goto L15
            goto L16
        L15:
            r3 = r2
        L16:
            int r4 = r7.length()
            int r4 = r4 - r2
            int r5 = r9.length()
            int r5 = r5 + r4
            if (r5 < 0) goto L4e
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>(r5)
            r5 = r0
        L28:
            r4.append(r7, r5, r1)
            r4.append(r9)
            int r5 = r1 + r2
            int r6 = r7.length()
            if (r1 >= r6) goto L3d
            int r1 = r1 + r3
            int r1 = L1.g.s0(r7, r8, r1, r0)
            if (r1 > 0) goto L28
        L3d:
            int r8 = r7.length()
            r4.append(r7, r5, r8)
            java.lang.String r7 = r4.toString()
            java.lang.String r8 = "toString(...)"
            D1.i.d(r7, r8)
        L4d:
            return r7
        L4e:
            java.lang.OutOfMemoryError r7 = new java.lang.OutOfMemoryError
            r7.<init>()
            throw r7
    }

    public static boolean o0(java.lang.String r6, java.lang.String r7, boolean r8) {
            java.lang.String r0 = "<this>"
            D1.i.e(r6, r0)
            if (r8 != 0) goto Lc
            boolean r6 = r6.startsWith(r7)
            return r6
        Lc:
            int r4 = r7.length()
            r1 = 0
            r3 = 0
            r0 = r6
            r2 = r7
            r5 = r8
            boolean r6 = l0(r0, r1, r2, r3, r4, r5)
            return r6
    }

    public static java.lang.Long p0(java.lang.String r19) {
            r0 = r19
            java.lang.String r1 = "<this>"
            D1.i.e(r0, r1)
            r1 = 10
            i0.c.j(r1)
            int r2 = r19.length()
            r3 = 0
            if (r2 != 0) goto L15
            goto L86
        L15:
            r4 = 0
            char r5 = r0.charAt(r4)
            r6 = 48
            int r6 = D1.i.f(r5, r6)
            r7 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            if (r6 >= 0) goto L3f
            r6 = 1
            if (r2 != r6) goto L2c
            goto L86
        L2c:
            r9 = 43
            if (r5 == r9) goto L39
            r4 = 45
            if (r5 == r4) goto L35
            goto L86
        L35:
            r7 = -9223372036854775808
            r4 = r6
            goto L40
        L39:
            r18 = r6
            r6 = r4
            r4 = r18
            goto L40
        L3f:
            r6 = r4
        L40:
            r9 = -256204778801521550(0xfc71c71c71c71c72, double:-2.772000429909333E291)
            r11 = 0
            r13 = r9
        L48:
            if (r4 >= r2) goto L78
            char r5 = r0.charAt(r4)
            int r5 = java.lang.Character.digit(r5, r1)
            if (r5 >= 0) goto L55
            goto L86
        L55:
            int r15 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r15 >= 0) goto L65
            int r13 = (r13 > r9 ? 1 : (r13 == r9 ? 0 : -1))
            if (r13 != 0) goto L86
            long r13 = (long) r1
            long r13 = r7 / r13
            int r15 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r15 >= 0) goto L65
            goto L86
        L65:
            long r9 = (long) r1
            long r11 = r11 * r9
            long r9 = (long) r5
            long r16 = r7 + r9
            int r5 = (r11 > r16 ? 1 : (r11 == r16 ? 0 : -1))
            if (r5 >= 0) goto L6f
            goto L86
        L6f:
            long r11 = r11 - r9
            int r4 = r4 + 1
            r9 = -256204778801521550(0xfc71c71c71c71c72, double:-2.772000429909333E291)
            goto L48
        L78:
            if (r6 == 0) goto L80
            java.lang.Long r0 = java.lang.Long.valueOf(r11)
        L7e:
            r3 = r0
            goto L86
        L80:
            long r0 = -r11
            java.lang.Long r0 = java.lang.Long.valueOf(r0)
            goto L7e
        L86:
            return r3
    }
}
