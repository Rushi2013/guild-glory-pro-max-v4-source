package com.softworks.ytlite.patcher;
/* compiled from: PatcherEngine.kt */
@kotlin.Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\n\u0002\u0010$\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bJ\u001a\u0010\u000b\u001a\u0004\u0018\u00010\b2\u0006\u0010\t\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u0004J,\u0010\r\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000e\u001a\u00020\u000f2\u0018\u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\b0\u00120\u0011H\u0002J\u0010\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000fH\u0002J2\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001c\u001a\u00020\u0004H\u0002J\u0010\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u0004H\u0002J\u001f\u0010 \u001a\u0004\u0018\u00010\u001e2\u0006\u0010!\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\bH\u0002¢\u0006\u0002\u0010#J\u0010\u0010$\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u000fH\u0002J$\u0010%\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000f2\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u001bJ2\u0010&\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010'\u001a\u00020\u000f2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00040\u00112\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J(\u0010)\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010*\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u000fH\u0002J$\u0010+\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0002J&\u0010,\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0017\u001a\u00020\u00182\u0012\u0010-\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000f0.H\u0002J\u0010\u0010/\u001a\u0004\u0018\u00010\u00042\u0006\u00100\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u00061"}, d2 = {"Lcom/softworks/ytlite/patcher/PatcherEngine;", "", "()V", "PIN_KEY", "", "PIN_MARKER", "TAG", "bakePinSlot", "", "libBytes", "pinPayload", "bakeRemoteSlot", "base", "computeDexDigest", "srcApk", "Ljava/io/File;", "addDex", "", "Lkotlin/Pair;", "containsInjectedLib", "", "apk", "deliver", "context", "Landroid/content/Context;", "signedCache", "outputDir", "Landroid/net/Uri;", "outName", "dexIndex", "", "name", "indexOf", "hay", "needle", "([B[B)Ljava/lang/Integer;", "manifestHasApp", "patch", "patchContainer", "container", "innerApks", "patchCore", "tmp", "patchSingle", "pickBaseEntry", "apkFiles", "", "videoIdFromUrl", "url", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes4.dex */
public final class PatcherEngine {
    public static final com.softworks.ytlite.patcher.PatcherEngine INSTANCE = null;
    private static final java.lang.String PIN_KEY = null;
    private static final java.lang.String PIN_MARKER = null;
    private static final java.lang.String TAG = null;

