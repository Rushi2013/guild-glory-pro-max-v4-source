package B1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class k extends a.AbstractC0220a {
    public static void P(java.io.File r2, java.io.File r3) {
            java.lang.String r0 = "target"
            D1.i.e(r3, r0)
            boolean r0 = r2.exists()
            r1 = 0
            if (r0 == 0) goto L64
            boolean r0 = r3.exists()
            if (r0 == 0) goto L21
            boolean r0 = r3.delete()
            if (r0 == 0) goto L19
            goto L21
        L19:
            B1.a r0 = new B1.a
            java.lang.String r1 = "Tried to overwrite the destination, but failed to delete it."
            r0.<init>(r2, r3, r1)
            throw r0
        L21:
            boolean r0 = r2.isDirectory()
            if (r0 == 0) goto L36
            boolean r0 = r3.mkdirs()
            if (r0 == 0) goto L2e
            goto L54
        L2e:
            B1.b r0 = new B1.b
            java.lang.String r1 = "Failed to create target directory."
            r0.<init>(r2, r3, r1)
            throw r0
        L36:
            java.io.File r0 = r3.getParentFile()
            if (r0 == 0) goto L3f
            r0.mkdirs()
        L3f:
            java.io.FileInputStream r0 = new java.io.FileInputStream
            r0.<init>(r2)
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L55
            r2.<init>(r3)     // Catch: java.lang.Throwable -> L55
            r3 = 8192(0x2000, float:1.148E-41)
            i0.c.l(r0, r2, r3)     // Catch: java.lang.Throwable -> L57
            F1.a.t(r2, r1)     // Catch: java.lang.Throwable -> L55
            F1.a.t(r0, r1)
        L54:
            return
        L55:
            r2 = move-exception
            goto L5e
        L57:
            r3 = move-exception
            throw r3     // Catch: java.lang.Throwable -> L59
        L59:
            r1 = move-exception
            F1.a.t(r2, r3)     // Catch: java.lang.Throwable -> L55
            throw r1     // Catch: java.lang.Throwable -> L55
        L5e:
            throw r2     // Catch: java.lang.Throwable -> L5f
        L5f:
            r3 = move-exception
            F1.a.t(r0, r2)
            throw r3
        L64:
            B1.a r3 = new B1.a
            java.lang.String r0 = "The source file doesn't exist."
            r3.<init>(r2, r1, r0)
            throw r3
    }

    public static void Q(java.io.File r4) {
            B1.i r0 = new B1.i
            r0.<init>(r4)
            B1.g r4 = new B1.g
            r4.<init>(r0)
            r0 = 1
        Lb:
            r1 = r0
        Lc:
            boolean r2 = r4.hasNext()
            if (r2 == 0) goto L29
            java.lang.Object r2 = r4.next()
            java.io.File r2 = (java.io.File) r2
            boolean r3 = r2.delete()
            if (r3 != 0) goto L24
            boolean r2 = r2.exists()
            if (r2 != 0) goto L27
        L24:
            if (r1 == 0) goto L27
            goto Lb
        L27:
            r1 = 0
            goto Lc
        L29:
            return
    }

    public static java.lang.String R(java.io.File r2, java.nio.charset.Charset r3) {
            java.lang.String r0 = "<this>"
            D1.i.e(r2, r0)
            java.lang.String r0 = "charset"
            D1.i.e(r3, r0)
            java.io.InputStreamReader r0 = new java.io.InputStreamReader
            java.io.FileInputStream r1 = new java.io.FileInputStream
            r1.<init>(r2)
            r0.<init>(r1, r3)
            java.lang.String r2 = i0.c.F(r0)     // Catch: java.lang.Throwable -> L1d
            r3 = 0
            F1.a.t(r0, r3)
            return r2
        L1d:
            r2 = move-exception
            throw r2     // Catch: java.lang.Throwable -> L1f
        L1f:
            r3 = move-exception
            F1.a.t(r0, r2)
            throw r3
    }

    public static void S(java.io.File r1, java.lang.String r2, java.nio.charset.Charset r3) {
            java.lang.String r0 = "<this>"
            D1.i.e(r1, r0)
            java.lang.String r0 = "charset"
            D1.i.e(r3, r0)
            java.io.FileOutputStream r0 = new java.io.FileOutputStream
            r0.<init>(r1)
            T(r0, r2, r3)     // Catch: java.lang.Throwable -> L17
            r1 = 0
            F1.a.t(r0, r1)
            return
        L17:
            r1 = move-exception
            throw r1     // Catch: java.lang.Throwable -> L19
        L19:
            r2 = move-exception
            F1.a.t(r0, r1)
            throw r2
    }

    public static final void T(java.io.FileOutputStream r9, java.lang.String r10, java.nio.charset.Charset r11) {
            java.lang.String r0 = "charset"
            D1.i.e(r11, r0)
            int r0 = r10.length()
            r1 = 16384(0x4000, float:2.2959E-41)
            if (r0 >= r1) goto L1a
            byte[] r10 = r10.getBytes(r11)
            java.lang.String r11 = "getBytes(...)"
            D1.i.d(r10, r11)
            r9.write(r10)
            return
        L1a:
            java.nio.charset.CharsetEncoder r11 = r11.newEncoder()
            java.nio.charset.CodingErrorAction r0 = java.nio.charset.CodingErrorAction.REPLACE
            java.nio.charset.CharsetEncoder r11 = r11.onMalformedInput(r0)
            java.nio.charset.CharsetEncoder r11 = r11.onUnmappableCharacter(r0)
            r0 = 8192(0x2000, float:1.148E-41)
            java.nio.CharBuffer r1 = java.nio.CharBuffer.allocate(r0)
            D1.i.b(r11)
            float r2 = r11.maxBytesPerChar()
            double r2 = (double) r2
            double r2 = java.lang.Math.ceil(r2)
            float r2 = (float) r2
            int r2 = (int) r2
            int r0 = r0 * r2
            java.nio.ByteBuffer r0 = java.nio.ByteBuffer.allocate(r0)
            java.lang.String r2 = "allocate(...)"
            D1.i.d(r0, r2)
            r2 = 0
            r3 = r2
            r4 = r3
        L49:
            int r5 = r10.length()
            if (r3 >= r5) goto Lae
            int r5 = 8192 - r4
            int r6 = r10.length()
            int r6 = r6 - r3
            int r5 = java.lang.Math.min(r5, r6)
            int r6 = r3 + r5
            char[] r7 = r1.array()
            java.lang.String r8 = "array(...)"
            D1.i.d(r7, r8)
            r10.getChars(r3, r6, r7, r4)
            int r5 = r5 + r4
            r1.limit(r5)
            int r3 = r10.length()
            r4 = 1
            if (r6 != r3) goto L75
            r3 = r4
            goto L76
        L75:
            r3 = r2
        L76:
            java.nio.charset.CoderResult r3 = r11.encode(r1, r0, r3)
            boolean r3 = r3.isUnderflow()
            if (r3 == 0) goto La6
            byte[] r3 = r0.array()
            int r5 = r0.position()
            r9.write(r3, r2, r5)
            int r3 = r1.position()
            int r5 = r1.limit()
            if (r3 == r5) goto L9d
            char r3 = r1.get()
            r1.put(r2, r3)
            goto L9e
        L9d:
            r4 = r2
        L9e:
            r1.clear()
            r0.clear()
            r3 = r6
            goto L49
        La6:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Check failed."
            r9.<init>(r10)
            throw r9
        Lae:
            return
    }
}
