package com.softworks.ytlite.patcher;
/* compiled from: SelfApkExtractor.kt */
@kotlin.Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0004H\u0002J \u0010\b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\n0\t2\u0006\u0010\f\u001a\u00020\rJ\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u0004J\u0010\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u0011\u001a\u00020\u0012H\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0013"}, d2 = {"Lcom/softworks/ytlite/patcher/SelfApkExtractor;", "", "()V", "TAG", "", "dexOrdinal", "", "name", "listDex", "", "Lkotlin/Pair;", "", "context", "Landroid/content/Context;", "loadLib", "abi", "readAll", "zin", "Ljava/util/zip/ZipInputStream;", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes4.dex */
public final class SelfApkExtractor {
    public static final com.softworks.ytlite.patcher.SelfApkExtractor INSTANCE = null;
    private static final java.lang.String TAG = null;

    static {
            r0 = 9
            byte[] r0 = new byte[r0]
            r0 = {x001c: FILL_ARRAY_DATA  , data: [75, -42, 9, -124, -96, 27, 121, 37, 96} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0026: FILL_ARRAY_DATA  , data: [18, -94, 89, -27, -44, 120, 17, 64} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            com.softworks.ytlite.patcher.SelfApkExtractor.TAG = r0
            com.softworks.ytlite.patcher.SelfApkExtractor r0 = new com.softworks.ytlite.patcher.SelfApkExtractor
            r0.<init>()
            com.softworks.ytlite.patcher.SelfApkExtractor.INSTANCE = r0
            return
    }

    private SelfApkExtractor() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ int access$dexOrdinal(com.softworks.ytlite.patcher.SelfApkExtractor r1, java.lang.String r2) {
            int r0 = r1.dexOrdinal(r2)
            return r0
    }

    private final int dexOrdinal(java.lang.String r12) {
            r11 = this;
            r0 = 11
            byte[] r1 = new byte[r0]
            r1 = {x00ac: FILL_ARRAY_DATA  , data: [49, -58, 22, -67, 90, 55, 6, -87, 54, -49, 15} // fill-array
            r2 = 8
            byte[] r3 = new byte[r2]
            r3 = {x00b6: FILL_ARRAY_DATA  , data: [82, -86, 119, -50, 41, 82, 117, -121} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r1)
            r3 = 1
            if (r1 == 0) goto L1a
            return r3
        L1a:
            r1 = 7
            byte[] r4 = new byte[r1]
            r4 = {x00be: FILL_ARRAY_DATA  , data: [-96, 57, 53, 58, -7, -95, -56} // fill-array
            byte[] r5 = new byte[r2]
            r5 = {x00c6: FILL_ARRAY_DATA  , data: [-61, 85, 84, 73, -118, -60, -69, -108} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            r5 = 0
            r6 = 2
            r7 = 0
            boolean r4 = kotlin.text.StringsKt.startsWith$default(r12, r4, r5, r6, r7)
            r8 = 2147483647(0x7fffffff, float:NaN)
            if (r4 == 0) goto Lab
            r4 = 4
            byte[] r9 = new byte[r4]
            r9 = {x00ce: FILL_ARRAY_DATA  , data: [-80, 108, 92, 49} // fill-array
            byte[] r10 = new byte[r2]
            r10 = {x00d4: FILL_ARRAY_DATA  , data: [-98, 8, 57, 73, -24, -22, 21, -70} // fill-array
            java.lang.String r9 = com.softworks.ytlite.StringFog.decrypt(r9, r10)
            boolean r6 = kotlin.text.StringsKt.endsWith$default(r12, r9, r5, r6, r7)
            if (r6 == 0) goto Lab
            int r6 = r12.length()
            if (r6 <= r0) goto Lab
            int r0 = r12.length()
            int r0 = r0 - r4
            java.lang.String r0 = r12.substring(r1, r0)
            r1 = 14
            byte[] r1 = new byte[r1]
            r1 = {x00dc: FILL_ARRAY_DATA  , data: [75, 20, 39, 32, -62, -42, -122, 40, 95, 73, 107, 125, -104, -115} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x00e8: FILL_ARRAY_DATA  , data: [56, 97, 69, 83, -74, -92, -17, 70} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 <= 0) goto L77
            r1 = r3
            goto L78
        L77:
            r1 = r5
        L78:
            if (r1 == 0) goto Lab
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r2 = 0
            r4 = r5
        L7f:
            int r6 = r1.length()
            if (r4 >= r6) goto L9d
            char r6 = r1.charAt(r4)
            r7 = r6
            r9 = 0
            r10 = 48
            if (r10 > r7) goto L95
            r10 = 58
            if (r7 >= r10) goto L95
            r7 = r3
            goto L96
        L95:
            r7 = r5
        L96:
            if (r7 != 0) goto L9a
            r3 = r5
            goto L9e
        L9a:
            int r4 = r4 + 1
            goto L7f
        L9d:
        L9e:
            if (r3 == 0) goto Lab
            java.lang.Integer r1 = kotlin.text.StringsKt.toIntOrNull(r0)
            if (r1 == 0) goto Laa
            int r8 = r1.intValue()
        Laa:
            return r8
        Lab:
            return r8
    }

    private final byte[] readAll(java.util.zip.ZipInputStream r7) {
            r6 = this;
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream
            r0.<init>()
            r1 = 65536(0x10000, float:9.1835E-41)
            byte[] r1 = new byte[r1]
            int r2 = r7.read(r1)
        Ld:
            if (r2 < 0) goto L1a
            if (r2 <= 0) goto L15
            r3 = 0
            r0.write(r1, r3, r2)
        L15:
            int r2 = r7.read(r1)
            goto Ld
        L1a:
            byte[] r3 = r0.toByteArray()
            r4 = 16
            byte[] r4 = new byte[r4]
            r4 = {x0034: FILL_ARRAY_DATA  , data: [-117, 124, 84, -28, 101, -71, -35, 38, -115, 114, 111, -75, 63, -14, -78, 125} // fill-array
            r5 = 8
            byte[] r5 = new byte[r5]
            r5 = {x0040: FILL_ARRAY_DATA  , data: [-1, 19, 22, -99, 17, -36, -100, 84} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)
            return r3
    }

    public final java.util.List<kotlin.Pair<java.lang.String, byte[]>> listDex(android.content.Context r15) {
            r14 = this;
            r0 = 7
            byte[] r1 = new byte[r0]
            r1 = {x00e2: FILL_ARRAY_DATA  , data: [-2, -72, -66, 5, -42, -1, 57} // fill-array
            r2 = 8
            byte[] r3 = new byte[r2]
            r3 = {x00ea: FILL_ARRAY_DATA  , data: [-99, -41, -48, 113, -77, -121, 77, 40} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r15, r1)
            java.io.File r1 = new java.io.File
            android.content.pm.ApplicationInfo r3 = r15.getApplicationInfo()
            java.lang.String r3 = r3.sourceDir
            r1.<init>(r3)
            boolean r3 = r1.exists()
            if (r3 != 0) goto L42
            java.lang.String r0 = com.softworks.ytlite.patcher.SelfApkExtractor.TAG
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "source apk missing: "
            java.lang.StringBuilder r2 = r2.append(r3)
            java.lang.StringBuilder r2 = r2.append(r1)
            java.lang.String r2 = r2.toString()
            android.util.Log.e(r0, r2)
            java.util.List r0 = kotlin.collections.CollectionsKt.emptyList()
            return r0
        L42:
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            java.util.zip.ZipInputStream r4 = new java.util.zip.ZipInputStream     // Catch: java.lang.Throwable -> Lb4
            java.io.FileInputStream r5 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> Lb4
            r5.<init>(r1)     // Catch: java.lang.Throwable -> Lb4
            java.io.InputStream r5 = (java.io.InputStream) r5     // Catch: java.lang.Throwable -> Lb4
            r4.<init>(r5)     // Catch: java.lang.Throwable -> Lb4
            java.io.Closeable r4 = (java.io.Closeable) r4     // Catch: java.lang.Throwable -> Lb4
            r5 = r4
            java.util.zip.ZipInputStream r5 = (java.util.zip.ZipInputStream) r5     // Catch: java.lang.Throwable -> Lad
            r6 = 0
            java.util.zip.ZipEntry r7 = r5.getNextEntry()     // Catch: java.lang.Throwable -> Lad
        L5e:
            r8 = 0
            if (r7 == 0) goto La6
            java.lang.String r9 = r7.getName()     // Catch: java.lang.Throwable -> Lad
            kotlin.jvm.internal.Intrinsics.checkNotNull(r9)     // Catch: java.lang.Throwable -> Lad
            byte[] r10 = new byte[r0]     // Catch: java.lang.Throwable -> Lad
            r10 = {x00f2: FILL_ARRAY_DATA  , data: [-91, -121, -102, -78, -80, -62, -23} // fill-array     // Catch: java.lang.Throwable -> Lad
            byte[] r11 = new byte[r2]     // Catch: java.lang.Throwable -> Lad
            r11 = {x00fa: FILL_ARRAY_DATA  , data: [-58, -21, -5, -63, -61, -89, -102, 39} // fill-array     // Catch: java.lang.Throwable -> Lad
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r11)     // Catch: java.lang.Throwable -> Lad
            r11 = 2
            r12 = 0
            boolean r10 = kotlin.text.StringsKt.startsWith$default(r9, r10, r12, r11, r8)     // Catch: java.lang.Throwable -> Lad
            if (r10 == 0) goto La0
            r10 = 4
            byte[] r10 = new byte[r10]     // Catch: java.lang.Throwable -> Lad
            r10 = {x0102: FILL_ARRAY_DATA  , data: [81, 15, 29, 34} // fill-array     // Catch: java.lang.Throwable -> Lad
            byte[] r13 = new byte[r2]     // Catch: java.lang.Throwable -> Lad
            r13 = {x0108: FILL_ARRAY_DATA  , data: [127, 107, 120, 90, 78, 44, -122, -114} // fill-array     // Catch: java.lang.Throwable -> Lad
            java.lang.String r10 = com.softworks.ytlite.StringFog.decrypt(r10, r13)     // Catch: java.lang.Throwable -> Lad
            boolean r8 = kotlin.text.StringsKt.endsWith$default(r9, r10, r12, r11, r8)     // Catch: java.lang.Throwable -> Lad
            if (r8 == 0) goto La0
            com.softworks.ytlite.patcher.SelfApkExtractor r8 = com.softworks.ytlite.patcher.SelfApkExtractor.INSTANCE     // Catch: java.lang.Throwable -> Lad
            byte[] r8 = r8.readAll(r5)     // Catch: java.lang.Throwable -> Lad
            kotlin.Pair r8 = kotlin.TuplesKt.to(r9, r8)     // Catch: java.lang.Throwable -> Lad
            r3.add(r8)     // Catch: java.lang.Throwable -> Lad
        La0:
            java.util.zip.ZipEntry r8 = r5.getNextEntry()     // Catch: java.lang.Throwable -> Lad
            r7 = r8
            goto L5e
        La6:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> Lad
            kotlin.io.CloseableKt.closeFinally(r4, r8)     // Catch: java.lang.Throwable -> Lb4
            goto Ld1
        Lad:
            r0 = move-exception
            throw r0     // Catch: java.lang.Throwable -> Laf
        Laf:
            r2 = move-exception
            kotlin.io.CloseableKt.closeFinally(r4, r0)     // Catch: java.lang.Throwable -> Lb4
            throw r2     // Catch: java.lang.Throwable -> Lb4
        Lb4:
            r0 = move-exception
            java.lang.String r2 = com.softworks.ytlite.patcher.SelfApkExtractor.TAG
            java.lang.String r4 = r0.getMessage()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "dex extraction failed: "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.String r4 = r4.toString()
            android.util.Log.e(r2, r4)
        Ld1:
            r0 = r3
            java.lang.Iterable r0 = (java.lang.Iterable) r0
            r2 = 0
            com.softworks.ytlite.patcher.SelfApkExtractor$listDex$$inlined$sortedBy$1 r4 = new com.softworks.ytlite.patcher.SelfApkExtractor$listDex$$inlined$sortedBy$1
            r4.<init>()
            java.util.Comparator r4 = (java.util.Comparator) r4
            java.util.List r0 = kotlin.collections.CollectionsKt.sortedWith(r0, r4)
            return r0
    }

    public final byte[] loadLib(android.content.Context r10, java.lang.String r11) {
            r9 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x00bc: FILL_ARRAY_DATA  , data: [-32, -32, 9, 82, 71, -111, 86} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x00c4: FILL_ARRAY_DATA  , data: [-125, -113, 103, 38, 34, -23, 34, -116} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r0 = 3
            byte[] r0 = new byte[r0]
            r0 = {x00cc: FILL_ARRAY_DATA  , data: [22, 42, 90} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x00d2: FILL_ARRAY_DATA  , data: [119, 72, 51, 127, 101, -94, 63, 95} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            java.io.File r0 = new java.io.File
            android.content.pm.ApplicationInfo r1 = r10.getApplicationInfo()
            java.lang.String r1 = r1.sourceDir
            r0.<init>(r1)
            boolean r1 = r0.exists()
            r2 = 0
            if (r1 != 0) goto L39
            return r2
        L39:
            java.util.zip.ZipInputStream r1 = new java.util.zip.ZipInputStream     // Catch: java.lang.Throwable -> L93
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L93
            r3.<init>(r0)     // Catch: java.lang.Throwable -> L93
            java.io.InputStream r3 = (java.io.InputStream) r3     // Catch: java.lang.Throwable -> L93
            r1.<init>(r3)     // Catch: java.lang.Throwable -> L93
            java.io.Closeable r1 = (java.io.Closeable) r1     // Catch: java.lang.Throwable -> L93
            r3 = r1
            java.util.zip.ZipInputStream r3 = (java.util.zip.ZipInputStream) r3     // Catch: java.lang.Throwable -> L8c
            r4 = 0
            java.util.zip.ZipEntry r5 = r3.getNextEntry()     // Catch: java.lang.Throwable -> L8c
        L50:
            if (r5 == 0) goto L85
            java.lang.String r6 = r5.getName()     // Catch: java.lang.Throwable -> L8c
            java.lang.StringBuilder r7 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L8c
            r7.<init>()     // Catch: java.lang.Throwable -> L8c
            java.lang.String r8 = "lib/"
            java.lang.StringBuilder r7 = r7.append(r8)     // Catch: java.lang.Throwable -> L8c
            java.lang.StringBuilder r7 = r7.append(r11)     // Catch: java.lang.Throwable -> L8c
            java.lang.String r8 = "/libsync.so"
            java.lang.StringBuilder r7 = r7.append(r8)     // Catch: java.lang.Throwable -> L8c
            java.lang.String r7 = r7.toString()     // Catch: java.lang.Throwable -> L8c
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r7)     // Catch: java.lang.Throwable -> L8c
            if (r6 == 0) goto L7f
            com.softworks.ytlite.patcher.SelfApkExtractor r6 = com.softworks.ytlite.patcher.SelfApkExtractor.INSTANCE     // Catch: java.lang.Throwable -> L8c
            byte[] r6 = r6.readAll(r3)     // Catch: java.lang.Throwable -> L8c
            kotlin.io.CloseableKt.closeFinally(r1, r2)     // Catch: java.lang.Throwable -> L93
            return r6
        L7f:
            java.util.zip.ZipEntry r6 = r3.getNextEntry()     // Catch: java.lang.Throwable -> L8c
            r5 = r6
            goto L50
        L85:
            kotlin.Unit r3 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L8c
            kotlin.io.CloseableKt.closeFinally(r1, r2)     // Catch: java.lang.Throwable -> L93
            goto Lbb
        L8c:
            r3 = move-exception
            throw r3     // Catch: java.lang.Throwable -> L8e
        L8e:
            r4 = move-exception
            kotlin.io.CloseableKt.closeFinally(r1, r3)     // Catch: java.lang.Throwable -> L93
            throw r4     // Catch: java.lang.Throwable -> L93
        L93:
            r1 = move-exception
            java.lang.String r3 = com.softworks.ytlite.patcher.SelfApkExtractor.TAG
            java.lang.String r4 = r1.getMessage()
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.String r6 = "lib("
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r5 = r5.append(r11)
            java.lang.String r6 = ") extract failed: "
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.StringBuilder r4 = r5.append(r4)
            java.lang.String r4 = r4.toString()
            android.util.Log.e(r3, r4)
        Lbb:
            return r2
    }
}
