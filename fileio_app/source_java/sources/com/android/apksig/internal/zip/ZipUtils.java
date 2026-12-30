package com.android.apksig.internal.zip;
/* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
public abstract class ZipUtils {
    public static final short COMPRESSION_METHOD_DEFLATED = 8;
    public static final short COMPRESSION_METHOD_STORED = 0;
    public static final short GP_FLAG_DATA_DESCRIPTOR_USED = 8;
    public static final short GP_FLAG_EFS = 2048;
    private static final int UINT16_MAX_VALUE = 65535;
    private static final int ZIP_EOCD_CENTRAL_DIR_OFFSET_FIELD_OFFSET = 16;
    private static final int ZIP_EOCD_CENTRAL_DIR_SIZE_FIELD_OFFSET = 12;
    private static final int ZIP_EOCD_CENTRAL_DIR_TOTAL_RECORD_COUNT_OFFSET = 10;
    private static final int ZIP_EOCD_COMMENT_LENGTH_FIELD_OFFSET = 20;
    private static final int ZIP_EOCD_REC_MIN_SIZE = 22;
    private static final int ZIP_EOCD_REC_SIG = 101010256;

    /* loaded from: /home/user/fileio_app/apk_extracted/classes2.dex */
    public static class DeflateResult {
        public final long inputCrc32;
        public final int inputSizeBytes;
        public final byte[] output;

        public DeflateResult(int r1, long r2, byte[] r4) {
                r0 = this;
                r0.<init>()
                r0.inputSizeBytes = r1
                r0.inputCrc32 = r2
                r0.output = r4
                return
        }
    }

    private ZipUtils() {
            r0 = this;
            r0.<init>()
            return
    }

    static void assertByteOrderLittleEndian(java.nio.ByteBuffer r2) {
            java.nio.ByteOrder r0 = r2.order()
            java.nio.ByteOrder r1 = java.nio.ByteOrder.LITTLE_ENDIAN
            if (r0 != r1) goto L9
            return
        L9:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "ByteBuffer byte order must be little endian"
            r0.<init>(r1)
            throw r0
    }

    public static com.android.apksig.internal.zip.ZipUtils.DeflateResult deflate(java.nio.ByteBuffer r11) {
            int r0 = r11.remaining()
            boolean r1 = r11.hasArray()
            if (r1 == 0) goto L1f
            byte[] r1 = r11.array()
            int r2 = r11.arrayOffset()
            int r3 = r11.position()
            int r2 = r2 + r3
            int r3 = r11.limit()
            r11.position(r3)
            goto L25
        L1f:
            byte[] r1 = new byte[r0]
            r2 = 0
            r11.get(r1)
        L25:
            java.util.zip.CRC32 r3 = new java.util.zip.CRC32
            r3.<init>()
            r3.update(r1, r2, r0)
            long r4 = r3.getValue()
            java.io.ByteArrayOutputStream r6 = new java.io.ByteArrayOutputStream
            r6.<init>()
            java.util.zip.Deflater r7 = new java.util.zip.Deflater
            r8 = 9
            r9 = 1
            r7.<init>(r8, r9)
            r7.setInput(r1, r2, r0)
            r7.finish()
            r8 = 65536(0x10000, float:9.1835E-41)
            byte[] r8 = new byte[r8]
        L48:
            boolean r9 = r7.finished()
            if (r9 != 0) goto L57
            int r9 = r7.deflate(r8)
            r10 = 0
            r6.write(r8, r10, r9)
            goto L48
        L57:
            com.android.apksig.internal.zip.ZipUtils$DeflateResult r9 = new com.android.apksig.internal.zip.ZipUtils$DeflateResult
            byte[] r10 = r6.toByteArray()
            r9.<init>(r0, r4, r10)
            return r9
    }

    private static int findZipEndOfCentralDirectoryRecord(java.nio.ByteBuffer r8) {
            assertByteOrderLittleEndian(r8)
            int r0 = r8.capacity()
            r1 = 22
            r2 = -1
            if (r0 >= r1) goto Ld
            return r2
        Ld:
            int r1 = r0 + (-22)
            r3 = 65535(0xffff, float:9.1834E-41)
            int r1 = java.lang.Math.min(r1, r3)
            int r3 = r0 + (-22)
            r4 = 0
        L19:
            if (r4 > r1) goto L32
            int r5 = r3 - r4
            int r6 = r8.getInt(r5)
            r7 = 101010256(0x6054b50, float:2.506985E-35)
            if (r6 != r7) goto L2f
            int r6 = r5 + 20
            int r6 = getUnsignedInt16(r8, r6)
            if (r6 != r4) goto L2f
            return r5
        L2f:
            int r4 = r4 + 1
            goto L19
        L32:
            return r2
    }

    public static com.android.apksig.internal.util.Pair<java.nio.ByteBuffer, java.lang.Long> findZipEndOfCentralDirectoryRecord(com.android.apksig.util.DataSource r4) throws java.io.IOException {
            long r0 = r4.size()
            r2 = 22
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 >= 0) goto Lc
            r2 = 0
            return r2
        Lc:
            r2 = 0
            com.android.apksig.internal.util.Pair r2 = findZipEndOfCentralDirectoryRecord(r4, r2)
            if (r2 == 0) goto L14
            return r2
        L14:
            r3 = 65535(0xffff, float:9.1834E-41)
            com.android.apksig.internal.util.Pair r3 = findZipEndOfCentralDirectoryRecord(r4, r3)
            return r3
    }

    private static com.android.apksig.internal.util.Pair<java.nio.ByteBuffer, java.lang.Long> findZipEndOfCentralDirectoryRecord(com.android.apksig.util.DataSource r10, int r11) throws java.io.IOException {
            if (r11 < 0) goto L48
            r0 = 65535(0xffff, float:9.1834E-41)
            if (r11 > r0) goto L48
            long r0 = r10.size()
            r2 = 22
            int r4 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            r5 = 0
            if (r4 >= 0) goto L13
            return r5
        L13:
            long r6 = (long) r11
            long r2 = r0 - r2
            long r2 = java.lang.Math.min(r6, r2)
            int r11 = (int) r2
            int r2 = r11 + 22
            long r3 = (long) r2
            long r3 = r0 - r3
            java.nio.ByteBuffer r6 = r10.getByteBuffer(r3, r2)
            java.nio.ByteOrder r7 = java.nio.ByteOrder.LITTLE_ENDIAN
            r6.order(r7)
            int r7 = findZipEndOfCentralDirectoryRecord(r6)
            r8 = -1
            if (r7 != r8) goto L31
            return r5
        L31:
            r6.position(r7)
            java.nio.ByteBuffer r5 = r6.slice()
            java.nio.ByteOrder r8 = java.nio.ByteOrder.LITTLE_ENDIAN
            r5.order(r8)
            long r8 = (long) r7
            long r8 = r8 + r3
            java.lang.Long r8 = java.lang.Long.valueOf(r8)
            com.android.apksig.internal.util.Pair r8 = com.android.apksig.internal.util.Pair.of(r5, r8)
            return r8
        L48:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "maxCommentSize: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r11)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public static int getUnsignedInt16(java.nio.ByteBuffer r2) {
            short r0 = r2.getShort()
            r1 = 65535(0xffff, float:9.1834E-41)
            r0 = r0 & r1
            return r0
    }

    public static int getUnsignedInt16(java.nio.ByteBuffer r2, int r3) {
            short r0 = r2.getShort(r3)
            r1 = 65535(0xffff, float:9.1834E-41)
            r0 = r0 & r1
            return r0
    }

    static long getUnsignedInt32(java.nio.ByteBuffer r4) {
            int r0 = r4.getInt()
            long r0 = (long) r0
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            return r0
    }

    static long getUnsignedInt32(java.nio.ByteBuffer r4, int r5) {
            int r0 = r4.getInt(r5)
            long r0 = (long) r0
            r2 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r0 = r0 & r2
            return r0
    }

    public static long getZipEocdCentralDirectoryOffset(java.nio.ByteBuffer r2) {
            assertByteOrderLittleEndian(r2)
            int r0 = r2.position()
            int r0 = r0 + 16
            long r0 = getUnsignedInt32(r2, r0)
            return r0
    }

    public static long getZipEocdCentralDirectorySizeBytes(java.nio.ByteBuffer r2) {
            assertByteOrderLittleEndian(r2)
            int r0 = r2.position()
            int r0 = r0 + 12
            long r0 = getUnsignedInt32(r2, r0)
            return r0
    }

    public static int getZipEocdCentralDirectoryTotalRecordCount(java.nio.ByteBuffer r1) {
            assertByteOrderLittleEndian(r1)
            int r0 = r1.position()
            int r0 = r0 + 10
            int r0 = getUnsignedInt16(r1, r0)
            return r0
    }

    public static java.util.List<com.android.apksig.internal.zip.CentralDirectoryRecord> parseZipCentralDirectory(com.android.apksig.util.DataSource r14, com.android.apksig.zip.ZipSections r15) throws java.io.IOException, com.android.apksig.apk.ApkFormatException {
            long r0 = r15.getZipCentralDirectorySizeBytes()
            r2 = 2147483647(0x7fffffff, double:1.060997895E-314)
            int r2 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r2 > 0) goto L6a
            long r2 = r15.getZipCentralDirectoryOffset()
            int r4 = (int) r0
            java.nio.ByteBuffer r4 = r14.getByteBuffer(r2, r4)
            java.nio.ByteOrder r5 = java.nio.ByteOrder.LITTLE_ENDIAN
            r4.order(r5)
            int r5 = r15.getZipCentralDirectoryRecordCount()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>(r5)
            r7 = 0
        L23:
            if (r7 >= r5) goto L69
            int r8 = r4.position()
            com.android.apksig.internal.zip.CentralDirectoryRecord r9 = com.android.apksig.internal.zip.CentralDirectoryRecord.getRecord(r4)     // Catch: com.android.apksig.zip.ZipFormatException -> L41
            java.lang.String r10 = r9.getName()
            java.lang.String r11 = "/"
            boolean r11 = r10.endsWith(r11)
            if (r11 == 0) goto L3b
            goto L3e
        L3b:
            r6.add(r9)
        L3e:
            int r7 = r7 + 1
            goto L23
        L41:
            r9 = move-exception
            com.android.apksig.apk.ApkFormatException r10 = new com.android.apksig.apk.ApkFormatException
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>()
            java.lang.String r12 = "Malformed ZIP Central Directory record #"
            java.lang.StringBuilder r11 = r11.append(r12)
            int r12 = r7 + 1
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.String r12 = " at file offset "
            java.lang.StringBuilder r11 = r11.append(r12)
            long r12 = (long) r8
            long r12 = r12 + r2
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.String r11 = r11.toString()
            r10.<init>(r11, r9)
            throw r10
        L69:
            return r6
        L6a:
            com.android.apksig.apk.ApkFormatException r2 = new com.android.apksig.apk.ApkFormatException
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            r3.<init>()
            java.lang.String r4 = "ZIP Central Directory too large: "
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.StringBuilder r3 = r3.append(r0)
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
    }

    public static void putUnsignedInt16(java.nio.ByteBuffer r3, int r4) {
            if (r4 < 0) goto Lc
            r0 = 65535(0xffff, float:9.1834E-41)
            if (r4 > r0) goto Lc
            short r0 = (short) r4
            r3.putShort(r0)
            return
        Lc:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "uint16 value of out range: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    static void putUnsignedInt32(java.nio.ByteBuffer r3, long r4) {
            r0 = 0
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 < 0) goto L14
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            int r0 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r0 > 0) goto L14
            int r0 = (int) r4
            r3.putInt(r0)
            return
        L14:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "uint32 value of out range: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r4)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    static void setUnsignedInt16(java.nio.ByteBuffer r3, int r4, int r5) {
            if (r5 < 0) goto Lc
            r0 = 65535(0xffff, float:9.1834E-41)
            if (r5 > r0) goto Lc
            short r0 = (short) r5
            r3.putShort(r4, r0)
            return
        Lc:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "uint16 value of out range: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    static void setUnsignedInt32(java.nio.ByteBuffer r3, int r4, long r5) {
            r0 = 0
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 < 0) goto L14
            r0 = 4294967295(0xffffffff, double:2.1219957905E-314)
            int r0 = (r5 > r0 ? 1 : (r5 == r0 ? 0 : -1))
            if (r0 > 0) goto L14
            int r0 = (int) r5
            r3.putInt(r4, r0)
            return
        L14:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = "uint32 value of out range: "
            java.lang.StringBuilder r1 = r1.append(r2)
            java.lang.StringBuilder r1 = r1.append(r5)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
    }

    public static void setZipEocdCentralDirectoryOffset(java.nio.ByteBuffer r1, long r2) {
            assertByteOrderLittleEndian(r1)
            int r0 = r1.position()
            int r0 = r0 + 16
            setUnsignedInt32(r1, r0, r2)
            return
    }

    public static void updateZipEocdCommentLen(java.nio.ByteBuffer r2) {
            assertByteOrderLittleEndian(r2)
            int r0 = r2.remaining()
            int r0 = r0 + (-22)
            int r1 = r2.position()
            int r1 = r1 + 20
            setUnsignedInt16(r2, r1, r0)
            return
    }
}
