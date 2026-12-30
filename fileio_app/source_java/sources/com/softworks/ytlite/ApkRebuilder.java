package com.softworks.ytlite;
/* compiled from: ApkRebuilder.kt */
@kotlin.Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\b\u0002\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002Jb\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0014\b\u0002\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00110\u00102\u001a\b\u0002\u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00110\u00140\u00132\u000e\b\u0002\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\t0\u00162\b\b\u0002\u0010\u0017\u001a\u00020\u000bR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"Lcom/softworks/ytlite/ApkRebuilder;", "", "()V", "CENTRAL_SIG", "", "EOCD_SIG", "LOCAL_SIG", "STREAM_THRESHOLD", "TAG", "", "rebuild", "", "src", "Ljava/io/File;", "dst", "replace", "", "", "add", "", "Lkotlin/Pair;", "delete", "", "keepCompression", "app_debug"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: /home/user/fileio_app/apk_extracted/classes6.dex */
public final class ApkRebuilder {
    private static final int CENTRAL_SIG = 33639248;
    private static final int EOCD_SIG = 101010256;
    public static final com.softworks.ytlite.ApkRebuilder INSTANCE = null;
    private static final int LOCAL_SIG = 67324752;
    private static final int STREAM_THRESHOLD = 16777216;
    private static final java.lang.String TAG = null;

