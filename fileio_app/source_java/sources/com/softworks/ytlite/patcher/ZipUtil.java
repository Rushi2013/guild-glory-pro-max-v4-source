package com.softworks.ytlite.patcher;
/* compiled from: ZipUtil.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001e\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\bJ\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\r\u001a\u00020\bJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\f2\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004J*\u0010\u0011\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\b2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u0013R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0014"}, d2 = {"Lcom/softworks/ytlite/patcher/ZipUtil;", "", "()V", "TAG", "", "extractApk", "", "container", "Ljava/io/File;", "entryName", "dst", "listEntries", "", "apk", "listInnerApks", "readEntry", "", "repackContainer", "replaceFiles", "", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes4.dex */
public final class ZipUtil {
    public static final com.softworks.ytlite.patcher.ZipUtil INSTANCE = null;
    private static final java.lang.String TAG = null;

    static {
            r0 = 9
            byte[] r0 = new byte[r0]
            r0 = {x001c: FILL_ARRAY_DATA  , data: [87, -63, 38, -93, 71, -33, -80, 127, 124} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0026: FILL_ARRAY_DATA  , data: [14, -75, 118, -62, 51, -68, -40, 26} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            com.softworks.ytlite.patcher.ZipUtil.TAG = r0
            com.softworks.ytlite.patcher.ZipUtil r0 = new com.softworks.ytlite.patcher.ZipUtil
            r0.<init>()
            com.softworks.ytlite.patcher.ZipUtil.INSTANCE = r0
            return
    }

    private ZipUtil() {
            r0 = this;
            r0.<init>()
            return
    }

    public final boolean extractApk(java.io.File r8, java.lang.String r9, java.io.File r10) {
            r7 = this;
            r0 = 9
            byte[] r1 = new byte[r0]
            r1 = {x00ba: FILL_ARRAY_DATA  , data: [-128, -86, 113, -108, -17, -113, -99, 44, -111} // fill-array
            r2 = 8
            byte[] r3 = new byte[r2]
            r3 = {x00c4: FILL_ARRAY_DATA  , data: [-29, -59, 31, -32, -114, -26, -13, 73} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r1)
            byte[] r0 = new byte[r0]
            r0 = {x00cc: FILL_ARRAY_DATA  , data: [80, -9, 9, 61, 98, 70, -96, 66, 80} // fill-array
            byte[] r1 = new byte[r2]
            r1 = {x00d6: FILL_ARRAY_DATA  , data: [53, -103, 125, 79, 27, 8, -63, 47} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            r0 = 3
            byte[] r0 = new byte[r0]
            r0 = {x00de: FILL_ARRAY_DATA  , data: [-30, 3, 105} // fill-array
            byte[] r1 = new byte[r2]
            r1 = {x00e4: FILL_ARRAY_DATA  , data: [-122, 112, 29, -115, 84, -70, -128, -104} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r0 = 0
            java.util.zip.ZipInputStream r1 = new java.util.zip.ZipInputStream     // Catch: java.lang.Throwable -> L91
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L91
            r2.<init>(r8)     // Catch: java.lang.Throwable -> L91
            java.io.InputStream r2 = (java.io.InputStream) r2     // Catch: java.lang.Throwable -> L91
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L91
            java.util.zip.ZipEntry r2 = r1.getNextEntry()     // Catch: java.lang.Throwable -> L8c
        L4b:
            if (r2 == 0) goto L87
            java.lang.String r3 = r2.getName()     // Catch: java.lang.Throwable -> L8c
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r9)     // Catch: java.lang.Throwable -> L8c
            if (r3 == 0) goto L81
            java.io.FileOutputStream r3 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L8c
            r3.<init>(r10)     // Catch: java.lang.Throwable -> L8c
            r4 = 65536(0x10000, float:9.1835E-41)
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L7c
            int r5 = r1.read(r4)     // Catch: java.lang.Throwable -> L7c
        L65:
            if (r5 < 0) goto L72
            if (r5 <= 0) goto L6c
            r3.write(r4, r0, r5)     // Catch: java.lang.Throwable -> L7c
        L6c:
            int r6 = r1.read(r4)     // Catch: java.lang.Throwable -> L7c
            r5 = r6
            goto L65
        L72:
            r3.close()     // Catch: java.lang.Throwable -> L8c
            r1.close()     // Catch: java.lang.Throwable -> L91
            r0 = r3
            r3 = 1
            return r3
        L7c:
            r4 = move-exception
            r3.close()     // Catch: java.lang.Throwable -> L8c
            throw r4     // Catch: java.lang.Throwable -> L8c
        L81:
            java.util.zip.ZipEntry r3 = r1.getNextEntry()     // Catch: java.lang.Throwable -> L8c
            r2 = r3
            goto L4b
        L87:
            r1.close()     // Catch: java.lang.Throwable -> L91
            goto Lb9
        L8c:
            r2 = move-exception
            r1.close()     // Catch: java.lang.Throwable -> L91
            throw r2     // Catch: java.lang.Throwable -> L91
        L91:
            r1 = move-exception
            java.lang.String r2 = com.softworks.ytlite.patcher.ZipUtil.TAG
            java.lang.String r3 = r1.getMessage()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "extractApk("
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r9)
            java.lang.String r5 = ") failed: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            android.util.Log.e(r2, r3)
        Lb9:
            return r0
    }

    public final java.util.List<java.lang.String> listEntries(java.io.File r7) {
            r6 = this;
            r0 = 3
            byte[] r0 = new byte[r0]
            r0 = {x0054: FILL_ARRAY_DATA  , data: [-37, 35, 120} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x005a: FILL_ARRAY_DATA  , data: [-70, 83, 19, -85, -16, 68, 117, -90} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.zip.ZipInputStream r1 = new java.util.zip.ZipInputStream     // Catch: java.lang.Throwable -> L4e
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L4e
            r2.<init>(r7)     // Catch: java.lang.Throwable -> L4e
            java.io.InputStream r2 = (java.io.InputStream) r2     // Catch: java.lang.Throwable -> L4e
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L4e
            java.io.Closeable r1 = (java.io.Closeable) r1     // Catch: java.lang.Throwable -> L4e
            r2 = r1
            java.util.zip.ZipInputStream r2 = (java.util.zip.ZipInputStream) r2     // Catch: java.lang.Throwable -> L47
            r3 = 0
            java.util.zip.ZipEntry r4 = r2.getNextEntry()     // Catch: java.lang.Throwable -> L47
        L30:
            if (r4 == 0) goto L3f
            java.lang.String r5 = r4.getName()     // Catch: java.lang.Throwable -> L47
            r0.add(r5)     // Catch: java.lang.Throwable -> L47
            java.util.zip.ZipEntry r5 = r2.getNextEntry()     // Catch: java.lang.Throwable -> L47
            r4 = r5
            goto L30
        L3f:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L47
            r2 = 0
            kotlin.io.CloseableKt.closeFinally(r1, r2)     // Catch: java.lang.Throwable -> L4e
            goto L4f
        L47:
            r2 = move-exception
            throw r2     // Catch: java.lang.Throwable -> L49
        L49:
            r3 = move-exception
            kotlin.io.CloseableKt.closeFinally(r1, r2)     // Catch: java.lang.Throwable -> L4e
            throw r3     // Catch: java.lang.Throwable -> L4e
        L4e:
            r1 = move-exception
        L4f:
            r1 = r0
            java.util.List r1 = (java.util.List) r1
            return r1
    }

    public final java.util.List<java.lang.String> listInnerApks(java.io.File r13) {
            r12 = this;
            r0 = 9
            byte[] r0 = new byte[r0]
            r0 = {x0058: FILL_ARRAY_DATA  , data: [-21, -3, 102, -35, 56, 117, -18, 88, -6} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0062: FILL_ARRAY_DATA  , data: [-120, -110, 8, -87, 89, 28, -128, 61} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            java.util.List r0 = r12.listEntries(r13)
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r2 = 0
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.Collection r3 = (java.util.Collection) r3
            r4 = r0
            r5 = 0
            java.util.Iterator r6 = r4.iterator()
        L29:
            boolean r7 = r6.hasNext()
            if (r7 == 0) goto L51
            java.lang.Object r7 = r6.next()
            r8 = r7
            java.lang.String r8 = (java.lang.String) r8
            r9 = 0
            r10 = 4
            byte[] r10 = new byte[r10]
            r10 = {x006a: FILL_ARRAY_DATA  , data: [-73, -124, -19, 29} // fill-array
            byte[] r11 = new byte[r1]
            r11 = {x0070: FILL_ARRAY_DATA  , data: [-103, -27, -99, 118, 66, -128, 10, -100} // fill-array
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r11)
            r11 = 1
            boolean r8 = kotlin.text.StringsKt.endsWith(r8, r10, r11)
            if (r8 == 0) goto L29
            r3.add(r7)
            goto L29
        L51:
            r1 = r3
            java.util.List r1 = (java.util.List) r1
            return r1
    }

    public final byte[] readEntry(java.io.File r11, java.lang.String r12) {
            r10 = this;
            r0 = 3
            byte[] r0 = new byte[r0]
            r0 = {x00b4: FILL_ARRAY_DATA  , data: [-48, -58, -34} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x00ba: FILL_ARRAY_DATA  , data: [-79, -74, -75, 61, 51, -70, 45, -13} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r0 = 9
            byte[] r0 = new byte[r0]
            r0 = {x00c2: FILL_ARRAY_DATA  , data: [115, -74, -125, 65, 44, -96, -114, 12, 115} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x00cc: FILL_ARRAY_DATA  , data: [22, -40, -9, 51, 85, -18, -17, 97} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r0 = 0
            java.util.zip.ZipInputStream r1 = new java.util.zip.ZipInputStream     // Catch: java.lang.Throwable -> L8b
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L8b
            r2.<init>(r11)     // Catch: java.lang.Throwable -> L8b
            java.io.InputStream r2 = (java.io.InputStream) r2     // Catch: java.lang.Throwable -> L8b
            r1.<init>(r2)     // Catch: java.lang.Throwable -> L8b
            java.io.Closeable r1 = (java.io.Closeable) r1     // Catch: java.lang.Throwable -> L8b
            r2 = r1
            java.util.zip.ZipInputStream r2 = (java.util.zip.ZipInputStream) r2     // Catch: java.lang.Throwable -> L84
            r3 = 0
            java.util.zip.ZipEntry r4 = r2.getNextEntry()     // Catch: java.lang.Throwable -> L84
        L3f:
            if (r4 == 0) goto L7d
            java.lang.String r5 = r4.getName()     // Catch: java.lang.Throwable -> L84
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r12)     // Catch: java.lang.Throwable -> L84
            if (r5 == 0) goto L77
            java.io.ByteArrayOutputStream r5 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L84
            long r6 = r4.getSize()     // Catch: java.lang.Throwable -> L84
            int r6 = (int) r6     // Catch: java.lang.Throwable -> L84
            r7 = 0
            int r6 = kotlin.ranges.RangesKt.coerceAtLeast(r6, r7)     // Catch: java.lang.Throwable -> L84
            r5.<init>(r6)     // Catch: java.lang.Throwable -> L84
            r6 = 65536(0x10000, float:9.1835E-41)
            byte[] r6 = new byte[r6]     // Catch: java.lang.Throwable -> L84
            int r8 = r2.read(r6)     // Catch: java.lang.Throwable -> L84
        L62:
            if (r8 < 0) goto L6f
            if (r8 <= 0) goto L69
            r5.write(r6, r7, r8)     // Catch: java.lang.Throwable -> L84
        L69:
            int r9 = r2.read(r6)     // Catch: java.lang.Throwable -> L84
            r8 = r9
            goto L62
        L6f:
            byte[] r7 = r5.toByteArray()     // Catch: java.lang.Throwable -> L84
            kotlin.io.CloseableKt.closeFinally(r1, r0)     // Catch: java.lang.Throwable -> L8b
            return r7
        L77:
            java.util.zip.ZipEntry r5 = r2.getNextEntry()     // Catch: java.lang.Throwable -> L84
            r4 = r5
            goto L3f
        L7d:
            kotlin.Unit r2 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L84
            kotlin.io.CloseableKt.closeFinally(r1, r0)     // Catch: java.lang.Throwable -> L8b
            goto Lb3
        L84:
            r2 = move-exception
            throw r2     // Catch: java.lang.Throwable -> L86
        L86:
            r3 = move-exception
            kotlin.io.CloseableKt.closeFinally(r1, r2)     // Catch: java.lang.Throwable -> L8b
            throw r3     // Catch: java.lang.Throwable -> L8b
        L8b:
            r1 = move-exception
            java.lang.String r2 = com.softworks.ytlite.patcher.ZipUtil.TAG
            java.lang.String r3 = r1.getMessage()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "readEntry("
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r4 = r4.append(r12)
            java.lang.String r5 = ") failed: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            android.util.Log.e(r2, r3)
        Lb3:
            return r0
    }

    public final boolean repackContainer(java.io.File r11, java.io.File r12, java.util.Map<java.lang.String, ? extends java.io.File> r13) {
            r10 = this;
            r0 = 9
            byte[] r0 = new byte[r0]
            r0 = {x00e4: FILL_ARRAY_DATA  , data: [-123, -64, 86, 76, 38, -8, 126, 91, -108} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x00ee: FILL_ARRAY_DATA  , data: [-26, -81, 56, 56, 71, -111, 16, 62} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            r0 = 3
            byte[] r0 = new byte[r0]
            r0 = {x00f6: FILL_ARRAY_DATA  , data: [-53, -127, 115} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x00fc: FILL_ARRAY_DATA  , data: [-81, -14, 7, -102, 75, 46, -21, -28} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r12, r0)
            r0 = 12
            byte[] r0 = new byte[r0]
            r0 = {x0104: FILL_ARRAY_DATA  , data: [-90, -83, -34, 96, -89, -99, -68, 79, -67, -92, -53, 127} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x010e: FILL_ARRAY_DATA  , data: [-44, -56, -82, 12, -58, -2, -39, 9} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r13, r0)
            r0 = 0
            java.util.zip.ZipOutputStream r1 = new java.util.zip.ZipOutputStream     // Catch: java.lang.Throwable -> Lc1
            java.io.FileOutputStream r2 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> Lc1
            r2.<init>(r12)     // Catch: java.lang.Throwable -> Lc1
            java.io.OutputStream r2 = (java.io.OutputStream) r2     // Catch: java.lang.Throwable -> Lc1
            r1.<init>(r2)     // Catch: java.lang.Throwable -> Lc1
            java.util.zip.ZipInputStream r2 = new java.util.zip.ZipInputStream     // Catch: java.lang.Throwable -> Lbc
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> Lbc
            r3.<init>(r11)     // Catch: java.lang.Throwable -> Lbc
            java.io.InputStream r3 = (java.io.InputStream) r3     // Catch: java.lang.Throwable -> Lbc
            r2.<init>(r3)     // Catch: java.lang.Throwable -> Lbc
            r3 = 65536(0x10000, float:9.1835E-41)
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> Lb7
            java.util.zip.ZipEntry r4 = r2.getNextEntry()     // Catch: java.lang.Throwable -> Lb7
        L5e:
            if (r4 == 0) goto Lae
            java.lang.String r5 = r4.getName()     // Catch: java.lang.Throwable -> Lb7
            java.lang.Object r6 = r13.get(r5)     // Catch: java.lang.Throwable -> Lb7
            java.io.File r6 = (java.io.File) r6     // Catch: java.lang.Throwable -> Lb7
            java.util.zip.ZipEntry r7 = new java.util.zip.ZipEntry     // Catch: java.lang.Throwable -> Lb7
            r7.<init>(r5)     // Catch: java.lang.Throwable -> Lb7
            r1.putNextEntry(r7)     // Catch: java.lang.Throwable -> Lb7
            if (r6 == 0) goto L94
            java.io.FileInputStream r7 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> Lb7
            r7.<init>(r6)     // Catch: java.lang.Throwable -> Lb7
            int r8 = r7.read(r3)     // Catch: java.lang.Throwable -> L8f
        L7e:
            if (r8 < 0) goto L8b
            if (r8 <= 0) goto L85
            r1.write(r3, r0, r8)     // Catch: java.lang.Throwable -> L8f
        L85:
            int r9 = r7.read(r3)     // Catch: java.lang.Throwable -> L8f
            r8 = r9
            goto L7e
        L8b:
            r7.close()     // Catch: java.lang.Throwable -> Lb7
            goto La5
        L8f:
            r8 = move-exception
            r7.close()     // Catch: java.lang.Throwable -> Lb7
            throw r8     // Catch: java.lang.Throwable -> Lb7
        L94:
            int r7 = r2.read(r3)     // Catch: java.lang.Throwable -> Lb7
        L98:
            if (r7 < 0) goto La5
            if (r7 <= 0) goto L9f
            r1.write(r3, r0, r7)     // Catch: java.lang.Throwable -> Lb7
        L9f:
            int r8 = r2.read(r3)     // Catch: java.lang.Throwable -> Lb7
            r7 = r8
            goto L98
        La5:
            r1.closeEntry()     // Catch: java.lang.Throwable -> Lb7
            java.util.zip.ZipEntry r7 = r2.getNextEntry()     // Catch: java.lang.Throwable -> Lb7
            r4 = r7
            goto L5e
        Lae:
            r2.close()     // Catch: java.lang.Throwable -> Lbc
            r1.close()     // Catch: java.lang.Throwable -> Lc1
            r0 = 1
            goto Le2
        Lb7:
            r3 = move-exception
            r2.close()     // Catch: java.lang.Throwable -> Lbc
            throw r3     // Catch: java.lang.Throwable -> Lbc
        Lbc:
            r2 = move-exception
            r1.close()     // Catch: java.lang.Throwable -> Lc1
            throw r2     // Catch: java.lang.Throwable -> Lc1
        Lc1:
            r1 = move-exception
            java.lang.String r2 = com.softworks.ytlite.patcher.ZipUtil.TAG
            java.lang.String r3 = r1.getMessage()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "repackContainer failed: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            android.util.Log.e(r2, r3)
            r12.delete()
        Le2:
            return r0
    }
}