    static {
            r0 = 9
            byte[] r0 = new byte[r0]
            r0 = {x003e: FILL_ARRAY_DATA  , data: [23, -14, 99, 104, 118, -10, -77, 104, 60} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x0048: FILL_ARRAY_DATA  , data: [78, -122, 51, 9, 2, -107, -37, 13} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.patcher.PatcherEngine.TAG = r0
            byte[] r0 = new byte[r1]
            r0 = {x0050: FILL_ARRAY_DATA  , data: [7, -77, 99, 75, -10, 122, -120, -60} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x0058: FILL_ARRAY_DATA  , data: [94, -25, 32, 13, -79, 74, -72, -9} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            com.softworks.ytlite.patcher.PatcherEngine.PIN_MARKER = r0
            r0 = 17
            byte[] r0 = new byte[r0]
            r0 = {x0060: FILL_ARRAY_DATA  , data: [-112, -42, 47, 57, 58, 55, 70, 19, -67, -3, 77, 96, 102, 82, 117, 10, -8} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x006e: FILL_ARRAY_DATA  , data: [-55, -94, 127, 80, 84, 100, 42, 124} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            com.softworks.ytlite.patcher.PatcherEngine.PIN_KEY = r0
            com.softworks.ytlite.patcher.PatcherEngine r0 = new com.softworks.ytlite.patcher.PatcherEngine
            r0.<init>()
            com.softworks.ytlite.patcher.PatcherEngine.INSTANCE = r0
            return
    }

    private PatcherEngine() {
            r0 = this;
            r0.<init>()
            return
    }

    public static final /* synthetic */ int access$dexIndex(com.softworks.ytlite.patcher.PatcherEngine r1, java.lang.String r2) {
            int r0 = r1.dexIndex(r2)
            return r0
    }

    private final byte[] computeDexDigest(java.io.File r12, java.util.List<kotlin.Pair<java.lang.String, byte[]>> r13) {
            r11 = this;
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            com.softworks.ytlite.patcher.ZipUtil r1 = com.softworks.ytlite.patcher.ZipUtil.INSTANCE
            java.util.List r1 = r1.listEntries(r12)
            java.util.Iterator r1 = r1.iterator()
        Lf:
            boolean r2 = r1.hasNext()
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L34
            java.lang.Object r2 = r1.next()
            java.lang.String r2 = (java.lang.String) r2
            int r5 = r11.dexIndex(r2)
            if (r5 < r4) goto Lf
            com.softworks.ytlite.patcher.ZipUtil r4 = com.softworks.ytlite.patcher.ZipUtil.INSTANCE
            byte[] r4 = r4.readEntry(r12, r2)
            if (r4 != 0) goto L2c
            return r3
        L2c:
            r3 = r4
            r4 = r0
            java.util.Map r4 = (java.util.Map) r4
            r4.put(r2, r3)
            goto Lf
        L34:
            java.util.Iterator r1 = r13.iterator()
        L38:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L57
            java.lang.Object r2 = r1.next()
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r5 = r2.component1()
            java.lang.String r5 = (java.lang.String) r5
            java.lang.Object r2 = r2.component2()
            byte[] r2 = (byte[]) r2
            r6 = r0
            java.util.Map r6 = (java.util.Map) r6
            r6.put(r5, r2)
            goto L38
        L57:
            java.util.Set r1 = r0.entrySet()
            r2 = 18
            byte[] r2 = new byte[r2]
            r2 = {x00f0: FILL_ARRAY_DATA  , data: [-80, -102, -56, 59, -116, 6, 104, 13, -2, -108, -56, 60, -97, 75, 40, 87, -94, -44} // fill-array
            r5 = 8
            byte[] r6 = new byte[r5]
            r6 = {x00fe: FILL_ARRAY_DATA  , data: [-116, -3, -83, 79, -95, 99, 6, 121} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            r2 = 2
            kotlin.jvm.functions.Function1[] r2 = new kotlin.jvm.functions.Function1[r2]
            com.softworks.ytlite.patcher.PatcherEngine$computeDexDigest$sorted$1 r6 = com.softworks.ytlite.patcher.PatcherEngine$computeDexDigest$sorted$1.INSTANCE
            r7 = 0
            r2[r7] = r6
            com.softworks.ytlite.patcher.PatcherEngine$computeDexDigest$sorted$2 r6 = com.softworks.ytlite.patcher.PatcherEngine$computeDexDigest$sorted$2.INSTANCE
            r2[r4] = r6
            java.util.Comparator r2 = kotlin.comparisons.ComparisonsKt.compareBy(r2)
            java.util.List r1 = kotlin.collections.CollectionsKt.sortedWith(r1, r2)
            boolean r2 = r1.isEmpty()
            if (r2 == 0) goto L8d
            return r3
        L8d:
            r2 = 7
            byte[] r2 = new byte[r2]
            r2 = {x0106: FILL_ARRAY_DATA  , data: [-105, -5, 3, 62, 54, 72, -14} // fill-array
            byte[] r3 = new byte[r5]
            r3 = {x010e: FILL_ARRAY_DATA  , data: [-60, -77, 66, 19, 4, 125, -60, 16} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            java.security.MessageDigest r2 = java.security.MessageDigest.getInstance(r2)
            byte[] r3 = new byte[r4]
            r4 = 10
            r3[r7] = r4
            java.util.Iterator r4 = r1.iterator()
        Laa:
            boolean r6 = r4.hasNext()
            if (r6 == 0) goto Leb
            java.lang.Object r6 = r4.next()
            java.util.Map$Entry r6 = (java.util.Map.Entry) r6
            kotlin.jvm.internal.Intrinsics.checkNotNull(r6)
            java.lang.Object r7 = r6.getKey()
            java.lang.String r7 = (java.lang.String) r7
            java.lang.Object r6 = r6.getValue()
            byte[] r6 = (byte[]) r6
            kotlin.jvm.internal.Intrinsics.checkNotNull(r7)
            java.nio.charset.Charset r8 = kotlin.text.Charsets.UTF_8
            byte[] r8 = r7.getBytes(r8)
            r9 = 13
            byte[] r9 = new byte[r9]
            r9 = {x0116: FILL_ARRAY_DATA  , data: [52, 0, -50, 38, 39, -6, -12, -128, 123, 75, -108, 74, 119} // fill-array
            byte[] r10 = new byte[r5]
            r10 = {x0122: FILL_ARRAY_DATA  , data: [83, 101, -70, 100, 94, -114, -111, -13} // fill-array
            java.lang.String r9 = com.softworks.ytlite.StringFog.decrypt(r9, r10)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r9)
            r2.update(r8)
            r2.update(r3)
            r2.update(r6)
            goto Laa
        Leb:
            byte[] r4 = r2.digest()
            return r4
    }

    private final boolean containsInjectedLib(java.io.File r10) {
            r9 = this;
            java.lang.String r0 = com.softworks.ytlite.patcher.PatcherEngine.PIN_MARKER
            java.nio.charset.Charset r1 = kotlin.text.Charsets.US_ASCII
            byte[] r0 = r0.getBytes(r1)
            r1 = 13
            byte[] r1 = new byte[r1]
            r1 = {x0074: FILL_ARRAY_DATA  , data: [-46, -41, 10, -103, 9, 118, -123, 18, -99, -100, 80, -11, 89} // fill-array
            r2 = 8
            byte[] r3 = new byte[r2]
            r3 = {x0080: FILL_ARRAY_DATA  , data: [-75, -78, 126, -37, 112, 2, -32, 97} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            com.softworks.ytlite.patcher.ZipUtil r1 = com.softworks.ytlite.patcher.ZipUtil.INSTANCE
            java.util.List r1 = r1.listEntries(r10)
            java.util.Iterator r1 = r1.iterator()
        L27:
            boolean r3 = r1.hasNext()
            r4 = 0
            if (r3 == 0) goto L72
            java.lang.Object r3 = r1.next()
            java.lang.String r3 = (java.lang.String) r3
            r5 = 4
            byte[] r5 = new byte[r5]
            r5 = {x0088: FILL_ARRAY_DATA  , data: [30, 114, -103, 45} // fill-array
            byte[] r6 = new byte[r2]
            r6 = {x008e: FILL_ARRAY_DATA  , data: [114, 27, -5, 2, 36, 126, 105, -41} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)
            r6 = 2
            r7 = 0
            boolean r5 = kotlin.text.StringsKt.startsWith$default(r3, r5, r4, r6, r7)
            if (r5 == 0) goto L27
            r5 = 11
            byte[] r5 = new byte[r5]
            r5 = {x0096: FILL_ARRAY_DATA  , data: [-52, -122, -33, 123, -62, -8, -89, 85, -51, -103, -39} // fill-array
            byte[] r8 = new byte[r2]
            r8 = {x00a0: FILL_ARRAY_DATA  , data: [-29, -22, -74, 25, -79, -127, -55, 54} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r8)
            boolean r4 = kotlin.text.StringsKt.endsWith$default(r3, r5, r4, r6, r7)
            if (r4 == 0) goto L27
            com.softworks.ytlite.patcher.ZipUtil r4 = com.softworks.ytlite.patcher.ZipUtil.INSTANCE
            byte[] r4 = r4.readEntry(r10, r3)
            if (r4 != 0) goto L6a
            goto L27
        L6a:
            java.lang.Integer r5 = r9.indexOf(r4, r0)
            if (r5 == 0) goto L27
            r1 = 1
            return r1
        L72:
            return r4
    }

    private final java.lang.String deliver(android.content.Context r17, java.io.File r18, java.io.File r19, android.net.Uri r20, java.lang.String r21) {
            r16 = this;
            r1 = r20
            r0 = 20
            r2 = 8
            if (r1 != 0) goto L1e
            java.lang.String r3 = r19.getAbsolutePath()
            byte[] r0 = new byte[r0]
            r0 = {x00e2: FILL_ARRAY_DATA  , data: [-73, 119, -59, 82, -84, -107, 93, 17, -91, 102, -44, 67, -81, -110, 90, 85, -2, 60, -97, 58} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x00f0: FILL_ARRAY_DATA  , data: [-48, 18, -79, 19, -50, -26, 50, 125} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r0)
            return r3
        L1e:
            java.lang.String r3 = android.provider.DocumentsContract.getTreeDocumentId(r20)     // Catch: java.lang.Throwable -> Lb7
            android.net.Uri r4 = android.provider.DocumentsContract.buildDocumentUriUsingTree(r1, r3)     // Catch: java.lang.Throwable -> Lb7
            android.content.ContentResolver r5 = r17.getContentResolver()     // Catch: java.lang.Throwable -> Lb7
            r6 = 39
            byte[] r6 = new byte[r6]     // Catch: java.lang.Throwable -> Lb7
            r6 = {x00f8: FILL_ARRAY_DATA  , data: [-82, -31, 10, 83, -37, -23, 87, -30, -90, -2, 20, 16, -60, -28, 82, -72, -82, -1, 30, 77, -35, -29, 82, -72, -65, -16, 25, 84, -45, -19, 83, -69, -82, -29, 25, 87, -37, -4, 83} // fill-array     // Catch: java.lang.Throwable -> Lb7
            byte[] r7 = new byte[r2]     // Catch: java.lang.Throwable -> Lb7
            r7 = {x0110: FILL_ARRAY_DATA  , data: [-49, -111, 122, 63, -78, -118, 54, -106} // fill-array     // Catch: java.lang.Throwable -> Lb7
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r6, r7)     // Catch: java.lang.Throwable -> Lb7
            r7 = r21
            android.net.Uri r5 = android.provider.DocumentsContract.createDocument(r5, r4, r6, r7)     // Catch: java.lang.Throwable -> Lb3
            if (r5 != 0) goto L5a
            java.lang.String r5 = r19.getAbsolutePath()     // Catch: java.lang.Throwable -> Lb3
            byte[] r0 = new byte[r0]     // Catch: java.lang.Throwable -> Lb3
            r0 = {x0118: FILL_ARRAY_DATA  , data: [-69, -101, 86, 79, -40, 112, 78, -99, -87, -118, 71, 94, -37, 119, 73, -39, -14, -48, 12, 39} // fill-array     // Catch: java.lang.Throwable -> Lb3
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> Lb3
            r2 = {x0126: FILL_ARRAY_DATA  , data: [-36, -2, 34, 14, -70, 3, 33, -15} // fill-array     // Catch: java.lang.Throwable -> Lb3
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)     // Catch: java.lang.Throwable -> Lb3
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)     // Catch: java.lang.Throwable -> Lb3
            return r5
        L5a:
            r2 = r5
            android.content.ContentResolver r0 = r17.getContentResolver()     // Catch: java.lang.Throwable -> Lb3
            java.io.OutputStream r0 = r0.openOutputStream(r2)     // Catch: java.lang.Throwable -> Lb3
            if (r0 == 0) goto La6
            r5 = r0
            java.io.Closeable r5 = (java.io.Closeable) r5     // Catch: java.lang.Throwable -> Lb3
            r0 = r5
            java.io.OutputStream r0 = (java.io.OutputStream) r0     // Catch: java.lang.Throwable -> L9b
            r6 = r0
            r8 = 0
            java.io.FileInputStream r0 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L9b
            r9 = r19
            r0.<init>(r9)     // Catch: java.lang.Throwable -> L99
            r10 = r0
            java.io.Closeable r10 = (java.io.Closeable) r10     // Catch: java.lang.Throwable -> L99
            r0 = r10
            java.io.FileInputStream r0 = (java.io.FileInputStream) r0     // Catch: java.lang.Throwable -> L90
            r11 = 0
            r12 = r0
            java.io.InputStream r12 = (java.io.InputStream) r12     // Catch: java.lang.Throwable -> L90
            r13 = 0
            r14 = 2
            r15 = 0
            long r12 = kotlin.io.ByteStreamsKt.copyTo$default(r12, r6, r13, r14, r15)     // Catch: java.lang.Throwable -> L90
            kotlin.io.CloseableKt.closeFinally(r10, r15)     // Catch: java.lang.Throwable -> L99
            java.lang.Long.valueOf(r12)     // Catch: java.lang.Throwable -> L99
            kotlin.io.CloseableKt.closeFinally(r5, r15)     // Catch: java.lang.Throwable -> Lb1
            goto La8
        L90:
            r0 = move-exception
            r11 = r0
            throw r11     // Catch: java.lang.Throwable -> L93
        L93:
            r0 = move-exception
            r12 = r0
            kotlin.io.CloseableKt.closeFinally(r10, r11)     // Catch: java.lang.Throwable -> L99
            throw r12     // Catch: java.lang.Throwable -> L99
        L99:
            r0 = move-exception
            goto L9e
        L9b:
            r0 = move-exception
            r9 = r19
        L9e:
            r6 = r0
            throw r6     // Catch: java.lang.Throwable -> La0
        La0:
            r0 = move-exception
            r8 = r0
            kotlin.io.CloseableKt.closeFinally(r5, r6)     // Catch: java.lang.Throwable -> Lb1
            throw r8     // Catch: java.lang.Throwable -> Lb1
        La6:
            r9 = r19
        La8:
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> Lb1
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)     // Catch: java.lang.Throwable -> Lb1
            goto Le1
        Lb1:
            r0 = move-exception
            goto Lbc
        Lb3:
            r0 = move-exception
            r9 = r19
            goto Lbc
        Lb7:
            r0 = move-exception
            r9 = r19
            r7 = r21
        Lbc:
            java.lang.String r2 = com.softworks.ytlite.patcher.PatcherEngine.TAG
            java.lang.String r3 = r0.getMessage()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "deliver to SAF failed: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            android.util.Log.e(r2, r3)
            java.lang.String r2 = r19.getAbsolutePath()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2)
            r0 = r2
        Le1:
            return r0
    }

    private final int dexIndex(java.lang.String r12) {
            r11 = this;
            r0 = 11
            byte[] r1 = new byte[r0]
            r1 = {x00aa: FILL_ARRAY_DATA  , data: [-119, 121, -44, 86, -52, -32, 9, -123, -114, 112, -51} // fill-array
            r2 = 8
            byte[] r3 = new byte[r2]
            r3 = {x00b4: FILL_ARRAY_DATA  , data: [-22, 21, -75, 37, -65, -123, 122, -85} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r12, r1)
            r3 = 1
            if (r1 == 0) goto L1a
            return r3
        L1a:
            r1 = 7
            byte[] r4 = new byte[r1]
            r4 = {x00bc: FILL_ARRAY_DATA  , data: [29, 94, 89, -62, 123, 4, 123} // fill-array
            byte[] r5 = new byte[r2]
            r5 = {x00c4: FILL_ARRAY_DATA  , data: [126, 50, 56, -79, 8, 97, 8, 47} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            r5 = 0
            r6 = 2
            r7 = 0
            boolean r4 = kotlin.text.StringsKt.startsWith$default(r12, r4, r5, r6, r7)
            r8 = -1
            if (r4 == 0) goto La9
            r4 = 4
            byte[] r9 = new byte[r4]
            r9 = {x00cc: FILL_ARRAY_DATA  , data: [-81, 43, 34, -48} // fill-array
            byte[] r10 = new byte[r2]
            r10 = {x00d2: FILL_ARRAY_DATA  , data: [-127, 79, 71, -88, -52, 19, -19, 92} // fill-array
            java.lang.String r9 = com.softworks.ytlite.StringFog.decrypt(r9, r10)
            boolean r6 = kotlin.text.StringsKt.endsWith$default(r12, r9, r5, r6, r7)
            if (r6 == 0) goto La9
            int r6 = r12.length()
            if (r6 <= r0) goto La9
            int r0 = r12.length()
            int r0 = r0 - r4
            java.lang.String r0 = r12.substring(r1, r0)
            r1 = 14
            byte[] r1 = new byte[r1]
            r1 = {x00da: FILL_ARRAY_DATA  , data: [-56, -15, 12, -13, -65, -48, -53, -93, -36, -84, 64, -82, -27, -117} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x00e6: FILL_ARRAY_DATA  , data: [-69, -124, 110, -128, -53, -94, -94, -51} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r1)
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            int r1 = r1.length()
            if (r1 <= 0) goto L75
            r1 = r3
            goto L76
        L75:
            r1 = r5
        L76:
            if (r1 == 0) goto La9
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            r2 = 0
            r4 = r5
        L7d:
            int r6 = r1.length()
            if (r4 >= r6) goto L9b
            char r6 = r1.charAt(r4)
            r7 = r6
            r9 = 0
            r10 = 48
            if (r10 > r7) goto L93
            r10 = 58
            if (r7 >= r10) goto L93
            r7 = r3
            goto L94
        L93:
            r7 = r5
        L94:
            if (r7 != 0) goto L98
            r3 = r5
            goto L9c
        L98:
            int r4 = r4 + 1
            goto L7d
        L9b:
        L9c:
            if (r3 == 0) goto La9
            java.lang.Integer r1 = kotlin.text.StringsKt.toIntOrNull(r0)
            if (r1 == 0) goto La8
            int r8 = r1.intValue()
        La8:
            return r8
        La9:
            return r8
    }

    private final java.lang.Integer indexOf(byte[] r7, byte[] r8) {
            r6 = this;
            int r0 = r8.length
            r1 = 0
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = r1
        L7:
            if (r0 == 0) goto Le
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            return r0
        Le:
            r0 = 0
            int r1 = r7.length
            int r2 = r8.length
            int r1 = r1 - r2
            if (r0 > r1) goto L2d
        L14:
            r2 = 0
            int r3 = r8.length
        L16:
            if (r2 >= r3) goto L28
            int r4 = r0 + r2
            r4 = r7[r4]
            r5 = r8[r2]
            if (r4 != r5) goto L23
            int r2 = r2 + 1
            goto L16
        L23:
            if (r0 == r1) goto L2d
            int r0 = r0 + 1
            goto L14
        L28:
            java.lang.Integer r1 = java.lang.Integer.valueOf(r0)
            return r1
        L2d:
            r0 = 0
            return r0
    }

    private final boolean manifestHasApp(java.io.File r6) {
            r5 = this;
            r0 = 0
            com.softworks.ytlite.patcher.ZipUtil r1 = com.softworks.ytlite.patcher.ZipUtil.INSTANCE     // Catch: java.lang.Throwable -> L43
            r2 = 19
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L43
            r2 = {x0046: FILL_ARRAY_DATA  , data: [-70, 114, 23, 6, -58, 86, 122, -32, -102, 114, 26, 18, -52, 76, 106, -125, -125, 113, 31} // fill-array     // Catch: java.lang.Throwable -> L43
            r3 = 8
            byte[] r4 = new byte[r3]     // Catch: java.lang.Throwable -> L43
            r4 = {x0054: FILL_ARRAY_DATA  , data: [-5, 28, 115, 116, -87, 63, 30, -83} // fill-array     // Catch: java.lang.Throwable -> L43
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r4)     // Catch: java.lang.Throwable -> L43
            byte[] r1 = r1.readEntry(r6, r2)     // Catch: java.lang.Throwable -> L43
            if (r1 != 0) goto L1d
            return r0
        L1d:
            com.softworks.ytlite.patcher.ManifestEditor r2 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE     // Catch: java.lang.Throwable -> L43
            com.softworks.ytlite.patcher.ManifestEditor$Parsed r2 = r2.parse(r1)     // Catch: java.lang.Throwable -> L43
            com.softworks.ytlite.patcher.ManifestEditor$Node r2 = r2.getRoot()     // Catch: java.lang.Throwable -> L43
            if (r2 == 0) goto L3e
            r4 = 11
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L43
            r4 = {x005c: FILL_ARRAY_DATA  , data: [-63, 33, -121, -3, -93, 121, -118, -8, -55, 62, -103} // fill-array     // Catch: java.lang.Throwable -> L43
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L43
            r3 = {x0066: FILL_ARRAY_DATA  , data: [-96, 81, -9, -111, -54, 26, -21, -116} // fill-array     // Catch: java.lang.Throwable -> L43
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r4, r3)     // Catch: java.lang.Throwable -> L43
            com.softworks.ytlite.patcher.ManifestEditor$Node r2 = r2.child(r3)     // Catch: java.lang.Throwable -> L43
            goto L3f
        L3e:
            r2 = 0
        L3f:
            if (r2 == 0) goto L44
            r0 = 1
            goto L44
        L43:
            r1 = move-exception
        L44:
            return r0
    }

    public static /* synthetic */ java.lang.String patch$default(com.softworks.ytlite.patcher.PatcherEngine r0, android.content.Context r1, java.io.File r2, android.net.Uri r3, int r4, java.lang.Object r5) {
            r4 = r4 & 4
            if (r4 == 0) goto L5
            r3 = 0
        L5:
            java.lang.String r0 = r0.patch(r1, r2, r3)
            return r0
    }

    private final java.lang.String patchContainer(android.content.Context r23, java.io.File r24, java.util.List<java.lang.String> r25, android.net.Uri r26) {
            r22 = this;
            r7 = r22
            r8 = r23
            r9 = r24
            java.lang.String r0 = "container patch done: "
            java.io.File r1 = new java.io.File
            java.io.File r2 = r23.getCacheDir()
            r3 = 10
            byte[] r3 = new byte[r3]
            r3 = {x031c: FILL_ARRAY_DATA  , data: [-78, 24, -21, 91, -11, 103, -74, -81, -77, 3} // fill-array
            r10 = 8
            byte[] r4 = new byte[r10]
            r4 = {x0326: FILL_ARRAY_DATA  , data: [-63, 104, -121, 50, -127, 56, -63, -64} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)
            r1.<init>(r2, r3)
            r11 = r1
            kotlin.io.FilesKt.deleteRecursively(r11)
            r11.mkdirs()
            r12 = 0
            java.util.LinkedHashMap r1 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L2dc
            r1.<init>()     // Catch: java.lang.Throwable -> L2dc
            r13 = r1
            java.util.Iterator r1 = r25.iterator()     // Catch: java.lang.Throwable -> L2dc
        L36:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r3 = ".apk"
            if (r2 == 0) goto L93
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> L2dc
            java.io.File r4 = new java.io.File     // Catch: java.lang.Throwable -> L2dc
            int r5 = r13.size()     // Catch: java.lang.Throwable -> L2dc
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2dc
            r6.<init>()     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r14 = "inner_"
            java.lang.StringBuilder r6 = r6.append(r14)     // Catch: java.lang.Throwable -> L2dc
            java.lang.StringBuilder r5 = r6.append(r5)     // Catch: java.lang.Throwable -> L2dc
            java.lang.StringBuilder r3 = r5.append(r3)     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L2dc
            r4.<init>(r11, r3)     // Catch: java.lang.Throwable -> L2dc
            r3 = r4
            com.softworks.ytlite.patcher.ZipUtil r4 = com.softworks.ytlite.patcher.ZipUtil.INSTANCE     // Catch: java.lang.Throwable -> L2dc
            boolean r4 = r4.extractApk(r9, r2, r3)     // Catch: java.lang.Throwable -> L2dc
            if (r4 != 0) goto L8c
            com.softworks.ytlite.patcher.LogFile r0 = com.softworks.ytlite.patcher.LogFile.INSTANCE     // Catch: java.lang.Throwable -> L2dc
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2dc
            r1.<init>()     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r4 = "extract failed: "
            java.lang.StringBuilder r1 = r1.append(r4)     // Catch: java.lang.Throwable -> L2dc
            java.lang.StringBuilder r1 = r1.append(r2)     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L2dc
            r0.e(r8, r1)     // Catch: java.lang.Throwable -> L2dc
            kotlin.io.FilesKt.deleteRecursively(r11)
            r0 = r13
            r1 = r2
            r2 = r3
            return r12
        L8c:
            r4 = r13
            java.util.Map r4 = (java.util.Map) r4     // Catch: java.lang.Throwable -> L2dc
            r4.put(r2, r3)     // Catch: java.lang.Throwable -> L2dc
            goto L36
        L93:
            r1 = r13
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r1 = r7.pickBaseEntry(r8, r1)     // Catch: java.lang.Throwable -> L2dc
            if (r1 != 0) goto La1
            kotlin.io.FilesKt.deleteRecursively(r11)
            r0 = r13
            return r12
        La1:
            r14 = r1
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L2dc
            r2 = 12
            byte[] r4 = new byte[r2]     // Catch: java.lang.Throwable -> L2dc
            r4 = {x032e: FILL_ARRAY_DATA  , data: [52, -98, 91, -76, -38, 31, -115, 45, 120, -98, 88, -70} // fill-array     // Catch: java.lang.Throwable -> L2dc
            byte[] r5 = new byte[r10]     // Catch: java.lang.Throwable -> L2dc
            r5 = {x0338: FILL_ARRAY_DATA  , data: [86, -1, 40, -47, -123, 109, -20, 90} // fill-array     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)     // Catch: java.lang.Throwable -> L2dc
            r1.<init>(r11, r4)     // Catch: java.lang.Throwable -> L2dc
            r15 = r1
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L2dc
            r4 = 15
            byte[] r4 = new byte[r4]     // Catch: java.lang.Throwable -> L2dc
            r4 = {x0340: FILL_ARRAY_DATA  , data: [-36, -121, -83, 30, -59, -15, -120, 117, -48, -125, -70, 85, -5, -14, -118} // fill-array     // Catch: java.lang.Throwable -> L2dc
            byte[] r5 = new byte[r10]     // Catch: java.lang.Throwable -> L2dc
            r5 = {x034c: FILL_ARRAY_DATA  , data: [-66, -26, -34, 123, -102, -126, -31, 18} // fill-array     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)     // Catch: java.lang.Throwable -> L2dc
            r1.<init>(r11, r4)     // Catch: java.lang.Throwable -> L2dc
            r6 = r1
            java.lang.Object r1 = r13.get(r14)     // Catch: java.lang.Throwable -> L2dc
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)     // Catch: java.lang.Throwable -> L2dc
            java.io.File r1 = (java.io.File) r1     // Catch: java.lang.Throwable -> L2dc
            boolean r1 = r7.patchCore(r8, r1, r15, r6)     // Catch: java.lang.Throwable -> L2dc
            if (r1 != 0) goto Lfa
            com.softworks.ytlite.patcher.LogFile r0 = com.softworks.ytlite.patcher.LogFile.INSTANCE     // Catch: java.lang.Throwable -> L2dc
            r1 = 17
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L2dc
            r1 = {x0354: FILL_ARRAY_DATA  , data: [78, 4, -19, 32, 78, 57, 29, 81, 79, 13, -66, 35, 15, 32, 16, 64, 72} // fill-array     // Catch: java.lang.Throwable -> L2dc
            byte[] r2 = new byte[r10]     // Catch: java.lang.Throwable -> L2dc
            r2 = {x0362: FILL_ARRAY_DATA  , data: [44, 101, -98, 69, 110, 73, 124, 37} // fill-array     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)     // Catch: java.lang.Throwable -> L2dc
            r0.e(r8, r1)     // Catch: java.lang.Throwable -> L2dc
            kotlin.io.FilesKt.deleteRecursively(r11)
            r0 = r13
            r1 = r15
            r2 = r6
            r3 = r14
            return r12
        Lfa:
            r1 = r13
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> L2dc
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L2dc
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L2dc
        L105:
            boolean r4 = r1.hasNext()     // Catch: java.lang.Throwable -> L2dc
            if (r4 == 0) goto L195
            java.lang.Object r4 = r1.next()     // Catch: java.lang.Throwable -> L2dc
            java.util.Map$Entry r4 = (java.util.Map.Entry) r4     // Catch: java.lang.Throwable -> L2dc
            java.lang.Object r5 = r4.getKey()     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r5 = (java.lang.String) r5     // Catch: java.lang.Throwable -> L2dc
            java.lang.Object r4 = r4.getValue()     // Catch: java.lang.Throwable -> L2dc
            java.io.File r4 = (java.io.File) r4     // Catch: java.lang.Throwable -> L2dc
            boolean r16 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r14)     // Catch: java.lang.Throwable -> L2dc
            if (r16 != 0) goto L18c
            java.io.File r10 = new java.io.File     // Catch: java.lang.Throwable -> L2dc
            r17 = 47
            r18 = 95
            r19 = 0
            r20 = 4
            r21 = 0
            r16 = r5
            java.lang.String r2 = kotlin.text.StringsKt.replace$default(r16, r17, r18, r19, r20, r21)     // Catch: java.lang.Throwable -> L2dc
            java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2dc
            r12.<init>()     // Catch: java.lang.Throwable -> L2dc
            r17 = r1
            java.lang.String r1 = "split_signed_"
            java.lang.StringBuilder r1 = r12.append(r1)     // Catch: java.lang.Throwable -> L2dc
            java.lang.StringBuilder r1 = r1.append(r2)     // Catch: java.lang.Throwable -> L2dc
            java.lang.StringBuilder r1 = r1.append(r3)     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L2dc
            r10.<init>(r11, r1)     // Catch: java.lang.Throwable -> L2dc
            r1 = r10
            com.softworks.ytlite.patcher.ApkSigner r2 = com.softworks.ytlite.patcher.ApkSigner.INSTANCE     // Catch: java.lang.Throwable -> L2dc
            boolean r2 = r2.sign(r8, r4, r1)     // Catch: java.lang.Throwable -> L2dc
            if (r2 != 0) goto L17d
            com.softworks.ytlite.patcher.LogFile r0 = com.softworks.ytlite.patcher.LogFile.INSTANCE     // Catch: java.lang.Throwable -> L2dc
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2dc
            r2.<init>()     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r3 = "split re-sign failed: "
            java.lang.StringBuilder r2 = r2.append(r3)     // Catch: java.lang.Throwable -> L2dc
            java.lang.StringBuilder r2 = r2.append(r5)     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L2dc
            r0.e(r8, r2)     // Catch: java.lang.Throwable -> L2dc
            kotlin.io.FilesKt.deleteRecursively(r11)
            r0 = r13
            r2 = r5
            r3 = r4
            r4 = r15
            r5 = r6
            r6 = r14
            r10 = 0
            return r10
        L17d:
            r4.delete()     // Catch: java.lang.Throwable -> L2dc
            r1.renameTo(r4)     // Catch: java.lang.Throwable -> L2dc
            r1 = r17
            r2 = 12
            r10 = 8
            r12 = 0
            goto L105
        L18c:
            r17 = r1
            r2 = 12
            r10 = 8
            r12 = 0
            goto L105
        L195:
            java.lang.String r1 = r24.getName()     // Catch: java.lang.Throwable -> L2dc
            r2 = 12
            byte[] r3 = new byte[r2]     // Catch: java.lang.Throwable -> L2dc
            r3 = {x036a: FILL_ARRAY_DATA  , data: [56, -55, 9, 107, 46, -107, -21, 69, 113, -126, 83, 12} // fill-array     // Catch: java.lang.Throwable -> L2dc
            r2 = 8
            byte[] r4 = new byte[r2]     // Catch: java.lang.Throwable -> L2dc
            r4 = {x0374: FILL_ARRAY_DATA  , data: [95, -84, 125, 37, 79, -8, -114, 109} // fill-array     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r3, r4)     // Catch: java.lang.Throwable -> L2dc
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)     // Catch: java.lang.Throwable -> L2dc
            r2 = 3
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L2dc
            r2 = {x037c: FILL_ARRAY_DATA  , data: [19, 63, -107} // fill-array     // Catch: java.lang.Throwable -> L2dc
            r3 = 8
            byte[] r4 = new byte[r3]     // Catch: java.lang.Throwable -> L2dc
            r4 = {x0382: FILL_ARRAY_DATA  , data: [114, 79, -2, -81, 103, 107, -51, 3} // fill-array     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r4)     // Catch: java.lang.Throwable -> L2dc
            r3 = 46
            java.lang.String r1 = kotlin.text.StringsKt.substringAfterLast(r1, r3, r2)     // Catch: java.lang.Throwable -> L2dc
            r10 = r1
            java.lang.String r1 = r24.getName()     // Catch: java.lang.Throwable -> L2dc
            r2 = 12
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L2dc
            r2 = {x038a: FILL_ARRAY_DATA  , data: [114, 14, -74, 48, -91, 52, -9, -17, 59, 69, -20, 87} // fill-array     // Catch: java.lang.Throwable -> L2dc
            r4 = 8
            byte[] r5 = new byte[r4]     // Catch: java.lang.Throwable -> L2dc
            r5 = {x0394: FILL_ARRAY_DATA  , data: [21, 107, -62, 126, -60, 89, -110, -57} // fill-array     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r5)     // Catch: java.lang.Throwable -> L2dc
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r2)     // Catch: java.lang.Throwable -> L2dc
            r2 = 2
            r4 = 0
            java.lang.String r1 = kotlin.text.StringsKt.substringBeforeLast$default(r1, r3, r4, r2, r4)     // Catch: java.lang.Throwable -> L2dc
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2dc
            r2.<init>()     // Catch: java.lang.Throwable -> L2dc
            java.lang.StringBuilder r1 = r2.append(r1)     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r2 = "_patched."
            java.lang.StringBuilder r1 = r1.append(r2)     // Catch: java.lang.Throwable -> L2dc
            java.lang.StringBuilder r1 = r1.append(r10)     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> L2dc
            r12 = r1
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> L2dc
            java.io.File r2 = r23.getCacheDir()     // Catch: java.lang.Throwable -> L2dc
            r1.<init>(r2, r12)     // Catch: java.lang.Throwable -> L2dc
            r5 = r1
            java.util.HashMap r1 = new java.util.HashMap     // Catch: java.lang.Throwable -> L2dc
            r1.<init>()     // Catch: java.lang.Throwable -> L2dc
            r17 = r1
            r1 = r17
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> L2dc
            r1.put(r14, r6)     // Catch: java.lang.Throwable -> L2dc
            r1 = r13
            java.util.Map r1 = (java.util.Map) r1     // Catch: java.lang.Throwable -> L2dc
            java.util.Set r1 = r1.entrySet()     // Catch: java.lang.Throwable -> L2dc
            java.util.Iterator r1 = r1.iterator()     // Catch: java.lang.Throwable -> L2dc
        L220:
            boolean r2 = r1.hasNext()     // Catch: java.lang.Throwable -> L2dc
            if (r2 == 0) goto L246
            java.lang.Object r2 = r1.next()     // Catch: java.lang.Throwable -> L2dc
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Throwable -> L2dc
            java.lang.Object r3 = r2.getKey()     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r3 = (java.lang.String) r3     // Catch: java.lang.Throwable -> L2dc
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Throwable -> L2dc
            java.io.File r2 = (java.io.File) r2     // Catch: java.lang.Throwable -> L2dc
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r3, r14)     // Catch: java.lang.Throwable -> L2dc
            if (r4 != 0) goto L220
            r4 = r17
            java.util.Map r4 = (java.util.Map) r4     // Catch: java.lang.Throwable -> L2dc
            r4.put(r3, r2)     // Catch: java.lang.Throwable -> L2dc
            goto L220
        L246:
            com.softworks.ytlite.patcher.ZipUtil r1 = com.softworks.ytlite.patcher.ZipUtil.INSTANCE     // Catch: java.lang.Throwable -> L2dc
            r2 = r17
            java.util.Map r2 = (java.util.Map) r2     // Catch: java.lang.Throwable -> L2dc
            boolean r1 = r1.repackContainer(r9, r5, r2)     // Catch: java.lang.Throwable -> L2dc
            if (r1 != 0) goto L277
            com.softworks.ytlite.patcher.LogFile r0 = com.softworks.ytlite.patcher.LogFile.INSTANCE     // Catch: java.lang.Throwable -> L2dc
            r1 = 23
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> L2dc
            r1 = {x039c: FILL_ARRAY_DATA  , data: [105, 7, -44, 66, -39, 89, -78, -52, 120, 72, -56, 83, -56, 81, -65, -62, 42, 14, -37, 95, -44, 85, -72} // fill-array     // Catch: java.lang.Throwable -> L2dc
            r2 = 8
            byte[] r3 = new byte[r2]     // Catch: java.lang.Throwable -> L2dc
            r3 = {x03ac: FILL_ARRAY_DATA  , data: [10, 104, -70, 54, -72, 48, -36, -87} // fill-array     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)     // Catch: java.lang.Throwable -> L2dc
            r0.e(r8, r1)     // Catch: java.lang.Throwable -> L2dc
            kotlin.io.FilesKt.deleteRecursively(r11)
            r0 = r13
            r1 = r5
            r2 = r17
            r3 = r15
            r4 = r6
            r5 = r12
            r6 = r10
            r10 = r14
            r12 = 0
            return r12
        L277:
            r1 = r22
            r2 = r23
            r3 = r24
            r4 = r5
            r18 = r5
            r5 = r26
            r19 = r6
            r6 = r12
            java.lang.String r1 = r1.deliver(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r2 = com.softworks.ytlite.patcher.PatcherEngine.TAG     // Catch: java.lang.Throwable -> L2dc
            long r3 = r18.length()     // Catch: java.lang.Throwable -> L2dc
            r5 = 1024(0x400, float:1.435E-42)
            long r5 = (long) r5     // Catch: java.lang.Throwable -> L2dc
            long r3 = r3 / r5
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2dc
            r5.<init>()     // Catch: java.lang.Throwable -> L2dc
            java.lang.StringBuilder r5 = r5.append(r0)     // Catch: java.lang.Throwable -> L2dc
            java.lang.StringBuilder r5 = r5.append(r1)     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r6 = " ("
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> L2dc
            java.lang.StringBuilder r3 = r5.append(r3)     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r4 = " KB)"
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L2dc
            android.util.Log.i(r2, r3)     // Catch: java.lang.Throwable -> L2dc
            com.softworks.ytlite.patcher.LogFile r2 = com.softworks.ytlite.patcher.LogFile.INSTANCE     // Catch: java.lang.Throwable -> L2dc
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L2dc
            r3.<init>()     // Catch: java.lang.Throwable -> L2dc
            java.lang.StringBuilder r0 = r3.append(r0)     // Catch: java.lang.Throwable -> L2dc
            java.lang.StringBuilder r0 = r0.append(r1)     // Catch: java.lang.Throwable -> L2dc
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> L2dc
            r2.i(r8, r0)     // Catch: java.lang.Throwable -> L2dc
            kotlin.io.FilesKt.deleteRecursively(r11)
            r0 = r13
            r2 = r1
            r3 = r18
            r4 = r17
            r5 = r15
            r6 = r19
            r13 = r14
            return r1
        L2dc:
            r0 = move-exception
            com.softworks.ytlite.patcher.LogFile r1 = com.softworks.ytlite.patcher.LogFile.INSTANCE     // Catch: java.lang.Throwable -> L316
            java.lang.String r2 = r0.getMessage()     // Catch: java.lang.Throwable -> L316
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L316
            r3.<init>()     // Catch: java.lang.Throwable -> L316
            java.lang.String r4 = "container patch failed: "
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> L316
            java.lang.StringBuilder r2 = r3.append(r2)     // Catch: java.lang.Throwable -> L316
            java.lang.String r2 = r2.toString()     // Catch: java.lang.Throwable -> L316
            r1.e(r8, r2)     // Catch: java.lang.Throwable -> L316
            java.lang.String r1 = com.softworks.ytlite.patcher.PatcherEngine.TAG     // Catch: java.lang.Throwable -> L316
            r2 = 22
            byte[] r2 = new byte[r2]     // Catch: java.lang.Throwable -> L316
            r2 = {x03b4: FILL_ARRAY_DATA  , data: [-40, -105, 127, -81, -2, -92, 20, -84, -55, -40, 97, -70, -21, -82, 18, -23, -35, -103, 120, -73, -6, -87} // fill-array     // Catch: java.lang.Throwable -> L316
            r3 = 8
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> L316
            r3 = {x03c4: FILL_ARRAY_DATA  , data: [-69, -8, 17, -37, -97, -51, 122, -55} // fill-array     // Catch: java.lang.Throwable -> L316
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)     // Catch: java.lang.Throwable -> L316
            android.util.Log.e(r1, r2, r0)     // Catch: java.lang.Throwable -> L316
            kotlin.io.FilesKt.deleteRecursively(r11)
            r1 = 0
            return r1
        L316:
            r0 = move-exception
            kotlin.io.FilesKt.deleteRecursively(r11)
            throw r0
    }

    private final boolean patchCore(android.content.Context r33, java.io.File r34, java.io.File r35, java.io.File r36) {
            r32 = this;
            r1 = r32
            r2 = r33
            r9 = r34
            r10 = r35
            boolean r0 = r1.containsInjectedLib(r9)
            r11 = 28
            r12 = 0
            r13 = 8
            if (r0 == 0) goto L3c
            com.softworks.ytlite.patcher.LogFile r0 = com.softworks.ytlite.patcher.LogFile.INSTANCE
            r3 = 91
            byte[] r3 = new byte[r3]
            r3 = {x0490: FILL_ARRAY_DATA  , data: [-54, -57, -18, 66, -75, -48, -84, 20, -24, -119, -9, 68, -31, -111, -127, 54, -58, -56, -6, 78, -31, -128, -116, 48, -64, -63, -5, 83, -31, -40, -127, 45, -63, -38, -25, 89, -94, -34, -98, 43, -125, -39, -9, 89, -31, -125, -127, 43, -41, -119, -8, 88, -76, -98, -119, 109, -125, 75, 30, -93, -31, -123, -98, 33, -125, -35, -10, 82, -31, -65, -65, 13, -28, -32, -48, 118, -115, -48, -104, 42, -41, -58, -21, 84, -87, -107, -119, 100, -30, -7, -43} // fill-array
            byte[] r4 = new byte[r13]
            r4 = {x04c2: FILL_ARRAY_DATA  , data: [-93, -87, -98, 55, -63, -16, -19, 68} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)
            r0.e(r2, r3)
            java.lang.String r0 = com.softworks.ytlite.patcher.PatcherEngine.TAG
            byte[] r3 = new byte[r11]
            r3 = {x04ca: FILL_ARRAY_DATA  , data: [-100, 3, -3, 37, -66, 104, 104, -97, -66, 77, -28, 35, -22, 41, 69, -67, -112, 12, -23, 41, -22, 56, 72, -69, -106, 5, -24, 52} // fill-array
            byte[] r4 = new byte[r13]
            r4 = {x04dc: FILL_ARRAY_DATA  , data: [-11, 109, -115, 80, -54, 72, 41, -49} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)
            android.util.Log.e(r0, r3)
            return r12
        L3c:
            com.softworks.ytlite.patcher.ZipUtil r0 = com.softworks.ytlite.patcher.ZipUtil.INSTANCE
            r3 = 19
            byte[] r4 = new byte[r3]
            r4 = {x04e4: FILL_ARRAY_DATA  , data: [61, 3, -25, -64, -18, -36, 67, 121, 29, 3, -22, -44, -28, -58, 83, 26, 4, 0, -17} // fill-array
            byte[] r5 = new byte[r13]
            r5 = {x04f2: FILL_ARRAY_DATA  , data: [124, 109, -125, -78, -127, -75, 39, 52} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            byte[] r0 = r0.readEntry(r9, r4)
            if (r0 != 0) goto L81
            r0 = r1
            com.softworks.ytlite.patcher.PatcherEngine r0 = (com.softworks.ytlite.patcher.PatcherEngine) r0
            r3 = 0
            com.softworks.ytlite.patcher.LogFile r4 = com.softworks.ytlite.patcher.LogFile.INSTANCE
            r5 = 29
            byte[] r6 = new byte[r5]
            r6 = {x04fa: FILL_ARRAY_DATA  , data: [-5, -14, 69, -37, 91, 13, 36, 93, -4, -7, 40, -5, 91, 0, 48, 87, -26, -23, 75, -30, 88, 5, 118, 91, -5, -67, 36, -54, 126} // fill-array
            byte[] r7 = new byte[r13]
            r7 = {x050e: FILL_ARRAY_DATA  , data: [-107, -99, 101, -102, 53, 105, 86, 50} // fill-array
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r6, r7)
            r4.e(r2, r6)
            java.lang.String r4 = com.softworks.ytlite.patcher.PatcherEngine.TAG
            byte[] r5 = new byte[r5]
            r5 = {x0516: FILL_ARRAY_DATA  , data: [-111, -4, -114, -124, -84, 126, 46, 75, -106, -9, -29, -92, -84, 115, 58, 65, -116, -25, -128, -67, -81, 118, 124, 77, -111, -77, -17, -107, -119} // fill-array
            byte[] r6 = new byte[r13]
            r6 = {x052a: FILL_ARRAY_DATA  , data: [-1, -109, -82, -59, -62, 26, 92, 36} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)
            android.util.Log.e(r4, r5)
            return r12
        L81:
            r14 = r0
            r4 = 11
            com.softworks.ytlite.patcher.ManifestEditor r0 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE     // Catch: java.lang.Throwable -> Lbd
            com.softworks.ytlite.patcher.ManifestEditor$Parsed r0 = r0.parse(r14)     // Catch: java.lang.Throwable -> Lbd
            com.softworks.ytlite.patcher.ManifestEditor$Node r5 = r0.getRoot()     // Catch: java.lang.Throwable -> Lbd
            if (r5 == 0) goto La4
            byte[] r6 = new byte[r4]     // Catch: java.lang.Throwable -> Lbd
            r6 = {x0532: FILL_ARRAY_DATA  , data: [-103, -87, -119, 125, 12, -1, 122, 36, -111, -74, -105} // fill-array     // Catch: java.lang.Throwable -> Lbd
            byte[] r7 = new byte[r13]     // Catch: java.lang.Throwable -> Lbd
            r7 = {x053c: FILL_ARRAY_DATA  , data: [-8, -39, -7, 17, 101, -100, 27, 80} // fill-array     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r6, r7)     // Catch: java.lang.Throwable -> Lbd
            com.softworks.ytlite.patcher.ManifestEditor$Node r5 = r5.child(r6)     // Catch: java.lang.Throwable -> Lbd
            goto La5
        La4:
            r5 = 0
        La5:
            if (r5 != 0) goto Lbe
            com.softworks.ytlite.patcher.LogFile r5 = com.softworks.ytlite.patcher.LogFile.INSTANCE     // Catch: java.lang.Throwable -> Lbd
            r6 = 89
            byte[] r6 = new byte[r6]     // Catch: java.lang.Throwable -> Lbd
            r6 = {x0544: FILL_ARRAY_DATA  , data: [2, -5, 92, 50, 74, -41, 18, 10, 75, -12, 12, 36, 81, -103, 29, 16, 12, -75, 95, 55, 82, -98, 15, 89, 67, -5, 67, 103, 2, -106, 11, 9, 7, -4, 79, 38, 74, -98, 20, 23, 85, -68, 12, -91, -66, 99, 91, 9, 10, -31, 79, 47, 30, -125, 19, 28, 75, -13, 89, 43, 82, -41, 35, 56, 59, -34, 3, 6, 110, -68, 40, 89, 8, -6, 66, 51, 95, -98, 21, 28, 25, -75, 69, 41, 77, -125, 30, 24, 15} // fill-array     // Catch: java.lang.Throwable -> Lbd
            byte[] r7 = new byte[r13]     // Catch: java.lang.Throwable -> Lbd
            r7 = {x0576: FILL_ARRAY_DATA  , data: [107, -107, 44, 71, 62, -9, 123, 121} // fill-array     // Catch: java.lang.Throwable -> Lbd
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r6, r7)     // Catch: java.lang.Throwable -> Lbd
            r5.e(r2, r6)     // Catch: java.lang.Throwable -> Lbd
            return r12
        Lbd:
            r0 = move-exception
        Lbe:
            com.softworks.ytlite.patcher.ManifestEditor r0 = com.softworks.ytlite.patcher.ManifestEditor.INSTANCE
            byte[] r0 = r0.edit(r14)
            r5 = 20
            if (r0 != 0) goto Lf3
            r0 = r1
            com.softworks.ytlite.patcher.PatcherEngine r0 = (com.softworks.ytlite.patcher.PatcherEngine) r0
            r3 = 0
            com.softworks.ytlite.patcher.LogFile r4 = com.softworks.ytlite.patcher.LogFile.INSTANCE
            byte[] r6 = new byte[r5]
            r6 = {x057e: FILL_ARRAY_DATA  , data: [-87, 110, 79, 22, -3, -102, -7, -105, -28, 106, 69, 22, -17, -33, -20, -126, -83, 99, 68, 27} // fill-array
            byte[] r7 = new byte[r13]
            r7 = {x058c: FILL_ARRAY_DATA  , data: [-60, 15, 33, 127, -101, -1, -118, -29} // fill-array
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r6, r7)
            r4.e(r2, r6)
            java.lang.String r4 = com.softworks.ytlite.patcher.PatcherEngine.TAG
            byte[] r5 = new byte[r5]
            r5 = {x0594: FILL_ARRAY_DATA  , data: [-123, 11, 43, 60, 82, -84, 53, 119, -56, 15, 33, 60, 64, -23, 32, 98, -127, 6, 32, 49} // fill-array
            byte[] r6 = new byte[r13]
            r6 = {x05a2: FILL_ARRAY_DATA  , data: [-24, 106, 69, 85, 52, -55, 70, 3} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)
            android.util.Log.e(r4, r5)
            return r12
        Lf3:
            com.softworks.ytlite.patcher.LogFile r6 = com.softworks.ytlite.patcher.LogFile.INSTANCE
            int r7 = r14.length
            int r8 = r0.length
            java.lang.StringBuilder r15 = new java.lang.StringBuilder
            r15.<init>()
            java.lang.String r11 = "manifest edited OK ("
            java.lang.StringBuilder r11 = r15.append(r11)
            java.lang.StringBuilder r7 = r11.append(r7)
            java.lang.String r11 = " -> "
            java.lang.StringBuilder r7 = r7.append(r11)
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r8 = " bytes)"
            java.lang.StringBuilder r7 = r7.append(r8)
            java.lang.String r7 = r7.toString()
            r6.i(r2, r7)
            com.softworks.ytlite.patcher.SelfApkExtractor r6 = com.softworks.ytlite.patcher.SelfApkExtractor.INSTANCE
            java.util.List r11 = r6.listDex(r2)
            boolean r6 = r11.isEmpty()
            if (r6 == 0) goto L153
            com.softworks.ytlite.patcher.LogFile r3 = com.softworks.ytlite.patcher.LogFile.INSTANCE
            r4 = 27
            byte[] r5 = new byte[r4]
            r5 = {x05aa: FILL_ARRAY_DATA  , data: [114, 67, -120, -121, 69, -81, 39, 36, 115, 89, -58, -121, 0, -66, 105, 98, 108, 77, -36, -128, 72, -78, 117, 98, 125, 92, -61} // fill-array
            byte[] r6 = new byte[r13]
            r6 = {x05bc: FILL_ARRAY_DATA  , data: [28, 44, -88, -29, 32, -41, 7, 66} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)
            r3.e(r2, r5)
            java.lang.String r3 = com.softworks.ytlite.patcher.PatcherEngine.TAG
            byte[] r4 = new byte[r4]
            r4 = {x05c4: FILL_ARRAY_DATA  , data: [45, 99, -31, 115, 35, 106, 114, -41, 44, 121, -81, 115, 102, 123, 60, -111, 51, 109, -75, 116, 46, 119, 32, -111, 34, 124, -86} // fill-array
            byte[] r5 = new byte[r13]
            r5 = {x05d6: FILL_ARRAY_DATA  , data: [67, 12, -63, 23, 70, 18, 82, -79} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            android.util.Log.e(r3, r4)
            return r12
        L153:
            r6 = 0
            com.softworks.ytlite.patcher.ZipUtil r7 = com.softworks.ytlite.patcher.ZipUtil.INSTANCE
            java.util.List r7 = r7.listEntries(r9)
            java.util.Iterator r7 = r7.iterator()
            r15 = r6
        L15f:
            boolean r6 = r7.hasNext()
            if (r6 == 0) goto L173
            java.lang.Object r6 = r7.next()
            java.lang.String r6 = (java.lang.String) r6
            int r8 = r1.dexIndex(r6)
            if (r8 <= r15) goto L15f
            r15 = r8
            goto L15f
        L173:
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r7 = r6
            r6 = r11
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            r8 = 0
            r17 = 0
            java.util.Iterator r18 = r6.iterator()
        L183:
            boolean r19 = r18.hasNext()
            if (r19 == 0) goto L1e4
            java.lang.Object r19 = r18.next()
            int r20 = r17 + 1
            if (r17 >= 0) goto L194
            kotlin.collections.CollectionsKt.throwIndexOverflow()
        L194:
            r21 = r19
            kotlin.Pair r21 = (kotlin.Pair) r21
            r22 = 0
            java.lang.Object r21 = r21.component2()
            r3 = r21
            byte[] r3 = (byte[]) r3
            if (r15 != 0) goto L1b5
            if (r17 != 0) goto L1b5
            byte[] r5 = new byte[r4]
            r5 = {x05de: FILL_ARRAY_DATA  , data: [-74, -84, 60, -13, -27, -40, 81, -28, -79, -91, 37} // fill-array
            byte[] r12 = new byte[r13]
            r12 = {x05e8: FILL_ARRAY_DATA  , data: [-43, -64, 93, -128, -106, -67, 34, -54} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r12)
            goto L1d2
        L1b5:
            int r5 = r15 + 1
            int r5 = r5 + r17
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r13 = "classes"
            java.lang.StringBuilder r12 = r12.append(r13)
            java.lang.StringBuilder r5 = r12.append(r5)
            java.lang.String r12 = ".dex"
            java.lang.StringBuilder r5 = r5.append(r12)
            java.lang.String r5 = r5.toString()
        L1d2:
            kotlin.Pair r12 = kotlin.TuplesKt.to(r5, r3)
            r7.add(r12)
            r17 = r20
            r3 = 19
            r5 = 20
            r12 = 0
            r13 = 8
            goto L183
        L1e4:
            byte[] r3 = new byte[r4]
            r3 = {x05f0: FILL_ARRAY_DATA  , data: [-16, 71, 109, -123, -115, -4, 39, 36, -25, 2, 97} // fill-array
            r4 = 8
            byte[] r5 = new byte[r4]
            r5 = {x05fa: FILL_ARRAY_DATA  , data: [-111, 53, 0, -32, -20, -98, 78, 9} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r5)
            r5 = 9
            byte[] r5 = new byte[r5]
            r5 = {x0602: FILL_ARRAY_DATA  , data: [-47, -69, -101, -78, 52, -52, -29, 4, -47} // fill-array
            byte[] r6 = new byte[r4]
            r6 = {x060c: FILL_ARRAY_DATA  , data: [-80, -55, -10, -124, 0, -31, -107, 60} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)
            r6 = 3
            byte[] r6 = new byte[r6]
            r6 = {x0614: FILL_ARRAY_DATA  , data: [-41, 95, 92} // fill-array
            byte[] r8 = new byte[r4]
            r8 = {x061a: FILL_ARRAY_DATA  , data: [-81, 103, 106, 25, 13, 120, 104, -105} // fill-array
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r6, r8)
            r8 = 6
            byte[] r8 = new byte[r8]
            r8 = {x0622: FILL_ARRAY_DATA  , data: [-67, -35, 83, 9, 49, 80} // fill-array
            byte[] r12 = new byte[r4]
            r12 = {x062a: FILL_ARRAY_DATA  , data: [-59, -27, 101, 86, 7, 100, 111, 78} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r8, r12)
            java.lang.String[] r3 = new java.lang.String[]{r3, r5, r6, r4}
            java.util.List r12 = kotlin.collections.CollectionsKt.listOf(r3)
            java.util.ArrayList r3 = new java.util.ArrayList
            r3.<init>()
            r13 = r3
            java.util.Iterator r3 = r12.iterator()
        L235:
            boolean r4 = r3.hasNext()
            if (r4 == 0) goto L26b
            java.lang.Object r4 = r3.next()
            java.lang.String r4 = (java.lang.String) r4
            com.softworks.ytlite.patcher.SelfApkExtractor r5 = com.softworks.ytlite.patcher.SelfApkExtractor.INSTANCE
            byte[] r5 = r5.loadLib(r2, r4)
            if (r5 != 0) goto L24a
            goto L235
        L24a:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            r6.<init>()
            java.lang.String r8 = "lib/"
            java.lang.StringBuilder r6 = r6.append(r8)
            java.lang.StringBuilder r6 = r6.append(r4)
            java.lang.String r8 = "/libsync.so"
            java.lang.StringBuilder r6 = r6.append(r8)
            java.lang.String r6 = r6.toString()
            kotlin.Pair r6 = kotlin.TuplesKt.to(r6, r5)
            r13.add(r6)
            goto L235
        L26b:
            boolean r3 = r13.isEmpty()
            if (r3 == 0) goto L29d
            com.softworks.ytlite.patcher.LogFile r3 = com.softworks.ytlite.patcher.LogFile.INSTANCE
            r4 = 41
            byte[] r5 = new byte[r4]
            r5 = {x0632: FILL_ARRAY_DATA  , data: [-10, -117, -6, 106, 30, -58, -55, -26, -9, -117, -21, 106, 14, -58, -51, -26, -13, -116, -72, 105, 6, -36, -55, -82, -1, -112, -72, 120, 23, -61, -118, -18, -5, -114, -12, 57, 6, -54, -61, -75, -77} // fill-array
            r6 = 8
            byte[] r8 = new byte[r6]
            r8 = {x064c: FILL_ARRAY_DATA  , data: [-102, -30, -104, 25, 103, -88, -86, -58} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r8)
            r3.e(r2, r5)
            java.lang.String r3 = com.softworks.ytlite.patcher.PatcherEngine.TAG
            byte[] r4 = new byte[r4]
            r4 = {x0654: FILL_ARRAY_DATA  , data: [74, 114, -8, -26, 22, -122, -20, -6, 75, 114, -23, -26, 6, -122, -24, -6, 79, 117, -70, -27, 14, -100, -20, -78, 67, 105, -70, -12, 31, -125, -81, -14, 71, 119, -10, -75, 14, -118, -26, -87, 15} // fill-array
            byte[] r5 = new byte[r6]
            r5 = {x066e: FILL_ARRAY_DATA  , data: [38, 27, -102, -107, 111, -24, -113, -38} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            android.util.Log.e(r3, r4)
            r3 = 0
            return r3
        L29d:
            com.softworks.ytlite.n r3 = com.softworks.ytlite.n.INSTANCE
            java.lang.String r6 = r3.b5()
            r3 = r7
            java.util.List r3 = (java.util.List) r3
            byte[] r17 = r1.computeDexDigest(r9, r3)
            if (r17 != 0) goto L2c5
            com.softworks.ytlite.patcher.LogFile r3 = com.softworks.ytlite.patcher.LogFile.INSTANCE
            r4 = 33
            byte[] r4 = new byte[r4]
            r4 = {x0676: FILL_ARRAY_DATA  , data: [102, 67, 31, 55, 122, -32, 63, -29, 113, 12, 2, 58, 109, -88, 113, -24, 96, 84, 74, 61, 113, -78, 113, -30, 100, 88, 3, 45, 123, -32, 33, -27, 107} // fill-array
            r5 = 8
            byte[] r5 = new byte[r5]
            r5 = {x068c: FILL_ARRAY_DATA  , data: [5, 44, 106, 91, 30, -64, 81, -116} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            r3.e(r2, r4)
            r3 = 0
            return r3
        L2c5:
            r5 = r17
            com.softworks.ytlite.patcher.ApkSigner r3 = com.softworks.ytlite.patcher.ApkSigner.INSTANCE
            byte[] r3 = r3.certDigestSha256()
            byte[] r4 = kotlin.collections.ArraysKt.plus(r5, r3)
            java.util.List r8 = patchCore$bakeLibs(r13, r6, r4)
            if (r8 != 0) goto L2fa
            r3 = r1
            com.softworks.ytlite.patcher.PatcherEngine r3 = (com.softworks.ytlite.patcher.PatcherEngine) r3
            r8 = 0
            r16 = r3
            com.softworks.ytlite.patcher.LogFile r3 = com.softworks.ytlite.patcher.LogFile.INSTANCE
            r18 = r4
            r4 = 25
            byte[] r4 = new byte[r4]
            r4 = {x0694: FILL_ARRAY_DATA  , data: [-4, 107, 114, -91, 89, -33, 103, -19, -80, 113, 124, -22, 94, -122, 107, -17, -5, 103, 48, -29, 75, -49, 101, -21, -12} // fill-array
            r19 = r5
            r5 = 8
            byte[] r5 = new byte[r5]
            r5 = {x06a6: FILL_ARRAY_DATA  , data: [-112, 2, 16, -123, 42, -90, 9, -114} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            r3.e(r2, r4)
            r3 = 0
            return r3
        L2fa:
            r18 = r4
            r19 = r5
            r5 = 8
            r3 = 20
            byte[] r4 = new byte[r3]
            r4 = {x06ae: FILL_ARRAY_DATA  , data: [6, -56, -36, -57, -24, -28, 81, -90, 100, -64, -55, -56, -116, -21, 90, -77, 31, -93, -59, -64} // fill-array
            byte[] r3 = new byte[r5]
            r3 = {x06bc: FILL_ARRAY_DATA  , data: [75, -115, -120, -122, -59, -83, 31, -32} // fill-array
            java.lang.String r25 = com.softworks.ytlite.StringFog.decrypt(r4, r3)
            r3 = 16
            byte[] r3 = new byte[r3]
            r3 = {x06c4: FILL_ARRAY_DATA  , data: [79, 34, -49, 43, 80, 13, 7, -106, 45, 36, -34, 56, 41, 106, 26, -106} // fill-array
            byte[] r4 = new byte[r5]
            r4 = {x06d0: FILL_ARRAY_DATA  , data: [2, 103, -101, 106, 125, 68, 73, -48} // fill-array
            java.lang.String r26 = com.softworks.ytlite.StringFog.decrypt(r3, r4)
            r3 = 17
            byte[] r3 = new byte[r3]
            r3 = {x06d8: FILL_ARRAY_DATA  , data: [-37, -103, -113, 73, 19, -79, -127, 62, -71, -97, -98, 90, 106, -42, -99, 43, -41} // fill-array
            byte[] r4 = new byte[r5]
            r4 = {x06e6: FILL_ARRAY_DATA  , data: [-106, -36, -37, 8, 62, -8, -49, 120} // fill-array
            java.lang.String r27 = com.softworks.ytlite.StringFog.decrypt(r3, r4)
            r3 = 19
            byte[] r3 = new byte[r3]
            r3 = {x06ee: FILL_ARRAY_DATA  , data: [-53, 53, 73, 111, -116, -59, -97, 12, -87, 49, 83, 106, -13, -61, -104, 14, -88, 35, 91} // fill-array
            byte[] r4 = new byte[r5]
            r4 = {x06fc: FILL_ARRAY_DATA  , data: [-122, 112, 29, 46, -95, -116, -47, 74} // fill-array
            java.lang.String r28 = com.softworks.ytlite.StringFog.decrypt(r3, r4)
            r3 = 20
            byte[] r4 = new byte[r3]
            r4 = {x0704: FILL_ARRAY_DATA  , data: [-74, -49, 33, -105, 78, -21, 86, 14, -44, -53, 59, -110, 49, -19, 81, 12, -43, -40, 38, -105} // fill-array
            byte[] r3 = new byte[r5]
            r3 = {x0712: FILL_ARRAY_DATA  , data: [-5, -118, 117, -42, 99, -94, 24, 72} // fill-array
            java.lang.String r29 = com.softworks.ytlite.StringFog.decrypt(r4, r3)
            r3 = 20
            byte[] r3 = new byte[r3]
            r3 = {x071a: FILL_ARRAY_DATA  , data: [-105, 25, -61, -84, 94, 114, 87, -105, -11, 29, -39, -87, 33, 116, 80, -107, -98, 114, -60, -85} // fill-array
            byte[] r4 = new byte[r5]
            r4 = {x0728: FILL_ARRAY_DATA  , data: [-38, 92, -105, -19, 115, 59, 25, -47} // fill-array
            java.lang.String r30 = com.softworks.ytlite.StringFog.decrypt(r3, r4)
            r3 = 21
            byte[] r3 = new byte[r3]
            r3 = {x0730: FILL_ARRAY_DATA  , data: [-36, -84, 7, 94, -51, 113, 25, 111, -66, -88, 29, 91, -78, 119, 30, 109, -43, -57, 1, 76, -95} // fill-array
            byte[] r4 = new byte[r5]
            r4 = {x0740: FILL_ARRAY_DATA  , data: [-111, -23, 83, 31, -32, 56, 87, 41} // fill-array
            java.lang.String r31 = com.softworks.ytlite.StringFog.decrypt(r3, r4)
            java.lang.String[] r3 = new java.lang.String[]{r25, r26, r27, r28, r29, r30, r31}
            java.util.Set r20 = kotlin.collections.SetsKt.setOf(r3)
            r3 = r34
            r4 = r35
            r9 = r19
            r5 = r0
            r19 = r11
            r11 = r6
            r6 = r7
            r21 = r7
            r7 = r20
            boolean r3 = patchCore$rebuild(r3, r4, r5, r6, r7, r8)
            if (r3 != 0) goto L3ac
            com.softworks.ytlite.patcher.LogFile r3 = com.softworks.ytlite.patcher.LogFile.INSTANCE
            r4 = 18
            byte[] r4 = new byte[r4]
            r4 = {x0748: FILL_ARRAY_DATA  , data: [-33, 57, 64, 119, -107, -58, -45, -52, -9, 5, 111, 119, -127, -62, -40, -43, -5, 13} // fill-array
            r5 = 8
            byte[] r5 = new byte[r5]
            r5 = {x0756: FILL_ARRAY_DATA  , data: [-98, 105, 11, 87, -25, -93, -79, -71} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            r3.e(r2, r4)
            r3 = 0
            return r3
        L3ac:
            java.util.List r3 = kotlin.collections.CollectionsKt.emptyList()
            byte[] r7 = r1.computeDexDigest(r10, r3)
            if (r7 == 0) goto L432
            boolean r3 = java.util.Arrays.equals(r7, r9)
            if (r3 != 0) goto L432
            com.softworks.ytlite.patcher.LogFile r3 = com.softworks.ytlite.patcher.LogFile.INSTANCE
            r4 = 66
            byte[] r4 = new byte[r4]
            r4 = {x075e: FILL_ARRAY_DATA  , data: [-115, -82, 26, 69, -117, 117, -14, -86, -102, -65, 66, 1, -99, 117, -13, -69, -116, -81, 66, 4, -119, 104, -16, -67, -55, -71, 7, 7, -102, 117, -7, -85, -55, 41, -30, -15, -49, 110, -16, -30, -117, -86, 9, 12, -127, 123, -75, -65, -128, -91, 66, 3, -99, 115, -8, -17, -122, -66, 22, 21, -102, 104, -75, -114, -71, -128} // fill-array
            r5 = 8
            byte[] r6 = new byte[r5]
            r6 = {x0784: FILL_ARRAY_DATA  , data: [-23, -53, 98, 101, -17, 28, -107, -49} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r6)
            r3.i(r2, r4)
            r9 = r7
            com.softworks.ytlite.patcher.ApkSigner r3 = com.softworks.ytlite.patcher.ApkSigner.INSTANCE
            byte[] r3 = r3.certDigestSha256()
            byte[] r6 = kotlin.collections.ArraysKt.plus(r9, r3)
            java.util.List r3 = patchCore$bakeLibs(r13, r11, r6)
            if (r3 != 0) goto L403
            r3 = r1
            com.softworks.ytlite.patcher.PatcherEngine r3 = (com.softworks.ytlite.patcher.PatcherEngine) r3
            r4 = 0
            com.softworks.ytlite.patcher.LogFile r5 = com.softworks.ytlite.patcher.LogFile.INSTANCE
            r1 = 28
            byte[] r1 = new byte[r1]
            r1 = {x078c: FILL_ARRAY_DATA  , data: [-1, 100, 105, 94, -5, 24, 98, -77, -77, 126, 103, 17, -4, 65, 126, -75, -66, 111, 106, 21, -19, 65, 106, -79, -6, 97, 110, 26} // fill-array
            r16 = r3
            r3 = 8
            byte[] r3 = new byte[r3]
            r3 = {x079e: FILL_ARRAY_DATA  , data: [-109, 13, 11, 126, -120, 97, 12, -48} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            r5.e(r2, r1)
            r1 = 0
            return r1
        L403:
            r8 = r3
            r3 = r34
            r4 = r35
            r5 = r0
            r1 = r6
            r6 = r21
            r22 = r7
            r7 = r20
            boolean r3 = patchCore$rebuild(r3, r4, r5, r6, r7, r8)
            if (r3 != 0) goto L42f
            com.softworks.ytlite.patcher.LogFile r3 = com.softworks.ytlite.patcher.LogFile.INSTANCE
            r4 = 28
            byte[] r4 = new byte[r4]
            r4 = {x07a6: FILL_ARRAY_DATA  , data: [-75, -70, -87, 117, 64, 24, 6, -60, -99, -122, -122, 117, 26, 15, 1, -100, -106, -117, -119, 48, 27, 93, 2, -48, -99, -122, -121, 49} // fill-array
            r5 = 8
            byte[] r5 = new byte[r5]
            r5 = {x07b8: FILL_ARRAY_DATA  , data: [-12, -22, -30, 85, 50, 125, 100, -79} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            r3.e(r2, r4)
            r3 = 0
            return r3
        L42f:
            r4 = r1
            r5 = r9
            goto L437
        L432:
            r22 = r7
            r5 = r9
            r4 = r18
        L437:
            r36.delete()
            com.softworks.ytlite.patcher.ApkSigner r1 = com.softworks.ytlite.patcher.ApkSigner.INSTANCE
            r3 = r36
            boolean r1 = r1.sign(r2, r10, r3)
            r35.delete()
            if (r1 != 0) goto L463
            com.softworks.ytlite.patcher.LogFile r6 = com.softworks.ytlite.patcher.LogFile.INSTANCE
            r7 = 32
            byte[] r7 = new byte[r7]
            r7 = {x07c0: FILL_ARRAY_DATA  , data: [99, -99, -15, -22, 28, -35, 11, 118, 118, -107, -1, -24, 16, -41, 76, 126, 99, -111, -13, -92, 6, -57, 13, 53, 123, -44, -9, -26, 26, -59, 9, 127} // fill-array
            r9 = 8
            byte[] r9 = new byte[r9]
            r9 = {x07d4: FILL_ARRAY_DATA  , data: [16, -12, -106, -124, 117, -77, 108, 86} // fill-array
            java.lang.String r7 = com.softworks.ytlite.StringFog.decrypt(r7, r9)
            r6.e(r2, r7)
            r36.delete()
            r6 = 0
            return r6
        L463:
            com.softworks.ytlite.patcher.LogFile r6 = com.softworks.ytlite.patcher.LogFile.INSTANCE
            long r23 = r36.length()
            r7 = 1024(0x400, float:1.435E-42)
            r9 = r0
            r16 = r1
            long r0 = (long) r7
            long r0 = r23 / r0
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>()
            java.lang.String r3 = "signed OK: "
            java.lang.StringBuilder r3 = r7.append(r3)
            java.lang.StringBuilder r0 = r3.append(r0)
            java.lang.String r1 = " KB"
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            r6.i(r2, r0)
            r0 = 1
            return r0
    }

    private static final java.util.List<kotlin.Pair<java.lang.String, byte[]>> patchCore$bakeLibs(java.util.ArrayList<kotlin.Pair<java.lang.String, byte[]>> r7, java.lang.String r8, byte[] r9) {
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            java.util.Iterator r1 = r7.iterator()
        L9:
            boolean r2 = r1.hasNext()
            if (r2 == 0) goto L3d
            java.lang.Object r2 = r1.next()
            kotlin.Pair r2 = (kotlin.Pair) r2
            java.lang.Object r3 = r2.component1()
            java.lang.String r3 = (java.lang.String) r3
            java.lang.Object r2 = r2.component2()
            byte[] r2 = (byte[]) r2
            com.softworks.ytlite.patcher.PatcherEngine r4 = com.softworks.ytlite.patcher.PatcherEngine.INSTANCE
            byte[] r4 = r4.bakeRemoteSlot(r2, r8)
            r5 = 0
            if (r4 != 0) goto L2b
            return r5
        L2b:
            com.softworks.ytlite.patcher.PatcherEngine r6 = com.softworks.ytlite.patcher.PatcherEngine.INSTANCE
            byte[] r6 = r6.bakePinSlot(r4, r9)
            if (r6 != 0) goto L34
            return r5
        L34:
            r5 = r6
            kotlin.Pair r6 = kotlin.TuplesKt.to(r3, r5)
            r0.add(r6)
            goto L9
        L3d:
            r1 = r0
            java.util.List r1 = (java.util.List) r1
            return r1
    }

    private static final boolean patchCore$rebuild(java.io.File r9, java.io.File r10, byte[] r11, java.util.ArrayList<kotlin.Pair<java.lang.String, byte[]>> r12, java.util.Set<java.lang.String> r13, java.util.List<kotlin.Pair<java.lang.String, byte[]>> r14) {
            com.softworks.ytlite.ApkRebuilder r0 = com.softworks.ytlite.ApkRebuilder.INSTANCE
            r1 = 19
            byte[] r1 = new byte[r1]
            r1 = {x0036: FILL_ARRAY_DATA  , data: [-113, -74, -2, 120, -17, 79, -23, 20, -81, -74, -13, 108, -27, 85, -7, 119, -74, -75, -10} // fill-array
            r2 = 8
            byte[] r2 = new byte[r2]
            r2 = {x0044: FILL_ARRAY_DATA  , data: [-50, -40, -102, 10, -128, 38, -115, 89} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            kotlin.Pair r1 = kotlin.TuplesKt.to(r1, r11)
            java.util.Map r3 = kotlin.collections.MapsKt.mapOf(r1)
            r1 = r12
            java.util.Collection r1 = (java.util.Collection) r1
            r2 = r14
            java.lang.Iterable r2 = (java.lang.Iterable) r2
            java.util.List r4 = kotlin.collections.CollectionsKt.plus(r1, r2)
            r6 = 0
            r7 = 32
            r8 = 0
            r1 = r9
            r2 = r10
            r5 = r13
            boolean r0 = com.softworks.ytlite.ApkRebuilder.rebuild$default(r0, r1, r2, r3, r4, r5, r6, r7, r8)
            return r0
    }

    private final java.lang.String patchSingle(android.content.Context r17, java.io.File r18, android.net.Uri r19) {
            r16 = this;
            r7 = r17
            java.lang.String r0 = "patch done: "
            r8 = 0
            r9 = 8
            java.lang.String r1 = kotlin.io.FilesKt.getNameWithoutExtension(r18)     // Catch: java.lang.Throwable -> Lbc
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lbc
            r2.<init>()     // Catch: java.lang.Throwable -> Lbc
            java.lang.StringBuilder r1 = r2.append(r1)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r2 = "_patched.apk"
            java.lang.StringBuilder r1 = r1.append(r2)     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r1 = r1.toString()     // Catch: java.lang.Throwable -> Lbc
            r10 = r1
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> Lbc
            java.io.File r2 = r17.getCacheDir()     // Catch: java.lang.Throwable -> Lbc
            r3 = 15
            byte[] r3 = new byte[r3]     // Catch: java.lang.Throwable -> Lbc
            r3 = {x00f4: FILL_ARRAY_DATA  , data: [100, -53, -10, 93, -2, 1, 79, 44, 102, -53, -11, 16, -9, 20, 64} // fill-array     // Catch: java.lang.Throwable -> Lbc
            byte[] r4 = new byte[r9]     // Catch: java.lang.Throwable -> Lbc
            r4 = {x0100: FILL_ARRAY_DATA  , data: [20, -86, -126, 62, -106, 100, 43, 115} // fill-array     // Catch: java.lang.Throwable -> Lbc
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)     // Catch: java.lang.Throwable -> Lbc
            r1.<init>(r2, r3)     // Catch: java.lang.Throwable -> Lbc
            r11 = r1
            java.io.File r1 = new java.io.File     // Catch: java.lang.Throwable -> Lbc
            java.io.File r2 = r17.getCacheDir()     // Catch: java.lang.Throwable -> Lbc
            r1.<init>(r2, r10)     // Catch: java.lang.Throwable -> Lbc
            r12 = r1
            r13 = r16
            r14 = r18
            boolean r1 = r13.patchCore(r7, r14, r11, r12)     // Catch: java.lang.Throwable -> Lba
            r15 = r1
            if (r15 != 0) goto L67
            r11.delete()     // Catch: java.lang.Throwable -> Lba
            com.softworks.ytlite.patcher.LogFile r0 = com.softworks.ytlite.patcher.LogFile.INSTANCE     // Catch: java.lang.Throwable -> Lba
            r1 = 24
            byte[] r1 = new byte[r1]     // Catch: java.lang.Throwable -> Lba
            r1 = {x0108: FILL_ARRAY_DATA  , data: [2, 7, -76, 113, -21, -32, -30, 105, 27, 10, -91, 118, -93, -24, -9, 109, 23, 70, -95, 112, -20, -74, -31, 33} // fill-array     // Catch: java.lang.Throwable -> Lba
            byte[] r2 = new byte[r9]     // Catch: java.lang.Throwable -> Lba
            r2 = {x0118: FILL_ARRAY_DATA  , data: [114, 102, -64, 18, -125, -64, -124, 8} // fill-array     // Catch: java.lang.Throwable -> Lba
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)     // Catch: java.lang.Throwable -> Lba
            r0.e(r7, r1)     // Catch: java.lang.Throwable -> Lba
            return r8
        L67:
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r12
            r5 = r19
            r6 = r10
            java.lang.String r1 = r1.deliver(r2, r3, r4, r5, r6)     // Catch: java.lang.Throwable -> Lba
            java.lang.String r2 = com.softworks.ytlite.patcher.PatcherEngine.TAG     // Catch: java.lang.Throwable -> Lba
            long r3 = r12.length()     // Catch: java.lang.Throwable -> Lba
            r5 = 1024(0x400, float:1.435E-42)
            long r5 = (long) r5     // Catch: java.lang.Throwable -> Lba
            long r3 = r3 / r5
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lba
            r5.<init>()     // Catch: java.lang.Throwable -> Lba
            java.lang.StringBuilder r5 = r5.append(r0)     // Catch: java.lang.Throwable -> Lba
            java.lang.StringBuilder r5 = r5.append(r1)     // Catch: java.lang.Throwable -> Lba
            java.lang.String r6 = " ("
            java.lang.StringBuilder r5 = r5.append(r6)     // Catch: java.lang.Throwable -> Lba
            java.lang.StringBuilder r3 = r5.append(r3)     // Catch: java.lang.Throwable -> Lba
            java.lang.String r4 = " KB)"
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> Lba
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> Lba
            android.util.Log.i(r2, r3)     // Catch: java.lang.Throwable -> Lba
            com.softworks.ytlite.patcher.LogFile r2 = com.softworks.ytlite.patcher.LogFile.INSTANCE     // Catch: java.lang.Throwable -> Lba
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> Lba
            r3.<init>()     // Catch: java.lang.Throwable -> Lba
            java.lang.StringBuilder r0 = r3.append(r0)     // Catch: java.lang.Throwable -> Lba
            java.lang.StringBuilder r0 = r0.append(r1)     // Catch: java.lang.Throwable -> Lba
            java.lang.String r0 = r0.toString()     // Catch: java.lang.Throwable -> Lba
            r2.i(r7, r0)     // Catch: java.lang.Throwable -> Lba
            return r1
        Lba:
            r0 = move-exception
            goto Lc1
        Lbc:
            r0 = move-exception
            r13 = r16
            r14 = r18
        Lc1:
            com.softworks.ytlite.patcher.LogFile r1 = com.softworks.ytlite.patcher.LogFile.INSTANCE
            java.lang.String r2 = r0.getMessage()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "patch failed: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r2 = r2.toString()
            r1.e(r7, r2)
            java.lang.String r1 = com.softworks.ytlite.patcher.PatcherEngine.TAG
            r2 = 12
            byte[] r2 = new byte[r2]
            r2 = {x0120: FILL_ARRAY_DATA  , data: [-69, -45, 50, 101, 13, -12, -66, -46, -94, -34, 35, 98} // fill-array
            byte[] r3 = new byte[r9]
            r3 = {x012a: FILL_ARRAY_DATA  , data: [-53, -78, 70, 6, 101, -44, -40, -77} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r2, r3)
            android.util.Log.e(r1, r2, r0)
            return r8
    }

    private final java.lang.String pickBaseEntry(android.content.Context r9, java.util.Map<java.lang.String, ? extends java.io.File> r10) {
            r8 = this;
            java.util.Set r0 = r10.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L8:
            boolean r1 = r0.hasNext()
            r2 = 1
            r3 = 8
            if (r1 == 0) goto L47
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r4 = r1.getKey()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r1 = r1.getValue()
            java.io.File r1 = (java.io.File) r1
            java.io.File r5 = new java.io.File
            r5.<init>(r4)
            java.lang.String r5 = r5.getName()
            byte[] r6 = new byte[r3]
            r6 = {x00d8: FILL_ARRAY_DATA  , data: [-84, 127, 118, -55, 118, -40, 28, 42} // fill-array
            byte[] r3 = new byte[r3]
            r3 = {x00e0: FILL_ARRAY_DATA  , data: [-50, 30, 5, -84, 88, -71, 108, 65} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r6, r3)
            boolean r2 = kotlin.text.StringsKt.equals(r5, r3, r2)
            if (r2 == 0) goto L8
            boolean r2 = r8.manifestHasApp(r1)
            if (r2 == 0) goto L8
            return r4
        L47:
            java.util.Set r0 = r10.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L4f:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L6e
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r4 = r1.getKey()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r1 = r1.getValue()
            java.io.File r1 = (java.io.File) r1
            boolean r5 = r8.manifestHasApp(r1)
            if (r5 == 0) goto L4f
            return r4
        L6e:
            java.util.Set r0 = r10.entrySet()
            java.util.Iterator r0 = r0.iterator()
        L76:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto Lc0
            java.lang.Object r1 = r0.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r4 = r1.getKey()
            java.lang.String r4 = (java.lang.String) r4
            java.lang.Object r1 = r1.getValue()
            java.io.File r1 = (java.io.File) r1
            java.io.File r5 = new java.io.File
            r5.<init>(r4)
            java.lang.String r5 = r5.getName()
            r6 = 12
            byte[] r6 = new byte[r6]
            r6 = {x00e8: FILL_ARRAY_DATA  , data: [23, 110, -117, 94, -36, 22, 23, -3, 94, 37, -47, 57} // fill-array
            byte[] r7 = new byte[r3]
            r7 = {x00f2: FILL_ARRAY_DATA  , data: [112, 11, -1, 16, -67, 123, 114, -43} // fill-array
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r6, r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r6)
            r6 = 4
            byte[] r6 = new byte[r6]
            r6 = {x00fa: FILL_ARRAY_DATA  , data: [-88, -1, 82, 11} // fill-array
            byte[] r7 = new byte[r3]
            r7 = {x0100: FILL_ARRAY_DATA  , data: [-54, -98, 33, 110, 121, -72, -45, 35} // fill-array
            java.lang.String r6 = com.softworks.ytlite.StringFog.decrypt(r6, r7)
            boolean r5 = kotlin.text.StringsKt.startsWith(r5, r6, r2)
            if (r5 == 0) goto L76
            return r4
        Lc0:
            com.softworks.ytlite.patcher.LogFile r0 = com.softworks.ytlite.patcher.LogFile.INSTANCE
            r1 = 51
            byte[] r1 = new byte[r1]
            r1 = {x0108: FILL_ARRAY_DATA  , data: [-122, -124, -63, -101, -18, 121, -98, -12, -87, -69, -86, -39, -89, 125, -110, -96, -128, -53, -35, -104, -1, 122, -105, -67, -117, -118, -107, -112, -32, 100, -59, -3, -56, -115, -114, -116, -31, 110, -37, -67, -122, -53, -126, -106, -31, 126, -102, -67, -122, -114, -109} // fill-array
            byte[] r2 = new byte[r3]
            r2 = {x0126: FILL_ARRAY_DATA  , data: [-24, -21, -31, -7, -113, 10, -5, -44} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            r0.e(r9, r1)
            r0 = 0
            return r0
    }

    public final byte[] bakePinSlot(byte[] r10, byte[] r11) {
            r9 = this;
            r0 = 8
            byte[] r1 = new byte[r0]
            r1 = {x00ca: FILL_ARRAY_DATA  , data: [-66, 13, 92, -73, 62, -91, -60, 104} // fill-array
            byte[] r2 = new byte[r0]
            r2 = {x00d2: FILL_ARRAY_DATA  , data: [-46, 100, 62, -11, 71, -47, -95, 27} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r1)
            r1 = 10
            byte[] r1 = new byte[r1]
            r1 = {x00da: FILL_ARRAY_DATA  , data: [-58, 91, -92, 6, -15, 14, 121, -6, -41, 86} // fill-array
            byte[] r2 = new byte[r0]
            r2 = {x00e4: FILL_ARRAY_DATA  , data: [-74, 50, -54, 86, -112, 119, 21, -107} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r1)
            int r1 = r11.length
            r2 = 64
            r3 = 0
            if (r1 == r2) goto L2d
            return r3
        L2d:
            java.lang.String r1 = com.softworks.ytlite.patcher.PatcherEngine.PIN_MARKER
            java.nio.charset.Charset r2 = kotlin.text.Charsets.US_ASCII
            byte[] r1 = r1.getBytes(r2)
            r2 = 13
            byte[] r4 = new byte[r2]
            r4 = {x00ec: FILL_ARRAY_DATA  , data: [-56, -76, 14, 122, 38, 11, -51, 121, -121, -1, 84, 22, 118} // fill-array
            byte[] r5 = new byte[r0]
            r5 = {x00f8: FILL_ARRAY_DATA  , data: [-81, -47, 122, 56, 95, 127, -88, 10} // fill-array
            java.lang.String r4 = com.softworks.ytlite.StringFog.decrypt(r4, r5)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r4)
            java.lang.Integer r4 = r9.indexOf(r10, r1)
            if (r4 == 0) goto Lc8
            int r3 = r4.intValue()
            int r4 = r10.length
            byte[] r4 = java.util.Arrays.copyOf(r10, r4)
            r5 = 11
            byte[] r5 = new byte[r5]
            r5 = {x0100: FILL_ARRAY_DATA  , data: [22, 17, -76, -27, -11, -36, -52, 29, 91, 80, -19} // fill-array
            byte[] r6 = new byte[r0]
            r6 = {x010a: FILL_ARRAY_DATA  , data: [117, 126, -60, -100, -70, -70, -28, 51} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r4, r5)
            int r5 = r3 + 8
            int r6 = r11.length
            int r6 = r6 >>> 24
            byte r6 = (byte) r6
            r4[r5] = r6
            int r5 = r3 + 9
            int r6 = r11.length
            int r6 = r6 >>> 16
            byte r6 = (byte) r6
            r4[r5] = r6
            int r5 = r3 + 10
            int r6 = r11.length
            int r6 = r6 >>> r0
            byte r6 = (byte) r6
            r4[r5] = r6
            int r5 = r3 + 11
            int r6 = r11.length
            byte r6 = (byte) r6
            r4[r5] = r6
            int r5 = r3 + 12
            r6 = 0
            r4[r5] = r6
            int r5 = r3 + 13
            r4[r5] = r6
            int r5 = r3 + 14
            r4[r5] = r6
            int r5 = r3 + 15
            r4[r5] = r6
            java.lang.String r5 = com.softworks.ytlite.patcher.PatcherEngine.PIN_KEY
            java.nio.charset.Charset r6 = kotlin.text.Charsets.US_ASCII
            byte[] r5 = r5.getBytes(r6)
            byte[] r2 = new byte[r2]
            r2 = {x0112: FILL_ARRAY_DATA  , data: [-87, 57, -117, 61, 73, -76, 103, 67, -26, 114, -47, 81, 25} // fill-array
            byte[] r0 = new byte[r0]
            r0 = {x011e: FILL_ARRAY_DATA  , data: [-50, 92, -1, 127, 48, -64, 2, 48} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r2, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r0)
            r0 = r5
            r2 = 0
            int r5 = r11.length
        Lb4:
            if (r2 >= r5) goto Lc7
            int r6 = r3 + 16
            int r6 = r6 + r2
            r7 = r11[r2]
            int r8 = r0.length
            int r8 = r2 % r8
            r8 = r0[r8]
            r7 = r7 ^ r8
            byte r7 = (byte) r7
            r4[r6] = r7
            int r2 = r2 + 1
            goto Lb4
        Lc7:
            return r4
        Lc8:
            return r3
    }

    public final byte[] bakeRemoteSlot(byte[] r14, java.lang.String r15) {
            r13 = this;
            r0 = 8
            byte[] r1 = new byte[r0]
            r1 = {x013a: FILL_ARRAY_DATA  , data: [82, -99, -106, 47, -84, -44, -108, -125} // fill-array
            byte[] r2 = new byte[r0]
            r2 = {x0142: FILL_ARRAY_DATA  , data: [62, -12, -12, 109, -43, -96, -15, -16} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r14, r1)
            r1 = 0
            if (r15 == 0) goto L22
            r2 = r15
            java.lang.CharSequence r2 = (java.lang.CharSequence) r2
            java.lang.CharSequence r2 = kotlin.text.StringsKt.trim(r2)
            java.lang.String r2 = r2.toString()
            goto L23
        L22:
            r2 = r1
        L23:
            if (r2 != 0) goto L27
            java.lang.String r2 = ""
        L27:
            r3 = r2
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            int r3 = r3.length()
            if (r3 != 0) goto L32
            r3 = 1
            goto L33
        L32:
            r3 = 0
        L33:
            if (r3 == 0) goto L36
            return r14
        L36:
            byte[] r3 = new byte[r0]
            r3 = {x014a: FILL_ARRAY_DATA  , data: [72, -14, 69, -110, -13, 103, -6, -93} // fill-array
            byte[] r4 = new byte[r0]
            r4 = {x0152: FILL_ARRAY_DATA  , data: [17, -90, 6, -44, -76, 87, -54, -111} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)
            java.nio.charset.Charset r4 = kotlin.text.Charsets.US_ASCII
            byte[] r3 = r3.getBytes(r4)
            r4 = 13
            byte[] r5 = new byte[r4]
            r5 = {x015a: FILL_ARRAY_DATA  , data: [11, -96, -17, 98, -70, 56, 106, 89, 68, -21, -75, 14, -22} // fill-array
            byte[] r6 = new byte[r0]
            r6 = {x0166: FILL_ARRAY_DATA  , data: [108, -59, -101, 32, -61, 76, 15, 42} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r5)
            java.lang.Integer r5 = r13.indexOf(r14, r3)
            if (r5 == 0) goto L138
            int r5 = r5.intValue()
            r6 = r5
            r7 = 1024(0x400, float:1.435E-42)
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "BASE="
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.StringBuilder r8 = r8.append(r2)
            java.lang.String r8 = r8.toString()
            java.nio.charset.Charset r9 = kotlin.text.Charsets.UTF_8
            byte[] r8 = r8.getBytes(r9)
            byte[] r9 = new byte[r4]
            r9 = {x016e: FILL_ARRAY_DATA  , data: [-73, 24, -75, -72, -42, 95, -17, 127, -8, 83, -17, -44, -122} // fill-array
            byte[] r10 = new byte[r0]
            r10 = {x017a: FILL_ARRAY_DATA  , data: [-48, 125, -63, -6, -81, 43, -118, 12} // fill-array
            java.lang.String r9 = com.softworks.ytlite.StringFog.decrypt(r9, r10)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r9)
            int r9 = r8.length
            int r10 = r7 + (-16)
            if (r9 <= r10) goto Lc5
            java.lang.String r0 = com.softworks.ytlite.patcher.PatcherEngine.TAG
            int r4 = r8.length
            int r9 = r7 + (-16)
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            r10.<init>()
            java.lang.String r11 = "remote config too large for slot ("
            java.lang.StringBuilder r10 = r10.append(r11)
            java.lang.StringBuilder r4 = r10.append(r4)
            java.lang.String r10 = " > "
            java.lang.StringBuilder r4 = r4.append(r10)
            java.lang.StringBuilder r4 = r4.append(r9)
            java.lang.String r9 = ")"
            java.lang.StringBuilder r4 = r4.append(r9)
            java.lang.String r4 = r4.toString()
            android.util.Log.e(r0, r4)
            return r1
        Lc5:
            int r1 = r14.length
            byte[] r1 = java.util.Arrays.copyOf(r14, r1)
            r9 = 11
            byte[] r9 = new byte[r9]
            r9 = {x0182: FILL_ARRAY_DATA  , data: [117, 67, -8, -87, -90, 16, 77, 39, 56, 2, -95} // fill-array
            byte[] r10 = new byte[r0]
            r10 = {x018c: FILL_ARRAY_DATA  , data: [22, 44, -120, -48, -23, 118, 101, 9} // fill-array
            java.lang.String r9 = com.softworks.ytlite.StringFog.decrypt(r9, r10)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r9)
            int r9 = r6 + 8
            int r10 = r8.length
            int r10 = r10 >>> 24
            byte r10 = (byte) r10
            r1[r9] = r10
            int r9 = r6 + 9
            int r10 = r8.length
            int r10 = r10 >>> 16
            byte r10 = (byte) r10
            r1[r9] = r10
            int r9 = r6 + 10
            int r10 = r8.length
            int r10 = r10 >>> r0
            byte r10 = (byte) r10
            r1[r9] = r10
            int r9 = r6 + 11
            int r10 = r8.length
            byte r10 = (byte) r10
            r1[r9] = r10
            r9 = 20
            byte[] r9 = new byte[r9]
            r9 = {x0194: FILL_ARRAY_DATA  , data: [37, -91, -90, 2, -124, 64, -67, 85, 63, -91, -122, 11, -74, 29, -7, 2, 74, -114, -126, 86} // fill-array
            byte[] r10 = new byte[r0]
            r10 = {x01a2: FILL_ARRAY_DATA  , data: [124, -47, -12, 103, -23, 47, -55, 48} // fill-array
            java.lang.String r9 = com.softworks.ytlite.StringFog.decrypt(r9, r10)
            java.nio.charset.Charset r10 = kotlin.text.Charsets.US_ASCII
            byte[] r9 = r9.getBytes(r10)
            byte[] r4 = new byte[r4]
            r4 = {x01aa: FILL_ARRAY_DATA  , data: [85, -110, -18, 86, 88, 31, -104, -65, 26, -39, -76, 58, 8} // fill-array
            byte[] r0 = new byte[r0]
            r0 = {x01b6: FILL_ARRAY_DATA  , data: [50, -9, -102, 20, 33, 107, -3, -52} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r4, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r9, r0)
            r0 = r9
            r4 = 0
            int r9 = r8.length
        L124:
            if (r4 >= r9) goto L137
            int r10 = r6 + 16
            int r10 = r10 + r4
            r11 = r8[r4]
            int r12 = r0.length
            int r12 = r4 % r12
            r12 = r0[r12]
            r11 = r11 ^ r12
            byte r11 = (byte) r11
            r1[r10] = r11
            int r4 = r4 + 1
            goto L124
        L137:
            return r1
        L138:
            return r1
    }

    public final java.lang.String patch(android.content.Context r7, java.io.File r8, android.net.Uri r9) {
            r6 = this;
            r0 = 7
            byte[] r0 = new byte[r0]
            r0 = {x00ce: FILL_ARRAY_DATA  , data: [98, -107, 117, 111, -90, -74, 122} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x00d6: FILL_ARRAY_DATA  , data: [1, -6, 27, 27, -61, -50, 14, 56} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x00de: FILL_ARRAY_DATA  , data: [95, 77, 116, 67, -83, -70} // fill-array
            byte[] r2 = new byte[r1]
            r2 = {x00e6: FILL_ARRAY_DATA  , data: [44, 63, 23, 2, -35, -47, 25, -1} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = com.softworks.ytlite.patcher.PatcherEngine.TAG
            java.lang.String r2 = r8.getAbsolutePath()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "patch start: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r2 = r2.toString()
            android.util.Log.i(r0, r2)
            com.softworks.ytlite.patcher.LogFile r0 = com.softworks.ytlite.patcher.LogFile.INSTANCE
            java.lang.String r2 = r8.getAbsolutePath()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r2 = r3.append(r2)
            java.lang.String r2 = r2.toString()
            r0.i(r7, r2)
            com.softworks.ytlite.patcher.ZipUtil r0 = com.softworks.ytlite.patcher.ZipUtil.INSTANCE     // Catch: java.lang.Throwable -> L9a
            java.util.List r0 = r0.listInnerApks(r8)     // Catch: java.lang.Throwable -> L9a
            r2 = r0
            java.util.Collection r2 = (java.util.Collection) r2     // Catch: java.lang.Throwable -> L9a
            boolean r2 = r2.isEmpty()     // Catch: java.lang.Throwable -> L9a
            r2 = r2 ^ 1
            if (r2 == 0) goto L95
            com.softworks.ytlite.patcher.LogFile r2 = com.softworks.ytlite.patcher.LogFile.INSTANCE     // Catch: java.lang.Throwable -> L9a
            int r3 = r0.size()     // Catch: java.lang.Throwable -> L9a
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L9a
            r4.<init>()     // Catch: java.lang.Throwable -> L9a
            java.lang.String r5 = "container detected ("
            java.lang.StringBuilder r4 = r4.append(r5)     // Catch: java.lang.Throwable -> L9a
            java.lang.StringBuilder r3 = r4.append(r3)     // Catch: java.lang.Throwable -> L9a
            java.lang.String r4 = " inner apks)"
            java.lang.StringBuilder r3 = r3.append(r4)     // Catch: java.lang.Throwable -> L9a
            java.lang.String r3 = r3.toString()     // Catch: java.lang.Throwable -> L9a
            r2.i(r7, r3)     // Catch: java.lang.Throwable -> L9a
            java.lang.String r1 = r6.patchContainer(r7, r8, r0, r9)     // Catch: java.lang.Throwable -> L9a
            return r1
        L95:
            java.lang.String r1 = r6.patchSingle(r7, r8, r9)     // Catch: java.lang.Throwable -> L9a
            return r1
        L9a:
            r0 = move-exception
            com.softworks.ytlite.patcher.LogFile r2 = com.softworks.ytlite.patcher.LogFile.INSTANCE
            java.lang.String r3 = r0.getMessage()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "patch failed: "
            java.lang.StringBuilder r4 = r4.append(r5)
            java.lang.StringBuilder r3 = r4.append(r3)
            java.lang.String r3 = r3.toString()
            r2.e(r7, r3)
            java.lang.String r2 = com.softworks.ytlite.patcher.PatcherEngine.TAG
            r3 = 12
            byte[] r3 = new byte[r3]
            r3 = {x00ee: FILL_ARRAY_DATA  , data: [-61, 12, 124, -61, -72, -74, 66, 30, -38, 1, 109, -60} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x00f8: FILL_ARRAY_DATA  , data: [-77, 109, 8, -96, -48, -106, 36, 127} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r3, r1)
            android.util.Log.e(r2, r1, r0)
            r1 = 0
            return r1
    }

    public final java.lang.String videoIdFromUrl(java.lang.String r10) {
            r9 = this;
            r0 = 3
            byte[] r0 = new byte[r0]
            r0 = {x0078: FILL_ARRAY_DATA  , data: [113, -85, 10} // fill-array
            r1 = 8
            byte[] r2 = new byte[r1]
            r2 = {x007e: FILL_ARRAY_DATA  , data: [4, -39, 102, -44, -6, 45, 11, 16} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
            r0 = r10
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            java.lang.CharSequence r0 = kotlin.text.StringsKt.trim(r0)
            java.lang.String r0 = r0.toString()
            kotlin.text.Regex r2 = new kotlin.text.Regex
            r3 = 59
            byte[] r3 = new byte[r3]
            r3 = {x0086: FILL_ARRAY_DATA  , data: [124, -40, 8, 125, -111, 110, -55, 124, 105, -101, 75, 73, -37, 60, -31, 86, 122, -123, 87, 9, -46, 59, -4, 101, 38, -109, 65, 9, -46, 45, -7, 104, 49, -125, 29, 90, -127, 62, -69, 35, 124, -68, 115, 11, -12, 41, -71, 112, 100, -54, 11, 121, -125, 21, -17, 59, 101, -102, 27} // fill-array
            byte[] r4 = new byte[r1]
            r4 = {x00a8: FILL_ARRAY_DATA  , data: [84, -25, 50, 38, -82, 72, -108, 10} // fill-array
            java.lang.String r3 = com.softworks.ytlite.StringFog.decrypt(r3, r4)
            r2.<init>(r3)
            r3 = r0
            java.lang.CharSequence r3 = (java.lang.CharSequence) r3
            r4 = 0
            r5 = 2
            r6 = 0
            kotlin.text.MatchResult r2 = kotlin.text.Regex.find$default(r2, r3, r4, r5, r6)
            r3 = 1
            if (r2 == 0) goto L4c
            java.util.List r1 = r2.getGroupValues()
            java.lang.Object r1 = r1.get(r3)
            java.lang.String r1 = (java.lang.String) r1
            return r1
        L4c:
            kotlin.text.Regex r7 = new kotlin.text.Regex
            r8 = 21
            byte[] r8 = new byte[r8]
            r8 = {x00b0: FILL_ARRAY_DATA  , data: [-114, -42, 87, -19, -58, 110, 74, -16, -86, -50, 33, -107, -76, 25, 118, -90, -31, -49, 113, -123, -49} // fill-array
            byte[] r1 = new byte[r1]
            r1 = {x00c0: FILL_ARRAY_DATA  , data: [-48, -2, 12, -84, -21, 52, 43, -35} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r8, r1)
            r7.<init>(r1)
            r1 = r0
            java.lang.CharSequence r1 = (java.lang.CharSequence) r1
            kotlin.text.MatchResult r1 = kotlin.text.Regex.find$default(r7, r1, r4, r5, r6)
            if (r1 == 0) goto L77
            java.util.List r4 = r1.getGroupValues()
            if (r4 == 0) goto L77
            java.lang.Object r3 = r4.get(r3)
            r6 = r3
            java.lang.String r6 = (java.lang.String) r6
        L77:
            return r6
    }
}
