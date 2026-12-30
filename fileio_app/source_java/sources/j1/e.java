package j1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class e {

    /* renamed from: a  reason: collision with root package name */
    public static final E0.a f4378a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final byte[] f4379b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final byte[] f4380c = null;

    /* renamed from: d  reason: collision with root package name */
    public static final byte[] f4381d = null;

    /* renamed from: e  reason: collision with root package name */
    public static final byte[] f4382e = null;

    /* renamed from: f  reason: collision with root package name */
    public static final byte[] f4383f = null;

    /* renamed from: g  reason: collision with root package name */
    public static final byte[] f4384g = null;

    /* renamed from: h  reason: collision with root package name */
    public static final byte[] f4385h = null;

    /* renamed from: i  reason: collision with root package name */
    public static final byte[] f4386i = null;

    /* renamed from: j  reason: collision with root package name */
    public static final byte[] f4387j = null;

    static {
            r0 = 4
            E0.a r1 = new E0.a
            r2 = 20
            r1.<init>(r2)
            j1.e.f4378a = r1
            byte[] r1 = new byte[r0]
            r1 = {x004a: FILL_ARRAY_DATA  , data: [112, 114, 111, 0} // fill-array
            j1.e.f4379b = r1
            byte[] r1 = new byte[r0]
            r1 = {x0050: FILL_ARRAY_DATA  , data: [112, 114, 109, 0} // fill-array
            j1.e.f4380c = r1
            byte[] r1 = new byte[r0]
            r1 = {x0056: FILL_ARRAY_DATA  , data: [48, 49, 53, 0} // fill-array
            j1.e.f4381d = r1
            byte[] r1 = new byte[r0]
            r1 = {x005c: FILL_ARRAY_DATA  , data: [48, 49, 48, 0} // fill-array
            j1.e.f4382e = r1
            byte[] r1 = new byte[r0]
            r1 = {x0062: FILL_ARRAY_DATA  , data: [48, 48, 57, 0} // fill-array
            j1.e.f4383f = r1
            byte[] r1 = new byte[r0]
            r1 = {x0068: FILL_ARRAY_DATA  , data: [48, 48, 53, 0} // fill-array
            j1.e.f4384g = r1
            byte[] r1 = new byte[r0]
            r1 = {x006e: FILL_ARRAY_DATA  , data: [48, 48, 49, 0} // fill-array
            j1.e.f4385h = r1
            byte[] r1 = new byte[r0]
            r1 = {x0074: FILL_ARRAY_DATA  , data: [48, 48, 49, 0} // fill-array
            j1.e.f4386i = r1
            byte[] r0 = new byte[r0]
            r0 = {x007a: FILL_ARRAY_DATA  , data: [48, 48, 50, 0} // fill-array
            j1.e.f4387j = r0
            return
    }

    public static byte[] a(byte[] r3) {
            java.util.zip.Deflater r0 = new java.util.zip.Deflater
            r1 = 1
            r0.<init>(r1)
            java.io.ByteArrayOutputStream r1 = new java.io.ByteArrayOutputStream
            r1.<init>()
            java.util.zip.DeflaterOutputStream r2 = new java.util.zip.DeflaterOutputStream     // Catch: java.lang.Throwable -> L1e
            r2.<init>(r1, r0)     // Catch: java.lang.Throwable -> L1e
            r2.write(r3)     // Catch: java.lang.Throwable -> L20
            r2.close()     // Catch: java.lang.Throwable -> L1e
            r0.end()
            byte[] r3 = r1.toByteArray()
            return r3
        L1e:
            r3 = move-exception
            goto L2a
        L20:
            r3 = move-exception
            r2.close()     // Catch: java.lang.Throwable -> L25
            goto L29
        L25:
            r1 = move-exception
            r3.addSuppressed(r1)     // Catch: java.lang.Throwable -> L1e
        L29:
            throw r3     // Catch: java.lang.Throwable -> L1e
        L2a:
            r0.end()
            throw r3
    }

    public static byte[] b(j1.C0386b[] r11, byte[] r12) {
            int r0 = r11.length
            r1 = 0
            r2 = r1
            r3 = r2
        L4:
            if (r2 >= r0) goto L30
            r4 = r11[r2]
            java.lang.String r5 = r4.f4369a
            java.lang.String r6 = r4.f4370b
            java.lang.String r5 = d(r5, r6, r12)
            java.nio.charset.Charset r6 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r5 = r5.getBytes(r6)
            int r5 = r5.length
            int r5 = r5 + 16
            int r6 = r4.f4373e
            int r6 = r6 * 2
            int r6 = r6 + r5
            int r5 = r4.f4374f
            int r6 = r6 + r5
            int r4 = r4.f4375g
            int r4 = r4 * 2
            int r4 = r4 + 7
            r4 = r4 & (-8)
            int r4 = r4 / 8
            int r4 = r4 + r6
            int r3 = r3 + r4
            int r2 = r2 + 1
            goto L4
        L30:
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>(r3)
            byte[] r2 = j1.e.f4383f
            boolean r2 = java.util.Arrays.equals(r12, r2)
            if (r2 == 0) goto L69
            int r2 = r11.length
            r4 = r1
        L3f:
            if (r4 >= r2) goto L9e
            r5 = r11[r4]
            java.lang.String r6 = r5.f4369a
            java.lang.String r7 = r5.f4370b
            java.lang.String r6 = d(r6, r7, r12)
            p(r0, r5, r6)
            r(r0, r5)
            int[] r6 = r5.f4376h
            int r7 = r6.length
            r8 = r1
            r9 = r8
        L56:
            if (r8 >= r7) goto L63
            r10 = r6[r8]
            int r9 = r10 - r9
            u(r0, r9)
            int r8 = r8 + 1
            r9 = r10
            goto L56
        L63:
            q(r0, r5)
            int r4 = r4 + 1
            goto L3f
        L69:
            int r2 = r11.length
            r4 = r1
        L6b:
            if (r4 >= r2) goto L7d
            r5 = r11[r4]
            java.lang.String r6 = r5.f4369a
            java.lang.String r7 = r5.f4370b
            java.lang.String r6 = d(r6, r7, r12)
            p(r0, r5, r6)
            int r4 = r4 + 1
            goto L6b
        L7d:
            int r12 = r11.length
            r2 = r1
        L7f:
            if (r2 >= r12) goto L9e
            r4 = r11[r2]
            r(r0, r4)
            int[] r5 = r4.f4376h
            int r6 = r5.length
            r7 = r1
            r8 = r7
        L8b:
            if (r7 >= r6) goto L98
            r9 = r5[r7]
            int r8 = r9 - r8
            u(r0, r8)
            int r7 = r7 + 1
            r8 = r9
            goto L8b
        L98:
            q(r0, r4)
            int r2 = r2 + 1
            goto L7f
        L9e:
            int r11 = r0.size()
            if (r11 != r3) goto La9
            byte[] r11 = r0.toByteArray()
            return r11
        La9:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "The bytes saved do not match expectation. actual="
            r11.<init>(r12)
            int r12 = r0.size()
            r11.append(r12)
            java.lang.String r12 = " expected="
            r11.append(r12)
            r11.append(r3)
            java.lang.String r11 = r11.toString()
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            r12.<init>(r11)
            throw r12
    }

    public static boolean c(java.io.File r6) {
            boolean r0 = r6.isDirectory()
            r1 = 1
            if (r0 == 0) goto L25
            java.io.File[] r6 = r6.listFiles()
            r0 = 0
            if (r6 != 0) goto Lf
            return r0
        Lf:
            int r2 = r6.length
            r3 = r0
            r4 = r1
        L12:
            if (r3 >= r2) goto L24
            r5 = r6[r3]
            boolean r5 = c(r5)
            if (r5 == 0) goto L20
            if (r4 == 0) goto L20
            r4 = r1
            goto L21
        L20:
            r4 = r0
        L21:
            int r3 = r3 + 1
            goto L12
        L24:
            return r4
        L25:
            r6.delete()
            return r1
    }

    public static java.lang.String d(java.lang.String r6, java.lang.String r7, byte[] r8) {
            byte[] r0 = j1.e.f4385h
            boolean r1 = java.util.Arrays.equals(r8, r0)
            byte[] r2 = j1.e.f4384g
            java.lang.String r3 = "!"
            java.lang.String r4 = ":"
            if (r1 == 0) goto L10
        Le:
            r1 = r4
            goto L18
        L10:
            boolean r1 = java.util.Arrays.equals(r8, r2)
            if (r1 == 0) goto L17
            goto Le
        L17:
            r1 = r3
        L18:
            int r5 = r6.length()
            if (r5 > 0) goto L34
            boolean r6 = r3.equals(r1)
            if (r6 == 0) goto L29
            java.lang.String r7 = r7.replace(r4, r3)
            goto L33
        L29:
            boolean r6 = r4.equals(r1)
            if (r6 == 0) goto L33
            java.lang.String r7 = r7.replace(r3, r4)
        L33:
            return r7
        L34:
            java.lang.String r5 = "classes.dex"
            boolean r5 = r7.equals(r5)
            if (r5 == 0) goto L3d
            return r6
        L3d:
            boolean r5 = r7.contains(r3)
            if (r5 != 0) goto L75
            boolean r5 = r7.contains(r4)
            if (r5 == 0) goto L4a
            goto L75
        L4a:
            java.lang.String r1 = ".apk"
            boolean r1 = r7.endsWith(r1)
            if (r1 == 0) goto L53
            return r7
        L53:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            r1.append(r6)
            boolean r6 = java.util.Arrays.equals(r8, r0)
            if (r6 == 0) goto L63
        L61:
            r3 = r4
            goto L6a
        L63:
            boolean r6 = java.util.Arrays.equals(r8, r2)
            if (r6 == 0) goto L6a
            goto L61
        L6a:
            r1.append(r3)
            r1.append(r7)
            java.lang.String r6 = r1.toString()
            return r6
        L75:
            boolean r6 = r3.equals(r1)
            if (r6 == 0) goto L80
            java.lang.String r7 = r7.replace(r4, r3)
            goto L8a
        L80:
            boolean r6 = r4.equals(r1)
            if (r6 == 0) goto L8a
            java.lang.String r7 = r7.replace(r3, r4)
        L8a:
            return r7
    }

    public static void e(android.content.pm.PackageInfo r2, java.io.File r3) {
            java.io.File r0 = new java.io.File
            java.lang.String r1 = "profileinstaller_profileWrittenFor_lastUpdateTime.dat"
            r0.<init>(r3, r1)
            java.io.DataOutputStream r3 = new java.io.DataOutputStream     // Catch: java.io.IOException -> L24
            java.io.FileOutputStream r1 = new java.io.FileOutputStream     // Catch: java.io.IOException -> L24
            r1.<init>(r0)     // Catch: java.io.IOException -> L24
            r3.<init>(r1)     // Catch: java.io.IOException -> L24
            long r0 = r2.lastUpdateTime     // Catch: java.lang.Throwable -> L1a
            r3.writeLong(r0)     // Catch: java.lang.Throwable -> L1a
            r3.close()     // Catch: java.io.IOException -> L24
            goto L24
        L1a:
            r2 = move-exception
            r3.close()     // Catch: java.lang.Throwable -> L1f
            goto L23
        L1f:
            r3 = move-exception
            r2.addSuppressed(r3)     // Catch: java.io.IOException -> L24
        L23:
            throw r2     // Catch: java.io.IOException -> L24
        L24:
            return
    }

    public static byte[] f(java.io.InputStream r3, int r4) {
            byte[] r0 = new byte[r4]
            r1 = 0
        L3:
            if (r1 >= r4) goto L1b
            int r2 = r4 - r1
            int r2 = r3.read(r0, r1, r2)
            if (r2 < 0) goto Lf
            int r1 = r1 + r2
            goto L3
        Lf:
            java.lang.String r3 = "Not enough bytes to read: "
            java.lang.String r3 = A.AbstractC0016m.d(r3, r4)
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            r4.<init>(r3)
            throw r4
        L1b:
            return r0
    }

    public static int[] g(java.io.ByteArrayInputStream r5, int r6) {
            int[] r0 = new int[r6]
            r1 = 0
            r2 = r1
        L4:
            if (r1 >= r6) goto L12
            r3 = 2
            long r3 = m(r5, r3)
            int r3 = (int) r3
            int r2 = r2 + r3
            r0[r1] = r2
            int r1 = r1 + 1
            goto L4
        L12:
            return r0
    }

    public static byte[] h(java.io.FileInputStream r8, int r9, int r10) {
            java.util.zip.Inflater r0 = new java.util.zip.Inflater
            r0.<init>()
            byte[] r1 = new byte[r10]     // Catch: java.lang.Throwable -> L2e
            r2 = 2048(0x800, float:2.87E-42)
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L2e
            r3 = 0
            r4 = r3
            r5 = r4
        Le:
            boolean r6 = r0.finished()     // Catch: java.lang.Throwable -> L2e
            if (r6 != 0) goto L57
            boolean r6 = r0.needsDictionary()     // Catch: java.lang.Throwable -> L2e
            if (r6 != 0) goto L57
            if (r4 >= r9) goto L57
            int r6 = r8.read(r2)     // Catch: java.lang.Throwable -> L2e
            if (r6 < 0) goto L3b
            r0.setInput(r2, r3, r6)     // Catch: java.lang.Throwable -> L2e
            int r7 = r10 - r5
            int r7 = r0.inflate(r1, r5, r7)     // Catch: java.lang.Throwable -> L2e java.util.zip.DataFormatException -> L30
            int r5 = r5 + r7
            int r4 = r4 + r6
            goto Le
        L2e:
            r8 = move-exception
            goto L8a
        L30:
            r8 = move-exception
            java.lang.String r8 = r8.getMessage()     // Catch: java.lang.Throwable -> L2e
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L2e
            throw r9     // Catch: java.lang.Throwable -> L2e
        L3b:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2e
            r8.<init>()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r10 = "Invalid zip data. Stream ended after $totalBytesRead bytes. Expected "
            r8.append(r10)     // Catch: java.lang.Throwable -> L2e
            r8.append(r9)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r9 = " bytes"
            r8.append(r9)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L2e
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L2e
            throw r9     // Catch: java.lang.Throwable -> L2e
        L57:
            if (r4 != r9) goto L6b
            boolean r8 = r0.finished()     // Catch: java.lang.Throwable -> L2e
            if (r8 == 0) goto L63
            r0.end()
            return r1
        L63:
            java.lang.String r8 = "Inflater did not finish"
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L2e
            throw r9     // Catch: java.lang.Throwable -> L2e
        L6b:
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2e
            r8.<init>()     // Catch: java.lang.Throwable -> L2e
            java.lang.String r10 = "Didn't read enough bytes during decompression. expected="
            r8.append(r10)     // Catch: java.lang.Throwable -> L2e
            r8.append(r9)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r9 = " actual="
            r8.append(r9)     // Catch: java.lang.Throwable -> L2e
            r8.append(r4)     // Catch: java.lang.Throwable -> L2e
            java.lang.String r8 = r8.toString()     // Catch: java.lang.Throwable -> L2e
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L2e
            r9.<init>(r8)     // Catch: java.lang.Throwable -> L2e
            throw r9     // Catch: java.lang.Throwable -> L2e
        L8a:
            r0.end()
            throw r8
    }

    public static j1.C0386b[] i(java.io.FileInputStream r6, byte[] r7, byte[] r8, j1.C0386b[] r9) {
            byte[] r0 = j1.e.f4386i
            boolean r1 = java.util.Arrays.equals(r7, r0)
            java.lang.String r2 = "Unsupported meta version"
            java.lang.String r3 = "Content found after the end of file"
            r4 = 4
            if (r1 == 0) goto L60
            byte[] r1 = j1.e.f4381d
            boolean r8 = java.util.Arrays.equals(r1, r8)
            if (r8 != 0) goto L58
            boolean r7 = java.util.Arrays.equals(r7, r0)
            if (r7 == 0) goto L52
            r7 = 1
            long r7 = m(r6, r7)
            int r7 = (int) r7
            long r0 = m(r6, r4)
            long r4 = m(r6, r4)
            int r8 = (int) r4
            int r0 = (int) r0
            byte[] r8 = h(r6, r8, r0)
            int r6 = r6.read()
            if (r6 > 0) goto L4c
            java.io.ByteArrayInputStream r6 = new java.io.ByteArrayInputStream
            r6.<init>(r8)
            j1.b[] r7 = j(r6, r7, r9)     // Catch: java.lang.Throwable -> L42
            r6.close()
            return r7
        L42:
            r7 = move-exception
            r6.close()     // Catch: java.lang.Throwable -> L47
            goto L4b
        L47:
            r6 = move-exception
            r7.addSuppressed(r6)
        L4b:
            throw r7
        L4c:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r3)
            throw r6
        L52:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r2)
            throw r6
        L58:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r7 = "Requires new Baseline Profile Metadata. Please rebuild the APK with Android Gradle Plugin 7.2 Canary 7 or higher"
            r6.<init>(r7)
            throw r6
        L60:
            byte[] r0 = j1.e.f4387j
            boolean r7 = java.util.Arrays.equals(r7, r0)
            if (r7 == 0) goto L9f
            r7 = 2
            long r0 = m(r6, r7)
            int r7 = (int) r0
            long r0 = m(r6, r4)
            long r4 = m(r6, r4)
            int r2 = (int) r4
            int r0 = (int) r0
            byte[] r0 = h(r6, r2, r0)
            int r6 = r6.read()
            if (r6 > 0) goto L99
            java.io.ByteArrayInputStream r6 = new java.io.ByteArrayInputStream
            r6.<init>(r0)
            j1.b[] r7 = k(r6, r8, r7, r9)     // Catch: java.lang.Throwable -> L8f
            r6.close()
            return r7
        L8f:
            r7 = move-exception
            r6.close()     // Catch: java.lang.Throwable -> L94
            goto L98
        L94:
            r6 = move-exception
            r7.addSuppressed(r6)
        L98:
            throw r7
        L99:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r3)
            throw r6
        L9f:
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            r6.<init>(r2)
            throw r6
    }

    public static j1.C0386b[] j(java.io.ByteArrayInputStream r8, int r9, j1.C0386b[] r10) {
            int r0 = r8.available()
            r1 = 0
            if (r0 != 0) goto La
            j1.b[] r8 = new j1.C0386b[r1]
            return r8
        La:
            int r0 = r10.length
            if (r9 != r0) goto L55
            java.lang.String[] r0 = new java.lang.String[r9]
            int[] r2 = new int[r9]
            r3 = r1
        L12:
            if (r3 >= r9) goto L31
            r4 = 2
            long r5 = m(r8, r4)
            int r5 = (int) r5
            long r6 = m(r8, r4)
            int r4 = (int) r6
            r2[r3] = r4
            java.lang.String r4 = new java.lang.String
            byte[] r5 = f(r8, r5)
            java.nio.charset.Charset r6 = java.nio.charset.StandardCharsets.UTF_8
            r4.<init>(r5, r6)
            r0[r3] = r4
            int r3 = r3 + 1
            goto L12
        L31:
            if (r1 >= r9) goto L54
            r3 = r10[r1]
            java.lang.String r4 = r3.f4370b
            r5 = r0[r1]
            boolean r4 = r4.equals(r5)
            if (r4 == 0) goto L4c
            r4 = r2[r1]
            r3.f4373e = r4
            int[] r4 = g(r8, r4)
            r3.f4376h = r4
            int r1 = r1 + 1
            goto L31
        L4c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Order of dexfiles in metadata did not match baseline"
            r8.<init>(r9)
            throw r8
        L54:
            return r10
        L55:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r9 = "Mismatched number of dex files found in metadata"
            r8.<init>(r9)
            throw r8
    }

    public static j1.C0386b[] k(java.io.ByteArrayInputStream r10, byte[] r11, int r12, j1.C0386b[] r13) {
            int r0 = r10.available()
            r1 = 0
            if (r0 != 0) goto La
            j1.b[] r10 = new j1.C0386b[r1]
            return r10
        La:
            int r0 = r13.length
            if (r12 != r0) goto L83
            r0 = r1
        Le:
            if (r0 >= r12) goto L82
            r2 = 2
            m(r10, r2)
            long r3 = m(r10, r2)
            int r3 = (int) r3
            java.lang.String r4 = new java.lang.String
            byte[] r3 = f(r10, r3)
            java.nio.charset.Charset r5 = java.nio.charset.StandardCharsets.UTF_8
            r4.<init>(r3, r5)
            r3 = 4
            long r5 = m(r10, r3)
            long r2 = m(r10, r2)
            int r2 = (int) r2
            int r3 = r13.length
            r7 = 0
            if (r3 > 0) goto L33
            goto L5f
        L33:
            java.lang.String r3 = "!"
            int r3 = r4.indexOf(r3)
            if (r3 >= 0) goto L41
            java.lang.String r3 = ":"
            int r3 = r4.indexOf(r3)
        L41:
            if (r3 <= 0) goto L4a
            int r3 = r3 + 1
            java.lang.String r3 = r4.substring(r3)
            goto L4b
        L4a:
            r3 = r4
        L4b:
            r8 = r1
        L4c:
            int r9 = r13.length
            if (r8 >= r9) goto L5f
            r9 = r13[r8]
            java.lang.String r9 = r9.f4370b
            boolean r9 = r9.equals(r3)
            if (r9 == 0) goto L5c
            r7 = r13[r8]
            goto L5f
        L5c:
            int r8 = r8 + 1
            goto L4c
        L5f:
            if (r7 == 0) goto L76
            r7.f4372d = r5
            int[] r3 = g(r10, r2)
            byte[] r4 = j1.e.f4385h
            boolean r4 = java.util.Arrays.equals(r11, r4)
            if (r4 == 0) goto L73
            r7.f4373e = r2
            r7.f4376h = r3
        L73:
            int r0 = r0 + 1
            goto Le
        L76:
            java.lang.String r10 = "Missing profile key: "
            java.lang.String r10 = r10.concat(r4)
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            r11.<init>(r10)
            throw r11
        L82:
            return r13
        L83:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r11 = "Mismatched number of dex files found in metadata"
            r10.<init>(r11)
            throw r10
    }

    public static j1.C0386b[] l(java.io.FileInputStream r5, byte[] r6, java.lang.String r7) {
            byte[] r0 = j1.e.f4382e
            boolean r6 = java.util.Arrays.equals(r6, r0)
            if (r6 == 0) goto L42
            r6 = 1
            long r0 = m(r5, r6)
            int r6 = (int) r0
            r0 = 4
            long r1 = m(r5, r0)
            long r3 = m(r5, r0)
            int r0 = (int) r3
            int r1 = (int) r1
            byte[] r0 = h(r5, r0, r1)
            int r5 = r5.read()
            if (r5 > 0) goto L3a
            java.io.ByteArrayInputStream r5 = new java.io.ByteArrayInputStream
            r5.<init>(r0)
            j1.b[] r6 = n(r5, r7, r6)     // Catch: java.lang.Throwable -> L30
            r5.close()
            return r6
        L30:
            r6 = move-exception
            r5.close()     // Catch: java.lang.Throwable -> L35
            goto L39
        L35:
            r5 = move-exception
            r6.addSuppressed(r5)
        L39:
            throw r6
        L3a:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Content found after the end of file"
            r5.<init>(r6)
            throw r5
        L42:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "Unsupported version"
            r5.<init>(r6)
            throw r5
    }

    public static long m(java.io.InputStream r6, int r7) {
            byte[] r6 = f(r6, r7)
            r0 = 0
            r2 = 0
        L7:
            if (r2 >= r7) goto L15
            r3 = r6[r2]
            r3 = r3 & 255(0xff, float:3.57E-43)
            long r3 = (long) r3
            int r5 = r2 * 8
            long r3 = r3 << r5
            long r0 = r0 + r3
            int r2 = r2 + 1
            goto L7
        L15:
            return r0
    }

    public static j1.C0386b[] n(java.io.ByteArrayInputStream r19, java.lang.String r20, int r21) {
            r0 = r19
            r1 = r21
            int r2 = r19.available()
            r3 = 0
            if (r2 != 0) goto Le
            j1.b[] r0 = new j1.C0386b[r3]
            return r0
        Le:
            j1.b[] r2 = new j1.C0386b[r1]
            r4 = r3
        L11:
            r5 = 2
            if (r4 >= r1) goto L50
            long r6 = m(r0, r5)
            int r6 = (int) r6
            long r7 = m(r0, r5)
            int r14 = (int) r7
            r5 = 4
            long r7 = m(r0, r5)
            long r12 = m(r0, r5)
            long r9 = m(r0, r5)
            j1.b r5 = new j1.b
            java.lang.String r11 = new java.lang.String
            byte[] r6 = f(r0, r6)
            java.nio.charset.Charset r15 = java.nio.charset.StandardCharsets.UTF_8
            r11.<init>(r6, r15)
            int r15 = (int) r7
            int r6 = (int) r9
            int[] r7 = new int[r14]
            java.util.TreeMap r18 = new java.util.TreeMap
            r18.<init>()
            r9 = r5
            r10 = r20
            r16 = r6
            r17 = r7
            r9.<init>(r10, r11, r12, r14, r15, r16, r17, r18)
            r2[r4] = r5
            int r4 = r4 + 1
            goto L11
        L50:
            r4 = r3
        L51:
            if (r4 >= r1) goto L10c
            r6 = r2[r4]
            int r7 = r19.available()
            int r8 = r6.f4374f
            int r7 = r7 - r8
            r8 = r3
        L5d:
            int r9 = r19.available()
            java.util.TreeMap r10 = r6.f4377i
            r11 = 7
            if (r9 <= r7) goto La6
            long r12 = m(r0, r5)
            int r9 = (int) r12
            int r8 = r8 + r9
            java.lang.Integer r9 = java.lang.Integer.valueOf(r8)
            r12 = 1
            java.lang.Integer r13 = java.lang.Integer.valueOf(r12)
            r10.put(r9, r13)
            long r9 = m(r0, r5)
            int r9 = (int) r9
        L7d:
            if (r9 <= 0) goto L5d
            m(r0, r5)
            long r13 = m(r0, r12)
            int r10 = (int) r13
            r13 = 6
            if (r10 != r13) goto L8b
            goto La3
        L8b:
            if (r10 != r11) goto L8e
            goto La3
        L8e:
            if (r10 <= 0) goto La3
            m(r0, r12)
            long r13 = m(r0, r12)
            int r13 = (int) r13
        L98:
            if (r13 <= 0) goto La0
            m(r0, r5)
            int r13 = r13 + (-1)
            goto L98
        La0:
            int r10 = r10 + (-1)
            goto L8e
        La3:
            int r9 = r9 + (-1)
            goto L7d
        La6:
            int r8 = r19.available()
            if (r8 != r7) goto L104
            int r7 = r6.f4373e
            int[] r7 = g(r0, r7)
            r6.f4376h = r7
            int r6 = r6.f4375g
            int r7 = r6 * 2
            int r7 = r7 + r11
            r7 = r7 & (-8)
            int r7 = r7 / 8
            byte[] r7 = f(r0, r7)
            java.util.BitSet r7 = java.util.BitSet.valueOf(r7)
            r8 = r3
        Lc6:
            if (r8 >= r6) goto L100
            boolean r9 = r7.get(r8)
            if (r9 == 0) goto Ld0
            r9 = r5
            goto Ld1
        Ld0:
            r9 = r3
        Ld1:
            int r11 = r8 + r6
            boolean r11 = r7.get(r11)
            if (r11 == 0) goto Ldb
            r9 = r9 | 4
        Ldb:
            if (r9 == 0) goto Lfd
            java.lang.Integer r11 = java.lang.Integer.valueOf(r8)
            java.lang.Object r11 = r10.get(r11)
            java.lang.Integer r11 = (java.lang.Integer) r11
            if (r11 != 0) goto Led
            java.lang.Integer r11 = java.lang.Integer.valueOf(r3)
        Led:
            java.lang.Integer r12 = java.lang.Integer.valueOf(r8)
            int r11 = r11.intValue()
            r9 = r9 | r11
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r10.put(r12, r9)
        Lfd:
            int r8 = r8 + 1
            goto Lc6
        L100:
            int r4 = r4 + 1
            goto L51
        L104:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Read too much data during profile line parse"
            r0.<init>(r1)
            throw r0
        L10c:
            return r2
    }

    public static boolean o(java.io.ByteArrayOutputStream r18, byte[] r19, j1.C0386b[] r20) {
            r0 = r18
            r1 = r19
            r2 = r20
            byte[] r3 = j1.e.f4381d
            boolean r4 = java.util.Arrays.equals(r1, r3)
            r5 = 4
            r6 = 0
            r7 = 1
            if (r4 == 0) goto L26b
            java.util.ArrayList r1 = new java.util.ArrayList
            r4 = 3
            r1.<init>(r4)
            java.util.ArrayList r8 = new java.util.ArrayList
            r8.<init>(r4)
            java.io.ByteArrayOutputStream r9 = new java.io.ByteArrayOutputStream
            r9.<init>()
            int r10 = r2.length     // Catch: java.lang.Throwable -> L5f
            u(r9, r10)     // Catch: java.lang.Throwable -> L5f
            r10 = 2
            r11 = r6
            r12 = r10
        L28:
            int r13 = r2.length     // Catch: java.lang.Throwable -> L5f
            if (r11 >= r13) goto L61
            r13 = r2[r11]     // Catch: java.lang.Throwable -> L5f
            long r14 = r13.f4371c     // Catch: java.lang.Throwable -> L5f
            t(r9, r14, r5)     // Catch: java.lang.Throwable -> L5f
            long r14 = r13.f4372d     // Catch: java.lang.Throwable -> L5f
            t(r9, r14, r5)     // Catch: java.lang.Throwable -> L5f
            int r14 = r13.f4375g     // Catch: java.lang.Throwable -> L5f
            long r14 = (long) r14     // Catch: java.lang.Throwable -> L5f
            t(r9, r14, r5)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r14 = r13.f4369a     // Catch: java.lang.Throwable -> L5f
            java.lang.String r13 = r13.f4370b     // Catch: java.lang.Throwable -> L5f
            java.lang.String r13 = d(r14, r13, r3)     // Catch: java.lang.Throwable -> L5f
            int r12 = r12 + 14
            java.nio.charset.Charset r14 = java.nio.charset.StandardCharsets.UTF_8     // Catch: java.lang.Throwable -> L5f
            byte[] r15 = r13.getBytes(r14)     // Catch: java.lang.Throwable -> L5f
            int r15 = r15.length     // Catch: java.lang.Throwable -> L5f
            u(r9, r15)     // Catch: java.lang.Throwable -> L5f
            int r12 = r12 + r15
            byte[] r13 = r13.getBytes(r14)     // Catch: java.lang.Throwable -> L5f
            r9.write(r13)     // Catch: java.lang.Throwable -> L5f
            int r11 = r11 + 1
            goto L28
        L5c:
            r1 = r0
            goto L261
        L5f:
            r0 = move-exception
            goto L5c
        L61:
            byte[] r3 = r9.toByteArray()     // Catch: java.lang.Throwable -> L5f
            int r11 = r3.length     // Catch: java.lang.Throwable -> L5f
            java.lang.String r13 = ", does not match actual size "
            java.lang.String r14 = "Expected size "
            if (r12 != r11) goto L245
            j1.l r11 = new j1.l     // Catch: java.lang.Throwable -> L5f
            r11.<init>(r7, r3, r6)     // Catch: java.lang.Throwable -> L5f
            r9.close()
            r1.add(r11)
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream
            r3.<init>()
            r9 = r6
            r11 = r9
        L7e:
            int r12 = r2.length     // Catch: java.lang.Throwable -> Lad
            if (r9 >= r12) goto Laf
            r12 = r2[r9]     // Catch: java.lang.Throwable -> Lad
            u(r3, r9)     // Catch: java.lang.Throwable -> Lad
            int r11 = r11 + 4
            int r15 = r12.f4373e     // Catch: java.lang.Throwable -> Lad
            u(r3, r15)     // Catch: java.lang.Throwable -> Lad
            int r15 = r12.f4373e     // Catch: java.lang.Throwable -> Lad
            int r15 = r15 * r10
            int r11 = r11 + r15
            int[] r12 = r12.f4376h     // Catch: java.lang.Throwable -> Lad
            int r15 = r12.length     // Catch: java.lang.Throwable -> Lad
            r16 = r6
        L96:
            if (r6 >= r15) goto La5
            r17 = r12[r6]     // Catch: java.lang.Throwable -> Lad
            int r5 = r17 - r16
            u(r3, r5)     // Catch: java.lang.Throwable -> Lad
            int r6 = r6 + 1
            r16 = r17
            r5 = 4
            goto L96
        La5:
            int r9 = r9 + 1
            r5 = 4
            r6 = 0
            goto L7e
        Laa:
            r1 = r0
            goto L23b
        Lad:
            r0 = move-exception
            goto Laa
        Laf:
            byte[] r5 = r3.toByteArray()     // Catch: java.lang.Throwable -> Lad
            int r6 = r5.length     // Catch: java.lang.Throwable -> Lad
            if (r11 != r6) goto L21f
            j1.l r6 = new j1.l     // Catch: java.lang.Throwable -> Lad
            r6.<init>(r4, r5, r7)     // Catch: java.lang.Throwable -> Lad
            r3.close()
            r1.add(r6)
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream
            r3.<init>()
            r4 = 0
            r5 = 0
        Lc8:
            int r6 = r2.length     // Catch: java.lang.Throwable -> L12f
            if (r4 >= r6) goto L14b
            r6 = r2[r4]     // Catch: java.lang.Throwable -> L12f
            java.util.TreeMap r9 = r6.f4377i     // Catch: java.lang.Throwable -> L12f
            java.util.Set r9 = r9.entrySet()     // Catch: java.lang.Throwable -> L12f
            java.util.Iterator r9 = r9.iterator()     // Catch: java.lang.Throwable -> L12f
            r11 = 0
        Ld8:
            boolean r12 = r9.hasNext()     // Catch: java.lang.Throwable -> L12f
            if (r12 == 0) goto Lf0
            java.lang.Object r12 = r9.next()     // Catch: java.lang.Throwable -> L12f
            java.util.Map$Entry r12 = (java.util.Map.Entry) r12     // Catch: java.lang.Throwable -> L12f
            java.lang.Object r12 = r12.getValue()     // Catch: java.lang.Throwable -> L12f
            java.lang.Integer r12 = (java.lang.Integer) r12     // Catch: java.lang.Throwable -> L12f
            int r12 = r12.intValue()     // Catch: java.lang.Throwable -> L12f
            r11 = r11 | r12
            goto Ld8
        Lf0:
            java.io.ByteArrayOutputStream r9 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L12f
            r9.<init>()     // Catch: java.lang.Throwable -> L12f
            q(r9, r6)     // Catch: java.lang.Throwable -> L13f
            byte[] r12 = r9.toByteArray()     // Catch: java.lang.Throwable -> L13f
            r9.close()     // Catch: java.lang.Throwable -> L12f
            java.io.ByteArrayOutputStream r9 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L12f
            r9.<init>()     // Catch: java.lang.Throwable -> L12f
            r(r9, r6)     // Catch: java.lang.Throwable -> L133
            byte[] r6 = r9.toByteArray()     // Catch: java.lang.Throwable -> L133
            r9.close()     // Catch: java.lang.Throwable -> L12f
            u(r3, r4)     // Catch: java.lang.Throwable -> L12f
            int r9 = r12.length     // Catch: java.lang.Throwable -> L12f
            int r9 = r9 + r10
            int r15 = r6.length     // Catch: java.lang.Throwable -> L12f
            int r9 = r9 + r15
            int r5 = r5 + 6
            r19 = r8
            long r7 = (long) r9     // Catch: java.lang.Throwable -> L12f
            r10 = 4
            t(r3, r7, r10)     // Catch: java.lang.Throwable -> L12f
            u(r3, r11)     // Catch: java.lang.Throwable -> L12f
            r3.write(r12)     // Catch: java.lang.Throwable -> L12f
            r3.write(r6)     // Catch: java.lang.Throwable -> L12f
            int r5 = r5 + r9
            int r4 = r4 + 1
            r8 = r19
            r7 = 1
            r10 = 2
            goto Lc8
        L12f:
            r0 = move-exception
            r1 = r0
            goto L215
        L133:
            r0 = move-exception
            r1 = r0
            r9.close()     // Catch: java.lang.Throwable -> L139
            goto L13e
        L139:
            r0 = move-exception
            r2 = r0
            r1.addSuppressed(r2)     // Catch: java.lang.Throwable -> L12f
        L13e:
            throw r1     // Catch: java.lang.Throwable -> L12f
        L13f:
            r0 = move-exception
            r1 = r0
            r9.close()     // Catch: java.lang.Throwable -> L145
            goto L14a
        L145:
            r0 = move-exception
            r2 = r0
            r1.addSuppressed(r2)     // Catch: java.lang.Throwable -> L12f
        L14a:
            throw r1     // Catch: java.lang.Throwable -> L12f
        L14b:
            r19 = r8
            byte[] r2 = r3.toByteArray()     // Catch: java.lang.Throwable -> L12f
            int r4 = r2.length     // Catch: java.lang.Throwable -> L12f
            if (r5 != r4) goto L1f9
            j1.l r4 = new j1.l     // Catch: java.lang.Throwable -> L12f
            r5 = 4
            r6 = 1
            r4.<init>(r5, r2, r6)     // Catch: java.lang.Throwable -> L12f
            r3.close()
            r1.add(r4)
            long r2 = (long) r5
            long r2 = r2 + r2
            r4 = 4
            long r2 = r2 + r4
            int r4 = r1.size()
            int r4 = r4 * 16
            long r4 = (long) r4
            long r2 = r2 + r4
            int r4 = r1.size()
            long r4 = (long) r4
            r6 = 4
            t(r0, r4, r6)
            r4 = 0
        L178:
            int r5 = r1.size()
            if (r4 >= r5) goto L1e2
            java.lang.Object r5 = r1.get(r4)
            j1.l r5 = (j1.l) r5
            int r6 = r5.f4397a
            r7 = 1
            if (r6 == r7) goto L1a4
            r7 = 2
            if (r6 == r7) goto L1a1
            r7 = 3
            if (r6 == r7) goto L19e
            r7 = 4
            if (r6 == r7) goto L19b
            r7 = 5
            if (r6 != r7) goto L199
            r6 = 4
        L197:
            r8 = 4
            goto L1a7
        L199:
            r0 = 0
            throw r0
        L19b:
            r6 = 3
            goto L197
        L19e:
            r6 = 2
            goto L197
        L1a1:
            r6 = 1
            goto L197
        L1a4:
            r6 = 0
            goto L197
        L1a7:
            t(r0, r6, r8)
            t(r0, r2, r8)
            byte[] r6 = r5.f4398b
            boolean r5 = r5.f4399c
            if (r5 == 0) goto L1cb
            int r5 = r6.length
            long r7 = (long) r5
            byte[] r5 = a(r6)
            r9 = r19
            r9.add(r5)
            int r6 = r5.length
            long r10 = (long) r6
            r12 = 4
            t(r0, r10, r12)
            t(r0, r7, r12)
            int r5 = r5.length
        L1c8:
            long r5 = (long) r5
            long r2 = r2 + r5
            goto L1dd
        L1cb:
            r9 = r19
            r12 = 4
            r9.add(r6)
            int r5 = r6.length
            long r7 = (long) r5
            t(r0, r7, r12)
            r7 = 0
            t(r0, r7, r12)
            int r5 = r6.length
            goto L1c8
        L1dd:
            int r4 = r4 + 1
            r19 = r9
            goto L178
        L1e2:
            r9 = r19
            r6 = 0
        L1e5:
            int r1 = r9.size()
            if (r6 >= r1) goto L1f7
            java.lang.Object r1 = r9.get(r6)
            byte[] r1 = (byte[]) r1
            r0.write(r1)
            int r6 = r6 + 1
            goto L1e5
        L1f7:
            r1 = 1
            return r1
        L1f9:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L12f
            r0.<init>()     // Catch: java.lang.Throwable -> L12f
            r0.append(r14)     // Catch: java.lang.Throwable -> L12f
            r0.append(r5)     // Catch: java.lang.Throwable -> L12f
            r0.append(r13)     // Catch: java.lang.Throwable -> L12f
            int r1 = r2.length     // Catch: java.lang.Throwable -> L12f
            r0.append(r1)     // Catch: java.lang.Throwable -> L12f
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L12f
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L12f
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L12f
            throw r1     // Catch: java.lang.Throwable -> L12f
        L215:
            r3.close()     // Catch: java.lang.Throwable -> L219
            goto L21e
        L219:
            r0 = move-exception
            r2 = r0
            r1.addSuppressed(r2)
        L21e:
            throw r1
        L21f:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lad
            r0.<init>()     // Catch: java.lang.Throwable -> Lad
            r0.append(r14)     // Catch: java.lang.Throwable -> Lad
            r0.append(r11)     // Catch: java.lang.Throwable -> Lad
            r0.append(r13)     // Catch: java.lang.Throwable -> Lad
            int r1 = r5.length     // Catch: java.lang.Throwable -> Lad
            r0.append(r1)     // Catch: java.lang.Throwable -> Lad
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lad
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> Lad
            r1.<init>(r0)     // Catch: java.lang.Throwable -> Lad
            throw r1     // Catch: java.lang.Throwable -> Lad
        L23b:
            r3.close()     // Catch: java.lang.Throwable -> L23f
            goto L244
        L23f:
            r0 = move-exception
            r2 = r0
            r1.addSuppressed(r2)
        L244:
            throw r1
        L245:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L5f
            r0.<init>()     // Catch: java.lang.Throwable -> L5f
            r0.append(r14)     // Catch: java.lang.Throwable -> L5f
            r0.append(r12)     // Catch: java.lang.Throwable -> L5f
            r0.append(r13)     // Catch: java.lang.Throwable -> L5f
            int r1 = r3.length     // Catch: java.lang.Throwable -> L5f
            r0.append(r1)     // Catch: java.lang.Throwable -> L5f
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L5f
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L5f
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L5f
            throw r1     // Catch: java.lang.Throwable -> L5f
        L261:
            r9.close()     // Catch: java.lang.Throwable -> L265
            goto L26a
        L265:
            r0 = move-exception
            r2 = r0
            r1.addSuppressed(r2)
        L26a:
            throw r1
        L26b:
            byte[] r3 = j1.e.f4382e
            boolean r4 = java.util.Arrays.equals(r1, r3)
            if (r4 == 0) goto L291
            byte[] r1 = b(r2, r3)
            int r2 = r2.length
            long r2 = (long) r2
            r4 = 1
            t(r0, r2, r4)
            int r2 = r1.length
            long r2 = (long) r2
            r4 = 4
            t(r0, r2, r4)
            byte[] r1 = a(r1)
            int r2 = r1.length
            long r2 = (long) r2
            t(r0, r2, r4)
            r0.write(r1)
            r3 = 1
            return r3
        L291:
            r3 = 1
            byte[] r4 = j1.e.f4384g
            boolean r5 = java.util.Arrays.equals(r1, r4)
            if (r5 == 0) goto L30b
            int r1 = r2.length
            long r5 = (long) r1
            t(r0, r5, r3)
            int r1 = r2.length
            r3 = 0
        L2a1:
            if (r3 >= r1) goto L309
            r5 = r2[r3]
            java.util.TreeMap r6 = r5.f4377i
            int r6 = r6.size()
            r7 = 4
            int r6 = r6 * r7
            java.lang.String r7 = r5.f4370b
            java.lang.String r8 = r5.f4369a
            java.lang.String r7 = d(r8, r7, r4)
            java.nio.charset.Charset r8 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r9 = r7.getBytes(r8)
            int r9 = r9.length
            u(r0, r9)
            int[] r9 = r5.f4376h
            int r9 = r9.length
            u(r0, r9)
            long r9 = (long) r6
            r6 = 4
            t(r0, r9, r6)
            long r9 = r5.f4371c
            t(r0, r9, r6)
            byte[] r6 = r7.getBytes(r8)
            r0.write(r6)
            java.util.TreeMap r6 = r5.f4377i
            java.util.Set r6 = r6.keySet()
            java.util.Iterator r6 = r6.iterator()
        L2e0:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L2f8
            java.lang.Object r7 = r6.next()
            java.lang.Integer r7 = (java.lang.Integer) r7
            int r7 = r7.intValue()
            u(r0, r7)
            r7 = 0
            u(r0, r7)
            goto L2e0
        L2f8:
            int[] r5 = r5.f4376h
            int r6 = r5.length
            r7 = 0
        L2fc:
            if (r7 >= r6) goto L306
            r8 = r5[r7]
            u(r0, r8)
            int r7 = r7 + 1
            goto L2fc
        L306:
            int r3 = r3 + 1
            goto L2a1
        L309:
            r3 = 1
            return r3
        L30b:
            byte[] r4 = j1.e.f4383f
            boolean r5 = java.util.Arrays.equals(r1, r4)
            if (r5 == 0) goto L330
            byte[] r1 = b(r2, r4)
            int r2 = r2.length
            long r4 = (long) r2
            t(r0, r4, r3)
            int r2 = r1.length
            long r2 = (long) r2
            r4 = 4
            t(r0, r2, r4)
            byte[] r1 = a(r1)
            int r2 = r1.length
            long r2 = (long) r2
            t(r0, r2, r4)
            r0.write(r1)
            r0 = 1
            return r0
        L330:
            byte[] r3 = j1.e.f4385h
            boolean r1 = java.util.Arrays.equals(r1, r3)
            if (r1 == 0) goto L39f
            int r1 = r2.length
            u(r0, r1)
            int r1 = r2.length
            r7 = 0
        L33e:
            if (r7 >= r1) goto L39d
            r4 = r2[r7]
            java.lang.String r5 = r4.f4369a
            java.lang.String r6 = r4.f4370b
            java.lang.String r5 = d(r5, r6, r3)
            java.nio.charset.Charset r6 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r8 = r5.getBytes(r6)
            int r8 = r8.length
            u(r0, r8)
            java.util.TreeMap r8 = r4.f4377i
            int r9 = r8.size()
            u(r0, r9)
            int[] r9 = r4.f4376h
            int r9 = r9.length
            u(r0, r9)
            long r9 = r4.f4371c
            r11 = 4
            t(r0, r9, r11)
            byte[] r5 = r5.getBytes(r6)
            r0.write(r5)
            java.util.Set r5 = r8.keySet()
            java.util.Iterator r5 = r5.iterator()
        L378:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L38c
            java.lang.Object r6 = r5.next()
            java.lang.Integer r6 = (java.lang.Integer) r6
            int r6 = r6.intValue()
            u(r0, r6)
            goto L378
        L38c:
            int[] r4 = r4.f4376h
            int r5 = r4.length
            r6 = 0
        L390:
            if (r6 >= r5) goto L39a
            r8 = r4[r6]
            u(r0, r8)
            int r6 = r6 + 1
            goto L390
        L39a:
            int r7 = r7 + 1
            goto L33e
        L39d:
            r4 = 1
            return r4
        L39f:
            r0 = 0
            return r0
    }

    public static void p(java.io.ByteArrayOutputStream r4, j1.C0386b r5, java.lang.String r6) {
            java.nio.charset.Charset r0 = java.nio.charset.StandardCharsets.UTF_8
            byte[] r1 = r6.getBytes(r0)
            int r1 = r1.length
            u(r4, r1)
            int r1 = r5.f4373e
            u(r4, r1)
            int r1 = r5.f4374f
            long r1 = (long) r1
            r3 = 4
            t(r4, r1, r3)
            long r1 = r5.f4371c
            t(r4, r1, r3)
            int r5 = r5.f4375g
            long r1 = (long) r5
            t(r4, r1, r3)
            byte[] r5 = r6.getBytes(r0)
            r4.write(r5)
            return
    }

    public static void q(java.io.ByteArrayOutputStream r8, j1.C0386b r9) {
            int r0 = r9.f4375g
            int r0 = r0 * 2
            int r0 = r0 + 7
            r0 = r0 & (-8)
            int r0 = r0 / 8
            byte[] r0 = new byte[r0]
            java.util.TreeMap r1 = r9.f4377i
            java.util.Set r1 = r1.entrySet()
            java.util.Iterator r1 = r1.iterator()
        L16:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L5b
            java.lang.Object r2 = r1.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.lang.Object r2 = r2.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r4 = r2 & 2
            r5 = 1
            if (r4 == 0) goto L47
            int r4 = r3 / 8
            r6 = r0[r4]
            int r7 = r3 % 8
            int r7 = r5 << r7
            r6 = r6 | r7
            byte r6 = (byte) r6
            r0[r4] = r6
        L47:
            r2 = r2 & 4
            if (r2 == 0) goto L16
            int r2 = r9.f4375g
            int r3 = r3 + r2
            int r2 = r3 / 8
            r4 = r0[r2]
            int r3 = r3 % 8
            int r3 = r5 << r3
            r3 = r3 | r4
            byte r3 = (byte) r3
            r0[r2] = r3
            goto L16
        L5b:
            r8.write(r0)
            return
    }

    public static void r(java.io.ByteArrayOutputStream r4, j1.C0386b r5) {
            java.util.TreeMap r5 = r5.f4377i
            java.util.Set r5 = r5.entrySet()
            java.util.Iterator r5 = r5.iterator()
            r0 = 0
            r1 = r0
        Lc:
            boolean r2 = r5.hasNext()
            if (r2 == 0) goto L3b
            java.lang.Object r2 = r5.next()
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2
            java.lang.Object r3 = r2.getKey()
            java.lang.Integer r3 = (java.lang.Integer) r3
            int r3 = r3.intValue()
            java.lang.Object r2 = r2.getValue()
            java.lang.Integer r2 = (java.lang.Integer) r2
            int r2 = r2.intValue()
            r2 = r2 & 1
            if (r2 != 0) goto L31
            goto Lc
        L31:
            int r1 = r3 - r1
            u(r4, r1)
            u(r4, r0)
            r1 = r3
            goto Lc
        L3b:
            return
    }

    public static void s(android.content.Context r19, java.util.concurrent.Executor r20, j1.InterfaceC0388d r21, boolean r22) {
            r1 = r19
            r8 = r21
            android.content.Context r0 = r19.getApplicationContext()
            java.lang.String r2 = r0.getPackageName()
            android.content.pm.ApplicationInfo r3 = r0.getApplicationInfo()
            android.content.res.AssetManager r9 = r0.getAssets()
            java.io.File r0 = new java.io.File
            java.lang.String r3 = r3.sourceDir
            r0.<init>(r3)
            java.lang.String r6 = r0.getName()
            android.content.pm.PackageManager r0 = r19.getPackageManager()
            r11 = 0
            android.content.pm.PackageInfo r12 = r0.getPackageInfo(r2, r11)     // Catch: android.content.pm.PackageManager.NameNotFoundException -> L2b5
            java.io.File r13 = r19.getFilesDir()
            java.lang.String r3 = "ProfileInstaller"
            r14 = 0
            r15 = 1
            if (r22 != 0) goto L8b
            java.io.File r0 = new java.io.File
            java.lang.String r4 = "profileinstaller_profileWrittenFor_lastUpdateTime.dat"
            r0.<init>(r13, r4)
            boolean r4 = r0.exists()
            if (r4 != 0) goto L41
        L3f:
            r0 = r11
            goto L6e
        L41:
            java.io.DataInputStream r4 = new java.io.DataInputStream     // Catch: java.io.IOException -> L3f
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.io.IOException -> L3f
            r5.<init>(r0)     // Catch: java.io.IOException -> L3f
            r4.<init>(r5)     // Catch: java.io.IOException -> L3f
            long r16 = r4.readLong()     // Catch: java.lang.Throwable -> L62
            r4.close()     // Catch: java.io.IOException -> L3f
            long r4 = r12.lastUpdateTime
            int r0 = (r16 > r4 ? 1 : (r16 == r4 ? 0 : -1))
            if (r0 != 0) goto L5a
            r0 = r15
            goto L5b
        L5a:
            r0 = r11
        L5b:
            if (r0 == 0) goto L6e
            r4 = 2
            r8.c(r4, r14)
            goto L6e
        L62:
            r0 = move-exception
            r5 = r0
            r4.close()     // Catch: java.lang.Throwable -> L68
            goto L6d
        L68:
            r0 = move-exception
            r4 = r0
            r5.addSuppressed(r4)     // Catch: java.io.IOException -> L3f
        L6d:
            throw r5     // Catch: java.io.IOException -> L3f
        L6e:
            if (r0 != 0) goto L71
            goto L8b
        L71:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r2 = "Skipping profile installation for "
            r0.<init>(r2)
            java.lang.String r2 = r19.getPackageName()
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r3, r0)
            j1.k.c(r1, r11)
            goto L2b4
        L8b:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r4 = "Installing profile for "
            r0.<init>(r4)
            java.lang.String r4 = r19.getPackageName()
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            android.util.Log.d(r3, r0)
            int r0 = android.os.Build.VERSION.SDK_INT
            java.io.File r7 = new java.io.File
            java.io.File r3 = new java.io.File
            java.lang.String r4 = "/data/misc/profiles/cur/0"
            r3.<init>(r4, r2)
            java.lang.String r2 = "primary.prof"
            r7.<init>(r3, r2)
            j1.a r5 = new j1.a
            java.lang.String r4 = "dexopt/baseline.prof"
            r2 = r5
            r3 = r9
            r11 = r4
            r4 = r20
            r10 = r5
            r5 = r21
            r18 = r7
            r2.<init>(r3, r4, r5, r6, r7)
            byte[] r2 = r10.f4363c
            if (r2 != 0) goto Ld0
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            r2 = 3
            r10.b(r2, r0)
        Lcd:
            r6 = r15
            goto L2a9
        Ld0:
            boolean r0 = r18.exists()
            r3 = 4
            if (r0 == 0) goto Le1
            boolean r0 = r18.canWrite()
            if (r0 != 0) goto Le4
            r10.b(r3, r14)
            goto Lcd
        Le1:
            r18.createNewFile()     // Catch: java.io.IOException -> L2a5
        Le4:
            r10.f4366f = r15
            byte[] r4 = j1.e.f4379b
            r5 = 6
            java.io.FileInputStream r0 = r10.a(r9, r11)     // Catch: java.io.IOException -> Lef java.io.FileNotFoundException -> Lf6
            r6 = r0
            goto Lfc
        Lef:
            r0 = move-exception
            r6 = r0
            r7 = 7
            r8.c(r7, r6)
            goto Lfb
        Lf6:
            r0 = move-exception
            r6 = r0
            r8.c(r5, r6)
        Lfb:
            r6 = r14
        Lfc:
            java.lang.String r7 = "Invalid magic"
            r11 = 8
            if (r6 == 0) goto L15b
            byte[] r0 = f(r6, r3)     // Catch: java.lang.Throwable -> L125 java.lang.IllegalStateException -> L127 java.io.IOException -> L129
            boolean r0 = java.util.Arrays.equals(r4, r0)     // Catch: java.lang.Throwable -> L125 java.lang.IllegalStateException -> L127 java.io.IOException -> L129
            if (r0 == 0) goto L12b
            byte[] r0 = f(r6, r3)     // Catch: java.lang.Throwable -> L125 java.lang.IllegalStateException -> L127 java.io.IOException -> L129
            java.lang.String r5 = r10.f4365e     // Catch: java.lang.Throwable -> L125 java.lang.IllegalStateException -> L127 java.io.IOException -> L129
            j1.b[] r5 = l(r6, r0, r5)     // Catch: java.lang.Throwable -> L125 java.lang.IllegalStateException -> L127 java.io.IOException -> L129
            r6.close()     // Catch: java.io.IOException -> L11a
            goto L14d
        L11a:
            r0 = move-exception
            r6 = r0
            r15 = 7
            r8.c(r15, r6)
            goto L14d
        L121:
            r1 = r0
            goto L150
        L123:
            r15 = 7
            goto L142
        L125:
            r0 = move-exception
            goto L121
        L127:
            r0 = move-exception
            goto L131
        L129:
            r0 = move-exception
            goto L123
        L12b:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L125 java.lang.IllegalStateException -> L127 java.io.IOException -> L129
            r0.<init>(r7)     // Catch: java.lang.Throwable -> L125 java.lang.IllegalStateException -> L127 java.io.IOException -> L129
            throw r0     // Catch: java.lang.Throwable -> L125 java.lang.IllegalStateException -> L127 java.io.IOException -> L129
        L131:
            r8.c(r11, r0)     // Catch: java.lang.Throwable -> L13f
            r6.close()     // Catch: java.io.IOException -> L138
            goto L14c
        L138:
            r0 = move-exception
            r5 = r0
            r15 = 7
        L13b:
            r8.c(r15, r5)
            goto L14c
        L13f:
            r0 = move-exception
            r15 = 7
            goto L121
        L142:
            r8.c(r15, r0)     // Catch: java.lang.Throwable -> L125
            r6.close()     // Catch: java.io.IOException -> L149
            goto L14c
        L149:
            r0 = move-exception
            r5 = r0
            goto L13b
        L14c:
            r5 = r14
        L14d:
            r10.f4367g = r5
            goto L15b
        L150:
            r6.close()     // Catch: java.io.IOException -> L154
            goto L15a
        L154:
            r0 = move-exception
            r2 = r0
            r3 = 7
            r8.c(r3, r2)
        L15a:
            throw r1
        L15b:
            j1.b[] r0 = r10.f4367g
            if (r0 == 0) goto L1c9
            int r5 = android.os.Build.VERSION.SDK_INT
            r6 = 34
            if (r5 <= r6) goto L167
            goto L1c9
        L167:
            r6 = 24
            if (r5 == r6) goto L173
            r6 = 25
            if (r5 == r6) goto L173
            switch(r5) {
                case 31: goto L173;
                case 32: goto L173;
                case 33: goto L173;
                case 34: goto L173;
                default: goto L172;
            }
        L172:
            goto L1c9
        L173:
            java.lang.String r5 = "dexopt/baseline.profm"
            java.io.FileInputStream r5 = r10.a(r9, r5)     // Catch: java.lang.IllegalStateException -> L196 java.io.IOException -> L198 java.io.FileNotFoundException -> L19b
            if (r5 == 0) goto L1b0
            byte[] r6 = j1.e.f4380c     // Catch: java.lang.Throwable -> L19d
            byte[] r9 = f(r5, r3)     // Catch: java.lang.Throwable -> L19d
            boolean r6 = java.util.Arrays.equals(r6, r9)     // Catch: java.lang.Throwable -> L19d
            if (r6 == 0) goto L1a0
            byte[] r3 = f(r5, r3)     // Catch: java.lang.Throwable -> L19d
            j1.b[] r0 = i(r5, r3, r2, r0)     // Catch: java.lang.Throwable -> L19d
            r10.f4367g = r0     // Catch: java.lang.Throwable -> L19d
            r5.close()     // Catch: java.lang.IllegalStateException -> L196 java.io.IOException -> L198 java.io.FileNotFoundException -> L19b
            r5 = r10
            goto L1c6
        L196:
            r0 = move-exception
            goto L1b6
        L198:
            r0 = move-exception
            r2 = 7
            goto L1bc
        L19b:
            r0 = move-exception
            goto L1c0
        L19d:
            r0 = move-exception
            r2 = r0
            goto L1a6
        L1a0:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException     // Catch: java.lang.Throwable -> L19d
            r0.<init>(r7)     // Catch: java.lang.Throwable -> L19d
            throw r0     // Catch: java.lang.Throwable -> L19d
        L1a6:
            r5.close()     // Catch: java.lang.Throwable -> L1aa
            goto L1af
        L1aa:
            r0 = move-exception
            r3 = r0
            r2.addSuppressed(r3)     // Catch: java.lang.IllegalStateException -> L196 java.io.IOException -> L198 java.io.FileNotFoundException -> L19b
        L1af:
            throw r2     // Catch: java.lang.IllegalStateException -> L196 java.io.IOException -> L198 java.io.FileNotFoundException -> L19b
        L1b0:
            if (r5 == 0) goto L1c5
            r5.close()     // Catch: java.lang.IllegalStateException -> L196 java.io.IOException -> L198 java.io.FileNotFoundException -> L19b
            goto L1c5
        L1b6:
            r10.f4367g = r14
            r8.c(r11, r0)
            goto L1c5
        L1bc:
            r8.c(r2, r0)
            goto L1c5
        L1c0:
            r2 = 9
            r8.c(r2, r0)
        L1c5:
            r5 = r14
        L1c6:
            if (r5 == 0) goto L1c9
            goto L1ca
        L1c9:
            r5 = r10
        L1ca:
            j1.d r2 = r5.f4362b
            j1.b[] r0 = r5.f4367g
            java.lang.String r3 = "This device doesn't support aot. Did you call deviceSupportsAotProfile()?"
            if (r0 == 0) goto L222
            byte[] r6 = r5.f4363c
            if (r6 != 0) goto L1d7
            goto L222
        L1d7:
            boolean r7 = r5.f4366f
            if (r7 == 0) goto L21c
            java.io.ByteArrayOutputStream r7 = new java.io.ByteArrayOutputStream     // Catch: java.lang.IllegalStateException -> L1f6 java.io.IOException -> L1f8
            r7.<init>()     // Catch: java.lang.IllegalStateException -> L1f6 java.io.IOException -> L1f8
            r7.write(r4)     // Catch: java.lang.Throwable -> L1fb
            r7.write(r6)     // Catch: java.lang.Throwable -> L1fb
            boolean r0 = o(r7, r6, r0)     // Catch: java.lang.Throwable -> L1fb
            if (r0 != 0) goto L1fe
            r0 = 5
            r2.c(r0, r14)     // Catch: java.lang.Throwable -> L1fb
            r5.f4367g = r14     // Catch: java.lang.Throwable -> L1fb
            r7.close()     // Catch: java.lang.IllegalStateException -> L1f6 java.io.IOException -> L1f8
            goto L222
        L1f6:
            r0 = move-exception
            goto L212
        L1f8:
            r0 = move-exception
            r4 = 7
            goto L216
        L1fb:
            r0 = move-exception
            r4 = r0
            goto L208
        L1fe:
            byte[] r0 = r7.toByteArray()     // Catch: java.lang.Throwable -> L1fb
            r5.f4368h = r0     // Catch: java.lang.Throwable -> L1fb
            r7.close()     // Catch: java.lang.IllegalStateException -> L1f6 java.io.IOException -> L1f8
            goto L219
        L208:
            r7.close()     // Catch: java.lang.Throwable -> L20c
            goto L211
        L20c:
            r0 = move-exception
            r6 = r0
            r4.addSuppressed(r6)     // Catch: java.lang.IllegalStateException -> L1f6 java.io.IOException -> L1f8
        L211:
            throw r4     // Catch: java.lang.IllegalStateException -> L1f6 java.io.IOException -> L1f8
        L212:
            r2.c(r11, r0)
            goto L219
        L216:
            r2.c(r4, r0)
        L219:
            r5.f4367g = r14
            goto L222
        L21c:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r3)
            throw r0
        L222:
            byte[] r0 = r5.f4368h
            if (r0 != 0) goto L22a
            r0 = 0
            r6 = 1
            goto L294
        L22a:
            boolean r2 = r5.f4366f
            if (r2 == 0) goto L29f
            java.io.ByteArrayInputStream r2 = new java.io.ByteArrayInputStream     // Catch: java.lang.Throwable -> L259 java.io.IOException -> L281 java.io.FileNotFoundException -> L284
            r2.<init>(r0)     // Catch: java.lang.Throwable -> L259 java.io.IOException -> L281 java.io.FileNotFoundException -> L284
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L274
            java.io.File r0 = r5.f4364d     // Catch: java.lang.Throwable -> L274
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L274
            r0 = 512(0x200, float:7.17E-43)
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> L267
        L23e:
            int r4 = r2.read(r0)     // Catch: java.lang.Throwable -> L267
            if (r4 <= 0) goto L249
            r6 = 0
            r3.write(r0, r6, r4)     // Catch: java.lang.Throwable -> L267
            goto L23e
        L249:
            r6 = 1
            r5.b(r6, r14)     // Catch: java.lang.Throwable -> L264
            r3.close()     // Catch: java.lang.Throwable -> L261
            r2.close()     // Catch: java.lang.Throwable -> L259 java.io.IOException -> L25b java.io.FileNotFoundException -> L25e
            r5.f4368h = r14
            r5.f4367g = r14
            r0 = r6
            goto L294
        L259:
            r0 = move-exception
            goto L29a
        L25b:
            r0 = move-exception
        L25c:
            r2 = 7
            goto L287
        L25e:
            r0 = move-exception
        L25f:
            r2 = 6
            goto L28f
        L261:
            r0 = move-exception
        L262:
            r3 = r0
            goto L277
        L264:
            r0 = move-exception
        L265:
            r4 = r0
            goto L26a
        L267:
            r0 = move-exception
            r6 = 1
            goto L265
        L26a:
            r3.close()     // Catch: java.lang.Throwable -> L26e
            goto L273
        L26e:
            r0 = move-exception
            r3 = r0
            r4.addSuppressed(r3)     // Catch: java.lang.Throwable -> L261
        L273:
            throw r4     // Catch: java.lang.Throwable -> L261
        L274:
            r0 = move-exception
            r6 = 1
            goto L262
        L277:
            r2.close()     // Catch: java.lang.Throwable -> L27b
            goto L280
        L27b:
            r0 = move-exception
            r2 = r0
            r3.addSuppressed(r2)     // Catch: java.lang.Throwable -> L259 java.io.IOException -> L25b java.io.FileNotFoundException -> L25e
        L280:
            throw r3     // Catch: java.lang.Throwable -> L259 java.io.IOException -> L25b java.io.FileNotFoundException -> L25e
        L281:
            r0 = move-exception
            r6 = 1
            goto L25c
        L284:
            r0 = move-exception
            r6 = 1
            goto L25f
        L287:
            r5.b(r2, r0)     // Catch: java.lang.Throwable -> L259
        L28a:
            r5.f4368h = r14
            r5.f4367g = r14
            goto L293
        L28f:
            r5.b(r2, r0)     // Catch: java.lang.Throwable -> L259
            goto L28a
        L293:
            r0 = 0
        L294:
            if (r0 == 0) goto L2aa
            e(r12, r13)
            goto L2aa
        L29a:
            r5.f4368h = r14
            r5.f4367g = r14
            throw r0
        L29f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            r0.<init>(r3)
            throw r0
        L2a5:
            r6 = r15
            r10.b(r3, r14)
        L2a9:
            r0 = 0
        L2aa:
            if (r0 == 0) goto L2b0
            if (r22 == 0) goto L2b0
            r11 = r6
            goto L2b1
        L2b0:
            r11 = 0
        L2b1:
            j1.k.c(r1, r11)
        L2b4:
            return
        L2b5:
            r0 = move-exception
            r2 = r0
            r3 = 7
            r8.c(r3, r2)
            r2 = 0
            j1.k.c(r1, r2)
            return
    }

    public static void t(java.io.ByteArrayOutputStream r6, long r7, int r9) {
            byte[] r0 = new byte[r9]
            r1 = 0
        L3:
            if (r1 >= r9) goto L13
            int r2 = r1 * 8
            long r2 = r7 >> r2
            r4 = 255(0xff, double:1.26E-321)
            long r2 = r2 & r4
            int r2 = (int) r2
            byte r2 = (byte) r2
            r0[r1] = r2
            int r1 = r1 + 1
            goto L3
        L13:
            r6.write(r0)
            return
    }

    public static void u(java.io.ByteArrayOutputStream r2, int r3) {
            long r0 = (long) r3
            r3 = 2
            t(r2, r0, r3)
            return
    }
}