    static {
            r0 = 9
            byte[] r0 = new byte[r0]
            r0 = {x001c: FILL_ARRAY_DATA  , data: [25, -37, -116, 74, -22, -81, 23, -65, 50} // fill-array
            r1 = 8
            byte[] r1 = new byte[r1]
            r1 = {x0026: FILL_ARRAY_DATA  , data: [64, -81, -36, 43, -98, -52, 127, -38} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            com.softworks.ytlite.ApkRebuilder.TAG = r0
            com.softworks.ytlite.ApkRebuilder r0 = new com.softworks.ytlite.ApkRebuilder
            r0.<init>()
            com.softworks.ytlite.ApkRebuilder.INSTANCE = r0
            return
    }

    private ApkRebuilder() {
            r0 = this;
            r0.<init>()
            return
    }

    private static final byte[] rebuild$alignExtra(kotlin.jvm.internal.Ref.LongRef r13, java.lang.String r14) {
            r0 = 4
            byte[] r1 = new byte[r0]
            r1 = {x00a2: FILL_ARRAY_DATA  , data: [-27, -69, -14, 53} // fill-array
            r2 = 8
            byte[] r3 = new byte[r2]
            r3 = {x00a8: FILL_ARRAY_DATA  , data: [-53, -33, -105, 77, -41, 89, 121, 95} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r3)
            r3 = 0
            r4 = 2
            r5 = 0
            boolean r1 = kotlin.text.StringsKt.endsWith$default(r14, r1, r3, r4, r5)
            r6 = 3
            r7 = 4
            if (r1 == 0) goto L20
            r0 = r7
            goto L62
        L20:
            r1 = 14
            byte[] r1 = new byte[r1]
            r1 = {x00b0: FILL_ARRAY_DATA  , data: [33, 58, -29, 80, 72, 39, -37, -41, 32, 113, -15, 77, 78, 54} // fill-array
            byte[] r9 = new byte[r2]
            r9 = {x00bc: FILL_ARRAY_DATA  , data: [83, 95, -112, 63, 61, 85, -72, -78} // fill-array
            java.lang.String r1 = com.softworks.ytlite.StringFog.decrypt(r1, r9)
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r14, r1)
            if (r1 == 0) goto L38
            r0 = r7
            goto L62
        L38:
            byte[] r0 = new byte[r0]
            r0 = {x00c4: FILL_ARRAY_DATA  , data: [-116, 49, -42, 98} // fill-array
            byte[] r1 = new byte[r2]
            r1 = {x00ca: FILL_ARRAY_DATA  , data: [-32, 88, -76, 77, 111, 68, -57, 72} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r14, r0, r3, r4, r5)
            if (r0 == 0) goto La0
            byte[] r0 = new byte[r6]
            r0 = {x00d2: FILL_ARRAY_DATA  , data: [-18, -105, -123} // fill-array
            byte[] r1 = new byte[r2]
            r1 = {x00d8: FILL_ARRAY_DATA  , data: [-64, -28, -22, 125, 16, 50, -99, -114} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r1)
            boolean r0 = kotlin.text.StringsKt.endsWith$default(r14, r0, r3, r4, r5)
            if (r0 == 0) goto La0
            r0 = 16384(0x4000, double:8.095E-320)
        L62:
            java.nio.charset.Charset r5 = kotlin.text.Charsets.UTF_8
            byte[] r5 = r14.getBytes(r5)
            r9 = 13
            byte[] r9 = new byte[r9]
            r9 = {x00e0: FILL_ARRAY_DATA  , data: [-12, -2, 1, -34, -125, 42, 72, -82, -69, -75, 91, -78, -45} // fill-array
            byte[] r2 = new byte[r2]
            r2 = {x00ec: FILL_ARRAY_DATA  , data: [-109, -101, 117, -100, -6, 94, 45, -35} // fill-array
            java.lang.String r2 = com.softworks.ytlite.StringFog.decrypt(r9, r2)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r5, r2)
            int r2 = r5.length
            r9 = 30
            long r11 = (long) r2
            long r11 = r11 + r9
            long r11 = r11 + r7
            long r7 = r13.element
            long r7 = r7 + r11
            long r7 = r7 % r0
            long r7 = r0 - r7
            long r7 = r7 % r0
            int r5 = (int) r7
            int r7 = r5 + 4
            byte[] r7 = new byte[r7]
            r7[r3] = r3
            r8 = 1
            r7[r8] = r3
            r3 = r5 & 255(0xff, float:3.57E-43)
            byte r3 = (byte) r3
            r7[r4] = r3
            int r3 = r5 >>> 8
            r3 = r3 & 255(0xff, float:3.57E-43)
            byte r3 = (byte) r3
            r7[r6] = r3
            return r7
        La0:
            return r5
    }

    private static final long rebuild$crcOf(byte[] r3) {
            java.util.zip.CRC32 r0 = new java.util.zip.CRC32
            r0.<init>()
            r0.update(r3)
            long r1 = r0.getValue()
            return r1
    }

    public static /* synthetic */ boolean rebuild$default(com.softworks.ytlite.ApkRebuilder r7, java.io.File r8, java.io.File r9, java.util.Map r10, java.util.List r11, java.util.Set r12, boolean r13, int r14, java.lang.Object r15) {
            r15 = r14 & 4
            if (r15 == 0) goto La
            java.util.Map r10 = kotlin.collections.MapsKt.emptyMap()
            r3 = r10
            goto Lb
        La:
            r3 = r10
        Lb:
            r10 = r14 & 8
            if (r10 == 0) goto L15
            java.util.List r11 = kotlin.collections.CollectionsKt.emptyList()
            r4 = r11
            goto L16
        L15:
            r4 = r11
        L16:
            r10 = r14 & 16
            if (r10 == 0) goto L20
            java.util.Set r12 = kotlin.collections.SetsKt.emptySet()
            r5 = r12
            goto L21
        L20:
            r5 = r12
        L21:
            r10 = r14 & 32
            if (r10 == 0) goto L28
            r13 = 1
            r6 = r13
            goto L29
        L28:
            r6 = r13
        L29:
            r0 = r7
            r1 = r8
            r2 = r9
            boolean r7 = r0.rebuild(r1, r2, r3, r4, r5, r6)
            return r7
    }

    private static final void rebuild$putInt(java.io.OutputStream r1, int r2) {
            r0 = r2 & 255(0xff, float:3.57E-43)
            r1.write(r0)
            int r0 = r2 >>> 8
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1.write(r0)
            int r0 = r2 >>> 16
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1.write(r0)
            int r0 = r2 >>> 24
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1.write(r0)
            return
    }

    private static final void rebuild$putShort(java.io.OutputStream r1, int r2) {
            r0 = r2 & 255(0xff, float:3.57E-43)
            r1.write(r0)
            int r0 = r2 >>> 8
            r0 = r0 & 255(0xff, float:3.57E-43)
            r1.write(r0)
            return
    }

    private static final void rebuild$writeEntry(kotlin.jvm.internal.Ref.LongRef r18, java.io.BufferedOutputStream r19, java.io.ByteArrayOutputStream r20, kotlin.jvm.internal.Ref.IntRef r21, java.lang.String r22, byte[] r23, long r24) {
            r0 = r18
            r1 = r19
            r2 = r20
            r3 = r21
            r4 = r22
            r5 = r23
            r6 = r24
            java.nio.charset.Charset r8 = kotlin.text.Charsets.UTF_8
            byte[] r8 = r4.getBytes(r8)
            r9 = 13
            byte[] r9 = new byte[r9]
            r9 = {x012a: FILL_ARRAY_DATA  , data: [22, -23, 88, -125, -118, 93, -42, 3, 89, -94, 2, -17, -38} // fill-array
            r10 = 8
            byte[] r10 = new byte[r10]
            r10 = {x0136: FILL_ARRAY_DATA  , data: [113, -116, 44, -63, -13, 41, -77, 112} // fill-array
            java.lang.String r9 = com.softworks.ytlite.StringFog.decrypt(r9, r10)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r8, r9)
            byte[] r9 = rebuild$alignExtra(r0, r4)
            r10 = 0
            if (r9 == 0) goto L32
            int r11 = r9.length
            goto L33
        L32:
            r11 = r10
        L33:
            long r12 = r0.element
            r14 = r1
            java.io.OutputStream r14 = (java.io.OutputStream) r14
            r15 = 67324752(0x4034b50, float:1.5433558E-36)
            rebuild$putInt(r14, r15)
            r14 = r1
            java.io.OutputStream r14 = (java.io.OutputStream) r14
            r15 = 20
            rebuild$putShort(r14, r15)
            r14 = r1
            java.io.OutputStream r14 = (java.io.OutputStream) r14
            rebuild$putShort(r14, r10)
            r14 = r1
            java.io.OutputStream r14 = (java.io.OutputStream) r14
            rebuild$putShort(r14, r10)
            r14 = r1
            java.io.OutputStream r14 = (java.io.OutputStream) r14
            rebuild$putShort(r14, r10)
            r14 = r1
            java.io.OutputStream r14 = (java.io.OutputStream) r14
            r10 = 33
            rebuild$putShort(r14, r10)
            r14 = r1
            java.io.OutputStream r14 = (java.io.OutputStream) r14
            int r10 = (int) r6
            rebuild$putInt(r14, r10)
            r10 = r1
            java.io.OutputStream r10 = (java.io.OutputStream) r10
            int r14 = r5.length
            rebuild$putInt(r10, r14)
            r10 = r1
            java.io.OutputStream r10 = (java.io.OutputStream) r10
            int r14 = r5.length
            rebuild$putInt(r10, r14)
            r10 = r1
            java.io.OutputStream r10 = (java.io.OutputStream) r10
            int r14 = r8.length
            rebuild$putShort(r10, r14)
            r10 = r1
            java.io.OutputStream r10 = (java.io.OutputStream) r10
            rebuild$putShort(r10, r11)
            r1.write(r8)
            if (r9 == 0) goto L8a
            r1.write(r9)
        L8a:
            r1.write(r5)
            long r3 = r0.element
            int r10 = r8.length
            r14 = r9
            long r9 = (long) r10
            r16 = 30
            long r9 = r9 + r16
            r16 = r12
            long r12 = (long) r11
            long r9 = r9 + r12
            int r12 = r5.length
            long r12 = (long) r12
            long r9 = r9 + r12
            long r3 = r3 + r9
            r0.element = r3
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            r4 = 33639248(0x2014b50, float:9.499037E-38)
            rebuild$putInt(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            r4 = 798(0x31e, float:1.118E-42)
            rebuild$putShort(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            rebuild$putShort(r3, r15)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            r4 = 0
            rebuild$putShort(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            rebuild$putShort(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            rebuild$putShort(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            r4 = 33
            rebuild$putShort(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            int r4 = (int) r6
            rebuild$putInt(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            int r4 = r5.length
            rebuild$putInt(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            int r4 = r5.length
            rebuild$putInt(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            int r4 = r8.length
            rebuild$putShort(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            rebuild$putShort(r3, r11)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            r4 = 0
            rebuild$putShort(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            rebuild$putShort(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            rebuild$putShort(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            rebuild$putInt(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            r9 = r16
            int r4 = (int) r9
            rebuild$putInt(r3, r4)
            r2.write(r8)
            if (r14 == 0) goto L120
            r3 = r14
            r2.write(r3)
            goto L121
        L120:
            r3 = r14
        L121:
            r4 = r21
            int r12 = r4.element
            int r12 = r12 + 1
            r4.element = r12
            return
    }

    private static final void rebuild$writeEntryStreamed(kotlin.jvm.internal.Ref.LongRef r23, java.io.BufferedOutputStream r24, java.io.ByteArrayOutputStream r25, kotlin.jvm.internal.Ref.IntRef r26, java.lang.String r27, java.util.zip.ZipInputStream r28, long r29, long r31) {
            r0 = r23
            r1 = r24
            r2 = r25
            r3 = r26
            r4 = r27
            r5 = r28
            r6 = r29
            r8 = r31
            java.nio.charset.Charset r10 = kotlin.text.Charsets.UTF_8
            byte[] r10 = r4.getBytes(r10)
            r11 = 13
            byte[] r11 = new byte[r11]
            r11 = {x0154: FILL_ARRAY_DATA  , data: [-76, -31, -111, 68, -31, -81, -87, -84, -5, -86, -53, 40, -79} // fill-array
            r12 = 8
            byte[] r12 = new byte[r12]
            r12 = {x0160: FILL_ARRAY_DATA  , data: [-45, -124, -27, 6, -104, -37, -52, -33} // fill-array
            java.lang.String r11 = com.softworks.ytlite.StringFog.decrypt(r11, r12)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r10, r11)
            byte[] r11 = rebuild$alignExtra(r0, r4)
            if (r11 == 0) goto L33
            int r13 = r11.length
            goto L34
        L33:
            r13 = 0
        L34:
            long r14 = r0.element
            r12 = r1
            java.io.OutputStream r12 = (java.io.OutputStream) r12
            r4 = 67324752(0x4034b50, float:1.5433558E-36)
            rebuild$putInt(r12, r4)
            r4 = r1
            java.io.OutputStream r4 = (java.io.OutputStream) r4
            r12 = 20
            rebuild$putShort(r4, r12)
            r4 = r1
            java.io.OutputStream r4 = (java.io.OutputStream) r4
            r12 = 0
            rebuild$putShort(r4, r12)
            r4 = r1
            java.io.OutputStream r4 = (java.io.OutputStream) r4
            rebuild$putShort(r4, r12)
            r4 = r1
            java.io.OutputStream r4 = (java.io.OutputStream) r4
            rebuild$putShort(r4, r12)
            r4 = r1
            java.io.OutputStream r4 = (java.io.OutputStream) r4
            r12 = 33
            rebuild$putShort(r4, r12)
            r4 = r1
            java.io.OutputStream r4 = (java.io.OutputStream) r4
            int r12 = (int) r8
            rebuild$putInt(r4, r12)
            r4 = r1
            java.io.OutputStream r4 = (java.io.OutputStream) r4
            int r12 = (int) r6
            rebuild$putInt(r4, r12)
            r4 = r1
            java.io.OutputStream r4 = (java.io.OutputStream) r4
            int r12 = (int) r6
            rebuild$putInt(r4, r12)
            r4 = r1
            java.io.OutputStream r4 = (java.io.OutputStream) r4
            int r12 = r10.length
            rebuild$putShort(r4, r12)
            r4 = r1
            java.io.OutputStream r4 = (java.io.OutputStream) r4
            rebuild$putShort(r4, r13)
            r1.write(r10)
            if (r11 == 0) goto L8c
            r1.write(r11)
        L8c:
            r4 = 65536(0x10000, float:9.1835E-41)
            byte[] r4 = new byte[r4]
            r16 = 0
            int r12 = r5.read(r4)
        L96:
            if (r12 < 0) goto Laf
            if (r12 <= 0) goto La4
            r3 = 0
            r1.write(r4, r3, r12)
            r18 = r14
            long r14 = (long) r12
            long r16 = r16 + r14
            goto La6
        La4:
            r18 = r14
        La6:
            int r12 = r5.read(r4)
            r3 = r26
            r14 = r18
            goto L96
        Laf:
            r18 = r14
            long r14 = r0.element
            int r3 = r10.length
            r20 = r4
            long r3 = (long) r3
            r21 = 30
            long r3 = r3 + r21
            r21 = r11
            r22 = r12
            long r11 = (long) r13
            long r3 = r3 + r11
            long r3 = r3 + r16
            long r14 = r14 + r3
            r0.element = r14
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            r4 = 33639248(0x2014b50, float:9.499037E-38)
            rebuild$putInt(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            r4 = 798(0x31e, float:1.118E-42)
            rebuild$putShort(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            r4 = 20
            rebuild$putShort(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            r4 = 0
            rebuild$putShort(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            rebuild$putShort(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            rebuild$putShort(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            r4 = 33
            rebuild$putShort(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            int r4 = (int) r8
            rebuild$putInt(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            int r4 = (int) r6
            rebuild$putInt(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            int r4 = (int) r6
            rebuild$putInt(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            int r4 = r10.length
            rebuild$putShort(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            rebuild$putShort(r3, r13)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            r4 = 0
            rebuild$putShort(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            rebuild$putShort(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            rebuild$putShort(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            rebuild$putInt(r3, r4)
            r3 = r2
            java.io.OutputStream r3 = (java.io.OutputStream) r3
            r11 = r18
            int r4 = (int) r11
            rebuild$putInt(r3, r4)
            r2.write(r10)
            if (r21 == 0) goto L149
            r3 = r21
            r2.write(r3)
            goto L14b
        L149:
            r3 = r21
        L14b:
            r4 = r26
            int r14 = r4.element
            int r14 = r14 + 1
            r4.element = r14
            return
    }

    public final boolean rebuild(java.io.File r31, java.io.File r32, java.util.Map<java.lang.String, byte[]> r33, java.util.List<kotlin.Pair<java.lang.String, byte[]>> r34, java.util.Set<java.lang.String> r35, boolean r36) {
            r30 = this;
            r1 = r31
            r2 = r32
            r3 = r33
            r4 = r35
            r0 = 3
            byte[] r5 = new byte[r0]
            r5 = {x033e: FILL_ARRAY_DATA  , data: [-62, 86, 7} // fill-array
            r6 = 8
            byte[] r7 = new byte[r6]
            r7 = {x0344: FILL_ARRAY_DATA  , data: [-79, 36, 100, -95, -58, -64, -50, -66} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r5)
            byte[] r5 = new byte[r0]
            r5 = {x034c: FILL_ARRAY_DATA  , data: [-74, 63, 15} // fill-array
            byte[] r7 = new byte[r6]
            r7 = {x0352: FILL_ARRAY_DATA  , data: [-46, 76, 123, -61, -93, 104, 106, -56} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r2, r5)
            r5 = 7
            byte[] r5 = new byte[r5]
            r5 = {x035a: FILL_ARRAY_DATA  , data: [-63, 122, 52, -7, -38, -43, -52} // fill-array
            byte[] r7 = new byte[r6]
            r7 = {x0362: FILL_ARRAY_DATA  , data: [-77, 31, 68, -107, -69, -74, -87, -12} // fill-array
            java.lang.String r5 = com.softworks.ytlite.StringFog.decrypt(r5, r7)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r3, r5)
            byte[] r0 = new byte[r0]
            r0 = {x036a: FILL_ARRAY_DATA  , data: [-43, -81, -3} // fill-array
            byte[] r5 = new byte[r6]
            r5 = {x0370: FILL_ARRAY_DATA  , data: [-76, -53, -103, 91, 7, 108, -8, 74} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r5)
            r5 = r34
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            r0 = 6
            byte[] r0 = new byte[r0]
            r0 = {x0378: FILL_ARRAY_DATA  , data: [73, 73, 52, -14, 85, 36} // fill-array
            byte[] r6 = new byte[r6]
            r6 = {x0380: FILL_ARRAY_DATA  , data: [45, 44, 88, -105, 33, 65, 51, -84} // fill-array
            java.lang.String r0 = com.softworks.ytlite.StringFog.decrypt(r0, r6)
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            r6 = 0
            java.io.BufferedOutputStream r0 = new java.io.BufferedOutputStream     // Catch: java.lang.Throwable -> L31a
            java.io.FileOutputStream r7 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L31a
            r7.<init>(r2)     // Catch: java.lang.Throwable -> L31a
            java.io.OutputStream r7 = (java.io.OutputStream) r7     // Catch: java.lang.Throwable -> L31a
            r0.<init>(r7)     // Catch: java.lang.Throwable -> L31a
            r7 = r0
            java.io.ByteArrayOutputStream r0 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L30f
            r0.<init>()     // Catch: java.lang.Throwable -> L30f
            r14 = r0
            kotlin.jvm.internal.Ref$LongRef r0 = new kotlin.jvm.internal.Ref$LongRef     // Catch: java.lang.Throwable -> L30f
            r0.<init>()     // Catch: java.lang.Throwable -> L30f
            r15 = r0
            kotlin.jvm.internal.Ref$IntRef r0 = new kotlin.jvm.internal.Ref$IntRef     // Catch: java.lang.Throwable -> L30f
            r0.<init>()     // Catch: java.lang.Throwable -> L30f
            r12 = r0
            java.util.HashSet r0 = new java.util.HashSet     // Catch: java.lang.Throwable -> L30f
            r0.<init>()     // Catch: java.lang.Throwable -> L30f
            r11 = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap     // Catch: java.lang.Throwable -> L30f
            r0.<init>()     // Catch: java.lang.Throwable -> L30f
            r10 = r0
            java.util.Iterator r0 = r34.iterator()     // Catch: java.lang.Throwable -> L30f
        L96:
            boolean r8 = r0.hasNext()     // Catch: java.lang.Throwable -> L30f
            if (r8 == 0) goto Lbb
            java.lang.Object r8 = r0.next()     // Catch: java.lang.Throwable -> L30f
            kotlin.Pair r8 = (kotlin.Pair) r8     // Catch: java.lang.Throwable -> L30f
            java.lang.Object r9 = r8.component1()     // Catch: java.lang.Throwable -> L30f
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Throwable -> L30f
            java.lang.Object r8 = r8.component2()     // Catch: java.lang.Throwable -> L30f
            byte[] r8 = (byte[]) r8     // Catch: java.lang.Throwable -> L30f
            boolean r13 = r10.containsKey(r9)     // Catch: java.lang.Throwable -> L30f
            if (r13 != 0) goto L96
            r13 = r10
            java.util.Map r13 = (java.util.Map) r13     // Catch: java.lang.Throwable -> L30f
            r13.put(r9, r8)     // Catch: java.lang.Throwable -> L30f
            goto L96
        Lbb:
            java.util.zip.ZipInputStream r0 = new java.util.zip.ZipInputStream     // Catch: java.lang.Throwable -> L30f
            java.io.BufferedInputStream r8 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L30f
            java.io.FileInputStream r9 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> L30f
            r9.<init>(r1)     // Catch: java.lang.Throwable -> L30f
            java.io.InputStream r9 = (java.io.InputStream) r9     // Catch: java.lang.Throwable -> L30f
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L30f
            java.io.InputStream r8 = (java.io.InputStream) r8     // Catch: java.lang.Throwable -> L30f
            r0.<init>(r8)     // Catch: java.lang.Throwable -> L30f
            r9 = r0
            java.io.Closeable r9 = (java.io.Closeable) r9     // Catch: java.lang.Throwable -> L30f
            r0 = r9
            java.util.zip.ZipInputStream r0 = (java.util.zip.ZipInputStream) r0     // Catch: java.lang.Throwable -> L2fc
            r18 = 0
            java.util.zip.ZipEntry r8 = r0.getNextEntry()     // Catch: java.lang.Throwable -> L2fc
            r19 = r8
        Ldc:
            if (r19 == 0) goto L222
            java.lang.String r8 = r19.getName()     // Catch: java.lang.Throwable -> L207
            boolean r13 = r4.contains(r8)     // Catch: java.lang.Throwable -> L207
            if (r13 != 0) goto L1d6
            r13 = r10
            java.util.Map r13 = (java.util.Map) r13     // Catch: java.lang.Throwable -> L207
            boolean r13 = r13.containsKey(r8)     // Catch: java.lang.Throwable -> L207
            if (r13 == 0) goto L101
            r20 = r8
            r21 = r9
            r22 = r10
            r23 = r11
            r24 = r12
            r25 = r14
            r26 = r15
            goto L1e4
        L101:
            boolean r13 = r11.add(r8)     // Catch: java.lang.Throwable -> L207
            if (r13 != 0) goto L11a
            java.util.zip.ZipEntry r13 = r0.getNextEntry()     // Catch: java.lang.Throwable -> L10e
            r19 = r13
            goto Ldc
        L10e:
            r0 = move-exception
            r8 = r9
            r22 = r10
            r13 = r12
            r12 = r14
            r9 = r15
            r10 = r0
            r14 = r6
            r6 = r11
            goto L306
        L11a:
            boolean r13 = r3.containsKey(r8)     // Catch: java.lang.Throwable -> L207
            if (r13 == 0) goto L148
            kotlin.jvm.internal.Intrinsics.checkNotNull(r8)     // Catch: java.lang.Throwable -> L207
            java.lang.Object r13 = kotlin.collections.MapsKt.getValue(r3, r8)     // Catch: java.lang.Throwable -> L207
            byte[] r13 = (byte[]) r13     // Catch: java.lang.Throwable -> L207
            long r16 = rebuild$crcOf(r13)     // Catch: java.lang.Throwable -> L207
            r20 = r8
            r8 = r15
            r21 = r9
            r9 = r7
            r22 = r10
            r10 = r14
            r23 = r11
            r11 = r12
            r24 = r12
            r12 = r20
            r25 = r14
            r26 = r15
            r14 = r16
            rebuild$writeEntry(r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> L1f8
            goto L1c2
        L148:
            r20 = r8
            r21 = r9
            r22 = r10
            r23 = r11
            r24 = r12
            r25 = r14
            r26 = r15
            long r8 = r19.getSize()     // Catch: java.lang.Throwable -> L1f8
            r10 = 16777216(0x1000000, double:8.289046E-317)
            int r8 = (r8 > r10 ? 1 : (r8 == r10 ? 0 : -1))
            if (r8 <= 0) goto L17a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r20)     // Catch: java.lang.Throwable -> L1f8
            long r14 = r19.getSize()     // Catch: java.lang.Throwable -> L1f8
            long r16 = r19.getCrc()     // Catch: java.lang.Throwable -> L1f8
            r8 = r26
            r9 = r7
            r10 = r25
            r11 = r24
            r12 = r20
            r13 = r0
            rebuild$writeEntryStreamed(r8, r9, r10, r11, r12, r13, r14, r16)     // Catch: java.lang.Throwable -> L1f8
            goto L1c2
        L17a:
            java.io.ByteArrayOutputStream r8 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L1f8
            long r9 = r19.getSize()     // Catch: java.lang.Throwable -> L1f8
            int r9 = (int) r9     // Catch: java.lang.Throwable -> L1f8
            int r9 = kotlin.ranges.RangesKt.coerceAtLeast(r9, r6)     // Catch: java.lang.Throwable -> L1f8
            r8.<init>(r9)     // Catch: java.lang.Throwable -> L1f8
            r14 = r8
            r8 = 8192(0x2000, float:1.148E-41)
            byte[] r8 = new byte[r8]     // Catch: java.lang.Throwable -> L1f8
            r15 = r8
            int r8 = r0.read(r15)     // Catch: java.lang.Throwable -> L1f8
            r12 = r8
        L193:
            if (r12 < 0) goto L1a0
            if (r12 <= 0) goto L19a
            r14.write(r15, r6, r12)     // Catch: java.lang.Throwable -> L1f8
        L19a:
            int r8 = r0.read(r15)     // Catch: java.lang.Throwable -> L1f8
            r12 = r8
            goto L193
        L1a0:
            byte[] r13 = r14.toByteArray()     // Catch: java.lang.Throwable -> L1f8
            kotlin.jvm.internal.Intrinsics.checkNotNull(r20)     // Catch: java.lang.Throwable -> L1f8
            kotlin.jvm.internal.Intrinsics.checkNotNull(r13)     // Catch: java.lang.Throwable -> L1f8
            long r16 = r19.getCrc()     // Catch: java.lang.Throwable -> L1f8
            r8 = r26
            r9 = r7
            r10 = r25
            r11 = r24
            r27 = r12
            r12 = r20
            r28 = r14
            r29 = r15
            r14 = r16
            rebuild$writeEntry(r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> L1f8
        L1c2:
            java.util.zip.ZipEntry r8 = r0.getNextEntry()     // Catch: java.lang.Throwable -> L1f8
            r19 = r8
            r9 = r21
            r10 = r22
            r11 = r23
            r12 = r24
            r14 = r25
            r15 = r26
            goto Ldc
        L1d6:
            r20 = r8
            r21 = r9
            r22 = r10
            r23 = r11
            r24 = r12
            r25 = r14
            r26 = r15
        L1e4:
            java.util.zip.ZipEntry r8 = r0.getNextEntry()     // Catch: java.lang.Throwable -> L1f8
            r19 = r8
            r9 = r21
            r10 = r22
            r11 = r23
            r12 = r24
            r14 = r25
            r15 = r26
            goto Ldc
        L1f8:
            r0 = move-exception
            r10 = r0
            r14 = r6
            r8 = r21
            r6 = r23
            r13 = r24
            r12 = r25
            r9 = r26
            goto L306
        L207:
            r0 = move-exception
            r21 = r9
            r22 = r10
            r23 = r11
            r24 = r12
            r25 = r14
            r26 = r15
            r10 = r0
            r14 = r6
            r8 = r21
            r6 = r23
            r13 = r24
            r12 = r25
            r9 = r26
            goto L306
        L222:
            r21 = r9
            r22 = r10
            r23 = r11
            r24 = r12
            r25 = r14
            r26 = r15
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L2ee
            r0 = 0
            r8 = r21
            kotlin.io.CloseableKt.closeFinally(r8, r0)     // Catch: java.lang.Throwable -> L30f
            r0 = r22
            java.util.Map r0 = (java.util.Map) r0     // Catch: java.lang.Throwable -> L30f
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L30f
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L30f
        L242:
            boolean r8 = r0.hasNext()     // Catch: java.lang.Throwable -> L30f
            if (r8 == 0) goto L28c
            java.lang.Object r8 = r0.next()     // Catch: java.lang.Throwable -> L2eb
            java.util.Map$Entry r8 = (java.util.Map.Entry) r8     // Catch: java.lang.Throwable -> L2eb
            java.lang.Object r9 = r8.getKey()     // Catch: java.lang.Throwable -> L2eb
            java.lang.String r9 = (java.lang.String) r9     // Catch: java.lang.Throwable -> L2eb
            r14 = r9
            java.lang.Object r8 = r8.getValue()     // Catch: java.lang.Throwable -> L2eb
            r13 = r8
            byte[] r13 = (byte[]) r13     // Catch: java.lang.Throwable -> L2eb
            r15 = r23
            boolean r8 = r15.contains(r14)     // Catch: java.lang.Throwable -> L2eb
            if (r8 != 0) goto L282
            long r16 = rebuild$crcOf(r13)     // Catch: java.lang.Throwable -> L2eb
            r8 = r26
            r9 = r7
            r10 = r25
            r11 = r24
            r12 = r14
            r19 = r0
            r0 = r14
            r6 = r15
            r14 = r16
            rebuild$writeEntry(r8, r9, r10, r11, r12, r13, r14)     // Catch: java.lang.Throwable -> L2eb
            r6.add(r0)     // Catch: java.lang.Throwable -> L2eb
            r23 = r6
            r0 = r19
            r6 = 0
            goto L242
        L282:
            r19 = r0
            r0 = r14
            r6 = r15
            r23 = r6
            r0 = r19
            r6 = 0
            goto L242
        L28c:
            r6 = r23
            int r0 = r25.size()     // Catch: java.lang.Throwable -> L2eb
            r9 = r26
            long r10 = r9.element     // Catch: java.lang.Throwable -> L2eb
            r7.flush()     // Catch: java.lang.Throwable -> L2eb
            r8 = r7
            java.io.OutputStream r8 = (java.io.OutputStream) r8     // Catch: java.lang.Throwable -> L2eb
            r12 = r25
            r12.writeTo(r8)     // Catch: java.lang.Throwable -> L2eb
            r8 = r7
            java.io.OutputStream r8 = (java.io.OutputStream) r8     // Catch: java.lang.Throwable -> L2eb
            r13 = 101010256(0x6054b50, float:2.506985E-35)
            rebuild$putInt(r8, r13)     // Catch: java.lang.Throwable -> L2eb
            r8 = r7
            java.io.OutputStream r8 = (java.io.OutputStream) r8     // Catch: java.lang.Throwable -> L2eb
            r13 = 0
            rebuild$putShort(r8, r13)     // Catch: java.lang.Throwable -> L2e8
            r8 = r7
            java.io.OutputStream r8 = (java.io.OutputStream) r8     // Catch: java.lang.Throwable -> L2e8
            rebuild$putShort(r8, r13)     // Catch: java.lang.Throwable -> L2e8
            r8 = r7
            java.io.OutputStream r8 = (java.io.OutputStream) r8     // Catch: java.lang.Throwable -> L2eb
            r13 = r24
            int r14 = r13.element     // Catch: java.lang.Throwable -> L2eb
            rebuild$putShort(r8, r14)     // Catch: java.lang.Throwable -> L2eb
            r8 = r7
            java.io.OutputStream r8 = (java.io.OutputStream) r8     // Catch: java.lang.Throwable -> L2eb
            int r14 = r13.element     // Catch: java.lang.Throwable -> L2eb
            rebuild$putShort(r8, r14)     // Catch: java.lang.Throwable -> L2eb
            r8 = r7
            java.io.OutputStream r8 = (java.io.OutputStream) r8     // Catch: java.lang.Throwable -> L2eb
            rebuild$putInt(r8, r0)     // Catch: java.lang.Throwable -> L2eb
            r8 = r7
            java.io.OutputStream r8 = (java.io.OutputStream) r8     // Catch: java.lang.Throwable -> L2eb
            int r14 = (int) r10     // Catch: java.lang.Throwable -> L2eb
            rebuild$putInt(r8, r14)     // Catch: java.lang.Throwable -> L2eb
            r8 = r7
            java.io.OutputStream r8 = (java.io.OutputStream) r8     // Catch: java.lang.Throwable -> L2eb
            r14 = 0
            rebuild$putShort(r8, r14)     // Catch: java.lang.Throwable -> L30d
            r7.flush()     // Catch: java.lang.Throwable -> L318
            r7.close()     // Catch: java.lang.Throwable -> L318
            r6 = 1
            goto L33c
        L2e8:
            r0 = move-exception
            r14 = r13
            goto L311
        L2eb:
            r0 = move-exception
            r14 = 0
            goto L311
        L2ee:
            r0 = move-exception
            r14 = r6
            r8 = r21
            r6 = r23
            r13 = r24
            r12 = r25
            r9 = r26
            r10 = r0
            goto L306
        L2fc:
            r0 = move-exception
            r8 = r9
            r22 = r10
            r13 = r12
            r12 = r14
            r9 = r15
            r14 = r6
            r6 = r11
            r10 = r0
        L306:
            throw r10     // Catch: java.lang.Throwable -> L307
        L307:
            r0 = move-exception
            r11 = r0
            kotlin.io.CloseableKt.closeFinally(r8, r10)     // Catch: java.lang.Throwable -> L30d
            throw r11     // Catch: java.lang.Throwable -> L30d
        L30d:
            r0 = move-exception
            goto L311
        L30f:
            r0 = move-exception
            r14 = r6
        L311:
            r7.flush()     // Catch: java.lang.Throwable -> L318
            r7.close()     // Catch: java.lang.Throwable -> L318
            throw r0     // Catch: java.lang.Throwable -> L318
        L318:
            r0 = move-exception
            goto L31c
        L31a:
            r0 = move-exception
            r14 = r6
        L31c:
            java.lang.String r6 = com.softworks.ytlite.ApkRebuilder.TAG
            java.lang.String r7 = r0.getMessage()
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>()
            java.lang.String r9 = "APK rebuild failed: "
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.StringBuilder r7 = r8.append(r7)
            java.lang.String r7 = r7.toString()
            android.util.Log.e(r6, r7)
            r32.delete()
            r6 = r14
        L33c:
            return r6
    }
}
